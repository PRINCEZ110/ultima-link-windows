from PySide6.QtCore import Qt, Signal
from PySide6.QtWidgets import (
    QFrame,
    QHBoxLayout,
    QLabel,
    QPushButton,
    QSizePolicy,
    QVBoxLayout,
    QWidget,
)

from .assets import asset_path
from .page_common import ScrollPage, anc_subtitle, keys_summary
from .products import (
    display_device_name,
    is_custom_device_name,
    load_product_pixmap,
    product_model_label,
)
from .style import ACCENT, GREEN, MUTED, TEXT, format_last_seen
from .widgets import (
    ActionRow,
    BatteryPill,
    ClickableCard,
    ImageCard,
    hline,
    make_label,
)


class SavedDeviceCard(ClickableCard):
    open_requested = Signal(str)
    connect_requested = Signal(str)
    disconnect_requested = Signal()
    cancel_requested = Signal()
    remove_requested = Signal(str)

    def __init__(self, device, status="disconnected", status_text="", battery=None, parent=None):
        super().__init__(parent)
        self.address = device.get("address", "")
        raw_name = device.get("name") or ""
        product_id = device.get("product_id")
        self._status = status

        display_name = display_device_name(product_id=product_id, name=raw_name, fallback="Ultima Earbuds")
        actual_name = product_model_label(product_id=product_id, name=raw_name, fallback="")
        show_model = bool(actual_name) and is_custom_device_name(raw_name, product_id=product_id)

        self.setMinimumHeight(138)
        self.setSizePolicy(QSizePolicy.Policy.Expanding, QSizePolicy.Policy.Fixed)
        self.setProperty("clickable", status == "connected")
        self.setCursor(Qt.CursorShape.PointingHandCursor if status == "connected" else Qt.CursorShape.ArrowCursor)

        layout = QHBoxLayout(self)
        layout.setContentsMargins(20, 14, 18, 14)
        layout.setSpacing(16)

        thumb = QLabel()
        thumb.setAlignment(Qt.AlignmentFlag.AlignCenter)
        thumb.setFixedSize(116, 102)
        thumb.setStyleSheet("background: transparent;")
        pixmap = load_product_pixmap(
            product_id=product_id,
            name=raw_name,
            max_width=110,
            max_height=96,
            fallback="earbuds_small.png",
        )
        if not pixmap.isNull():
            thumb.setPixmap(pixmap)
        layout.addWidget(thumb, 0, Qt.AlignmentFlag.AlignVCenter)

        text_box = QVBoxLayout()
        text_box.setContentsMargins(0, 0, 0, 0)
        text_box.setSpacing(3)
        text_box.addStretch(1)

        title_row = QHBoxLayout()
        title_row.setContentsMargins(0, 0, 0, 0)
        title_row.setSpacing(8)
        name_label = make_label(display_name, color=TEXT, px=17, weight=700)
        name_label.setSizePolicy(QSizePolicy.Policy.Preferred, QSizePolicy.Policy.Preferred)
        title_row.addWidget(name_label)
        if show_model:
            model_badge = QLabel(actual_name)
            model_badge.setStyleSheet(
                "color: #4B5563; background: #F1F3F6; border-radius: 8px; padding: 2px 8px; font-size: 10px; font-weight: 600;"
            )
            title_row.addWidget(model_badge)
        title_row.addStretch(1)
        text_box.addLayout(title_row)

        status_row = QHBoxLayout()
        status_row.setContentsMargins(0, 0, 0, 0)
        status_row.setSpacing(7)
        dot = QLabel()
        dot.setFixedSize(8, 8)
        if status == "connected":
            dot_color, text_color, label = GREEN, GREEN, status_text or "Connected"
        elif status == "connecting":
            dot_color, text_color, label = "#D97706", "#B45309", status_text or "Connecting…"
        else:
            dot_color, text_color, label = "#C4C9D2", "#6B7280", status_text or "Disconnected"
        dot.setStyleSheet(f"background: {dot_color}; border-radius: 4px; border: none;")
        status_row.addWidget(dot)
        status_label = QLabel(label)
        status_label.setStyleSheet(
            f"color: {text_color}; font-size: 13px; font-weight: 600; background: transparent;"
        )
        status_row.addWidget(status_label)
        status_row.addStretch(1)
        text_box.addLayout(status_row)

        if status == "connected":
            battery_row = QWidget()
            battery_row.setAttribute(Qt.WidgetAttribute.WA_TranslucentBackground, True)
            battery_layout = QHBoxLayout(battery_row)
            battery_layout.setContentsMargins(0, 4, 0, 0)
            battery_layout.setSpacing(14)
            battery = battery or {}
            pill_l = BatteryPill("L")
            pill_r = BatteryPill("R")
            pill_c = BatteryPill("Case")
            pill_l.set_battery("L", battery.get("left_pct"), battery.get("left_charging"))
            pill_r.set_battery("R", battery.get("right_pct"), battery.get("right_charging"))
            pill_c.set_battery(
                "Case", battery.get("case_pct"), battery.get("case_charging"), stale=battery.get("case_stale", False)
            )
            for pill in (pill_l, pill_r, pill_c):
                battery_layout.addWidget(pill)
            battery_layout.addStretch(1)
            text_box.addWidget(battery_row)
        elif status == "connecting":
            text_box.addWidget(
                make_label("Make sure the device is powered on and nearby.", "Small", wrap=True)
            )
        else:
            seen = format_last_seen(device.get("last_seen"))
            meta = f"Last connected {seen}" if seen else self.address
            text_box.addWidget(make_label(meta, "Small", wrap=True))

        text_box.addStretch(1)
        layout.addLayout(text_box, 1)

        actions = QVBoxLayout()
        actions.setContentsMargins(0, 0, 0, 0)
        actions.setSpacing(6)
        actions.addStretch(1)

        if status == "connected":
            disconnect_btn = QPushButton("Disconnect")
            disconnect_btn.setObjectName("Secondary")
            disconnect_btn.setCursor(Qt.CursorShape.PointingHandCursor)
            disconnect_btn.setMinimumWidth(104)
            disconnect_btn.clicked.connect(self.disconnect_requested.emit)
            actions.addWidget(disconnect_btn)
        elif status == "connecting":
            cancel_btn = QPushButton("Cancel")
            cancel_btn.setObjectName("Secondary")
            cancel_btn.setCursor(Qt.CursorShape.PointingHandCursor)
            cancel_btn.setMinimumWidth(104)
            cancel_btn.clicked.connect(self.cancel_requested.emit)
            actions.addWidget(cancel_btn)
        else:
            connect_btn = QPushButton("Connect")
            connect_btn.setObjectName("Primary")
            connect_btn.setCursor(Qt.CursorShape.PointingHandCursor)
            connect_btn.setMinimumWidth(104)
            connect_btn.clicked.connect(lambda: self.connect_requested.emit(self.address))
            actions.addWidget(connect_btn)

            remove_btn = QPushButton("Remove")
            remove_btn.setObjectName("Ghost")
            remove_btn.setCursor(Qt.CursorShape.PointingHandCursor)
            remove_btn.setStyleSheet(
                "QPushButton { background: transparent; color: #6B7280; border: none; border-radius: 6px; padding: 4px 8px; font-size: 11px; font-weight: 600; }"
                "QPushButton:hover { background: #FDECEA; color: #B93831; }"
            )
            remove_btn.clicked.connect(lambda: self.remove_requested.emit(self.address))
            actions.addWidget(remove_btn, 0, Qt.AlignmentFlag.AlignHCenter)

        actions.addStretch(1)
        layout.addLayout(actions, 0)

    def mouseReleaseEvent(self, event):
        if self._status != "connected":
            return
        if (
            self.isEnabled()
            and event.button() == Qt.MouseButton.LeftButton
            and self.rect().contains(event.position().toPoint())
        ):
            self.open_requested.emit(self.address)
            return
        super().mouseReleaseEvent(event)


class HomePage(ScrollPage):
    add_requested = Signal()
    device_clicked = Signal()
    connect_device_requested = Signal(str)
    disconnect_requested = Signal()
    cancel_connect_requested = Signal()
    remove_device_requested = Signal(str)
    anc_requested = Signal()
    equalizer_requested = Signal()
    keys_requested = Signal()

    def __init__(self, parent=None):
        super().__init__(parent)
        self._devices_signature = None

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
            "Scan for Ultima earbuds & speakers", color=MUTED, px=12, align=Qt.AlignmentFlag.AlignHCenter
        )
        add_layout.addWidget(self.add_title)
        add_layout.addWidget(self.add_hint)
        add_layout.addStretch(1)
        self.add_card.clicked.connect(self.add_requested.emit)
        top_row.addWidget(self.add_card, 0)
        self.vbox.addLayout(top_row)

        self.section_label = make_label("My Devices", "SectionTitle")
        self.vbox.addWidget(self.section_label)

        bottom_row = QHBoxLayout()
        bottom_row.setSpacing(20)
        bottom_row.setAlignment(Qt.AlignmentFlag.AlignTop)

        self.devices_container = QWidget()
        self.devices_container.setAttribute(Qt.WidgetAttribute.WA_TranslucentBackground, True)
        self.devices_layout = QVBoxLayout(self.devices_container)
        self.devices_layout.setContentsMargins(0, 0, 0, 0)
        self.devices_layout.setSpacing(12)
        bottom_row.addWidget(self.devices_container, 1)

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
        bottom_row.addWidget(self.quick_card, 0, Qt.AlignmentFlag.AlignTop)
        self.vbox.addLayout(bottom_row)

        self._build_empty_card()
        self.set_state(False)

    def _clear_devices_layout(self):
        while self.devices_layout.count():
            item = self.devices_layout.takeAt(0)
            widget = item.widget()
            if widget is not None:
                widget.hide()
                widget.deleteLater()

    def _build_empty_card(self):
        card = QFrame()
        card.setObjectName("Card")
        card.setFixedHeight(200)
        layout = QHBoxLayout(card)
        layout.setContentsMargins(22, 14, 22, 14)
        layout.setSpacing(18)
        thumb = QLabel()
        thumb.setAlignment(Qt.AlignmentFlag.AlignCenter)
        thumb.setFixedSize(148, 128)
        thumb.setStyleSheet("background: transparent;")
        pixmap = load_product_pixmap(max_width=136, max_height=118, fallback="earbuds_small.png")
        if not pixmap.isNull():
            thumb.setPixmap(pixmap)
        layout.addWidget(thumb, 0, Qt.AlignmentFlag.AlignVCenter)
        text_box = QVBoxLayout()
        text_box.setContentsMargins(0, 0, 0, 0)
        text_box.setSpacing(3)
        text_box.addStretch(1)
        text_box.addWidget(make_label("No device saved yet", color=TEXT, px=18, weight=700))
        status_row = QHBoxLayout()
        status_row.setContentsMargins(0, 0, 0, 0)
        status_row.setSpacing(7)
        dot = QLabel()
        dot.setFixedSize(9, 9)
        dot.setStyleSheet("background: #C4C9D2; border-radius: 4px; border: none;")
        status_row.addWidget(dot)
        status = QLabel("Disconnected")
        status.setStyleSheet("color: #6B7280; font-size: 13px; font-weight: 600; background: transparent;")
        status_row.addWidget(status)
        status_row.addStretch(1)
        text_box.addLayout(status_row)
        text_box.addWidget(make_label("Click Add New Device to scan and connect your earbuds.", "Small", wrap=True))
        text_box.addStretch(1)
        layout.addLayout(text_box, 1)
        self._clear_devices_layout()
        self.devices_layout.addWidget(card)

    def _set_quick_enabled(self, enabled):
        for row in (self.anc_row, self.eq_row, self.keys_row):
            row.setEnabled(enabled)
            row.setCursor(Qt.CursorShape.PointingHandCursor if enabled else Qt.CursorShape.ArrowCursor)

    def set_state(
        self,
        connected,
        name="",
        adv=None,
        voice=None,
        eq_label="Signature",
        connecting=None,
        product_id=None,
        saved_devices=None,
        active_address=None,
    ):
        devices = list(saved_devices or [])
        if not devices and active_address:
            devices = [{"address": active_address, "name": name, "product_id": product_id, "last_seen": ""}]
        elif not devices and (connected or connecting):
            devices = [{"address": "", "name": name, "product_id": product_id, "last_seen": ""}]

        if connected:
            self._set_quick_enabled(True)
            self.anc_row.set_subtitle(anc_subtitle(voice))
            self.eq_row.set_subtitle(f"Preset: {eq_label}")
            self.keys_row.set_subtitle(keys_summary((adv or {}).get("keys")))
        else:
            self._set_quick_enabled(False)
            self.anc_row.set_subtitle("")
            self.eq_row.set_subtitle("")
            self.keys_row.set_subtitle("")

        if not devices:
            sig = ("empty",)
            if sig != self._devices_signature:
                self._devices_signature = sig
                self._build_empty_card()
            return

        active_key = str(active_address or "").upper()
        battery = (adv or {}).get("battery") or {}
        ordered = []
        for entry in devices:
            addr = str(entry.get("address") or "")
            key = addr.upper()
            is_active = bool(active_key) and key == active_key
            if is_active and connected:
                status, status_text, dev_battery = "connected", "Connected", battery
            elif is_active and connecting:
                status, status_text, dev_battery = "connecting", connecting, None
            else:
                status, status_text, dev_battery = "disconnected", "Disconnected", None
            item_name = name if (is_active and name) else (entry.get("name") or "")
            item_pid = product_id if (is_active and product_id is not None) else entry.get("product_id")
            ordered.append((status != "connected", {
                "address": addr,
                "name": item_name,
                "product_id": item_pid,
                "last_seen": entry.get("last_seen") or "",
                "status": status,
                "status_text": status_text,
                "battery": dev_battery,
            }))
        ordered.sort(key=lambda pair: pair[0])
        cards_data = [pair[1] for pair in ordered]

        sig = tuple(
            (
                d["address"],
                d["name"],
                d["product_id"],
                d["status"],
                d["status_text"],
                d["last_seen"],
                (
                    d["battery"].get("left_pct"),
                    d["battery"].get("left_charging"),
                    d["battery"].get("right_pct"),
                    d["battery"].get("right_charging"),
                    d["battery"].get("case_pct"),
                    d["battery"].get("case_charging"),
                    bool(d["battery"].get("case_stale")),
                ) if d["battery"] else None,
            )
            for d in cards_data
        )
        if sig == self._devices_signature:
            return
        self._devices_signature = sig

        self._clear_devices_layout()
        for data in cards_data:
            card = SavedDeviceCard(
                data,
                status=data["status"],
                status_text=data["status_text"],
                battery=data["battery"],
            )
            card.open_requested.connect(lambda _addr: self.device_clicked.emit())
            card.connect_requested.connect(self.connect_device_requested.emit)
            card.disconnect_requested.connect(self.disconnect_requested.emit)
            card.cancel_requested.connect(self.cancel_connect_requested.emit)
            card.remove_requested.connect(self.remove_device_requested.emit)
            self.devices_layout.addWidget(card)
