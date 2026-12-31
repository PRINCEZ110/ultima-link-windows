from PySide6.QtCore import Qt
from PySide6.QtWidgets import (
    QFrame,
    QHBoxLayout,
    QLabel,
    QScrollArea,
    QVBoxLayout,
    QWidget,
)

from .widgets import glyph_label, make_label

SHORT_FUNCTIONS = {
    0: "None",
    3: "Previous",
    4: "Next",
    5: "Play/Pause",
    6: "Answer",
    7: "End call",
    8: "Call back",
    9: "Volume up",
    10: "Volume down",
    11: "Take photo",
    255: "ANC switch",
}

ANC_MODE_LABELS = {0: "Off", 1: "Noise reduction", 2: "Transparency"}
FIND_WAYS = {"both": 0, "left": 1, "right": 2}
FIND_WAY_NAMES = {0: "both earbuds", 1: "the left earbud", 2: "the right earbud"}


def short_function(value):
    return SHORT_FUNCTIONS.get(value, f"Function {value}")


def keys_summary(keys):
    mapping = {(key, action): fn for key, action, fn in (keys or [])}
    left = mapping.get((1, 3))
    right = mapping.get((2, 3))
    if left is None and right is None:
        return "No hold actions assigned"
    left_text = short_function(left) if left is not None else "—"
    right_text = short_function(right) if right is not None else "—"
    return f"L: {left_text}  •  R: {right_text}"


def anc_subtitle(voice):
    mode = (voice or {}).get("mode")
    return ANC_MODE_LABELS.get(mode, "Not available")


def apply_badge_style(label, tone="neutral"):
    if tone in ("accent", "error"):
        label.setStyleSheet(
            "color: #B93831; background: #FDECEA; border-radius: 10px; padding: 5px 12px; font-size: 11px; font-weight: 600;"
        )
    elif tone == "warn":
        label.setStyleSheet(
            "color: #92400E; background: #FEF3C7; border-radius: 10px; padding: 5px 12px; font-size: 11px; font-weight: 600;"
        )
    else:
        label.setStyleSheet(
            "color: #4B5563; background: #F1F3F6; border-radius: 10px; padding: 5px 12px; font-size: 11px; font-weight: 600;"
        )


def page_header(title, subtitle, right_widget=None):
    wrapper = QWidget()
    layout = QHBoxLayout(wrapper)
    layout.setContentsMargins(0, 0, 0, 0)
    layout.setSpacing(14)
    text_box = QVBoxLayout()
    text_box.setContentsMargins(0, 0, 0, 0)
    text_box.setSpacing(4)
    text_box.addWidget(make_label(title, "PageTitle"))
    text_box.addWidget(make_label(subtitle, "PageSubtitle", wrap=True))
    layout.addLayout(text_box, 1)
    if right_widget is not None:
        layout.addWidget(right_widget, 0, Qt.AlignmentFlag.AlignTop)
    return wrapper


def header_chip(code, text):
    widget = QWidget()
    layout = QHBoxLayout(widget)
    layout.setContentsMargins(0, 0, 0, 0)
    layout.setSpacing(6)
    layout.addWidget(glyph_label(code, 15, "#6B7280"))
    layout.addWidget(make_label(text, color="#4B5563", px=13, weight=600))
    layout.addStretch(1)
    return widget


def hline_widget():
    line = QFrame()
    line.setFixedHeight(1)
    line.setStyleSheet("background: #E5E8ED; border: none;")
    return line


class ScrollPage(QWidget):
    def __init__(self, parent=None):
        super().__init__(parent)
        self.setObjectName("ScrollPage")
        outer = QVBoxLayout(self)
        outer.setContentsMargins(0, 0, 0, 0)
        outer.setSpacing(0)
        self.scroll = QScrollArea()
        self.scroll.setFrameShape(QFrame.Shape.NoFrame)
        self.scroll.setWidgetResizable(True)
        self.scroll.setHorizontalScrollBarPolicy(Qt.ScrollBarPolicy.ScrollBarAlwaysOff)
        self.scroll.setStyleSheet("QScrollArea { background: transparent; border: none; }")
        self.scroll.viewport().setObjectName("PageViewport")
        self.scroll.viewport().setStyleSheet("QWidget#PageViewport { background: transparent; }")
        self.body = QWidget()
        self.body.setObjectName("PageBody")
        self.body.setAttribute(Qt.WidgetAttribute.WA_StyledBackground, True)
        self.body.setStyleSheet("QWidget#PageBody { background: transparent; }")
        self.scroll.setWidget(self.body)
        self.vbox = QVBoxLayout(self.body)
        self.vbox.setContentsMargins(28, 16, 28, 16)
        self.vbox.setSpacing(12)
        outer.addWidget(self.scroll)
        self.vbox.addStretch(1)
