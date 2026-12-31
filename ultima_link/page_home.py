from PySide6.QtCore import Qt, Signal
from PySide6.QtGui import QPixmap
from PySide6.QtWidgets import (
    QFrame,
    QHBoxLayout,
    QLabel,
    QSizePolicy,
    QVBoxLayout,
    QWidget,
)

from .assets import asset_path
from .page_common import ScrollPage, anc_subtitle, keys_summary
from .products import load_product_pixmap
from .style import ACCENT, GREEN, MUTED, TEXT
from .widgets import (
    ActionRow,
    BatteryPill,
    ClickableCard,
    ImageCard,
    hline,
    make_label,
)


class HomePage(ScrollPage):
    add_requested = Signal()
    device_clicked = Signal()
    anc_requested = Signal()
    equalizer_requested = Signal()
    keys_requested = Signal()

    def __init__(self, parent=None):
        super().__init__(parent)
        top_row = QHBoxLayout()
        top_row.setSpacing(20)
        self.banner = ImageCard(asset_path("banner.jpg"), 16)
        self.banner.setFixedHeight(220)
        self.banner.setMinimumWidth(480)
        top_row.addWidget(self.banner, 1)

        self.add_card = ClickableCard()
        self.add_card.setFixedWidth(360)
        self.add_card.setFixedHeight(220)
        add_layout = QVBoxLayout(self.add_card)
        add_layout.setContentsMargins(20, 20, 20, 20)
        add_layout.setSpacing(6)
        add_layout.addStretch(1)
        plus = QLabel(chr(int("E710", 16)))
        plus.setAlignment(Qt.AlignmentFlag.AlignCenter)
        plus.setFixedSize(76, 76)
        plus.setStyleSheet(
            f'font-family: "Segoe MDL2 Assets"; font-size: 30px; color: #FFFFFF; background: {ACCENT}; border-radius: 38px;'
        )
        add_layout.addWidget(plus, 0, Qt.AlignmentFlag.AlignHCenter)
        add_layout.addSpacing(8)
        self.add_title = make_label("Add New Device", color=TEXT, px=16, weight=600, align=Qt.AlignmentFlag.AlignHCenter)
        self.add_hint = make_label(
            "Scan for Ultima earbuds", color=MUTED, px=12, align=Qt.AlignmentFlag.AlignHCenter
        )
        add_layout.addWidget(self.add_title)
        add_layout.addWidget(self.add_hint)
        add_layout.addStretch(1)
        self.add_card.clicked.connect(self.add_requested.emit)
        top_row.addWidget(self.add_card, 0)
        self.vbox.addLayout(top_row)

        self.section_label = make_label("My Device", "SectionTitle")
        self.vbox.addWidget(self.section_label)

        bottom_row = QHBoxLayout()
        bottom_row.setSpacing(20)
        self.my_card = ClickableCard()
        self.my_card.setFixedHeight(200)
        my_layout = QHBoxLayout(self.my_card)
        my_layout.setContentsMargins(22, 14, 22, 14)
        my_layout.setSpacing(18)
        self._current_image_key = None
        self.earbuds_label = QLabel()
        self.earbuds_label.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.earbuds_label.setFixedSize(148, 128)
        self.earbuds_label.setStyleSheet("background: transparent;")
        self.set_device_image()
        my_layout.addWidget(self.earbuds_label, 0, Qt.AlignmentFlag.AlignVCenter)

        text_box = QVBoxLayout()
        text_box.setContentsMargins(0, 0, 0, 0)
        text_box.setSpacing(3)
        text_box.addStretch(1)
        self.device_name_label = make_label("No device connected", color=TEXT, px=18, weight=700)
        self.device_name_label.setSizePolicy(QSizePolicy.Policy.Ignored, QSizePolicy.Policy.Preferred)
        text_box.addWidget(self.device_name_label)
        status_row = QHBoxLayout()
        status_row.setContentsMargins(0, 0, 0, 0)
        status_row.setSpacing(7)
        self.dot_label = QLabel()
        self.dot_label.setFixedSize(9, 9)
        status_row.addWidget(self.dot_label)
        self.status_label = QLabel("Not connected")
        status_row.addWidget(self.status_label)
        status_row.addStretch(1)
        text_box.addLayout(status_row)
        self.hint_label = make_label("Scan to add your earbuds or reconnect.", "Small", wrap=True)
        text_box.addWidget(self.hint_label)

        self.battery_row = QWidget()
        self.battery_row.setAttribute(Qt.WidgetAttribute.WA_TranslucentBackground, True)
        battery_layout = QHBoxLayout(self.battery_row)
        battery_layout.setContentsMargins(0, 4, 0, 0)
        battery_layout.setSpacing(16)
        self.home_pill_left = BatteryPill("L")
        self.home_pill_right = BatteryPill("R")
        self.home_pill_case = BatteryPill("Case")
        for pill in (self.home_pill_left, self.home_pill_right, self.home_pill_case):
            battery_layout.addWidget(pill)
        battery_layout.addStretch(1)
        text_box.addWidget(self.battery_row)
        text_box.addStretch(1)
        my_layout.addLayout(text_box, 1)
        self.my_card.clicked.connect(self.device_clicked.emit)
        bottom_row.addWidget(self.my_card, 1)

        self.quick_card = QFrame()
        self.quick_card.setObjectName("Card")
        self.quick_card.setFixedWidth(360)
        self.quick_card.setFixedHeight(200)
        quick_layout = QVBoxLayout(self.quick_card)
        quick_layout.setContentsMargins(10, 6, 10, 6)
        quick_layout.setSpacing(0)
        self.anc_row = ActionRow("E7E8", "Active Noise Cancellation", "")
        self.eq_row = ActionRow("E9E9", "EQ Profile", "")
        self.keys_row = ActionRow("E815", "Shortcut Settings", "")
        self.anc_row.clicked.connect(self.anc_requested.emit)
        self.eq_row.clicked.connect(self.equalizer_requested.emit)
        self.keys_row.clicked.connect(self.keys_requested.emit)
        quick_layout.addWidget(self.anc_row)
        quick_layout.addWidget(hline())
        quick_layout.addWidget(self.eq_row)
        quick_layout.addWidget(hline())
        quick_layout.addWidget(self.keys_row)
        bottom_row.addWidget(self.quick_card, 0)
        self.vbox.addLayout(bottom_row)

        self.set_state(False)

    def _set_dot(self, color):
        self.dot_label.setStyleSheet(f"background: {color}; border-radius: 4px; border: none;")

    def _set_status(self, text, color):
        self.status_label.setText(text)
        self.status_label.setStyleSheet(
            f"color: {color}; font-size: 13px; font-weight: 600; background: transparent;"
        )

    def _set_quick_enabled(self, enabled):
        for row in (self.anc_row, self.eq_row, self.keys_row):
            row.setEnabled(enabled)
            row.setCursor(Qt.CursorShape.PointingHandCursor if enabled else Qt.CursorShape.ArrowCursor)

    def set_device_image(self, product_id=None, name=None):
        key = (product_id, name or "")
        if key == self._current_image_key:
            return
        self._current_image_key = key
        pixmap = load_product_pixmap(
            product_id=product_id,
            name=name,
            max_width=136,
            max_height=118,
            fallback="earbuds_small.png",
        )
        if not pixmap.isNull():
            self.earbuds_label.setPixmap(pixmap)

    def set_state(
        self,
        connected,
        name="",
        adv=None,
        voice=None,
        eq_label="Signature",
        connecting=None,
        product_id=None,
    ):
        self.set_device_image(product_id=product_id, name=name)
        if connecting:
            self.my_card.setEnabled(False)
            self.device_name_label.setText(name or "Ultima Earbuds")
            self._set_dot("#D97706")
            self._set_status(connecting, "#B45309")
            self.hint_label.setText("Make sure the earbuds are nearby and powered on.")
            self.hint_label.setVisible(True)
            self.battery_row.setVisible(False)
            self._set_quick_enabled(False)
            self.anc_row.set_subtitle("")
            self.eq_row.set_subtitle("")
            self.keys_row.set_subtitle("")
            return
        if connected:
            self.my_card.setEnabled(True)
            self.device_name_label.setText(name or "Ultima Earbuds")
            self._set_dot(GREEN)
            self._set_status("Connected", GREEN)
            self.hint_label.setVisible(False)
            battery = (adv or {}).get("battery") or {}
            self.home_pill_left.set_battery("L", battery.get("left_pct"), battery.get("left_charging"))
            self.home_pill_right.set_battery("R", battery.get("right_pct"), battery.get("right_charging"))
            self.home_pill_case.set_battery("Case", battery.get("case_pct"), battery.get("case_charging"))
            self.battery_row.setVisible(True)
            self._set_quick_enabled(True)
            self.anc_row.set_subtitle(anc_subtitle(voice))
            self.eq_row.set_subtitle(f"Preset: {eq_label}")
            self.keys_row.set_subtitle(keys_summary((adv or {}).get("keys")))
            return
        self.my_card.setEnabled(False)
        self.device_name_label.setText("No device connected")
        self._set_dot("#C4C9D2")
        self._set_status("Not connected", "#6B7280")
        self.hint_label.setText("Scan to add your earbuds or reconnect.")
        self.hint_label.setVisible(True)
        self.battery_row.setVisible(False)
        self._set_quick_enabled(False)
        self.anc_row.set_subtitle("")
        self.eq_row.set_subtitle("")
        self.keys_row.set_subtitle("")
