from PySide6.QtCore import QSize, Qt, QTimer, Signal
from PySide6.QtWidgets import (
    QDialog,
    QFrame,
    QHBoxLayout,
    QLabel,
    QListWidget,
    QListWidgetItem,
    QPushButton,
    QSizePolicy,
    QStackedWidget,
    QVBoxLayout,
    QWidget,
)

from .products import load_product_pixmap, resolve_product
from .style import ACCENT, MUTED
from .widgets import ClickableCard, ToggleSwitch, circular_icon, glyph_label, make_label


class ScanDialog(QDialog):
    device_chosen = Signal(str, str, object)
    rescan_requested = Signal()

    def __init__(self, parent=None):
        super().__init__(parent)
        self.setWindowTitle("Add New Device")
        self.setWindowModality(Qt.WindowModality.NonModal)
        self.setMinimumSize(600, 540)
        self.resize(620, 560)
        self._devices = []
        self._connecting = False
        self._dot_count = 0

        layout = QVBoxLayout(self)
        layout.setContentsMargins(24, 22, 24, 20)
        layout.setSpacing(10)
        layout.addWidget(make_label("Add New Device", color="#111827", px=24, weight=700))
        layout.addWidget(
            make_label(
                "Make sure the earbuds are out of the charging case, powered on and not connected to your phone.",
                "Small",
                wrap=True,
            )
        )
        layout.addSpacing(2)

        action_row = QHBoxLayout()
        action_row.setContentsMargins(0, 0, 0, 0)
        action_row.setSpacing(10)
        self.scan_btn = QPushButton("Scan again")
        self.scan_btn.setObjectName("Secondary")
        self.scan_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.scan_btn.clicked.connect(self.rescan_requested.emit)
        action_row.addWidget(self.scan_btn)
        self.status_label = make_label("", "Small", wrap=True)
        action_row.addWidget(self.status_label, 1)
        layout.addLayout(action_row)

        self.stack = QStackedWidget()
        self.stack.setStyleSheet("QStackedWidget { background: transparent; }")
        self.empty_page = QWidget()
        empty_layout = QVBoxLayout(self.empty_page)
        empty_layout.setContentsMargins(20, 30, 20, 30)
        empty_layout.setSpacing(8)
        empty_layout.addStretch(1)
        self.empty_icon = circular_icon("E702", 66, 28, "#F1F3F6", "#6B7280")
        empty_layout.addWidget(self.empty_icon, 0, Qt.AlignmentFlag.AlignHCenter)
        self.empty_title = make_label("Scanning for nearby devices", color="#111827", px=16, weight=600, align=Qt.AlignmentFlag.AlignHCenter)
        self.empty_sub = make_label("", "Small", align=Qt.AlignmentFlag.AlignHCenter, wrap=True)
        empty_layout.addWidget(self.empty_title)
        empty_layout.addWidget(self.empty_sub)
        empty_layout.addStretch(1)
        self.stack.addWidget(self.empty_page)

        self.list_widget = QListWidget()
        self.list_widget.setSelectionMode(QListWidget.SelectionMode.NoSelection)
        self.list_widget.setHorizontalScrollBarPolicy(Qt.ScrollBarPolicy.ScrollBarAlwaysOff)
        self.list_widget.setStyleSheet("QListWidget { background: transparent; border: none; outline: 0; }")
        self.list_widget.setSpacing(2)
        self.stack.addWidget(self.list_widget)
        layout.addWidget(self.stack, 1)

        bottom = QHBoxLayout()
        bottom.setContentsMargins(0, 4, 0, 0)
        bottom.addStretch(1)
        self.close_btn = QPushButton("Close")
        self.close_btn.setObjectName("Secondary")
        self.close_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.close_btn.clicked.connect(self.close)
        bottom.addWidget(self.close_btn)
        layout.addLayout(bottom)

        self._anim_timer = QTimer(self)
        self._anim_timer.setInterval(450)
        self._anim_timer.timeout.connect(self._animate_scanning)

    def _animate_scanning(self):
        self._dot_count = (self._dot_count + 1) % 4
        self.empty_title.setText("Scanning for nearby devices" + "." * self._dot_count)

    def start_scanning(self):
        self._devices = []
        self._connecting = False
        self.list_widget.setEnabled(True)
        self.list_widget.clear()
        self.stack.setCurrentWidget(self.empty_page)
        self._dot_count = 0
        self.empty_title.setText("Scanning for nearby devices")
        self.empty_sub.setText("Looking for Bluetooth devices nearby. This usually takes a few seconds.")
        self.status_label.setText("Scanning…")
        self.status_label.setStyleSheet(f"color: {MUTED}; font-size: 12px; background: transparent;")
        self.scan_btn.setEnabled(False)
        self.scan_btn.setText("Scanning…")
        self._anim_timer.start()

    def _stop_scanning_ui(self):
        self._anim_timer.stop()
        self.scan_btn.setEnabled(not self._connecting)
        self.scan_btn.setText("Scan again")

    def set_devices(self, devices):
        self._stop_scanning_ui()
        self._devices = list(devices or [])
        if self._connecting:
            return
        self.list_widget.clear()
        if not self._devices:
            self.stack.setCurrentWidget(self.empty_page)
            self.empty_title.setText("No devices found")
            self.empty_sub.setText("Check that the earbuds are out of the case and nearby, then press Scan again.")
            self.status_label.setText("No devices found.")
            return
        for device in self._devices:
            self._add_device_row(device)
        self.stack.setCurrentWidget(self.list_widget)
        count = len(self._devices)
        self.status_label.setText(f"{count} device{'s' if count != 1 else ''} found. Select your earbuds to connect.")

    def set_error(self, message):
        self._stop_scanning_ui()
        if self._connecting:
            self._connecting = False
        self.stack.setCurrentWidget(self.empty_page)
        self.empty_title.setText("Scan failed")
        self.empty_sub.setText(message or "Could not scan for Bluetooth devices.")
        self.status_label.setText("Scan failed.")

    def _add_device_row(self, device):
        address = device.get("address", "")
        name = device.get("name") or "Bluetooth device"
        rssi = device.get("rssi")
        is_ultima = bool(device.get("is_ultima"))
        product_id = device.get("product_id")
        product = resolve_product(product_id=product_id, name=name)
        item = QListWidgetItem()
        item.setSizeHint(QSize(0, 76))
        self.list_widget.addItem(item)
        row = QFrame()
        row.setObjectName("ScanRow")
        row.setStyleSheet(
            "QFrame#ScanRow { background: #F9FAFB; border: 1px solid #ECEFF3; border-radius: 12px; }"
        )
        row_layout = QHBoxLayout(row)
        row_layout.setContentsMargins(12, 9, 12, 9)
        row_layout.setSpacing(12)
        if product is not None:
            thumb = QLabel()
            thumb.setAlignment(Qt.AlignmentFlag.AlignCenter)
            thumb.setFixedSize(46, 46)
            thumb.setStyleSheet("background: transparent; border: none;")
            pix = load_product_pixmap(product_id=product_id, name=name, max_width=44, max_height=44, fallback=None)
            if not pix.isNull():
                thumb.setPixmap(pix)
                row_layout.addWidget(thumb)
            else:
                row_layout.addWidget(circular_icon("E7F6", 42, 18, "#EEF0F3", "#374151"))
        else:
            row_layout.addWidget(circular_icon("E7F6" if is_ultima else "E702", 42, 18, "#EEF0F3", "#374151"))
        text_box = QVBoxLayout()
        text_box.setContentsMargins(0, 0, 0, 0)
        text_box.setSpacing(2)
        top = QHBoxLayout()
        top.setContentsMargins(0, 0, 0, 0)
        top.setSpacing(8)
        name_label = make_label(name, color="#111827", px=14, weight=600)
        top.addWidget(name_label)
        if product is not None:
            badge_text = product["name"] if product["name"].lower() != name.lower() else product["type_label"]
            badge = QLabel(badge_text)
            badge.setStyleSheet(
                "color: #B93831; background: #FDECEA; border-radius: 8px; padding: 2px 8px; font-size: 10px; font-weight: 700;"
            )
            top.addWidget(badge)
        elif is_ultima:
            badge = QLabel("Ultima")
            badge.setStyleSheet(
                "color: #B93831; background: #FDECEA; border-radius: 8px; padding: 2px 8px; font-size: 10px; font-weight: 700;"
            )
            top.addWidget(badge)
        top.addStretch(1)
        text_box.addLayout(top)
        signal_text = f"Signal {rssi} dBm" if rssi is not None else "Signal unknown"
        text_box.addWidget(make_label(f"{address}   •   {signal_text}", "Small"))
        row_layout.addLayout(text_box, 1)
        connect_btn = QPushButton("Connect")
        connect_btn.setObjectName("Primary")
        connect_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        connect_btn.setFixedWidth(96)
        chosen_pid = product["product_id"] if product is not None else product_id
        connect_btn.clicked.connect(lambda _=False, a=address, n=name, p=chosen_pid: self._choose(a, n, p))
        row_layout.addWidget(connect_btn, 0, Qt.AlignmentFlag.AlignVCenter)
        self.list_widget.setItemWidget(item, row)

    def _choose(self, address, name, product_id=None):
        if self._connecting:
            return
        self._connecting = True
        self.scan_btn.setEnabled(False)
        self.scan_btn.setText("Scan again")
        self.list_widget.setEnabled(False)
        self.status_label.setText(f"Connecting to {name}…")
        self.status_label.setStyleSheet(f"color: #B45309; font-size: 12px; font-weight: 600; background: transparent;")
        self.device_chosen.emit(address, name, product_id)

    def connect_failed(self, message):
        self._connecting = False
        self._stop_scanning_ui()
        self.list_widget.setEnabled(True)
        self.status_label.setText(message or "Could not connect to the earbuds.")
        self.status_label.setStyleSheet("color: #B93831; font-size: 12px; font-weight: 600; background: transparent;")

    def closeEvent(self, event):
        self._anim_timer.stop()
        super().closeEvent(event)


class SoundModeRow(ClickableCard):
    def __init__(self, mode, title, desc, code, parent=None):
        super().__init__(parent)
        self.mode = mode
        self._selected = False
        self.setFixedHeight(72)
        self.setSizePolicy(QSizePolicy.Policy.Expanding, QSizePolicy.Policy.Fixed)
        layout = QHBoxLayout(self)
        layout.setContentsMargins(14, 10, 14, 10)
        layout.setSpacing(12)
        layout.addWidget(circular_icon(code, 38, 18, "#F3F4F6", "#374151"))
        text_box = QVBoxLayout()
        text_box.setContentsMargins(0, 0, 0, 0)
        text_box.setSpacing(1)
        self.title_label = make_label(title, color="#111827", px=14, weight=600)
        self.desc_label = make_label(desc, color=MUTED, px=12)
        text_box.addWidget(self.title_label)
        text_box.addWidget(self.desc_label)
        layout.addLayout(text_box, 1)
        self.radio_label = glyph_label("EA3A", 20, "#C4C9D2")
        layout.addWidget(self.radio_label)
        self._apply_style()

    def set_selected(self, selected):
        self._selected = bool(selected)
        color = ACCENT if self._selected else "#C4C9D2"
        glyph = glyph_label("E930" if self._selected else "EA3A", 20, color)
        self.radio_label.setText(glyph.text())
        self.radio_label.setStyleSheet(
            f'font-family: "Segoe MDL2 Assets"; font-size: 20px; color: {color}; background: transparent;'
        )
        self._apply_style()

    def _apply_style(self):
        if self._selected:
            self.setStyleSheet("QFrame#Card { background: #FFF9F8; border: 2px solid #D6453D; border-radius: 14px; }")
            self.title_label.setStyleSheet("color: #B93831; background: transparent;")
        else:
            self.setStyleSheet(
                "QFrame#Card { background: #FFFFFF; border: 1px solid #E7E9EE; border-radius: 14px; }"
                "QFrame#Card:hover { border: 1px solid #EDB6B1; background: #FFFDFD; }"
            )
            self.title_label.setStyleSheet("color: #111827; background: transparent;")
        self.desc_label.setStyleSheet(f"color: {MUTED}; background: transparent;")


class SoundControlsDialog(QDialog):
    mode_selected = Signal(int)
    game_toggled = Signal(bool)

    def __init__(self, parent=None):
        super().__init__(parent)
        self._busy = False
        self._loading = True
        self.setWindowTitle("Sound Controls")
        self.setWindowModality(Qt.WindowModality.NonModal)
        self.setMinimumWidth(620)
        self.resize(640, 600)

        layout = QVBoxLayout(self)
        layout.setContentsMargins(24, 22, 24, 20)
        layout.setSpacing(10)
        layout.addWidget(make_label("Sound Controls", color="#111827", px=24, weight=700))
        self.subtitle = make_label("Noise control and low-latency settings for your earbuds.", "Muted", wrap=True)
        layout.addWidget(self.subtitle)
        layout.addSpacing(4)

        layout.addWidget(make_label("Noise control", color="#111827", px=16, weight=600))
        self.rows = {}
        modes = [
            (1, "Noise reduction", "Block out surrounding noise with Active Noise Cancellation.", "E9E9"),
            (0, "Off", "Turn noise control off for a natural, unprocessed sound.", "E7E8"),
            (2, "Transparency", "Let outside sound in so you can stay aware of your surroundings.", "E9D2"),
        ]
        for mode, title, desc, code in modes:
            row = SoundModeRow(mode, title, desc, code)
            row.clicked.connect(lambda m=mode: self._on_row_clicked(m))
            layout.addWidget(row)
            self.rows[mode] = row

        self.adaptive_note = QFrame()
        self.adaptive_note.setObjectName("SoftCard")
        adaptive_layout = QHBoxLayout(self.adaptive_note)
        adaptive_layout.setContentsMargins(14, 10, 14, 10)
        adaptive_layout.setSpacing(10)
        adaptive_layout.addWidget(glyph_label("E9CE", 16, "#6B7280"))
        self.adaptive_label = make_label(
            "Adaptive ANC is not supported on this device.", "Small", wrap=True
        )
        adaptive_layout.addWidget(self.adaptive_label, 1)
        layout.addWidget(self.adaptive_note)

        layout.addSpacing(4)
        layout.addWidget(glyph_label("E8FD", 1, "#FFFFFF", 1, 1))
        game_row = QFrame()
        game_row.setObjectName("Card")
        game_layout = QHBoxLayout(game_row)
        game_layout.setContentsMargins(14, 12, 14, 12)
        game_layout.setSpacing(12)
        game_layout.addWidget(circular_icon("E7FC", 38, 18, "#F3F4F6", "#374151"))
        game_text = QVBoxLayout()
        game_text.setContentsMargins(0, 0, 0, 0)
        game_text.setSpacing(1)
        game_text.addWidget(make_label("Game mode", color="#111827", px=14, weight=600))
        game_text.addWidget(make_label("Low-latency audio for gaming and video.", color=MUTED, px=12, wrap=True))
        game_layout.addLayout(game_text, 1)
        self.game_switch = ToggleSwitch(False)
        self.game_switch.toggled.connect(self._on_game_switch)
        game_layout.addWidget(self.game_switch, 0, Qt.AlignmentFlag.AlignVCenter)
        layout.addWidget(game_row)

        self.status_label = make_label("Changes are applied directly to your earbuds.", "Small", wrap=True)
        layout.addWidget(self.status_label)
        layout.addStretch(1)
        button_row = QHBoxLayout()
        button_row.setContentsMargins(0, 0, 0, 0)
        button_row.addStretch(1)
        done_btn = QPushButton("Done")
        done_btn.setObjectName("Primary")
        done_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        done_btn.setFixedWidth(110)
        done_btn.clicked.connect(self.accept)
        button_row.addWidget(done_btn)
        layout.addLayout(button_row)

    def _apply_enabled(self):
        for row in self.rows.values():
            row.setEnabled(not self._busy)
            row.setCursor(
                Qt.CursorShape.PointingHandCursor if not self._busy else Qt.CursorShape.ArrowCursor
            )
        self.game_switch.setEnabled(not self._busy)
        self.game_switch.setCursor(
            Qt.CursorShape.PointingHandCursor if not self._busy else Qt.CursorShape.ArrowCursor
        )

    def set_state(self, voice_current, work_mode, adaptive_supported=False, device_name="", busy=False, message=None, error=None):
        self._busy = bool(busy)
        if device_name:
            self.subtitle.setText(f"Noise control and low-latency settings for {device_name}.")
        mode = (voice_current or {}).get("mode", 0)
        if not self._busy:
            for row_mode, row in self.rows.items():
                row.set_selected(row_mode == mode)
            self.game_switch.set_checked_silent((work_mode or 1) == 2)
        if adaptive_supported:
            self.adaptive_note.setVisible(False)
        else:
            self.adaptive_note.setVisible(True)
            self.adaptive_label.setText("Adaptive ANC is not supported on this device. Only the three modes above are available.")
        self._apply_enabled()
        if self._busy:
            self.status_label.setText(message or "Applying change…")
            self.status_label.setStyleSheet(f"color: {MUTED}; font-size: 12px; background: transparent;")
        elif error:
            self.status_label.setText(error)
            self.status_label.setStyleSheet("color: #B93831; font-size: 12px; font-weight: 600; background: transparent;")
        else:
            self.status_label.setText("Changes are applied directly to your earbuds.")
            self.status_label.setStyleSheet(f"color: {MUTED}; font-size: 12px; background: transparent;")

    def set_busy(self, busy, message=None):
        self._busy = bool(busy)
        self._apply_enabled()
        if self._busy:
            self.status_label.setText(message or "Applying change…")
            self.status_label.setStyleSheet(f"color: {MUTED}; font-size: 12px; background: transparent;")
        else:
            self.status_label.setText("Changes are applied directly to your earbuds.")
            self.status_label.setStyleSheet(f"color: {MUTED}; font-size: 12px; background: transparent;")

    def show_error(self, message):
        self._busy = False
        self._apply_enabled()
        self.status_label.setText(message)
        self.status_label.setStyleSheet("color: #B93831; font-size: 12px; font-weight: 600; background: transparent;")

    def _on_row_clicked(self, mode):
        if self._busy:
            return
        for row_mode, row in self.rows.items():
            row.set_selected(row_mode == mode)
        self.mode_selected.emit(mode)

    def _on_game_switch(self, checked):
        if self._loading or self._busy:
            return
        self.game_toggled.emit(bool(checked))

    def showEvent(self, event):
        super().showEvent(event)
        self._loading = False
