from PySide6.QtCore import Qt, Signal
from PySide6.QtWidgets import (
    QFrame,
    QGridLayout,
    QHBoxLayout,
    QLabel,
    QLineEdit,
    QPushButton,
    QSizePolicy,
    QSpinBox,
    QVBoxLayout,
    QWidget,
)

from jieli_ble import KEY_FUNCTIONS

from . import APP_VERSION, GITHUB_URL
from .page_common import ScrollPage, hline_widget, page_header
from .products import (
    display_device_name,
    is_custom_device_name,
    load_product_pixmap,
    product_model_label,
)
from .style import MUTED
from .widgets import ToggleSwitch, make_label


class ToggleRow(QWidget):
    def __init__(self, title, desc, toggle, right_extra=None, parent=None):
        super().__init__(parent)
        layout = QHBoxLayout(self)
        layout.setContentsMargins(0, 5, 0, 5)
        layout.setSpacing(12)
        text_box = QVBoxLayout()
        text_box.setContentsMargins(0, 0, 0, 0)
        text_box.setSpacing(2)
        text_box.addWidget(make_label(title, color="#111827", px=14, weight=600))
        text_box.addWidget(make_label(desc, "Small", wrap=True))
        layout.addLayout(text_box, 1)
        if right_extra is not None:
            layout.addWidget(right_extra, 0, Qt.AlignmentFlag.AlignVCenter)
        layout.addWidget(toggle, 0, Qt.AlignmentFlag.AlignVCenter)


class SettingsPage(ScrollPage):
    rename_requested = Signal(str)
    disconnect_requested = Signal()
    connect_requested = Signal()
    cancel_connect_requested = Signal()
    config_changed = Signal(str, object)
    startup_toggle_requested = Signal(bool)
    open_sound_settings_requested = Signal()

    INFO_KEYS = [
        ("model", "Model"),
        ("firmware", "Firmware version"),
        ("bootloader", "Bootloader"),
        ("protocol", "Protocol version"),
        ("sdk", "SDK"),
        ("ble", "Bluetooth address"),
        ("classic", "Classic address"),
        ("connection", "Connection"),
        ("adaptive", "Adaptive ANC"),
        ("features", "Features"),
    ]

    def __init__(self, config, startup_enabled=False, parent=None):
        super().__init__(parent)
        self.config = config
        self._loading = True
        self._connected = False
        self._connecting_text = None
        self._current_name = ""
        self._rename_busy = False
        self._rename_dirty = False
        self._pending_rename = None
        self._current_image_key = None

        self.vbox.addWidget(
            page_header(
                "Settings",
                "Manage your earbuds, firmware information and how Ultima Link behaves on Windows.",
            )
        )

        columns = QHBoxLayout()
        columns.setContentsMargins(0, 0, 0, 0)
        columns.setSpacing(20)
        left_col = QVBoxLayout()
        left_col.setContentsMargins(0, 0, 0, 0)
        left_col.setSpacing(16)
        right_col = QVBoxLayout()
        right_col.setContentsMargins(0, 0, 0, 0)
        right_col.setSpacing(16)

        device_card = QFrame()
        device_card.setObjectName("Card")
        device_layout = QVBoxLayout(device_card)
        device_layout.setContentsMargins(22, 18, 22, 18)
        device_layout.setSpacing(8)
        device_layout.addWidget(make_label("This device", "CardTitle"))
        device_header = QHBoxLayout()
        device_header.setContentsMargins(0, 0, 0, 0)
        device_header.setSpacing(14)
        device_meta = QVBoxLayout()
        device_meta.setContentsMargins(0, 0, 0, 0)
        device_meta.setSpacing(4)
        status_row = QHBoxLayout()
        status_row.setContentsMargins(0, 0, 0, 0)
        status_row.setSpacing(7)
        self.status_dot = QLabel()
        self.status_dot.setFixedSize(8, 8)
        status_row.addWidget(self.status_dot)
        self.status_label = QLabel("Not connected")
        status_row.addWidget(self.status_label)
        status_row.addStretch(1)
        device_meta.addLayout(status_row)
        self.device_name = make_label("No earbuds paired", color="#111827", px=18, weight=700)
        device_meta.addWidget(self.device_name)
        self.device_address = make_label("No device saved yet.", "Small")
        device_meta.addWidget(self.device_address)
        device_header.addLayout(device_meta, 1)
        self.device_thumb = QLabel()
        self.device_thumb.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.device_thumb.setFixedSize(88, 88)
        self.device_thumb.setStyleSheet("background: transparent;")
        device_header.addWidget(self.device_thumb, 0, Qt.AlignmentFlag.AlignVCenter)
        device_layout.addLayout(device_header)
        self.device_hint = make_label(
            "Add your earbuds from the Home page, or connect to your last device.", "Small", wrap=True
        )
        device_layout.addWidget(self.device_hint)

        device_layout.addSpacing(2)
        device_layout.addWidget(make_label("Earbuds name", "Small", weight=600))
        rename_row = QHBoxLayout()
        rename_row.setContentsMargins(0, 0, 0, 0)
        rename_row.setSpacing(8)
        self.name_edit = QLineEdit()
        self.name_edit.setMaxLength(32)
        self.name_edit.setPlaceholderText("Enter a name for your earbuds")
        self.name_edit.textChanged.connect(self._on_name_changed)
        self.name_edit.returnPressed.connect(self._on_rename_clicked)
        self.rename_btn = QPushButton("Rename & restart")
        self.rename_btn.setObjectName("Primary")
        self.rename_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.rename_btn.clicked.connect(self._on_rename_clicked)
        rename_row.addWidget(self.name_edit, 1)
        rename_row.addWidget(self.rename_btn, 0)
        device_layout.addLayout(rename_row)
        self.rename_status = make_label("", "Small", wrap=True)
        self.rename_status.setVisible(False)
        device_layout.addWidget(self.rename_status)
        device_layout.addWidget(
            make_label(
                "The earbuds restart after renaming, disconnect for a few seconds and then reconnect automatically.",
                "Tiny",
                wrap=True,
            )
        )
        device_layout.addWidget(hline_widget())
        conn_row = QHBoxLayout()
        conn_row.setContentsMargins(0, 2, 0, 0)
        conn_row.setSpacing(8)
        self.connect_btn = QPushButton("Connect device")
        self.connect_btn.setObjectName("Primary")
        self.connect_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.connect_btn.clicked.connect(self.connect_requested.emit)
        self.disconnect_btn = QPushButton("Disconnect")
        self.disconnect_btn.setObjectName("Secondary")
        self.disconnect_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.disconnect_btn.clicked.connect(self.disconnect_requested.emit)
        self.cancel_btn = QPushButton("Cancel")
        self.cancel_btn.setObjectName("Secondary")
        self.cancel_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.cancel_btn.clicked.connect(self.cancel_connect_requested.emit)
        self.cancel_btn.setVisible(False)
        conn_row.addWidget(self.connect_btn)
        conn_row.addWidget(self.disconnect_btn)
        conn_row.addWidget(self.cancel_btn)
        conn_row.addStretch(1)
        device_layout.addLayout(conn_row)
        left_col.addWidget(device_card)

        windows_card = QFrame()
        windows_card.setObjectName("Card")
        windows_layout = QVBoxLayout(windows_card)
        windows_layout.setContentsMargins(22, 18, 22, 16)
        windows_layout.setSpacing(6)
        windows_layout.addWidget(make_label("Windows experience", "CardTitle"))
        windows_layout.addWidget(
            make_label("Make Ultima Link fit the way you use your PC.", "Small", wrap=True)
        )
        windows_layout.addSpacing(2)

        self.startup_switch = ToggleSwitch(bool(startup_enabled))
        self.startup_switch.toggled.connect(self._on_startup_toggled)
        windows_layout.addWidget(
            ToggleRow(
                "Start with Windows",
                "Open Ultima Link automatically when you sign in to Windows.",
                self.startup_switch,
            )
        )
        windows_layout.addWidget(hline_widget())

        self.tray_switch = ToggleSwitch(bool(config.get("minimize_to_tray", True)))
        self.tray_switch.toggled.connect(lambda checked: self._emit_config("minimize_to_tray", bool(checked)))
        windows_layout.addWidget(
            ToggleRow(
                "Minimize to system tray",
                "Keep Ultima Link running in the notification area when you close the window.",
                self.tray_switch,
            )
        )
        windows_layout.addWidget(hline_widget())

        self.reconnect_switch = ToggleSwitch(bool(config.get("auto_reconnect", True)))
        self.reconnect_switch.toggled.connect(lambda checked: self._emit_config("auto_reconnect", bool(checked)))
        windows_layout.addWidget(
            ToggleRow(
                "Reconnect automatically",
                "Reconnect when the earbuds come back in range or after a restart.",
                self.reconnect_switch,
            )
        )
        windows_layout.addWidget(hline_widget())

        self.threshold_spin = QSpinBox()
        self.threshold_spin.setRange(5, 50)
        self.threshold_spin.setSingleStep(5)
        self.threshold_spin.setSuffix("%")
        self.threshold_spin.setPrefix("Below ")
        self.threshold_spin.setFixedWidth(104)
        self.threshold_spin.setValue(int(config.get("battery_threshold", 20)))
        self.threshold_spin.valueChanged.connect(self._on_threshold_changed)
        self.threshold_widget = QWidget()
        threshold_layout = QHBoxLayout(self.threshold_widget)
        threshold_layout.setContentsMargins(0, 0, 0, 0)
        threshold_layout.setSpacing(0)
        threshold_layout.addWidget(self.threshold_spin)
        self.battery_switch = ToggleSwitch(bool(config.get("battery_alerts", True)))
        self.battery_switch.toggled.connect(self._on_battery_alerts_toggled)
        self.threshold_widget.setEnabled(bool(config.get("battery_alerts", True)))
        windows_layout.addWidget(
            ToggleRow(
                "Battery alerts",
                "Show a notification when an earbud battery drops below this level.",
                self.battery_switch,
                right_extra=self.threshold_widget,
            )
        )
        windows_layout.addWidget(hline_widget())
        sound_row = QHBoxLayout()
        sound_row.setContentsMargins(0, 6, 0, 0)
        sound_row.setSpacing(10)
        self.sound_btn = QPushButton("Open Windows sound settings")
        self.sound_btn.setObjectName("Secondary")
        self.sound_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.sound_btn.clicked.connect(self.open_sound_settings_requested.emit)
        sound_row.addWidget(self.sound_btn)
        sound_row.addStretch(1)
        windows_layout.addLayout(sound_row)
        windows_layout.addWidget(
            make_label(
                "Bluetooth audio playback is handled by Windows. Use Windows sound settings to choose the earbuds as your output device.",
                "Tiny",
                wrap=True,
            )
        )
        left_col.addWidget(windows_card)
        left_col.addStretch(1)

        firmware_card = QFrame()
        firmware_card.setObjectName("Card")
        firmware_layout = QVBoxLayout(firmware_card)
        firmware_layout.setContentsMargins(22, 18, 22, 18)
        firmware_layout.setSpacing(4)
        firmware_layout.addWidget(make_label("Device & firmware", "CardTitle"))
        firmware_layout.addWidget(
            make_label("Information reported by the earbuds over Bluetooth.", "Small", wrap=True)
        )
        firmware_layout.addSpacing(8)
        grid = QGridLayout()
        grid.setContentsMargins(0, 0, 0, 0)
        grid.setHorizontalSpacing(14)
        grid.setVerticalSpacing(9)
        grid.setColumnStretch(1, 1)
        self.info_values = {}
        for row_index, (key, label_text) in enumerate(self.INFO_KEYS):
            grid.addWidget(make_label(label_text, "InfoKey"), row_index, 0, Qt.AlignmentFlag.AlignTop)
            value_label = QLabel("—")
            value_label.setObjectName("InfoVal")
            value_label.setWordWrap(True)
            value_label.setSizePolicy(QSizePolicy.Policy.Expanding, QSizePolicy.Policy.Preferred)
            value_label.setTextInteractionFlags(Qt.TextInteractionFlag.TextSelectableByMouse)
            grid.addWidget(value_label, row_index, 1)
            self.info_values[key] = value_label
        firmware_layout.addLayout(grid)
        firmware_layout.addSpacing(8)
        firmware_layout.addWidget(
            make_label(
                "Firmware updates are not available in this desktop client. Use the official Ultima mobile app if an update is offered for your earbuds.",
                "Tiny",
                wrap=True,
            )
        )
        right_col.addWidget(firmware_card)

        about_card = QFrame()
        about_card.setObjectName("Card")
        about_layout = QVBoxLayout(about_card)
        about_layout.setContentsMargins(22, 18, 22, 18)
        about_layout.setSpacing(8)
        about_header = QHBoxLayout()
        about_header.setContentsMargins(0, 0, 0, 0)
        about_header.addWidget(make_label("About Ultima Link", "CardTitle"))
        about_header.addStretch(1)
        version_badge = QLabel(f"Version {APP_VERSION}")
        version_badge.setStyleSheet(
            "color: #4B5563; background: #F1F3F6; border-radius: 10px; padding: 4px 10px; font-size: 11px; font-weight: 600;"
        )
        about_header.addWidget(version_badge)
        about_layout.addLayout(about_header)
        about_layout.addWidget(
            make_label(
                "A desktop companion for supported Ultima audio devices, built with Python, Qt and Bleak. Control noise cancellation, the equalizer, touch controls and more from your PC.",
                "Small",
                wrap=True,
            )
        )
        link = QLabel(
            f'<a href="{GITHUB_URL}" style="color: #B93831; text-decoration: none; font-weight: 600;">{GITHUB_URL.replace("https://", "")}</a>'
        )
        link.setOpenExternalLinks(True)
        link.setTextInteractionFlags(Qt.TextInteractionFlag.TextBrowserInteraction)
        link.setStyleSheet("background: transparent; font-size: 13px;")
        link.setToolTip("Open the project page on GitHub")
        about_layout.addWidget(link)
        about_layout.addWidget(
            make_label(
                "Independent project. Not affiliated with or endorsed by Ultima Lifestyle. Use at your own risk.",
                "Tiny",
                wrap=True,
            )
        )
        right_col.addWidget(about_card)
        right_col.addStretch(1)

        columns.addLayout(left_col, 1)
        columns.addLayout(right_col, 1)
        self.vbox.addLayout(columns)
        self._loading = False
        self.set_state(False)

    def _emit_config(self, key, value):
        if self._loading:
            return
        self.config_changed.emit(key, value)

    def _on_startup_toggled(self, checked):
        if self._loading:
            return
        self.startup_toggle_requested.emit(bool(checked))

    def _on_battery_alerts_toggled(self, checked):
        if self._loading:
            return
        self.threshold_widget.setEnabled(bool(checked))
        self.config_changed.emit("battery_alerts", bool(checked))

    def _on_threshold_changed(self, value):
        if self._loading:
            return
        self.config_changed.emit("battery_threshold", int(value))

    def set_startup_state(self, enabled):
        self.startup_switch.set_checked_silent(bool(enabled))

    def rename_finished(self, success, message="", new_name=None):
        self._rename_busy = False
        if success:
            self._pending_rename = None
            self._current_name = new_name or self._current_name
            self._rename_dirty = False
            self._set_name_edit_text(self._current_name)
            self._show_rename_status("Name saved. Restarting earbuds…", error=False)
        else:
            self._show_rename_status(message or "Could not rename the earbuds.", error=True)
        self._update_rename_controls()

    def cancel_rename(self):
        self._rename_busy = False
        self._pending_rename = None
        self.rename_status.setVisible(False)
        self._update_rename_controls()

    def clear_rename_status(self):
        self.rename_status.setVisible(False)

    def _show_rename_status(self, text, error=False):
        self.rename_status.setText(text or "")
        self.rename_status.setVisible(bool(text))
        color = "#B93831" if error else MUTED
        self.rename_status.setStyleSheet(f"color: {color}; font-size: 12px; background: transparent;")

    def _set_name_edit_text(self, text):
        self.name_edit.blockSignals(True)
        self.name_edit.setText(text)
        self.name_edit.blockSignals(False)

    def _on_name_changed(self, text):
        if self._loading:
            return
        dirty = text.strip() != self._current_name
        self._rename_dirty = dirty
        if dirty:
            self.rename_status.setVisible(False)
        self._update_rename_controls()

    def _on_rename_clicked(self):
        if self._rename_busy or not self._connected:
            return
        name = self.name_edit.text().strip()
        if not name:
            self._show_rename_status("Enter a name for your earbuds.", error=True)
            return
        if len(name.encode("utf-8")) > 32:
            self._show_rename_status("The name must be no longer than 32 bytes (about 32 Latin characters).", error=True)
            return
        if name == self._current_name:
            return
        self._pending_rename = name
        self.rename_requested.emit(name)

    def begin_rename_busy(self):
        self._rename_busy = True
        self._show_rename_status("Renaming earbuds…", error=False)
        self._update_rename_controls()

    def _update_rename_controls(self):
        can_interact = self._connected and not self._connecting_text
        can_edit = can_interact and not self._rename_busy
        self.name_edit.setEnabled(can_edit)
        self.name_edit.setCursor(
            Qt.CursorShape.IBeamCursor if can_edit else Qt.CursorShape.ArrowCursor
        )
        rename_enabled = can_edit and self._rename_dirty
        self.rename_btn.setEnabled(rename_enabled)
        self.rename_btn.setCursor(
            Qt.CursorShape.PointingHandCursor if rename_enabled else Qt.CursorShape.ArrowCursor
        )
        self.disconnect_btn.setVisible(bool(self._connected))
        self.disconnect_btn.setEnabled(bool(self._connected) and not self._connecting_text)
        self.connect_btn.setVisible(not self._connected or bool(self._connecting_text))
        self.connect_btn.setText(self._connecting_text if self._connecting_text else "Connect")
        self.connect_btn.setEnabled(not self._connecting_text)
        self.cancel_btn.setVisible(bool(self._connecting_text) and self._connecting_text != "Restarting…")

    def _set_device_image(self, product_id=None, name=None):
        key = (product_id, name or "")
        if key == self._current_image_key:
            return
        self._current_image_key = key
        pixmap = load_product_pixmap(
            product_id=product_id,
            name=name,
            max_width=84,
            max_height=84,
            fallback="earbuds_small.png",
        )
        if not pixmap.isNull():
            self.device_thumb.setPixmap(pixmap)

    def set_state(
        self,
        connected,
        name="",
        address=None,
        adv=None,
        target=None,
        connecting=None,
        eq=None,
        product_id=None,
    ):
        self._connected = bool(connected and not connecting)
        self._connecting_text = connecting
        is_connecting = bool(connecting)
        if is_connecting:
            self._set_status(connecting, "#B45309", "#D97706")
        elif self._connected:
            self._set_status("Connected", "#1D8F50", "#22A55B")
        else:
            self._set_status("Disconnected", "#6B7280", "#C4C9D2")

        if name:
            self._current_name = name
        raw_name = name or self._current_name
        if raw_name or product_id is not None:
            display_name = display_device_name(product_id=product_id, name=raw_name, fallback="Ultima Earbuds")
        else:
            display_name = "No earbuds paired"
        self.device_name.setText(display_name)
        self._set_device_image(product_id=product_id, name=raw_name)
        if address:
            self.device_address.setText(f"Bluetooth address {address}")
        elif name:
            self.device_address.setText("Bluetooth address unavailable")
        else:
            self.device_address.setText("No device saved yet.")
        if is_connecting:
            self.device_hint.setText("Make sure the earbuds are nearby and powered on. They reconnect automatically once ready.")
        elif self._connected:
            self.device_hint.setText("Connected over Bluetooth Low Energy. Renaming restarts the earbuds and updates their broadcast name.")
        else:
            self.device_hint.setText("Add your earbuds from the Home page, or connect to your last device.")

        if self._connected and not self._rename_busy and not self._rename_dirty:
            if not self.name_edit.hasFocus():
                self._set_name_edit_text(self._current_name)
        self._update_rename_controls()
        self._fill_info(self._connected, address, adv, target, connecting, product_id=product_id, name=name or self._current_name)

    def _set_status(self, text, color, dot_color):
        self.status_label.setText(text)
        self.status_label.setStyleSheet(f"color: {color}; font-size: 13px; font-weight: 600; background: transparent;")
        self.status_dot.setStyleSheet(f"background: {dot_color}; border-radius: 4px; border: none;")

    def _fill_info(self, connected, address, adv, target, connecting, product_id=None, name=None):
        values = {key: "—" for key, _ in self.INFO_KEYS}
        if connected or connecting or name or product_id is not None:
            values["model"] = product_model_label(
                product_id=product_id,
                name=name,
                fallback="Ultima Device" if connected else "—",
            )
        else:
            values["model"] = "—"
        adv = adv or {}
        target = target or {}
        features = target.get("features") or {}
        if connecting:
            values["connection"] = connecting
        elif connected:
            values["connection"] = "Connected  •  Bluetooth LE (AE00)"
        else:
            values["connection"] = "Disconnected"
        if address:
            values["ble"] = address
        if target.get("ble_address"):
            values["ble"] = target["ble_address"]
        if target.get("classic_address"):
            values["classic"] = target["classic_address"]
        if connected:
            if target.get("firmware_version"):
                values["firmware"] = target["firmware_version"]
            if target.get("bootloader_version"):
                values["bootloader"] = target["bootloader_version"]
            if target.get("protocol_version"):
                values["protocol"] = target["protocol_version"]
            if target.get("sdk_name"):
                sdk_type = target.get("sdk_type")
                values["sdk"] = f"{target['sdk_name']} ({sdk_type})" if sdk_type is not None else target["sdk_name"]
            adaptive = bool(features.get("adaptive_anc") or adv.get("adaptive_supported"))
            values["adaptive"] = "Supported" if adaptive else "Not supported"
            groups = []
            if features.get("anc") or adv.get("anc_modes_mask"):
                groups.append("Noise control")
            if features.get("game_mode") or adv.get("work_mode") is not None:
                groups.append("Game mode")
            if features.get("find_device") or adv.get("anc_modes_mask") is not None:
                groups.append("Find device")
            if not features.get("no_eq"):
                groups.append("Equalizer")
            keys = adv.get("keys") or []
            if any(action for _, action, _ in keys):
                groups.append("Touch controls")
            unknown = [fn for _, _, fn in keys if fn not in KEY_FUNCTIONS and fn != 0]
            if unknown:
                groups.append("Preserved functions: " + ", ".join(str(fn) for fn in sorted(set(unknown))))
            values["features"] = ", ".join(groups) if groups else "Connect to read features."
        else:
            values["adaptive"] = "—"
            values["features"] = "Connect to read features from your earbuds."
        for key, label in self.info_values.items():
            label.setText(str(values.get(key, "—")))
