from PySide6.QtCore import Qt, Signal
from PySide6.QtWidgets import (
    QComboBox,
    QFrame,
    QHBoxLayout,
    QInputDialog,
    QLabel,
    QMessageBox,
    QPushButton,
    QSizePolicy,
    QVBoxLayout,
)

from .page_common import ScrollPage, apply_badge_style, page_header
from .presets import (
    CARD_CAPTIONS,
    CARD_ORDER,
    FREQ_LABELS,
    card_for_state,
    current_gains,
    gains_for_card,
)
from .widgets import EqPresetCard, SlidersRow, make_label


class EqualizerPage(ScrollPage):
    preset_selected = Signal(str)
    apply_custom_requested = Signal(list)
    save_profile_requested = Signal(str, list)
    delete_profile_requested = Signal(str)
    profile_apply_requested = Signal(str, list)

    def __init__(self, parent=None):
        super().__init__(parent)
        self._connected = False
        self._busy = False
        self._loading = False
        self._state_label = "Signature"
        self._active_card = "Signature"
        self._pending_custom = False
        self._eq = {"current": None, "preset": None}
        self.profiles = []

        self.badge = QLabel("Signature is active")
        self.badge.setAlignment(Qt.AlignmentFlag.AlignCenter)
        apply_badge_style(self.badge, "accent")
        self.vbox.addWidget(
            page_header(
                "Equalizer",
                "Choose a sound preset, fine-tune ten bands, or save your own profiles.",
                self.badge,
            )
        )

        cards_row = QHBoxLayout()
        cards_row.setContentsMargins(0, 0, 0, 0)
        cards_row.setSpacing(8)
        self.cards = {}
        for name in CARD_ORDER:
            card = EqPresetCard(name, CARD_CAPTIONS[name], gains_for_card(name, None))
            card.clicked.connect(lambda n=name: self._on_card_clicked(n))
            cards_row.addWidget(card, 1)
            self.cards[name] = card
        self.vbox.addLayout(cards_row)

        lower_row = QHBoxLayout()
        lower_row.setContentsMargins(0, 0, 0, 0)
        lower_row.setSpacing(20)

        custom_card = QFrame()
        custom_card.setObjectName("Card")
        custom_layout = QVBoxLayout(custom_card)
        custom_layout.setContentsMargins(20, 12, 20, 12)
        custom_layout.setSpacing(6)
        custom_header = QHBoxLayout()
        custom_header.setContentsMargins(0, 0, 0, 0)
        custom_header.addWidget(make_label("Custom equalizer", "CardTitle"))
        custom_header.addStretch(1)
        custom_header.addWidget(make_label("Drag a slider to fine-tune", "Small"))
        custom_layout.addLayout(custom_header)
        self.sliders = SlidersRow(FREQ_LABELS)
        self.sliders.valuesChanged.connect(self._on_sliders_changed)
        custom_layout.addWidget(self.sliders)
        footer = QHBoxLayout()
        footer.setContentsMargins(0, 0, 0, 0)
        footer.setSpacing(10)
        footer.addWidget(make_label("Band gain in dB  •  range −12 to +12", "Tiny"))
        footer.addStretch(1)
        self.reset_btn = QPushButton("Reset to flat")
        self.reset_btn.setObjectName("Secondary")
        self.reset_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.reset_btn.clicked.connect(self._reset_flat)
        self.apply_btn = QPushButton("Apply Custom EQ")
        self.apply_btn.setObjectName("Primary")
        self.apply_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.apply_btn.clicked.connect(self._apply_custom)
        footer.addWidget(self.reset_btn)
        footer.addWidget(self.apply_btn)
        custom_layout.addLayout(footer)
        lower_row.addWidget(custom_card, 1)

        profile_card = QFrame()
        profile_card.setObjectName("Card")
        profile_card.setFixedWidth(330)
        profile_layout = QVBoxLayout(profile_card)
        profile_layout.setContentsMargins(18, 12, 18, 12)
        profile_layout.setSpacing(6)
        profile_layout.addWidget(make_label("Saved profiles", "CardTitle"))
        profile_layout.addWidget(
            make_label(
                "Keep your own tunings on this PC and apply them whenever you like.",
                "Small",
                wrap=True,
            )
        )
        self.profile_combo = QComboBox()
        self.profile_combo.setSizePolicy(QSizePolicy.Policy.Expanding, QSizePolicy.Policy.Fixed)
        self.profile_combo.currentIndexChanged.connect(self._update_profile_controls)
        profile_layout.addWidget(self.profile_combo)
        self.load_btn = QPushButton("Load & Apply")
        self.load_btn.setObjectName("Secondary")
        self.load_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.load_btn.clicked.connect(self._on_load_profile)
        profile_layout.addWidget(self.load_btn)
        buttons_row = QHBoxLayout()
        buttons_row.setContentsMargins(0, 0, 0, 0)
        buttons_row.setSpacing(6)
        self.save_btn = QPushButton("Save current…")
        self.save_btn.setObjectName("Secondary")
        self.save_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.save_btn.clicked.connect(self._on_save_profile)
        self.delete_btn = QPushButton("Delete")
        self.delete_btn.setObjectName("Ghost")
        self.delete_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.delete_btn.clicked.connect(self._on_delete_profile)
        buttons_row.addWidget(self.save_btn, 1)
        buttons_row.addWidget(self.delete_btn)
        profile_layout.addLayout(buttons_row)
        profile_layout.addStretch(1)
        profile_layout.addWidget(
            make_label(
                "Saved profiles are stored only on this computer. Loading a profile sends its curve to your earbuds in Custom mode.",
                "Tiny",
                wrap=True,
            )
        )
        lower_row.addWidget(profile_card, 0)
        self.vbox.addLayout(lower_row)
        self.set_profiles([])
        self._update_controls()

    def _set_badge(self, text, tone):
        self.badge.setText(text)
        apply_badge_style(self.badge, tone)

    def _refresh_badge(self):
        if not self._connected:
            self._set_badge("Connect your earbuds to edit the equalizer", "neutral")
            return
        if self._busy:
            return
        if self._pending_custom:
            self._set_badge("Custom tuning  •  not applied yet", "warn")
        else:
            self._set_badge(f"{self._state_label} is active", "accent")

    def _set_active_card(self, name):
        self._active_card = name
        for card_name, card in self.cards.items():
            card.set_active(card_name == name)

    def _update_controls(self):
        enabled = not self._busy and self._connected
        for card in self.cards.values():
            card.setEnabled(enabled)
        self.sliders.set_enabled_state(enabled)
        self.reset_btn.setEnabled(enabled)
        self.apply_btn.setEnabled(enabled)
        self.save_btn.setEnabled(enabled)
        self._update_profile_controls()

    def set_connected(self, connected):
        self._connected = bool(connected)
        self._update_controls()
        self._refresh_badge()

    def _update_profile_controls(self, *_):
        has_profiles = bool(self.profiles)
        profile_enabled = not self._busy and self._connected and has_profiles
        self.profile_combo.setEnabled(profile_enabled)
        self.load_btn.setEnabled(profile_enabled)
        self.delete_btn.setEnabled(profile_enabled)
        self.profile_combo.setCursor(
            Qt.CursorShape.PointingHandCursor if self.profile_combo.isEnabled() else Qt.CursorShape.ArrowCursor
        )

    def set_profiles(self, profiles, select_name=None):
        self.profiles = [dict(item) for item in (profiles or [])]
        self.profile_combo.blockSignals(True)
        self.profile_combo.clear()
        if not self.profiles:
            self.profile_combo.addItem("No saved profiles yet", None)
        else:
            for item in self.profiles:
                self.profile_combo.addItem(item["name"], item["name"])
            if select_name:
                index = self.profile_combo.findData(select_name)
                if index >= 0:
                    self.profile_combo.setCurrentIndex(index)
        self.profile_combo.blockSignals(False)
        self._update_profile_controls()

    def set_busy(self, busy, message=None):
        self._busy = bool(busy)
        self._update_controls()
        if self._busy and self._connected:
            self._set_badge(message or "Applying…", "neutral")
        else:
            self._refresh_badge()

    def set_state(self, eq, label):
        self._eq = eq or {"current": None, "preset": None}
        self._state_label = label or "Signature"
        active = card_for_state(self._eq)
        self._loading = True
        for name, card in self.cards.items():
            card.set_gains(gains_for_card(name, self._eq))
        self._set_active_card(active)
        self.sliders.set_values(current_gains(self._eq))
        self._loading = False
        self._pending_custom = False
        self._refresh_badge()

    def _on_card_clicked(self, name):
        if self._busy:
            return
        if name == "Custom":
            self._set_active_card("Custom")
            self._pending_custom = True
            self._refresh_badge()
            return
        self.preset_selected.emit(name)

    def _on_sliders_changed(self):
        if self._loading or self._busy:
            return
        self._set_active_card("Custom")
        self._pending_custom = True
        self._refresh_badge()

    def _reset_flat(self):
        if self._busy:
            return
        self._loading = True
        self.sliders.set_values([0] * 10)
        self._loading = False
        self._set_active_card("Custom")
        self._pending_custom = True
        self._refresh_badge()

    def _apply_custom(self):
        if self._busy:
            return
        self.apply_custom_requested.emit(self.sliders.values())

    def _on_save_profile(self):
        if self._busy:
            return
        suggested = ""
        current = self.profile_combo.currentData()
        if current:
            suggested = current
        name, ok = QInputDialog.getText(self, "Save EQ profile", "Name this custom tuning:", text=suggested)
        if not ok:
            return
        name = name.strip()
        if not name:
            QMessageBox.warning(self, "Save EQ profile", "Please enter a profile name.")
            return
        if len(name) > 40:
            QMessageBox.warning(self, "Save EQ profile", "Please use 40 characters or fewer.")
            return
        existing = any(item["name"].lower() == name.lower() for item in self.profiles)
        if existing:
            answer = QMessageBox.question(
                self,
                "Save EQ profile",
                f"A profile named “{name}” already exists. Replace it?",
                QMessageBox.StandardButton.Yes | QMessageBox.StandardButton.No,
                QMessageBox.StandardButton.No,
            )
            if answer != QMessageBox.StandardButton.Yes:
                return
        self.save_profile_requested.emit(name, self.sliders.values())

    def _on_load_profile(self):
        if self._busy:
            return
        name = self.profile_combo.currentData()
        if not name:
            return
        item = next((p for p in self.profiles if p["name"] == name), None)
        if item is None:
            return
        self.profile_apply_requested.emit(name, list(item["gains"]))

    def _on_delete_profile(self):
        if self._busy:
            return
        name = self.profile_combo.currentData()
        if not name:
            return
        answer = QMessageBox.question(
            self,
            "Delete EQ profile",
            f"Delete the saved profile “{name}”?",
            QMessageBox.StandardButton.Yes | QMessageBox.StandardButton.No,
            QMessageBox.StandardButton.No,
        )
        if answer == QMessageBox.StandardButton.Yes:
            self.delete_profile_requested.emit(name)
