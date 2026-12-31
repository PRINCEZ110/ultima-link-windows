from PySide6.QtCore import Qt, Signal
from PySide6.QtWidgets import (
    QComboBox,
    QFrame,
    QGridLayout,
    QHBoxLayout,
    QLabel,
    QPushButton,
    QSizePolicy,
    QVBoxLayout,
)

from jieli_ble import KEY_FUNCTIONS, function_label

from .page_common import ScrollPage, apply_badge_style, header_chip, hline_widget, page_header
from .widgets import circular_icon, make_label


class KeySettingsPage(ScrollPage):
    apply_requested = Signal(list)

    ACTION_NAMES = {1: "Single tap", 2: "Double tap", 3: "Long press", 4: "Triple tap"}
    BASE_FUNCTIONS = [0, 3, 4, 5, 6, 7, 8, 9, 10, 11, 255]

    def __init__(self, parent=None):
        super().__init__(parent)
        self._connected = False
        self._busy = False
        self._loading = False
        self._dirty = False
        self._device_keys = {}
        self._device_adv = None
        self._combos = {}

        self.badge = QLabel("All changes saved")
        self.badge.setAlignment(Qt.AlignmentFlag.AlignCenter)
        apply_badge_style(self.badge, "neutral")
        self.vbox.addWidget(
            page_header(
                "Key Settings",
                "Choose what single, double, long and triple taps do on each earbud.",
                self.badge,
            )
        )

        card = QFrame()
        card.setObjectName("Card")
        card_layout = QVBoxLayout(card)
        card_layout.setContentsMargins(24, 18, 24, 18)
        card_layout.setSpacing(14)
        grid = QGridLayout()
        grid.setContentsMargins(0, 0, 0, 0)
        grid.setHorizontalSpacing(16)
        grid.setVerticalSpacing(10)
        grid.addWidget(make_label("Gesture", "Small", weight=600), 0, 0)
        grid.addWidget(header_chip("E7F6", "Left earbud"), 0, 1)
        grid.addWidget(header_chip("E7F6", "Right earbud"), 0, 2)
        grid.setColumnMinimumWidth(0, 140)
        grid.setColumnStretch(1, 1)
        grid.setColumnStretch(2, 1)
        for row_index, action in enumerate((1, 2, 3, 4), start=1):
            gesture = make_label(self.ACTION_NAMES[action], color="#111827", px=14, weight=600)
            grid.addWidget(gesture, row_index, 0, Qt.AlignmentFlag.AlignVCenter)
            for col_index, key_num in ((1, 1), (2, 2)):
                combo = QComboBox()
                combo.setSizePolicy(QSizePolicy.Policy.Expanding, QSizePolicy.Policy.Fixed)
                combo.setMinimumWidth(220)
                combo.setCursor(Qt.CursorShape.PointingHandCursor)
                combo.currentIndexChanged.connect(self._on_combo_changed)
                grid.addWidget(combo, row_index, col_index)
                self._combos[(key_num, action)] = combo
        card_layout.addLayout(grid)
        card_layout.addWidget(hline_widget())
        footer = QHBoxLayout()
        footer.setContentsMargins(0, 0, 0, 0)
        footer.setSpacing(10)
        footer.addWidget(
            make_label("Assignments are stored on the earbuds and stay after you disconnect.", "Small")
        )
        footer.addStretch(1)
        self.reset_btn = QPushButton("Reset")
        self.reset_btn.setObjectName("Secondary")
        self.reset_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.reset_btn.clicked.connect(self._reset)
        self.apply_btn = QPushButton("Apply Changes")
        self.apply_btn.setObjectName("Primary")
        self.apply_btn.setCursor(Qt.CursorShape.PointingHandCursor)
        self.apply_btn.clicked.connect(self._apply)
        footer.addWidget(self.reset_btn)
        footer.addWidget(self.apply_btn)
        card_layout.addLayout(footer)
        self.vbox.addWidget(card)

        notes = QFrame()
        notes.setObjectName("SoftCard")
        notes_layout = QHBoxLayout(notes)
        notes_layout.setContentsMargins(16, 12, 16, 12)
        notes_layout.setSpacing(12)
        notes_layout.addWidget(circular_icon("E9CE", 34, 16, "#EEF0F3", "#4B5563"), 0, Qt.AlignmentFlag.AlignTop)
        notes_text = QVBoxLayout()
        notes_text.setContentsMargins(0, 0, 0, 0)
        notes_text.setSpacing(2)
        notes_text.addWidget(make_label("About touch controls", color="#111827", px=14, weight=600))
        notes_text.addWidget(
            make_label(
                "Some actions depend on the earbuds’ firmware. Unrecognised functions are kept and shown by their device function number, so you never overwrite a setting you cannot see here.",
                "Small",
                wrap=True,
            )
        )
        notes_layout.addLayout(notes_text, 1)
        self.vbox.addWidget(notes)

        for combo in self._combos.values():
            combo.blockSignals(True)
            for fn in self.BASE_FUNCTIONS:
                combo.addItem(function_label(fn), fn)
            combo.blockSignals(False)
        self._update_controls()

    def _set_badge(self, text, tone):
        self.badge.setText(text)
        apply_badge_style(self.badge, tone)

    def _populate_combos(self):
        extras = sorted({fn for fn in self._device_keys.values() if fn not in KEY_FUNCTIONS})
        self._loading = True
        for (key_num, action), combo in self._combos.items():
            combo.blockSignals(True)
            combo.clear()
            for fn in self.BASE_FUNCTIONS + extras:
                combo.addItem(function_label(fn), fn)
            present = (key_num, action) in self._device_keys
            if present:
                value = self._device_keys[(key_num, action)]
                index = combo.findData(value)
                if index >= 0:
                    combo.setCurrentIndex(index)
            else:
                combo.setCurrentIndex(0)
            combo.setEnabled(self._connected and present and not self._busy)
            combo.blockSignals(False)
        self._loading = False
        self._dirty = False

    def _is_dirty(self):
        for key, combo in self._combos.items():
            if key not in self._device_keys:
                continue
            if combo.currentData() != self._device_keys[key]:
                return True
        return False

    def load_from_adv(self, adv, force=False):
        if not adv:
            return
        self._device_adv = adv
        self._device_keys = {(k, a): fn for k, a, fn in (adv.get("keys") or [])}
        if self._dirty and not force:
            return
        self._populate_combos()
        self._update_controls()

    def _update_controls(self):
        for key, combo in self._combos.items():
            combo.setEnabled(self._connected and not self._busy and key in self._device_keys)
            combo.setCursor(
                Qt.CursorShape.PointingHandCursor if combo.isEnabled() else Qt.CursorShape.ArrowCursor
            )
        self.reset_btn.setEnabled(self._connected and not self._busy and self._dirty)
        self.apply_btn.setEnabled(self._connected and not self._busy and self._dirty)
        if not self._busy:
            if self._dirty:
                text = "Unsaved changes" if self._connected else "Unsaved changes — connect to apply"
                self._set_badge(text, "warn")
            elif not self._connected:
                self._set_badge("Connect your earbuds to edit key settings", "neutral")
            else:
                self._set_badge("All changes saved", "neutral")

    def set_connected(self, connected):
        self._connected = bool(connected)
        self._update_controls()

    def clear_device(self):
        self._device_keys = {}
        self._device_adv = None
        self._dirty = False
        self._loading = True
        for combo in self._combos.values():
            combo.blockSignals(True)
            combo.clear()
            for fn in self.BASE_FUNCTIONS:
                combo.addItem(function_label(fn), fn)
            combo.setCurrentIndex(0)
            combo.blockSignals(False)
        self._loading = False
        self._update_controls()

    def set_busy(self, busy, message=None):
        self._busy = bool(busy)
        if self._busy:
            for combo in self._combos.values():
                combo.setEnabled(False)
            self.reset_btn.setEnabled(False)
            self.apply_btn.setEnabled(False)
            self._set_badge(message or "Saving…", "neutral")
        else:
            self._update_controls()

    def _on_combo_changed(self, *_):
        if self._loading or self._busy:
            return
        self._dirty = self._is_dirty()
        self._update_controls()

    def _reset(self):
        if self._busy:
            return
        self._populate_combos()
        self._update_controls()

    def _apply(self):
        if self._busy:
            return
        changes = []
        for (key_num, action), combo in self._combos.items():
            if (key_num, action) not in self._device_keys:
                continue
            value = combo.currentData()
            if value != self._device_keys[(key_num, action)]:
                changes.append((key_num, action, int(value)))
        if changes:
            self.apply_requested.emit(changes)
