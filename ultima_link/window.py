import sys
import threading
import time
from collections import deque
from datetime import datetime
from pathlib import Path

from PySide6.QtCore import QEvent, QObject, QPoint, Qt, QTimer, Signal
from PySide6.QtGui import QIcon, QGuiApplication
from PySide6.QtWidgets import (
    QApplication,
    QDialog,
    QMainWindow,
    QMessageBox,
    QStackedWidget,
    QVBoxLayout,
    QWidget,
)

try:
    import pystray
    from PIL import Image
except Exception:
    pystray = None
    Image = None

from . import APP_NAME, APP_VERSION, GITHUB_URL, PRODUCT_LABEL
from .assets import asset_path
from .ble_service import BleService
from .config import Config
from .dialogs import ScanDialog, SoundControlsDialog
from .page_common import ANC_MODE_LABELS
from .pages import (
    DevicePage,
    EqualizerPage,
    FindPage,
    HomePage,
    KeySettingsPage,
    SettingsPage,
)
from .presets import CARD_TO_MODE, SOFTWARE_CURVES, card_for_state
from .products import display_device_name
from .system import (
    is_startup_enabled,
    open_sound_settings,
    set_startup_enabled,
)
from .widgets import BottomNav, SplashScreen, Toast, TopBar

HOME_INDEX = 0
EQ_INDEX = 1
KEYS_INDEX = 2
FIND_INDEX = 3
SETTINGS_INDEX = 4
DEVICE_INDEX = 5

GATED_TABS = {EQ_INDEX, KEYS_INDEX, FIND_INDEX}
NAV_INDEX_BY_STACK = {0: 0, 1: 1, 2: 2, 3: 3, 4: 4, 5: 0}


class TrayController(QObject):
    show_requested = Signal()
    toggle_requested = Signal()
    quit_requested = Signal()

    def __init__(self, parent=None):
        super().__init__(parent)
        self._icon = None
        self._thread = None

    def available(self):
        return pystray is not None and Image is not None and Path(asset_path("icon.png")).exists()

    def start(self):
        if self._icon is not None:
            return True
        if not self.available():
            return False
        try:
            with Image.open(asset_path("icon.png")) as source:
                image = source.convert("RGBA")
            menu = pystray.Menu(
                pystray.MenuItem(
                    "Open Ultima Link",
                    lambda _icon, _item: self.show_requested.emit(),
                    default=True,
                ),
                pystray.MenuItem(
                    "Connect / Disconnect",
                    lambda _icon, _item: self.toggle_requested.emit(),
                ),
                pystray.Menu.SEPARATOR,
                pystray.MenuItem(
                    "Quit",
                    lambda _icon, _item: self.quit_requested.emit(),
                ),
            )
            icon = pystray.Icon("UltimaLink", image, APP_NAME, menu)
        except Exception as exc:
            print("Could not create the tray icon:", exc)
            return False
        self._icon = icon
        self._thread = threading.Thread(
            target=self._run_icon,
            args=(icon,),
            name="UltimaLinkTray",
            daemon=True,
        )
        self._thread.start()
        return True

    def _run_icon(self, icon):
        try:
            icon.run()
        except Exception as exc:
            print("System tray icon stopped:", exc)
        finally:
            if self._icon is icon:
                self._icon = None

    def is_running(self):
        return (
            self._icon is not None
            and self._thread is not None
            and self._thread.is_alive()
        )

    def notify(self, message, title=APP_NAME):
        icon = self._icon
        if icon is None:
            return
        try:
            icon.notify(message, title)
        except Exception:
            pass

    def stop(self):
        icon = self._icon
        thread = self._thread
        self._icon = None
        self._thread = None
        if icon is not None:
            try:
                icon.stop()
            except Exception:
                pass
        if thread is not None and thread is not threading.current_thread():
            thread.join(timeout=1.5)


class MainWindow(QMainWindow):
    SPLASH_MIN_MS = 2600
    AUTO_FIRST_DELAY_MS = 2500
    AUTO_MAX_DELAY_MS = 15000
    MAX_AUTO_RETRIES = 3
    REBOOT_FIRST_DELAY_MS = 1200
    REBOOT_FALLBACK_DELAY_MS = 3500
    REBOOT_DEADLINE_S = 50.0
    BATTERY_POLL_MS = 4000

    def __init__(self, config=None, parent=None):
        super().__init__(parent)
        self.config = config if config is not None else Config()
        self.setWindowTitle(f"{APP_NAME} — Windows Client")
        icon = QIcon(asset_path("icon.ico"))
        if icon.isNull():
            icon = QIcon(asset_path("icon.png"))
        self.setWindowIcon(icon)
        self.setMinimumSize(1080, 680)
        self.resize(1320, 860)

        self._last_device = self.config.get("last_device")
        self._connected = False
        self._connecting = False
        self._connect_reason = "Connecting…"
        self._connect_origin = None
        self._connect_address = None
        self._connect_name = None
        self._connect_product_id = None
        self._info = None
        self._adv = None
        self._target = None
        self._eq = {"current": None, "preset": None}
        self._voice_current = None
        self._voice_modes = []

        self._voice_busy = False
        self._game_busy = False
        self._eq_busy = False
        self._keys_busy = False
        self._find_busy = False
        self._rename_busy = False
        self._disconnect_in_progress = False
        self._case_cache = {}
        self._battery_poll_busy = False

        self._auto_retry_pending = False
        self._auto_suppressed = False
        self._cancel_connect_requested = False
        self._reconnect_attempts = 0
        self._reboot_pending = False
        self._reboot_attempts = 0
        self._reboot_deadline = 0.0

        self._notifications = deque(maxlen=30)
        self._low_alerted = set()
        self._scan_seq = 0
        self._started = False
        self._quitting = False
        self._shutdown_done = False
        self._tray_hint_shown = False

        self._splash_min_elapsed = False
        self._startup_connect_pending = False
        self._splash_visible = True

        self._build_ui()
        self._connect_signals()
        self._center_window()
        self._layout_overlays()
        self._sync_pages_for_connection()
        self._refresh_shell()

        self.service = BleService(self)
        self.service.disconnected.connect(self._on_disconnected)
        self.service.battery_updated.connect(self._on_battery_updated)

        self._tray = TrayController(self)
        self._tray.show_requested.connect(self._on_tray_show)
        self._tray.toggle_requested.connect(self._on_tray_toggle)
        self._tray.quit_requested.connect(self._on_tray_quit)

        self._splash_min_timer = QTimer(self)
        self._splash_min_timer.setSingleShot(True)
        self._splash_min_timer.timeout.connect(self._on_splash_min_elapsed)
        self._splash_min_timer.start(self.SPLASH_MIN_MS)

        self._reconnect_timer = QTimer(self)
        self._reconnect_timer.setSingleShot(True)
        self._reconnect_timer.timeout.connect(self._on_reconnect_timer)

        self._battery_timer = QTimer(self)
        self._battery_timer.setInterval(self.BATTERY_POLL_MS)
        self._battery_timer.timeout.connect(self._poll_battery)

        self.splash.set_subtitle("DESKTOP CLIENT  •  STARTING")
        self.splash.set_summary("")
        self.splash.show()
        self.splash.raise_()

    def _build_ui(self):
        self.root = QWidget()
        self.root.setObjectName("AppRoot")
        self.setCentralWidget(self.root)
        self.root.installEventFilter(self)

        layout = QVBoxLayout(self.root)
        layout.setContentsMargins(0, 0, 0, 0)
        layout.setSpacing(0)

        self.topbar = TopBar()
        layout.addWidget(self.topbar)

        self.stack = QStackedWidget()
        self.stack.setObjectName("PageStack")
        self.stack.setStyleSheet("QStackedWidget#PageStack { background: transparent; border: none; }")
        layout.addWidget(self.stack, 1)

        self.home_page = HomePage()
        self.eq_page = EqualizerPage()
        self.eq_page.set_profiles(self.config.get("eq_profiles", []))
        self.keys_page = KeySettingsPage()
        self.find_page = FindPage()
        self.find_page.set_timeout_seconds(self.config.get("find_timeout", 10))
        self.settings_page = SettingsPage(self.config, startup_enabled=is_startup_enabled())
        self.device_page = DevicePage()

        self.stack.addWidget(self.home_page)
        self.stack.addWidget(self.eq_page)
        self.stack.addWidget(self.keys_page)
        self.stack.addWidget(self.find_page)
        self.stack.addWidget(self.settings_page)
        self.stack.addWidget(self.device_page)
        self.stack.setCurrentIndex(HOME_INDEX)

        self.nav = BottomNav()
        self.nav.set_current(0)
        layout.addWidget(self.nav)

        self.toast = Toast(self.root)
        self.splash = SplashScreen(self.root)

        self.scan_dialog = ScanDialog(self)
        self.sound_dialog = SoundControlsDialog(self)

    def _connect_signals(self):
        self.topbar.back_requested.connect(self._go_back)
        self.topbar.gear_clicked.connect(lambda: self._navigate(SETTINGS_INDEX))
        self.topbar.logo_clicked.connect(lambda: self._navigate(HOME_INDEX))
        self.topbar.bell_clicked.connect(self._show_notifications)
        self.topbar.user_clicked.connect(self._show_about)
        self.nav.tab_clicked.connect(self._on_tab_clicked)

        self.home_page.add_requested.connect(self._open_scan_dialog)
        self.home_page.device_clicked.connect(self._open_device_page)
        self.home_page.connect_device_requested.connect(self._connect_saved_device)
        self.home_page.disconnect_requested.connect(self._manual_disconnect)
        self.home_page.cancel_connect_requested.connect(self._cancel_pending_connect)
        self.home_page.remove_device_requested.connect(self._remove_saved_device)
        self.home_page.anc_requested.connect(self._open_sound_dialog)
        self.home_page.equalizer_requested.connect(lambda: self._navigate(EQ_INDEX))
        self.home_page.keys_requested.connect(lambda: self._navigate(KEYS_INDEX))

        self.device_page.mode_selected.connect(lambda mode: self._set_voice_mode(mode, "page"))
        self.device_page.game_toggled.connect(lambda checked: self._set_game_mode(checked, "page"))
        self.device_page.equalizer_requested.connect(lambda: self._navigate(EQ_INDEX))
        self.device_page.keys_requested.connect(lambda: self._navigate(KEYS_INDEX))
        self.device_page.disconnect_requested.connect(self._manual_disconnect)

        self.eq_page.preset_selected.connect(self._apply_preset_card)
        self.eq_page.apply_custom_requested.connect(self._apply_custom_gains)
        self.eq_page.save_profile_requested.connect(self._save_profile)
        self.eq_page.delete_profile_requested.connect(self._delete_profile)
        self.eq_page.profile_apply_requested.connect(self._apply_profile)

        self.keys_page.apply_requested.connect(self._apply_key_settings)

        self.find_page.start_requested.connect(self._start_find)
        self.find_page.stop_requested.connect(self._stop_find)

        self.settings_page.rename_requested.connect(self._rename_device)
        self.settings_page.disconnect_requested.connect(self._manual_disconnect)
        self.settings_page.connect_requested.connect(self._connect_last_manual)
        self.settings_page.cancel_connect_requested.connect(self._cancel_pending_connect)
        self.settings_page.config_changed.connect(self._on_config_changed)
        self.settings_page.startup_toggle_requested.connect(self._on_startup_toggle)
        self.settings_page.open_sound_settings_requested.connect(self._open_sound_settings)

        self.scan_dialog.device_chosen.connect(self._on_scan_device_chosen)
        self.scan_dialog.rescan_requested.connect(self._start_scan)
        self.scan_dialog.finished.connect(self._on_scan_dialog_closed)

        self.sound_dialog.mode_selected.connect(lambda mode: self._set_voice_mode(mode, "dialog"))
        self.sound_dialog.game_toggled.connect(lambda checked: self._set_game_mode(checked, "dialog"))

    def _center_window(self):
        screen = QGuiApplication.primaryScreen()
        if screen is None:
            return
        available = screen.availableGeometry()
        width = min(1320, max(1080, available.width() - 100))
        height = min(860, max(680, available.height() - 100))
        self.resize(width, height)
        frame = self.frameGeometry()
        frame.moveCenter(available.center())
        self.move(frame.topLeft())

    def eventFilter(self, watched, event):
        if watched is self.root and event.type() == QEvent.Type.Resize:
            self._layout_overlays()
        return super().eventFilter(watched, event)

    def resizeEvent(self, event):
        super().resizeEvent(event)
        self._layout_overlays()

    def _layout_overlays(self):
        if not hasattr(self, "splash"):
            return
        self.splash.setGeometry(self.root.rect())
        self.toast.reposition()
        if self.toast.isVisible():
            self.toast.raise_()
        if self.splash.isVisible():
            self.splash.raise_()

    def _center_dialog(self, dialog):
        dialog.adjustSize()
        frame = self.frameGeometry()
        size = dialog.size()
        x = frame.center().x() - size.width() // 2
        y = frame.center().y() - size.height() // 2
        screen = self.screen() or QGuiApplication.primaryScreen()
        if screen is not None:
            available = screen.availableGeometry()
            x = max(available.left() + 12, min(x, available.right() - size.width() - 12))
            y = max(available.top() + 12, min(y, available.bottom() - size.height() - 30))
        dialog.move(QPoint(x, y))

    # ------------------------------------------------------------------ startup / lifecycle
    def start_tray(self):
        return self._tray.start()

    def tray_running(self):
        return self._tray.is_running()

    def activate_from_existing_instance(self):
        if self._quitting:
            return
        if self._splash_visible:
            self._finish_splash()
        if self.isMinimized():
            self.showNormal()
        elif not self.isVisible():
            self.show()
        self.raise_()
        self.activateWindow()
        try:
            if sys.platform == "win32":
                import ctypes

                ctypes.windll.user32.SetForegroundWindow(int(self.winId()))
        except Exception:
            pass

    def start_services(self):
        if self._started:
            return
        self._started = True
        self._tray.start()
        self.service.start()
        last = self._last_device or {}
        if last.get("address") and self.config.get("auto_reconnect", True):
            self.splash.set_subtitle("DESKTOP CLIENT  •  CONNECTING")
            self.splash.set_summary(f"{last.get('name') or 'Ultima Earbuds'}: connecting…")
            self._connect(
                last["address"],
                last.get("name") or "",
                origin="startup",
                reason="Connecting…",
            )
        else:
            if last.get("address"):
                self.splash.set_subtitle("DESKTOP CLIENT  •  NOT CONNECTED")
                self.splash.set_summary(f"{last.get('name') or 'Ultima Earbuds'} is not connected")
            else:
                self.splash.set_subtitle("DESKTOP CLIENT  •  READY")
                self.splash.set_summary("Add your earbuds from the Home page")
            self._refresh_shell()

    def _on_splash_min_elapsed(self):
        self._splash_min_elapsed = True
        self._finish_splash()

    def _finish_splash(self):
        if not self._splash_min_elapsed or self._startup_connect_pending:
            return
        if self._splash_visible:
            self.splash.hide()
            self._splash_visible = False
            self.toast.hide_now()

    def shutdown(self):
        if self._shutdown_done:
            return
        self._shutdown_done = True
        self._quitting = True
        for timer in (self._splash_min_timer, self._reconnect_timer, self._battery_timer):
            timer.stop()
        self._tray.stop()
        self.service.stop()

    def closeEvent(self, event):
        if (
            not self._quitting
            and self.config.get("minimize_to_tray", True)
            and self._tray.is_running()
        ):
            event.ignore()
            self._close_dialogs()
            self.hide()
            if not self._tray_hint_shown:
                self._tray_hint_shown = True
                QTimer.singleShot(
                    500,
                    lambda: self._tray.notify(
                        "Ultima Link is still running. Open it from the notification area.",
                        APP_NAME,
                    ),
                )
            return
        self._quitting = True
        self.shutdown()
        event.accept()
        app = QApplication.instance()
        if app is not None:
            app.quit()

    def _on_tray_show(self):
        if self.isMinimized():
            self.showNormal()
        else:
            self.show()
        self.raise_()
        self.activateWindow()

    def _on_tray_toggle(self):
        if self._quitting:
            return
        if self._rename_busy or self._reboot_pending:
            self._notify_user("The earbuds are restarting. Please wait.", "info")
            return
        if self._connecting:
            return
        if self._connected:
            self._manual_disconnect()
        elif self._auto_retry_pending:
            self._cancel_auto_reconnect()
            self._auto_suppressed = True
            self._refresh_shell()
            self._notify_user("Automatic reconnect paused.", "info")
        else:
            self._connect_last_manual()

    def _on_tray_quit(self):
        self._quitting = True
        self.shutdown()
        app = QApplication.instance()
        if app is not None:
            app.quit()

    def _close_dialogs(self):
        if self.sound_dialog.isVisible():
            self.sound_dialog.close()
        if self.scan_dialog.isVisible():
            self.scan_dialog.close()

    # ------------------------------------------------------------------ helpers
    def _last_name(self):
        return (self._last_device or {}).get("name") or ""

    def _last_address(self):
        return (self._last_device or {}).get("address") or ""

    def _last_product_id(self):
        return (self._last_device or {}).get("product_id")

    def _current_product_id(self):
        if self._connected and self._info and self._info.get("product_id") is not None:
            return self._info.get("product_id")
        if self._connecting and self._connect_product_id is not None:
            return self._connect_product_id
        return self._last_product_id()

    def _display_name(self):
        if self._connected and self._info:
            return display_device_name(
                product_id=self._info.get("product_id"),
                name=self._info.get("name") or self._last_name(),
                fallback="Ultima Earbuds",
            )
        if self._connecting:
            return display_device_name(
                product_id=self._connect_product_id,
                name=self._connect_name or self._last_name(),
                fallback="Ultima Earbuds",
            )
        if self._last_device:
            return display_device_name(
                product_id=self._last_product_id(),
                name=self._last_name(),
                fallback="Ultima Earbuds",
            )
        return "Ultima Earbuds"

    def _raw_active_name(self):
        if self._connected and self._info:
            return self._info.get("name") or self._last_name() or ""
        if self._connecting:
            return self._connect_name or self._last_name() or ""
        return self._last_name()

    def _eq_label(self):
        return card_for_state(self._eq)

    def _battery_inline(self, battery):
        battery = battery or {}

        def part(label, key):
            value = battery.get(key)
            return f"{label} {value}%" if value is not None else f"{label} --%"

        return f"{part('L', 'left_pct')} | {part('R', 'right_pct')} | {part('Case', 'case_pct')}"

    def _active_address_key(self):
        address = (self._info or {}).get("address") or self._last_address()
        return str(address or "").strip().upper()

    def _case_cache_for(self, key):
        if not key:
            return None
        cached = self._case_cache.get(key)
        if cached is not None:
            return cached
        entries = []
        last = self.config.get("last_device")
        if isinstance(last, dict):
            entries.append(last)
        entries.extend(self.config.get_saved_devices())
        for item in entries:
            if not isinstance(item, dict):
                continue
            if str(item.get("address") or "").strip().upper() != key:
                continue
            pct = item.get("case_pct")
            if isinstance(pct, int) and not isinstance(pct, bool) and 0 < pct <= 100:
                cached = {
                    "case_pct": pct,
                    "case_charging": bool(item.get("case_charging", False)),
                }
                self._case_cache[key] = cached
                return cached
        return None

    def _resolve_battery(self, battery):
        if not isinstance(battery, dict) or not battery:
            return battery
        resolved = dict(battery)
        raw_pct = resolved.get("case_pct")
        try:
            pct = max(0, min(100, int(raw_pct))) if raw_pct is not None else None
        except (TypeError, ValueError):
            pct = None
        charging = bool(resolved.get("case_charging"))
        already_stale = bool(resolved.get("case_stale"))
        key = self._active_address_key()
        if pct is not None and (pct > 0 or charging) and not already_stale:
            resolved["case_pct"] = pct
            resolved["case_charging"] = charging
            resolved["case_stale"] = False
            if pct > 0:
                cache = {"case_pct": pct, "case_charging": charging}
                if self._case_cache.get(key) != cache:
                    self._case_cache[key] = cache
                    if key:
                        self.config.set_case_battery(key, pct, charging)
        else:
            cached = self._case_cache_for(key)
            if cached:
                resolved["case_pct"] = cached["case_pct"]
                resolved["case_charging"] = False
                resolved["case_stale"] = True
            else:
                resolved["case_pct"] = None
                resolved["case_charging"] = False
                resolved["case_stale"] = False
        return resolved

    def _normalize_adv_battery(self, adv):
        if not isinstance(adv, dict):
            return adv
        normalized = dict(adv)
        normalized["battery"] = self._resolve_battery(adv.get("battery"))
        return normalized

    def _effective_connecting_text(self):
        if self._connecting:
            return self._connect_reason or "Connecting…"
        if self._reboot_pending:
            return "Restarting…"
        if self._auto_retry_pending:
            return "Reconnecting…"
        return None

    def _log_event(self, message):
        stamp = datetime.now().strftime("%I:%M %p").lstrip("0")
        self._notifications.appendleft((stamp, message))

    def _toast(self, message, kind="info"):
        if self._quitting:
            return
        self.toast.show_message(message, kind)
        if self._splash_visible:
            self.splash.raise_()

    def _notify_user(self, message, kind="info"):
        if (
            self.isVisible()
            and not self.isMinimized()
            and not self._splash_visible
            and not self._quitting
        ):
            self._toast(message, kind)
        else:
            self._tray.notify(message, APP_NAME)

    def _append_auto_retry(self, delay_ms, reboot=False):
        if self._quitting:
            return
        self._reconnect_timer.stop()
        if reboot:
            self._reboot_pending = True
            self._auto_retry_pending = False
            delay_ms = max(200, int(delay_ms))
        else:
            if not self.config.get("auto_reconnect", True):
                self._auto_retry_pending = False
                return
            self._auto_retry_pending = True
            delay_ms = max(200, min(int(delay_ms), self.AUTO_MAX_DELAY_MS))
        self._reconnect_timer.start(delay_ms)

    def _cancel_auto_reconnect(self):
        self._reconnect_timer.stop()
        self._auto_retry_pending = False
        self._reconnect_attempts = 0

    def _cancel_reboot(self):
        self._reconnect_timer.stop()
        self._reboot_pending = False
        self._reboot_attempts = 0

    # ------------------------------------------------------------------ UI state sync
    def _refresh_shell(self):
        reason = self._effective_connecting_text()
        connected_ui = self._connected and reason is None
        last = self._last_device
        saved_devices = self.config.get_saved_devices()
        name = self._display_name()
        raw_name = self._raw_active_name()
        address = None

        if connected_ui:
            address = (self._info or {}).get("address") or self._last_address()
            product_id = self._current_product_id()
            battery = (self._adv or {}).get("battery")
            self.topbar.set_status(name, battery, connected=True)
            self.home_page.set_state(
                True,
                raw_name,
                self._adv or {},
                self._voice_current,
                self._eq_label(),
                product_id=product_id,
                saved_devices=saved_devices,
                active_address=address,
            )
            self.settings_page.set_state(
                True,
                raw_name,
                address,
                self._adv,
                self._target,
                None,
                self._eq,
                product_id=product_id,
            )
            self.find_page.set_last_connected(last, connected_name=raw_name)
            self.find_page.set_connected(True)
        elif reason:
            address = (
                (self._connect_address if self._connecting else None)
                or self._last_address()
                or (self._info or {}).get("address")
            )
            product_id = self._current_product_id()
            self.topbar.set_status(name, connected=False, connecting=reason)
            self.home_page.set_state(
                False,
                raw_name,
                connecting=reason,
                product_id=product_id,
                saved_devices=saved_devices,
                active_address=address,
            )
            self.settings_page.set_state(
                False,
                raw_name,
                address,
                None,
                None,
                connecting=reason,
                eq=None,
                product_id=product_id,
            )
            self.find_page.set_connected(False)
            self.find_page.set_last_connected(last, None)
        else:
            saved_name = self._last_name()
            saved_pid = self._last_product_id()
            saved_addr = self._last_address()
            topbar_name = display_device_name(saved_pid, saved_name, fallback="") if saved_addr else ""
            self.topbar.set_status(topbar_name, connected=False)
            self.home_page.set_state(
                False,
                name=saved_name,
                product_id=saved_pid,
                saved_devices=saved_devices,
                active_address=saved_addr,
            )
            self.settings_page.set_state(False, saved_name, saved_addr, product_id=saved_pid)
            self.find_page.set_connected(False)
            self.find_page.set_last_connected(last, None)

        self.topbar.set_back_visible(self.stack.currentIndex() == DEVICE_INDEX)

    def _sync_pages_for_connection(self):
        active = self._connected and self._effective_connecting_text() is None
        if active:
            self.device_page.set_state(
                self._raw_active_name(),
                self._adv or {},
                self._target or {},
                self._voice_current,
                self._eq_label(),
                product_id=self._current_product_id(),
            )
            self.device_page.set_voice_busy(self._voice_busy)
            self.device_page.set_game_busy(self._game_busy)
            self.device_page.set_controls_enabled(True)

            self.eq_page.set_connected(True)
            self.eq_page.set_state(self._eq or {"current": None, "preset": None}, self._eq_label())
            self.eq_page.set_busy(self._eq_busy, "Applying…" if self._eq_busy else None)

            self.keys_page.set_connected(True)
            self.keys_page.load_from_adv(self._adv or {}, force=True)
            self.keys_page.set_busy(self._keys_busy, "Saving…" if self._keys_busy else None)

            self.find_page.set_connected(True)
        else:
            self.device_page.set_voice_busy(False)
            self.device_page.set_game_busy(False)
            self.device_page.set_controls_enabled(False)
            self.eq_page.set_busy(False)
            self.eq_page.set_connected(False)
            self.keys_page.set_busy(False)
            self.keys_page.set_connected(False)
            self.find_page.set_connected(False)

    def _refresh_device_display(self):
        if not self._connected:
            return
        self.device_page.set_state(
            self._raw_active_name(),
            self._adv or {},
            self._target or {},
            self._voice_current,
            self._eq_label(),
            product_id=self._current_product_id(),
        )
        self.device_page.set_voice_busy(self._voice_busy)
        self.device_page.set_game_busy(self._game_busy)
        self.device_page.set_controls_enabled(self._effective_connecting_text() is None)

    def _apply_state(self, state):
        state = state or {}
        self._adv = self._normalize_adv_battery(state.get("adv") or {})
        self._voice_modes = state.get("voice_modes") or []
        self._voice_current = state.get("voice_current")
        self._eq = state.get("eq") or {"current": None, "preset": None}
        self._target = state.get("target")

    def _clear_device_state(self):
        self._adv = None
        self._target = None
        self._eq = {"current": None, "preset": None}
        self._voice_current = None
        self._voice_modes = []
        self._voice_busy = False
        self._game_busy = False
        self._eq_busy = False
        self._keys_busy = False
        self._find_busy = False
        self._low_alerted.clear()
        self._disconnect_in_progress = False
        self.keys_page.clear_device()
        if self.sound_dialog.isVisible():
            self.sound_dialog.close()
        if self.stack.currentIndex() == DEVICE_INDEX:
            self._navigate(HOME_INDEX)

    # ------------------------------------------------------------------ navigation
    def _on_tab_clicked(self, index):
        if index in GATED_TABS:
            if not self._connected:
                self._toast("Connect your earbuds to open this page.", "info")
                return
            if self._effective_connecting_text() is not None:
                self._toast("Please wait for the earbuds to finish connecting.", "info")
                return
        self._navigate(index)

    def _navigate(self, index):
        if index == DEVICE_INDEX:
            self._open_device_page()
            return
        if index not in (HOME_INDEX, EQ_INDEX, KEYS_INDEX, FIND_INDEX, SETTINGS_INDEX):
            return
        if index in GATED_TABS:
            if not self._connected:
                self._toast("Connect your earbuds to open this page.", "info")
                return
            if self._effective_connecting_text() is not None:
                self._toast("Please wait for the earbuds to finish connecting.", "info")
                return
        self.stack.setCurrentIndex(index)
        self.nav.set_current(NAV_INDEX_BY_STACK.get(index, 0))
        self.topbar.set_back_visible(False)
        if index == EQ_INDEX:
            self.eq_page.set_connected(self._connected and self._effective_connecting_text() is None)
        elif index == KEYS_INDEX:
            self.keys_page.set_connected(self._connected and self._effective_connecting_text() is None)
        elif index == FIND_INDEX:
            self.find_page.set_connected(self._connected and self._effective_connecting_text() is None)

    def _open_device_page(self):
        if not self._connected:
            return
        if self._effective_connecting_text() is not None:
            self._toast("Please wait for the earbuds to finish connecting.", "info")
            return
        self.stack.setCurrentIndex(DEVICE_INDEX)
        self.nav.set_current(0)
        self.topbar.set_back_visible(True)

    def _go_back(self):
        if self.stack.currentIndex() == DEVICE_INDEX:
            self._navigate(HOME_INDEX)

    # ------------------------------------------------------------------ notifications / about
    def _show_notifications(self):
        if not self._notifications:
            text = "No notifications yet."
        else:
            text = "\n".join(f"{stamp}   {message}" for stamp, message in self._notifications)
        QMessageBox.information(self, "Notifications", text)

    def _show_about(self):
        QMessageBox.about(
            self,
            f"About {APP_NAME}",
            f"<b>{APP_NAME} {APP_VERSION}</b><br>"
            f"A Windows companion for {PRODUCT_LABEL}.<br><br>"
            "Control noise cancellation, the equalizer, touch controls and more from your PC. "
            "Built with Python, Qt and Bleak.<br><br>"
            f'<a href="{GITHUB_URL}">{GITHUB_URL}</a><br><br>'
            "Independent project. Not affiliated with or endorsed by ALTMA.",
        )

    # ------------------------------------------------------------------ scanning / connecting
    def _open_scan_dialog(self):
        if self._connecting:
            self._toast("A connection is already in progress.", "info")
            return
        if self._reboot_pending:
            self._toast("The earbuds are restarting. Please wait for them to reconnect.", "info")
            return
        if self.scan_dialog.isVisible():
            self.scan_dialog.raise_()
            self.scan_dialog.activateWindow()
            return
        if self._auto_retry_pending:
            self._cancel_auto_reconnect()
            self._refresh_shell()
        if self.sound_dialog.isVisible():
            self.sound_dialog.close()
        self.scan_dialog.start_scanning()
        self._center_dialog(self.scan_dialog)
        self.scan_dialog.show()
        self.scan_dialog.raise_()
        self.scan_dialog.activateWindow()
        self._start_scan()

    def _start_scan(self):
        self._scan_seq += 1
        seq = self._scan_seq
        self.service.scan(lambda ok, value: self._on_scan_result(seq, ok, value))

    def _on_scan_result(self, seq, ok, value):
        if seq != self._scan_seq:
            return
        if not self.scan_dialog.isVisible():
            return
        if ok:
            self.scan_dialog.set_devices(value or [])
        else:
            self.scan_dialog.set_error(str(value))

    def _on_scan_device_chosen(self, address, name, product_id=None):
        if self._connecting:
            return
        self._connect(address, name, origin="scan", reason="Connecting…", product_id=product_id)

    def _on_scan_dialog_closed(self, *_):
        if self._connected or self._connecting or self._reboot_pending or self._quitting:
            return
        self._refresh_shell()

    def _connect_saved_device(self, address):
        if self._connecting or self._rename_busy or self._reboot_pending:
            return
        target = None
        for item in self.config.get_saved_devices():
            if item.get("address", "").upper() == str(address or "").upper():
                target = item
                break
        if target is None:
            self._open_scan_dialog()
            return
        self._cancel_auto_reconnect()
        self._auto_suppressed = False
        self._connect(
            target["address"],
            target.get("name") or "",
            origin="manual",
            reason="Connecting…",
            product_id=target.get("product_id"),
        )

    def _cancel_pending_connect(self):
        if self._reboot_pending:
            return
        self._auto_suppressed = True
        if self._connecting:
            self._cancel_connect_requested = True
            self._refresh_shell()
            self._toast("Cancelling connection…", "info")
            return
        self._cancel_auto_reconnect()
        self._refresh_shell()
        self._toast("Reconnect cancelled.", "info")

    def _remove_saved_device(self, address):
        if self._connected and (self._info or {}).get("address", "").upper() == str(address or "").upper():
            self._toast("Disconnect this device before removing it.", "info")
            return
        self.config.remove_device(address)
        self._last_device = self.config.get("last_device")
        self._refresh_shell()
        self._toast("Device removed from My Devices.", "info")

    def _connect_last_manual(self):
        if self._connecting or self._rename_busy or self._reboot_pending:
            return
        if not self._last_address():
            self._open_scan_dialog()
            return
        self._cancel_auto_reconnect()
        self._auto_suppressed = False
        self._connect(
            self._last_address(),
            self._last_name(),
            origin="manual",
            reason="Connecting…",
            product_id=self._last_product_id(),
        )

    def _connect(self, address, fallback_name, origin, reason, product_id=None):
        if self._connecting:
            return
        if self._reboot_pending and origin != "reboot":
            if origin not in ("startup", "auto"):
                self._toast("The earbuds are restarting. Please wait.", "info")
            return
        if self._connected and origin not in ("reboot", "startup", "auto"):
            self._battery_timer.stop()
            self._battery_poll_busy = False
            self._connected = False
            self._info = None
            self._clear_device_state()
            self._sync_pages_for_connection()

        self._reconnect_timer.stop()
        if origin != "reboot":
            self._auto_retry_pending = False
        else:
            self._auto_retry_pending = False

        self._connecting = True
        self._cancel_connect_requested = False
        self._connect_reason = reason or "Connecting…"
        self._connect_origin = origin
        self._connect_address = address
        self._connect_name = fallback_name or self._last_name() or ""
        self._connect_product_id = product_id if product_id is not None else (
            self._last_product_id() if address == self._last_address() else None
        )
        if origin == "startup":
            self._startup_connect_pending = True
        self._refresh_shell()

        def finished(ok, value):
            self._on_connect_result(origin, address, fallback_name, ok, value)

        self.service.connect_device(address, fallback_name or "", finished, product_id=self._connect_product_id)

    def _on_connect_result(self, origin, address, fallback_name, ok, value):
        self._connecting = False
        self._connect_origin = None
        cancel_requested = self._cancel_connect_requested
        self._cancel_connect_requested = False
        if origin == "startup":
            self._startup_connect_pending = False

        if ok and isinstance(value, dict):
            name = value.get("name") or fallback_name or "Ultima Earbuds"
            product_id = value.get("product_id")
            if product_id is None and self._connect_product_id is not None:
                product_id = self._connect_product_id
            self._connected = True
            self._info = {
                "address": value.get("address") or address,
                "name": name,
                "product_id": product_id,
            }
            self.config.remember_device(value.get("address") or address, name, product_id=product_id)
            self._last_device = self.config.get("last_device")
            self._apply_state(value.get("state"))
            self._reconnect_attempts = 0
            self._reboot_attempts = 0
            self._reboot_pending = False
            self._auto_retry_pending = False
            self._auto_suppressed = False
            self._low_alerted.clear()
            self._rename_busy = False

            self._sync_pages_for_connection()
            self._refresh_shell()

            if cancel_requested and origin != "reboot":
                self._auto_suppressed = True
                self._finish_splash()
                if self.scan_dialog.isVisible():
                    self.scan_dialog.close()
                self._log_event("Connection cancelled.")
                self._manual_disconnect()
                return

            if self.scan_dialog.isVisible():
                self.scan_dialog.close()

            if origin == "startup":
                adv = self._adv or {}
                self.splash.set_subtitle("DESKTOP CLIENT  •  CONNECTED")
                self.splash.set_summary(f"{name}: {self._battery_inline(adv.get('battery'))}")
                self._log_event(f"Connected to {name}.")
                self._finish_splash()
            elif origin == "reboot":
                self.settings_page.clear_rename_status()
                self._log_event(f"Earbuds restarted and reconnected as {name}.")
                self._notify_user(f"Reconnected as {name}.", "success")
            elif origin == "auto":
                self._log_event(f"Reconnected to {name}.")
                self._notify_user(f"Reconnected to {name}.", "success")
            else:
                self._log_event(f"Connected to {name}.")
                self._toast(f"Connected to {name}.", "success")

            self._battery_poll_busy = False
            self._battery_timer.start()
            self._check_battery_alerts((self._adv or {}).get("battery") or {})
            return

        message = str(value or "Could not connect to the earbuds.")
        self._battery_timer.stop()
        self._battery_poll_busy = False
        self._connected = False
        self._info = None
        self._clear_device_state()
        self._sync_pages_for_connection()
        self._finish_splash()

        if origin == "startup":
            self._log_event(f"Could not connect to {self._display_name()}: {message}")
            if self._last_address() and self.config.get("auto_reconnect", True):
                self._reconnect_attempts = 0
                self._append_auto_retry(self.AUTO_FIRST_DELAY_MS)
                self.splash.set_subtitle("DESKTOP CLIENT  •  DISCONNECTED")
                self.splash.set_summary(f"{self._display_name()} is not connected yet")
            else:
                self.splash.set_subtitle("DESKTOP CLIENT  •  READY")
                self.splash.set_summary("No earbuds connected")
            self._refresh_shell()
            self._finish_splash()
        elif origin == "reboot":
            if self._reboot_pending and time.monotonic() < self._reboot_deadline:
                self._reboot_attempts += 1
                delay = min(6000, 1500 + 500 * self._reboot_attempts)
                self._append_auto_retry(delay, reboot=True)
                self._refresh_shell()
            else:
                self._fail_reboot()
        elif origin == "auto":
            if cancel_requested:
                self._cancel_auto_reconnect()
                self._auto_suppressed = True
            elif (
                self.config.get("auto_reconnect", True)
                and self._last_address()
                and self._reconnect_attempts + 1 < self.MAX_AUTO_RETRIES
            ):
                self._reconnect_attempts += 1
                delay = min(self.AUTO_MAX_DELAY_MS, 2500 + 2500 * self._reconnect_attempts)
                self._append_auto_retry(delay)
            else:
                self._cancel_auto_reconnect()
                self._auto_suppressed = True
            self._refresh_shell()
        else:
            self._auto_suppressed = True
            self._refresh_shell()
            if origin == "scan" and self.scan_dialog.isVisible():
                self.scan_dialog.connect_failed(message)
            else:
                self._toast(message, "error")
            self._log_event(f"Connection failed: {message}")

    def _on_reconnect_timer(self):
        if self._quitting or self._connecting:
            return
        if self._reboot_pending:
            if self._connected:
                if time.monotonic() >= self._reboot_deadline:
                    self._reboot_pending = False
                    self._reboot_attempts = 0
                    self.settings_page.clear_rename_status()
                    self._sync_pages_for_connection()
                    self._refresh_shell()
                else:
                    self._append_auto_retry(1500, reboot=True)
                return
            if time.monotonic() >= self._reboot_deadline:
                self._fail_reboot()
                return
            if not self._last_address():
                self._fail_reboot()
                return
            self._connect(
                self._last_address(),
                self._last_name(),
                origin="reboot",
                reason="Restarting…",
                product_id=self._last_product_id(),
            )
            return
        if not self._auto_retry_pending:
            return
        if not self.config.get("auto_reconnect", True):
            self._cancel_auto_reconnect()
            self._refresh_shell()
            return
        if not self._last_address():
            self._cancel_auto_reconnect()
            self._refresh_shell()
            return
        if self.scan_dialog.isVisible():
            self._auto_retry_pending = False
            self._refresh_shell()
            return
        self._connect(
            self._last_address(),
            self._last_name(),
            origin="auto",
            reason="Reconnecting…",
            product_id=self._last_product_id(),
        )

    def _fail_reboot(self):
        self._cancel_reboot()
        self._auto_retry_pending = False
        self._rename_busy = False
        self._battery_timer.stop()
        self._battery_poll_busy = False
        self._connected = False
        self._info = None
        self._clear_device_state()
        self._sync_pages_for_connection()
        self._refresh_shell()
        message = "The earbuds did not reconnect after restarting. Select Connect device to try again."
        self.settings_page.rename_finished(False, message)
        self._toast(message, "error")
        self._log_event(message)

    # ------------------------------------------------------------------ disconnect handling
    def _manual_disconnect(self):
        if self._quitting or self._disconnect_in_progress:
            return
        if self._rename_busy or self._reboot_pending:
            self._toast("The earbuds are restarting. Please wait.", "info")
            return
        if self._connecting:
            return
        if not self._connected:
            self._auto_suppressed = True
            if self._auto_retry_pending:
                self._cancel_auto_reconnect()
                self._refresh_shell()
            return
        self._disconnect_in_progress = True
        self._cancel_auto_reconnect()

        def done(ok, value):
            self._on_manual_disconnect_result(ok, value)

        self.service.disconnect_device(done)

    def _on_manual_disconnect_result(self, ok, value):
        self._disconnect_in_progress = False
        if ok:
            return
        self._refresh_shell()
        self._toast(str(value or "Could not disconnect from the earbuds."), "error")

    def _on_disconnected(self, manual, info):
        self._disconnect_in_progress = False
        self._battery_timer.stop()
        self._battery_poll_busy = False
        if self._quitting:
            return
        was_connected = self._connected
        self._connected = False
        self._info = None
        self._clear_device_state()

        if manual:
            self._cancel_reboot()
            self._cancel_auto_reconnect()
            self._auto_suppressed = True
            self._sync_pages_for_connection()
            self._refresh_shell()
            if was_connected:
                self._log_event("Disconnected from earbuds.")
                self._toast("Disconnected.", "info")
            return

        if self._reboot_pending:
            self._sync_pages_for_connection()
            self._append_auto_retry(self.REBOOT_FIRST_DELAY_MS, reboot=True)
            self._refresh_shell()
            self._log_event("Earbuds restarting…")
            return

        self._sync_pages_for_connection()
        if (
            self.config.get("auto_reconnect", True)
            and self._last_address()
            and not self.scan_dialog.isVisible()
        ):
            self._auto_suppressed = False
            self._reconnect_attempts = 0
            self._append_auto_retry(self.AUTO_FIRST_DELAY_MS)
            self._refresh_shell()
            self._log_event("Connection lost. Reconnecting…")
            self._notify_user("Connection lost. Reconnecting…", "info")
        else:
            self._refresh_shell()
            self._log_event("Connection lost.")
            self._notify_user("Connection lost.", "error")

    # ------------------------------------------------------------------ sound controls
    def _adaptive_supported(self):
        adv = self._adv or {}
        target = self._target or {}
        return bool((target.get("features") or {}).get("adaptive_anc") or adv.get("adaptive_supported"))

    def _open_sound_dialog(self):
        if not self._connected or self._effective_connecting_text() is not None:
            if not self._connected:
                self._toast("Connect your earbuds first.", "info")
            else:
                self._toast("The earbuds are busy. Please wait a moment.", "info")
            return
        if not self.sound_dialog.isVisible():
            self._center_dialog(self.sound_dialog)
            self.sound_dialog.show()
        self._refresh_sound_dialog()
        self.sound_dialog.raise_()
        self.sound_dialog.activateWindow()

    def _refresh_sound_dialog(self, error=None):
        if not self._connected or self._effective_connecting_text() is not None:
            if self.sound_dialog.isVisible():
                self.sound_dialog.close()
            return
        if not self.sound_dialog.isVisible():
            return
        adv = self._adv or {}
        busy = self._voice_busy or self._game_busy
        message = None
        if self._voice_busy:
            message = "Applying noise control…"
        elif self._game_busy:
            message = "Updating game mode…"
        self.sound_dialog.set_state(
            self._voice_current,
            adv.get("work_mode") if adv.get("work_mode") is not None else 1,
            self._adaptive_supported(),
            self._display_name(),
            busy=busy,
            message=message,
            error=error,
        )

    def _set_voice_mode(self, mode, origin="page"):
        if not self._connected or self._voice_busy or self._game_busy:
            return
        if self._effective_connecting_text() is not None:
            return
        adv = self._adv or {}
        supported = adv.get("voice_modes_supported") or [0, 1, 2]
        if int(mode) not in supported:
            return
        self._voice_busy = True
        self.device_page.set_voice_busy(True)
        self._refresh_sound_dialog()

        def done(ok, value):
            self._on_voice_result(ok, value, origin)

        self.service.set_voice_mode(int(mode), done)

    def _on_voice_result(self, ok, value, origin):
        self._voice_busy = False
        if not self._connected:
            self.device_page.set_voice_busy(False)
            self._refresh_sound_dialog()
            return
        if ok and isinstance(value, dict):
            self._voice_current = value
            self.device_page.set_voice_busy(False)
            self.device_page.set_voice_mode_display(value.get("mode"))
            self._refresh_sound_dialog()
            label = ANC_MODE_LABELS.get(value.get("mode"), "updated")
            self._toast(f"Noise control: {label}.", "success")
        else:
            message = str(value or "Could not change the noise control mode.")
            self.device_page.set_voice_busy(False)
            self._refresh_sound_dialog(error=message)
            self._toast(message, "error")
        self._refresh_shell()

    def _set_game_mode(self, enabled, origin="page"):
        if not self._connected or self._voice_busy or self._game_busy:
            return
        if self._effective_connecting_text() is not None:
            return
        current = (self._adv or {}).get("work_mode") or 1
        target = 2 if enabled else 1
        if current == target:
            if origin == "page":
                self.device_page.set_work_mode_display(current)
            self._refresh_sound_dialog()
            return
        self._game_busy = True
        self.device_page.set_game_busy(True)
        self._refresh_sound_dialog()

        def done(ok, value):
            self._on_game_result(ok, value, target)

        self.service.set_work_mode(target, done)

    def _on_game_result(self, ok, value, target):
        self._game_busy = False
        if not self._connected:
            self.device_page.set_game_busy(False)
            self._refresh_sound_dialog()
            return
        if ok and isinstance(value, dict):
            adv = dict(value)
            old_battery = (self._adv or {}).get("battery")
            if adv.get("battery") is None and old_battery is not None:
                adv["battery"] = old_battery
            self._adv = self._normalize_adv_battery(adv)
            mode = adv.get("work_mode") or target
            self.device_page.set_game_busy(False)
            self.device_page.set_work_mode_display(mode)
            self._refresh_sound_dialog()
            self._toast(f"Game mode {'on' if mode == 2 else 'off'}.", "success")
        else:
            message = str(value or "Could not change game mode.")
            self.device_page.set_game_busy(False)
            self._refresh_sound_dialog(error=message)
            self._toast(message, "error")
        self._refresh_shell()

    # ------------------------------------------------------------------ equalizer
    def _apply_eq(self, mode, gains, message):
        if not self._connected or self._eq_busy:
            return
        if self._effective_connecting_text() is not None:
            return
        self._eq_busy = True
        self.eq_page.set_busy(True, "Applying…")

        def done(ok, value):
            self._on_eq_result(ok, value, message)

        self.service.set_eq(int(mode), gains, done)

    def _on_eq_result(self, ok, value, message):
        self._eq_busy = False
        if not self._connected:
            self.eq_page.set_busy(False)
            return
        if ok and isinstance(value, dict):
            self._eq = value
            self.eq_page.set_state(self._eq, self._eq_label())
            self.eq_page.set_busy(False)
            self._toast(message, "success")
        else:
            error = str(value or "Could not apply the equalizer settings.")
            self.eq_page.set_busy(False)
            self._toast(error, "error")
        self._refresh_shell()

    def _apply_preset_card(self, name):
        if not self._connected or self._eq_busy:
            return
        if name in SOFTWARE_CURVES:
            self._apply_eq(6, list(SOFTWARE_CURVES[name]), f"{name} applied.")
            return
        mode = CARD_TO_MODE.get(name)
        if mode is None:
            return
        label = "Signature" if name == "Signature" else name
        self._apply_eq(mode, None, f"{label} preset applied.")

    def _apply_custom_gains(self, gains):
        if len(gains) != 10:
            return
        clean = [max(-12, min(12, int(g))) for g in gains]
        self._apply_eq(6, clean, "Custom EQ applied.")

    def _apply_profile(self, name, gains):
        if len(gains) != 10:
            return
        clean = [max(-12, min(12, int(g))) for g in gains]
        self._apply_eq(6, clean, f"Profile “{name}” applied.")

    def _save_profile(self, name, gains):
        clean = [max(-12, min(12, int(g))) for g in gains]
        profiles = self.config.add_profile(name, clean)
        stored_name = name.strip()[:40]
        for item in profiles:
            if item["name"].lower() == name.strip()[:40].lower():
                stored_name = item["name"]
                break
        self.eq_page.set_profiles(profiles, select_name=stored_name)
        self._toast(f"Profile “{stored_name}” saved.", "success")

    def _delete_profile(self, name):
        profiles = self.config.delete_profile(name)
        self.eq_page.set_profiles(profiles)
        self._toast(f"Profile “{name}” deleted.", "info")

    # ------------------------------------------------------------------ key settings
    def _apply_key_settings(self, changes):
        if not self._connected or self._keys_busy:
            return
        if self._effective_connecting_text() is not None:
            return
        clean = []
        for key_num, action, function in changes or []:
            try:
                clean.append((int(key_num), int(action), int(function)))
            except (TypeError, ValueError):
                continue
        if not clean:
            return
        self._keys_busy = True
        self.keys_page.set_busy(True, "Saving changes…")

        def done(ok, value):
            self._on_keys_result(ok, value)

        self.service.set_key_settings(clean, done)

    def _on_keys_result(self, ok, value):
        self._keys_busy = False
        if not self._connected:
            self.keys_page.set_busy(False)
            return
        if ok and isinstance(value, dict):
            adv = dict(value)
            old_battery = (self._adv or {}).get("battery")
            if adv.get("battery") is None and old_battery is not None:
                adv["battery"] = old_battery
            self._adv = self._normalize_adv_battery(adv)
            self.keys_page.load_from_adv(self._adv, force=True)
            self.keys_page.set_busy(False)
            self._refresh_device_display()
            self._toast("Key settings saved to the earbuds.", "success")
            self._log_event("Key settings updated.")
        else:
            error = str(value or "Could not save key settings.")
            self.keys_page.set_busy(False)
            self._toast(error, "error")
        self._refresh_shell()

    # ------------------------------------------------------------------ find earbuds
    def _start_find(self, way, timeout_sec):
        if not self._connected or self._find_busy:
            return
        if self._effective_connecting_text() is not None:
            return
        self.config.set("find_timeout", int(timeout_sec))
        self._find_busy = True
        self.find_page.set_busy(True, "Starting locating sound…")

        def done(ok, value):
            self._on_find_start_result(ok, value, way, timeout_sec)

        self.service.find_device(int(way), int(timeout_sec), done)

    def _on_find_start_result(self, ok, value, way, timeout_sec):
        self._find_busy = False
        if not self._connected:
            self.find_page.set_busy(False)
            return
        if ok:
            self.find_page.begin_playing(int(way), int(timeout_sec))
        else:
            message = str(value or "Could not play the locating sound.")
            self.find_page.set_busy(False)
            self.find_page.show_error(message)
            self._toast(message, "error")

    def _stop_find(self):
        if not self._connected or self._find_busy:
            return
        if self._effective_connecting_text() is not None:
            return
        self._find_busy = True
        self.find_page.set_busy(True, "Stopping locating sound…")

        def done(ok, value):
            self._on_find_stop_result(ok, value)

        self.service.stop_find_device(done)

    def _on_find_stop_result(self, ok, value):
        self._find_busy = False
        if not self._connected:
            self.find_page.set_busy(False)
            return
        if ok:
            self.find_page.end_playing("Locating sound stopped.")
            self.find_page.set_busy(False)
        else:
            message = str(value or "Could not stop the locating sound.")
            self.find_page.set_busy(False)
            self.find_page.show_error(message)
            self._toast(message, "error")

    # ------------------------------------------------------------------ rename
    def _rename_device(self, name):
        if not self._connected or self._rename_busy or self._connecting:
            return
        name = (name or "").strip()
        if not name:
            return
        self._rename_busy = True
        self._reboot_pending = True
        self._reboot_attempts = 0
        self._reboot_deadline = time.monotonic() + self.REBOOT_DEADLINE_S
        self.settings_page.begin_rename_busy()

        def done(ok, value):
            self._on_rename_result(name, ok, value)

        self.service.rename_and_reboot(name, done)

    def _on_rename_result(self, name, ok, value):
        self._rename_busy = False
        if not ok:
            message = str(value or "Could not rename the earbuds.")
            if self._connected:
                self._cancel_reboot()
            else:
                if self._reboot_pending and not self._reconnect_timer.isActive():
                    self._append_auto_retry(self.REBOOT_FIRST_DELAY_MS, reboot=True)
            self.settings_page.rename_finished(False, message)
            self._toast(message, "error")
            self._refresh_shell()
            return

        if self._info is not None:
            self._info["name"] = name
        self.config.rename_device(name, address=(self._info or {}).get("address"))
        self._last_device = self.config.get("last_device")
        self._reboot_pending = True
        self._reboot_attempts = 0
        self._reboot_deadline = time.monotonic() + self.REBOOT_DEADLINE_S
        self.settings_page.rename_finished(True, new_name=name)
        self._log_event(f"Renamed earbuds to “{name}”. Restarting…")

        if self.sound_dialog.isVisible():
            self.sound_dialog.close()

        if self._connected:
            self._refresh_device_display()
            self._append_auto_retry(self.REBOOT_FALLBACK_DELAY_MS, reboot=True)
            self._toast("Name saved. Earbuds are restarting…", "success")
        else:
            self._append_auto_retry(self.REBOOT_FIRST_DELAY_MS + 300, reboot=True)
        self._refresh_shell()

    # ------------------------------------------------------------------ settings
    def _on_config_changed(self, key, value):
        if key not in (
            "auto_reconnect",
            "minimize_to_tray",
            "battery_alerts",
            "battery_threshold",
        ):
            return
        self.config.set(key, value)
        if key == "battery_threshold":
            self._low_alerted.clear()
            if self._connected:
                self._check_battery_alerts((self._adv or {}).get("battery") or {})
        elif key == "auto_reconnect":
            if value:
                self._auto_suppressed = False
                if (
                    not self._connected
                    and not self._connecting
                    and not self._reboot_pending
                    and not self.scan_dialog.isVisible()
                    and self._last_address()
                    and not self._reconnect_timer.isActive()
                ):
                    self._reconnect_attempts = 0
                    self._append_auto_retry(1200)
                    self._refresh_shell()
            else:
                if not self._reboot_pending:
                    if self._auto_retry_pending:
                        self._cancel_auto_reconnect()
                    self._refresh_shell()

    def _on_startup_toggle(self, enabled):
        try:
            set_startup_enabled(bool(enabled))
        except Exception as exc:
            self.settings_page.set_startup_state(is_startup_enabled())
            self._toast(f"Could not update the Windows startup setting: {exc}", "error")
            return
        self.settings_page.set_startup_state(bool(enabled))
        if enabled:
            self._toast("Ultima Link will start with Windows.", "success")
        else:
            self._toast("Start with Windows disabled.", "info")

    def _open_sound_settings(self):
        try:
            open_sound_settings()
        except Exception as exc:
            self._toast(f"Could not open Windows sound settings: {exc}", "error")

    # ------------------------------------------------------------------ battery notifications
    def _poll_battery(self):
        if not self._connected or self._connecting or self._battery_poll_busy:
            return
        if self._effective_connecting_text() is not None:
            return
        self._battery_poll_busy = True
        self.service.refresh_adv(self._on_battery_poll_result)

    def _on_battery_poll_result(self, ok, value):
        self._battery_poll_busy = False
        if not ok or not self._connected or not isinstance(value, dict):
            return
        self._on_battery_updated({"battery": value.get("battery")})

    def _on_battery_updated(self, param):
        if not self._connected:
            return
        battery = self._resolve_battery((param or {}).get("battery"))
        if not battery:
            return
        if self._adv is None:
            self._adv = {}
        self._adv["battery"] = battery
        if self._effective_connecting_text() is None:
            name = self._display_name()
            self.topbar.set_status(name, battery, connected=True)
            self.home_page.set_state(
                True,
                self._raw_active_name(),
                self._adv,
                self._voice_current,
                self._eq_label(),
                product_id=self._current_product_id(),
                saved_devices=self.config.get_saved_devices(),
                active_address=(self._info or {}).get("address") or self._last_address(),
            )
            self.device_page.set_battery(battery)
        self._check_battery_alerts(battery)

    def _check_battery_alerts(self, battery):
        if not self._connected or not battery:
            return
        if not self.config.get("battery_alerts", True):
            return
        threshold = int(self.config.get("battery_threshold", 20))
        for side, pct_key, charge_key, label in (
            ("L", "left_pct", "left_charging", "Left earbud"),
            ("R", "right_pct", "right_charging", "Right earbud"),
        ):
            pct = battery.get(pct_key)
            charging = bool(battery.get(charge_key))
            if pct is None or charging or pct > threshold or pct <= 0:
                self._low_alerted.discard(side)
                continue
            if side in self._low_alerted:
                continue
            self._low_alerted.add(side)
            message = f"{label} battery is low ({pct}%)."
            self._log_event(message)
            self._notify_user(message, "error")
