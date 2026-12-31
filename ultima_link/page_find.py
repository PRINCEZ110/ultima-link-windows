from PySide6.QtCore import Qt, QTimer, Signal
from PySide6.QtWidgets import (
    QComboBox,
    QFrame,
    QHBoxLayout,
    QLabel,
    QPushButton,
    QSizePolicy,
    QVBoxLayout,
)

from .page_common import FIND_WAY_NAMES, FIND_WAYS, ScrollPage, hline_widget, page_header
from .products import display_device_name, is_custom_device_name, product_model_label
from .style import ACCENT, MUTED, format_last_seen
from .widgets import ClickableCard, circular_icon, make_label


class TargetCard(ClickableCard):
    def __init__(self, key, title, subtitle, code, parent=None):
        super().__init__(parent)
        self.key = key
        self._selected = False
        self.setFixedHeight(106)
        self.setSizePolicy(QSizePolicy.Policy.Expanding, QSizePolicy.Policy.Fixed)
        layout = QVBoxLayout(self)
        layout.setContentsMargins(16, 12, 16, 12)
        layout.setSpacing(2)
        top = QHBoxLayout()
        top.setContentsMargins(0, 0, 0, 0)
        top.addWidget(circular_icon(code, 36, 17, "#F3F4F6", "#374151"))
        top.addStretch(1)
        self.check_label = QLabel(chr(int("E930", 16)))
        self.check_label.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.check_label.setFixedSize(22, 22)
        self.check_label.setStyleSheet(
            f'font-family: "Segoe MDL2 Assets"; font-size: 12px; color: #FFFFFF; background: {ACCENT}; border-radius: 11px;'
        )
        self.check_label.setVisible(False)
        top.addWidget(self.check_label)
        layout.addLayout(top)
        layout.addStretch(1)
        self.title_label = make_label(title, color="#111827", px=15, weight=600)
        self.subtitle_label = make_label(subtitle, color=MUTED, px=12)
        layout.addWidget(self.title_label)
        layout.addWidget(self.subtitle_label)
        self._apply_style()

    def set_selected(self, selected):
        self._selected = bool(selected)
        self.check_label.setVisible(self._selected)
        self._apply_style()

    def setEnabled(self, enabled):
        super().setEnabled(bool(enabled))
        self._apply_style()

    def _apply_style(self):
        if not self.isEnabled():
            self.setStyleSheet("QFrame#Card { background: #FAFBFC; border: 1px solid #EEF0F3; border-radius: 14px; }")
            self.title_label.setStyleSheet("color: #9CA3AF; background: transparent;")
            self.subtitle_label.setStyleSheet("color: #B4BAC5; background: transparent;")
            self.setCursor(Qt.CursorShape.ArrowCursor)
        elif self._selected:
            self.setStyleSheet("QFrame#Card { background: #FFF9F8; border: 2px solid #D6453D; border-radius: 14px; }")
            self.title_label.setStyleSheet("color: #B93831; background: transparent;")
            self.subtitle_label.setStyleSheet("color: #8A6A66; background: transparent;")
            self.setCursor(Qt.CursorShape.PointingHandCursor)
        else:
            self.setStyleSheet(
                "QFrame#Card { background: #FFFFFF; border: 1px solid #E7E9EE; border-radius: 14px; }"
                "QFrame#Card:hover { border: 1px solid #EDB6B1; background: #FFFDFD; }"
            )
            self.title_label.setStyleSheet("color: #111827; background: transparent;")
            self.subtitle_label.setStyleSheet("color: #6B7280; background: transparent;")
            self.setCursor(Qt.CursorShape.PointingHandCursor)


class FindPage(ScrollPage):
    start_requested = Signal(int, int)
    stop_requested = Signal()

    def __init__(self, parent=None):
        super().__init__(parent)
        self._connected = False
        self._busy = False
        self._playing = False
        self._selected = "both"
        self._remaining = 0
        self._playing_way = 0
        self.vbox.addWidget(
            page_header(
                "Find My Earbuds",
                "Play a locating sound on your earbuds, or check when they were last connected.",
            )
        )

        main_card = QFrame()
        main_card.setObjectName("Card")
        layout = QVBoxLayout(main_card)
        layout.setContentsMargins(24, 20, 24, 20)
        layout.setSpacing(14)
        layout.addWidget(make_label("Where should the sound play?", "CardTitle"))
        targets = QHBoxLayout()
        targets.setContentsMargins(0, 0, 0, 0)
        targets.setSpacing(14)
        self.target_cards = {
            "both": TargetCard("both", "Both earbuds", "Play on left and right", "E7F6"),
            "left": TargetCard("left", "Left earbud", "Play on the left only", "E7F6"),
            "right": TargetCard("right", "Right earbud", "Play on the right only", "E7F6"),
        }
        for key, card in self.target_cards.items():
            card.clicked.connect(lambda k=key: self._select_target(k))
            targets.addWidget(card, 1)
        layout.addLayout(targets)
        layout.addWidget(hline_widget())
        controls = QHBoxLayout()
        controls.setContentsMargins(0, 0, 0, 0)
        controls.setSpacing(10)
        controls.addWidget(make_label("Play for", color="#111827", px=14, weight=600))
        self.timeout_combo = QComboBox()
        for seconds in (5, 10, 30, 60):
            self.timeout_combo.addItem(f"{seconds} seconds", seconds)
        self.timeout_combo.setFixedWidth(140)
        self.timeout_combo.setCursor(Qt.CursorShape.PointingHandCursor)
        controls.addWidget(self.timeout_combo)
        controls.addStretch(1)
        self.play_button = QPushButton("Play locating sound")
        self.play_button.setObjectName("Primary")
        self.play_button.setCursor(Qt.CursorShape.PointingHandCursor)
        self.play_button.setMinimumWidth(190)
        self.play_button.clicked.connect(self._on_play_clicked)
        controls.addWidget(self.play_button)
        layout.addLayout(controls)
        self.status_label = make_label("Connect your earbuds to use Find My Earbuds.", "Small", wrap=True)
        layout.addWidget(self.status_label)
        self.vbox.addWidget(main_card)

        last_card = QFrame()
        last_card.setObjectName("Card")
        last_layout = QHBoxLayout(last_card)
        last_layout.setContentsMargins(22, 16, 22, 16)
        last_layout.setSpacing(14)
        last_layout.addWidget(circular_icon("E81C", 42, 20, "#F3F4F6", "#374151"), 0, Qt.AlignmentFlag.AlignTop)
        last_text = QVBoxLayout()
        last_text.setContentsMargins(0, 0, 0, 0)
        last_text.setSpacing(3)
        last_text.addWidget(make_label("Last connected", "CardTitle"))
        self.last_name_label = make_label("No previous connection yet", color="#111827", px=14, weight=600)
        self.last_detail_label = make_label("Connect your earbuds to see connection details here.", "Small", wrap=True)
        last_text.addWidget(self.last_name_label)
        last_text.addWidget(self.last_detail_label)
        last_layout.addLayout(last_text, 1)
        self.vbox.addWidget(last_card)

        self._countdown = QTimer(self)
        self._countdown.setInterval(1000)
        self._countdown.timeout.connect(self._tick)
        for card_key, card in self.target_cards.items():
            card.set_selected(card_key == self._selected)
        self.set_connected(False)
        self.set_last_connected(None)

    def _select_target(self, key):
        if not self._connected or self._playing or self._busy:
            return
        self._selected = key
        for card_key, card in self.target_cards.items():
            card.set_selected(card_key == key)

    def selected_way(self):
        return FIND_WAYS.get(self._selected, 0)

    def selected_timeout(self):
        return int(self.timeout_combo.currentData())

    def _refresh_enabled(self):
        interactive = self._connected and not self._playing and not self._busy
        for card in self.target_cards.values():
            card.setEnabled(interactive)
        self.timeout_combo.setEnabled(interactive)
        self.timeout_combo.setCursor(
            Qt.CursorShape.PointingHandCursor if interactive else Qt.CursorShape.ArrowCursor
        )
        self.play_button.setEnabled(self._connected and not self._busy)

    def _set_status(self, text, error=False):
        color = "#B93831" if error else MUTED
        self.status_label.setText(text)
        self.status_label.setStyleSheet(f"color: {color}; font-size: 12px; background: transparent;")

    def set_connected(self, connected):
        self._connected = bool(connected)
        if not self._connected and self._playing:
            self.end_playing("Earbuds disconnected.")
        self._refresh_enabled()
        if not self._connected:
            self._set_status("Connect your earbuds to use Find My Earbuds.")
        elif not self._playing and not self._busy:
            self._set_status("Ready to play a locating sound.")

    def set_last_connected(self, record, connected_name=None):
        if not record:
            self.last_name_label.setText("No previous connection yet")
            self.last_detail_label.setText("Connect your earbuds to see connection details here.")
            return
        raw_name = connected_name or record.get("name") or ""
        product_id = record.get("product_id")
        name = display_device_name(product_id=product_id, name=raw_name, fallback="Ultima Earbuds")
        actual = product_model_label(product_id=product_id, name=raw_name, fallback="")
        seen = format_last_seen(record.get("last_seen"))
        address = record.get("address") or ""
        status_text = "Connected" if connected_name else "Disconnected"
        self.last_name_label.setText(f"{name}  •  {status_text}")
        parts = []
        if actual and is_custom_device_name(raw_name, product_id=product_id):
            parts.append(actual)
        if address:
            parts.append(f"Bluetooth address {address}")
        if seen:
            parts.append(f"Last connected {seen}")
        self.last_detail_label.setText("  •  ".join(parts) or "No connection details available.")

    def set_timeout_seconds(self, seconds):
        index = self.timeout_combo.findData(int(seconds))
        if index >= 0:
            self.timeout_combo.setCurrentIndex(index)

    def _on_play_clicked(self):
        if self._busy or not self._connected:
            return
        if self._playing:
            self.stop_requested.emit()
        else:
            self.start_requested.emit(self.selected_way(), self.selected_timeout())

    def set_busy(self, busy, message=None):
        self._busy = bool(busy)
        self._refresh_enabled()
        if self._busy and message:
            self._set_status(message)

    def begin_playing(self, way, timeout_sec):
        self._busy = False
        self._playing = True
        self._playing_way = way
        self._remaining = int(timeout_sec)
        self._refresh_enabled()
        self.play_button.setText("Stop locating sound")
        self.play_button.setStyleSheet(
            "QPushButton { background: #FDECEA; color: #B93831; border: 1px solid #F4C7C3; border-radius: 10px; padding: 10px 20px; font-size: 13px; font-weight: 600; }"
            "QPushButton:hover { background: #FADCD9; }"
            "QPushButton:pressed { background: #F5C9C5; }"
            "QPushButton:disabled { color: #D8A7A3; border-color: #F3DAD8; }"
        )
        self._countdown.start()
        self._update_playing_status()

    def _update_playing_status(self):
        if self._playing:
            target = FIND_WAY_NAMES.get(self._playing_way, "your earbuds")
            self._set_status(f"Playing locating sound on {target}  •  stops in {self._remaining} s")

    def _tick(self):
        if not self._playing:
            self._countdown.stop()
            return
        self._remaining -= 1
        if self._remaining <= 0:
            self._countdown.stop()
            self.end_playing("Locating sound finished.")
            return
        self._update_playing_status()

    def end_playing(self, message=None):
        self._playing = False
        self._busy = False
        self._countdown.stop()
        self.play_button.setText("Play locating sound")
        self.play_button.setStyleSheet("")
        self._refresh_enabled()
        if message:
            self._set_status(message)
        elif self._connected:
            self._set_status("Ready to play a locating sound.")

    def show_error(self, message):
        self._set_status(message, error=True)
