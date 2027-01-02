from PySide6.QtCore import Qt, Signal
from PySide6.QtGui import QColor, QLinearGradient, QPainter, QPixmap
from PySide6.QtWidgets import (
    QHBoxLayout,
    QLabel,
    QPushButton,
    QSizePolicy,
    QVBoxLayout,
)

from .assets import asset_path
from .page_common import ScrollPage, keys_summary
from .products import (
    display_device_name,
    is_custom_device_name,
    load_product_pixmap,
    product_model_label,
)
from .style import GREEN, MUTED
from .widgets import (
    BatteryStat,
    ClickableCard,
    NoiseModeRow,
    ToggleSwitch,
    circular_icon,
    make_label,
)


class SettingTile(ClickableCard):
    def __init__(self, code, title, subtitle="", toggle=None, clickable=True, parent=None):
        super().__init__(parent)
        self._clickable = clickable
        self.setCursor(Qt.CursorShape.PointingHandCursor if clickable else Qt.CursorShape.ArrowCursor)
        if not clickable:
            self.setProperty("clickable", False)
        self.setMinimumHeight(116)
        self.setSizePolicy(QSizePolicy.Policy.Expanding, QSizePolicy.Policy.Fixed)
        layout = QVBoxLayout(self)
        layout.setContentsMargins(16, 10, 16, 10)
        layout.setSpacing(3)
        top_row = QHBoxLayout()
        top_row.setContentsMargins(0, 0, 0, 0)
        top_row.addWidget(circular_icon(code, 38, 18, "#F3F4F6", "#374151"))
        top_row.addStretch(1)
        if toggle is not None:
            top_row.addWidget(toggle, 0, Qt.AlignmentFlag.AlignTop)
        layout.addLayout(top_row)
        layout.addStretch(1)
        self.title_label = make_label(title, "TileTitle")
        self.subtitle_label = make_label(subtitle, "Small", wrap=True)
        layout.addWidget(self.title_label)
        layout.addWidget(self.subtitle_label)

    def set_subtitle(self, text):
        self.subtitle_label.setText(text)

    def mouseReleaseEvent(self, event):
        if not self._clickable:
            return
        if (
            self.isEnabled()
            and event.button() == Qt.MouseButton.LeftButton
            and self.rect().contains(event.position().toPoint())
        ):
            self.clicked.emit()
            return
        super().mouseReleaseEvent(event)


class DevicePage(ScrollPage):
    mode_selected = Signal(int)
    game_toggled = Signal(bool)
    equalizer_requested = Signal()
    keys_requested = Signal()
    disconnect_requested = Signal()

    def __init__(self, parent=None):
        super().__init__(parent)
        self.setObjectName("DevicePage")
        self._controls_enabled = False
        self._voice_busy = False
        self._game_busy = False
        self._voice_mode = None
        self._supported_modes = [0, 1, 2]
        self._game_mode = 1
        self._current_image_key = None
        self.vbox.setContentsMargins(30, 12, 30, 16)
        self.vbox.setSpacing(0)

        top_row = QHBoxLayout()
        top_row.setSpacing(24)
        self.hero = QLabel()
        self.hero.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.hero.setMinimumSize(320, 340)
        self.hero.setStyleSheet("background: transparent;")
        self.set_device_image()
        top_row.addWidget(self.hero, 5)

        info_col = QVBoxLayout()
        info_col.setContentsMargins(0, 0, 0, 0)
        info_col.setSpacing(3)
        name_row = QHBoxLayout()
        name_row.setContentsMargins(0, 0, 0, 0)
        name_row.setSpacing(12)
        self.name_label = make_label("Ultima Earbuds", "DeviceName")
        self.name_label.setSizePolicy(QSizePolicy.Policy.Ignored, QSizePolicy.Policy.Preferred)
        name_row.addWidget(self.name_label, 1)
        self.disconnect_btn = QPushButton("Disconnect")
        self.disconnect_btn.setObjectName("Secondary")
        self.disconnect_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.disconnect_btn.clicked.connect(self.disconnect_requested.emit)
        name_row.addWidget(self.disconnect_btn, 0, Qt.AlignmentFlag.AlignVCenter)
        info_col.addLayout(name_row)
        self.model_subtitle = make_label("", "Small")
        self.model_subtitle.setVisible(False)
        info_col.addWidget(self.model_subtitle)
        status_row = QHBoxLayout()
        status_row.setContentsMargins(0, 0, 0, 0)
        status_row.setSpacing(7)
        self.status_dot = QLabel()
        self.status_dot.setFixedSize(8, 8)
        self.status_dot.setStyleSheet(f"background: {GREEN}; border-radius: 4px;")
        status_row.addWidget(self.status_dot)
        self.status_label = make_label("Connected", "StatusConnected")
        status_row.addWidget(self.status_label)
        status_row.addStretch(1)
        info_col.addLayout(status_row)
        info_col.addSpacing(6)

        battery_row = QHBoxLayout()
        battery_row.setContentsMargins(0, 0, 0, 0)
        battery_row.setSpacing(4)
        self.left_stat = BatteryStat("L", "Left")
        self.right_stat = BatteryStat("R", "Right")
        self.case_stat = BatteryStat("C", "Case")
        for stat in (self.left_stat, self.right_stat, self.case_stat):
            battery_row.addWidget(stat)
        battery_row.addStretch(1)
        info_col.addLayout(battery_row)
        info_col.addSpacing(6)

        info_col.addWidget(make_label("Noise Control Modes", "ModeTitle"))
        info_col.addSpacing(4)
        self.noise_row = NoiseModeRow()
        self.noise_row.modeClicked.connect(self._on_mode_clicked)
        info_col.addWidget(self.noise_row)
        self.adaptive_note = make_label("Adaptive ANC is not supported by this device.", color=MUTED, px=12)
        self.adaptive_note.setVisible(False)
        info_col.addWidget(self.adaptive_note)
        info_col.addSpacing(4)
        info_col.addWidget(make_label("Other settings", "ModeTitle"))
        info_col.addSpacing(4)

        self.eq_tile = SettingTile("E9E9", "EQ regulation", "Signature preset")
        self.keys_tile = SettingTile("E815", "Key settings", "L: —  •  R: —")
        self.game_switch = ToggleSwitch(False)
        self.game_switch.toggled.connect(self._on_game_switch)
        self.game_tile = SettingTile("E7FC", "Game mode", "Low latency gaming", toggle=self.game_switch, clickable=False)
        self.eq_tile.clicked.connect(self.equalizer_requested.emit)
        self.keys_tile.clicked.connect(self.keys_requested.emit)
        tiles_row = QHBoxLayout()
        tiles_row.setContentsMargins(0, 0, 0, 0)
        tiles_row.setSpacing(16)
        tiles_row.addWidget(self.eq_tile, 1)
        tiles_row.addWidget(self.keys_tile, 1)
        tiles_row.addWidget(self.game_tile, 1)
        info_col.addLayout(tiles_row)
        info_col.addStretch(1)
        top_row.addLayout(info_col, 6)
        self.vbox.addLayout(top_row)
        self.vbox.addStretch(1)
        self._refresh_controls()

    def paintEvent(self, event):
        painter = QPainter(self)
        gradient = QLinearGradient(0, 0, 0, self.height())
        gradient.setColorAt(0.0, QColor("#EEF0F3"))
        gradient.setColorAt(0.55, QColor("#F3F4F6"))
        gradient.setColorAt(1.0, QColor("#F7F8FA"))
        painter.fillRect(self.rect(), gradient)

    def set_battery(self, battery):
        battery = battery or {}
        self.left_stat.set_battery(battery.get("left_pct"), battery.get("left_charging"))
        self.right_stat.set_battery(battery.get("right_pct"), battery.get("right_charging"))
        self.case_stat.set_battery(
            battery.get("case_pct"), battery.get("case_charging"), stale=battery.get("case_stale", False)
        )

    def set_device_image(self, product_id=None, name=None):
        key = (product_id, name or "")
        if key == self._current_image_key:
            return
        self._current_image_key = key
        hero_pixmap = load_product_pixmap(
            product_id=product_id,
            name=name,
            max_width=380,
            max_height=376,
            fallback="earbuds_hero.png",
        )
        if not hero_pixmap.isNull():
            self.hero.setPixmap(hero_pixmap)

    def set_state(self, name, adv, target, voice_current, eq_label, product_id=None):
        self.set_device_image(product_id=product_id, name=name)
        display_name = display_device_name(product_id=product_id, name=name, fallback="Ultima Earbuds")
        actual_name = product_model_label(product_id=product_id, name=name, fallback="")
        self.name_label.setText(display_name)
        if actual_name and is_custom_device_name(name, product_id=product_id):
            self.model_subtitle.setText(f"Model: {actual_name}")
            self.model_subtitle.setVisible(True)
        else:
            self.model_subtitle.setVisible(False)
        self.set_battery((adv or {}).get("battery"))
        self._supported_modes = list((adv or {}).get("voice_modes_supported") or [0, 1, 2])
        self._voice_mode = (voice_current or {}).get("mode")
        self.noise_row.set_mode(self._voice_mode)
        self._game_mode = (adv or {}).get("work_mode") or 1
        self.game_switch.set_checked_silent(self._game_mode == 2)
        features = (target or {}).get("features") or {}
        adaptive_supported = bool(features.get("adaptive_anc") or (adv or {}).get("adaptive_supported"))
        self.adaptive_note.setVisible(not adaptive_supported)
        self.eq_tile.set_subtitle(f"{eq_label} preset" if eq_label else "Not available")
        self.keys_tile.set_subtitle(keys_summary((adv or {}).get("keys")))
        self._controls_enabled = True
        self._refresh_controls()

    def _refresh_controls(self):
        self.noise_row.set_enabled_state(self._controls_enabled and not self._voice_busy, self._supported_modes)
        self.game_switch.setEnabled(self._controls_enabled and not self._game_busy)
        self.game_switch.setCursor(
            Qt.CursorShape.PointingHandCursor if self.game_switch.isEnabled() else Qt.CursorShape.ArrowCursor
        )

    def set_controls_enabled(self, enabled):
        self._controls_enabled = bool(enabled)
        self._refresh_controls()

    def set_voice_busy(self, busy):
        self._voice_busy = bool(busy)
        self._refresh_controls()

    def set_game_busy(self, busy):
        self._game_busy = bool(busy)
        self._refresh_controls()

    def set_voice_mode_display(self, mode):
        self._voice_mode = mode
        self.noise_row.set_mode(mode)

    def set_work_mode_display(self, mode):
        self._game_mode = mode
        self.game_switch.set_checked_silent(mode == 2)

    def _on_mode_clicked(self, mode):
        if not self._controls_enabled or self._voice_busy:
            return
        if mode == self._voice_mode:
            return
        self.mode_selected.emit(mode)

    def _on_game_switch(self, checked):
        if not self._controls_enabled or self._game_busy:
            return
        self.game_toggled.emit(bool(checked))
