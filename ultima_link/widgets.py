from datetime import datetime

from PySide6.QtCore import (
    Property,
    QAbstractAnimation,
    QEasingCurve,
    QPointF,
    QPropertyAnimation,
    QRectF,
    QSize,
    Qt,
    QTimer,
    Signal,
)
from PySide6.QtGui import (
    QColor,
    QFont,
    QFontMetrics,
    QIcon,
    QLinearGradient,
    QPainter,
    QPainterPath,
    QPen,
    QPixmap,
    QRadialGradient,
)
from PySide6.QtWidgets import (
    QAbstractButton,
    QFrame,
    QGraphicsOpacityEffect,
    QHBoxLayout,
    QLabel,
    QPushButton,
    QSizePolicy,
    QSlider,
    QVBoxLayout,
    QWidget,
)

from .assets import asset_path
from .style import ACCENT, BORDER, GREEN, MUTED, SUBTLE, TEXT, format_last_seen

MDL2 = "Segoe MDL2 Assets"


def glyph_char(code):
    return chr(int(code, 16))


def glyph_label(code, size=18, color=TEXT, width=None, height=None):
    label = QLabel(glyph_char(code))
    label.setAlignment(Qt.AlignmentFlag.AlignCenter)
    label.setStyleSheet(
        f'font-family: "{MDL2}"; font-size: {size}px; color: {color}; background: transparent; border: none;'
    )
    if width is not None:
        label.setFixedWidth(width)
    if height is not None:
        label.setFixedHeight(height)
    return label


def make_label(text="", role=None, color=None, px=None, weight=None, wrap=False, align=None):
    label = QLabel(text)
    if role:
        label.setObjectName(role)
    styles = []
    if color:
        styles.append(f"color: {color};")
    if px:
        styles.append(f"font-size: {px}px;")
    if weight:
        styles.append(f"font-weight: {weight};")
    if styles:
        label.setStyleSheet(" ".join(styles) + " background: transparent;")
    label.setWordWrap(wrap)
    if align is not None:
        label.setAlignment(align)
    return label


def hline():
    line = QFrame()
    line.setFixedHeight(1)
    line.setStyleSheet(f"background: {BORDER}; border: none;")
    return line


def circular_icon(code, size=38, icon_size=18, bg="#F3F4F6", color="#374151"):
    label = QLabel(glyph_char(code))
    label.setAlignment(Qt.AlignmentFlag.AlignCenter)
    label.setFixedSize(size, size)
    label.setStyleSheet(
        f'font-family: "{MDL2}"; font-size: {icon_size}px; color: {color}; '
        f"background: {bg}; border-radius: {size // 2}px; border: none;"
    )
    return label


class ClickableCard(QFrame):
    clicked = Signal()

    def __init__(self, parent=None, object_name="Card"):
        super().__init__(parent)
        self.setObjectName(object_name)
        self.setProperty("clickable", True)
        self.setCursor(Qt.CursorShape.PointingHandCursor)

    def mouseReleaseEvent(self, event):
        if event.button() == Qt.MouseButton.LeftButton and self.rect().contains(event.position().toPoint()):
            self.clicked.emit()
        super().mouseReleaseEvent(event)


class ActionRow(QFrame):
    clicked = Signal()

    def __init__(self, code, title, subtitle="", parent=None):
        super().__init__(parent)
        self.setObjectName("ActionRow")
        self.setProperty("clickable", True)
        self.setAttribute(Qt.WidgetAttribute.WA_StyledBackground, True)
        self.setCursor(Qt.CursorShape.PointingHandCursor)
        self.setMinimumHeight(60)
        layout = QHBoxLayout(self)
        layout.setContentsMargins(10, 5, 8, 5)
        layout.setSpacing(12)
        layout.addWidget(circular_icon(code, 36, 17, "#F3F4F6", "#374151"))
        text_box = QVBoxLayout()
        text_box.setContentsMargins(0, 0, 0, 0)
        text_box.setSpacing(1)
        self.title_label = make_label(title, color=TEXT, px=14, weight=600)
        self.subtitle_label = make_label(subtitle, color=MUTED, px=11)
        self.subtitle_label.setVisible(bool(subtitle))
        text_box.addWidget(self.title_label)
        text_box.addWidget(self.subtitle_label)
        layout.addLayout(text_box, 1)
        self.chevron = glyph_label("E76C", 13, SUBTLE)
        layout.addWidget(self.chevron)

    def set_subtitle(self, text):
        self.subtitle_label.setText(text or "")
        self.subtitle_label.setVisible(bool(text))

    def mouseReleaseEvent(self, event):
        if event.button() == Qt.MouseButton.LeftButton and self.rect().contains(event.position().toPoint()):
            self.clicked.emit()
        super().mouseReleaseEvent(event)


class ImageCard(QWidget):
    def __init__(self, image_path=None, radius=16, parent=None):
        super().__init__(parent)
        self._pixmap = QPixmap(image_path) if image_path else QPixmap()
        self._radius = radius
        self.setAttribute(Qt.WidgetAttribute.WA_TranslucentBackground, True)
        self.setSizePolicy(QSizePolicy.Policy.Expanding, QSizePolicy.Policy.Fixed)

    def set_image(self, image_path):
        self._pixmap = QPixmap(image_path)
        self.update()

    def paintEvent(self, event):
        painter = QPainter(self)
        painter.setRenderHint(QPainter.RenderHint.Antialiasing)
        painter.setRenderHint(QPainter.RenderHint.SmoothPixmapTransform)
        rect = QRectF(self.rect())
        path = QPainterPath()
        path.addRoundedRect(rect, self._radius, self._radius)
        painter.setClipPath(path)
        painter.fillRect(rect, QColor("#24402F"))
        if not self._pixmap.isNull():
            source_size = self._pixmap.size()
            target_w = max(1, self.width())
            target_h = max(1, self.height())
            scale = max(target_w / max(1, source_size.width()), target_h / max(1, source_size.height()))
            scaled_w = source_size.width() * scale
            scaled_h = source_size.height() * scale
            scaled = self._pixmap.scaled(
                int(round(scaled_w)),
                int(round(scaled_h)),
                Qt.AspectRatioMode.IgnoreAspectRatio,
                Qt.TransformationMode.SmoothTransformation,
            )
            dx = (scaled.width() - target_w) // 2
            dy = (scaled.height() - target_h) // 2
            painter.drawPixmap(0, 0, scaled, dx, dy, target_w, target_h)


class ToggleSwitch(QAbstractButton):
    def __init__(self, checked=False, parent=None):
        super().__init__(parent)
        self.setCheckable(True)
        self.setChecked(checked)
        self.setFixedSize(46, 26)
        self.setCursor(Qt.CursorShape.PointingHandCursor)
        self._offset = 1.0 if checked else 0.0
        self._anim = QPropertyAnimation(self, b"offset", self)
        self._anim.setDuration(140)
        self._anim.setEasingCurve(QEasingCurve.Type.OutCubic)
        self.toggled.connect(self._animate)

    def _get_offset(self):
        return self._offset

    def _set_offset(self, value):
        self._offset = float(value)
        self.update()

    offset = Property(float, _get_offset, _set_offset)

    def _animate(self, checked):
        self._anim.stop()
        self._anim.setStartValue(self._offset)
        self._anim.setEndValue(1.0 if checked else 0.0)
        self._anim.start()

    def set_checked_silent(self, checked):
        checked = bool(checked)
        self.blockSignals(True)
        self.setChecked(checked)
        self.blockSignals(False)
        self._anim.stop()
        self._offset = 1.0 if checked else 0.0
        self.update()

    def paintEvent(self, event):
        painter = QPainter(self)
        painter.setRenderHint(QPainter.RenderHint.Antialiasing)
        rect = QRectF(0.5, 0.5, self.width() - 1, self.height() - 1)
        off_color = QColor("#CDD2DA") if self.isEnabled() else QColor("#E5E7EB")
        on_color = QColor("#1F2937") if self.isEnabled() else QColor("#9CA3AF")
        t = max(0.0, min(1.0, self._offset))
        red = round(off_color.red() + (on_color.red() - off_color.red()) * t)
        green = round(off_color.green() + (on_color.green() - off_color.green()) * t)
        blue = round(off_color.blue() + (on_color.blue() - off_color.blue()) * t)
        painter.setPen(Qt.PenStyle.NoPen)
        painter.setBrush(QColor(red, green, blue))
        painter.drawRoundedRect(rect, rect.height() / 2, rect.height() / 2)
        diameter = 20
        x = 3 + (self.width() - diameter - 6) * t
        y = (self.height() - diameter) / 2
        painter.setBrush(QColor("#FFFFFF"))
        painter.drawEllipse(QRectF(x, y, diameter, diameter))


class BatteryPill(QWidget):
    def __init__(self, label="L", parent=None):
        super().__init__(parent)
        self._label = label
        self._pct = None
        self._charging = False
        self._stale = False
        self._text = f"{label} --%"
        self._font = QFont("Segoe UI")
        self._font.setPixelSize(12)
        self._font.setWeight(QFont.Weight.DemiBold)
        self.setFixedHeight(20)
        self.setSizePolicy(QSizePolicy.Policy.Fixed, QSizePolicy.Policy.Fixed)

    def set_battery(self, label, pct, charging=False, stale=False):
        self._label = label
        self._pct = max(0, min(100, int(pct))) if pct is not None else None
        self._charging = bool(charging)
        self._stale = bool(stale) and self._pct is not None
        self._text = f"{label} {self._pct}%" if self._pct is not None else f"{label} --%"
        if self._pct is None:
            self.setToolTip(f"{label} battery: not available")
        elif self._stale:
            self.setToolTip(f"{label} battery: {self._pct}% (last known; not currently reported)")
        else:
            charge = "Charging" if self._charging else "Not charging"
            self.setToolTip(f"{label} battery: {self._pct}% ({charge})")
        self.setFixedWidth(self.sizeHint().width())
        self.update()

    def sizeHint(self):
        metrics = QFontMetrics(self._font)
        return QSize(22 + metrics.horizontalAdvance(self._text) + 4, 20)

    def paintEvent(self, event):
        painter = QPainter(self)
        painter.setRenderHint(QPainter.RenderHint.Antialiasing)
        outline = QColor("#6B7280")
        body = QRectF(1.0, 5.0, 15.0, 10.5)
        painter.setPen(QPen(outline, 1.3))
        painter.setBrush(Qt.BrushStyle.NoBrush)
        painter.drawRoundedRect(body, 2.2, 2.2)
        painter.setPen(Qt.PenStyle.NoPen)
        painter.setBrush(outline)
        painter.drawRoundedRect(QRectF(16.2, 8.2, 2.2, 4.2), 1.0, 1.0)
        if self._pct is not None and self._pct > 0:
            inner_w = max(1.5, 11.5 * (self._pct / 100.0))
            if self._charging:
                fill = QColor("#D97706")
            elif self._pct <= 20:
                fill = QColor("#D6453D")
            else:
                fill = QColor("#3F7D5B")
            painter.setBrush(fill)
            painter.drawRoundedRect(QRectF(2.8, 6.8, inner_w, 6.9), 1.0, 1.0)
        painter.setFont(self._font)
        painter.setPen(QColor("#374151"))
        painter.drawText(QRectF(22, 0, self.width() - 22, self.height()), Qt.AlignmentFlag.AlignVCenter | Qt.AlignmentFlag.AlignLeft, self._text)


class BatteryStat(QWidget):
    def __init__(self, short_label, title, parent=None):
        super().__init__(parent)
        self._short = short_label
        self._title = title
        self._pct = None
        self._charging = False
        self._stale = False
        self.setFixedSize(96, 80)
        self.setToolTip(f"{title} earbud battery: not available")

    def set_battery(self, pct, charging=False, stale=False):
        self._pct = max(0, min(100, int(pct))) if pct is not None else None
        self._charging = bool(charging)
        self._stale = bool(stale) and self._pct is not None
        if self._pct is None:
            self.setToolTip(f"{self._title} battery: not available")
        elif self._stale:
            self.setToolTip(f"{self._title} battery: {self._pct}% (last known; not currently reported)")
        else:
            state = "Charging" if self._charging else "Not charging"
            self.setToolTip(f"{self._title} battery: {self._pct}% ({state})")
        self.update()

    def paintEvent(self, event):
        painter = QPainter(self)
        painter.setRenderHint(QPainter.RenderHint.Antialiasing)
        cx = self.width() / 2
        circle = QRectF(cx - 21, 2, 42, 42)
        painter.setPen(Qt.PenStyle.NoPen)
        painter.setBrush(QColor("#ECEEF2"))
        painter.drawEllipse(circle)
        font = QFont("Segoe UI")
        font.setPixelSize(13)
        font.setWeight(QFont.Weight.DemiBold)
        painter.setFont(font)
        painter.setPen(QColor("#374151"))
        painter.drawText(circle, Qt.AlignmentFlag.AlignCenter, self._short)
        if self._charging:
            painter.setPen(Qt.PenStyle.NoPen)
            painter.setBrush(QColor("#D97706"))
            painter.drawEllipse(QRectF(cx + 11, 0, 15, 15))
            bolt_font = QFont(MDL2)
            bolt_font.setPixelSize(9)
            painter.setFont(bolt_font)
            painter.setPen(QColor("#FFFFFF"))
            painter.drawText(QRectF(cx + 11, 0, 15, 15), Qt.AlignmentFlag.AlignCenter, glyph_char("E945"))
        value_font = QFont("Segoe UI")
        value_font.setPixelSize(13)
        value_font.setWeight(QFont.Weight.Bold)
        painter.setFont(value_font)
        painter.setPen(QColor(TEXT))
        text = f"{self._pct}%" if self._pct is not None else "—"
        painter.drawText(QRectF(0, 50, self.width(), 24), Qt.AlignmentFlag.AlignCenter, text)


class ModeButton(QWidget):
    clicked = Signal(int)

    def __init__(self, text, mode, icon_kind, parent=None):
        super().__init__(parent)
        self._text = text
        self._mode = mode
        self._icon_kind = icon_kind
        self._active = False
        self._hover = False
        self._enabled = True
        self.setFixedSize(176, 90)
        self.setCursor(Qt.CursorShape.PointingHandCursor)
        self.setToolTip(text)

    @property
    def mode(self):
        return self._mode

    def set_active(self, active):
        active = bool(active)
        if active != self._active:
            self._active = active
            self.update()

    def set_enabled_state(self, enabled):
        enabled = bool(enabled)
        if enabled != self._enabled:
            self._enabled = enabled
            self.setCursor(Qt.CursorShape.PointingHandCursor if enabled else Qt.CursorShape.ArrowCursor)
            self.update()

    def enterEvent(self, event):
        self._hover = True
        self.update()
        super().enterEvent(event)

    def leaveEvent(self, event):
        self._hover = False
        self.update()
        super().leaveEvent(event)

    def mouseReleaseEvent(self, event):
        if self._enabled and event.button() == Qt.MouseButton.LeftButton and self.rect().contains(event.position().toPoint()):
            self.clicked.emit(self._mode)
        super().mouseReleaseEvent(event)

    def _draw_icon(self, painter, cx, cy, color):
        pen = QPen(color, 3.0)
        pen.setCapStyle(Qt.PenCapStyle.RoundCap)
        pen.setJoinStyle(Qt.PenJoinStyle.RoundJoin)
        painter.setPen(pen)
        painter.setBrush(Qt.BrushStyle.NoBrush)
        if self._icon_kind == "anc":
            bars = [(-12, 10), (-6, 20), (0, 28), (6, 18), (12, 8)]
            for dx, height in bars:
                painter.drawLine(QPointF(cx + dx, cy - height / 2), QPointF(cx + dx, cy + height / 2))
        elif self._icon_kind == "off":
            radius = 9.5
            arc_rect = QRectF(cx - radius, cy - radius, radius * 2, radius * 2)
            painter.drawArc(arc_rect, 120 * 16, -300 * 16)
            painter.drawLine(QPointF(cx, cy - radius - 2), QPointF(cx, cy - 1))
        else:
            for dy, length, bend in ((-7, 10, 2.6), (0, 12, 3.0), (7, 9, 2.2)):
                path = QPainterPath()
                path.moveTo(cx - length, cy + dy)
                path.cubicTo(
                    cx - length * 0.35, cy + dy - bend,
                    cx + length * 0.15, cy + dy + bend,
                    cx + length, cy + dy,
                )
                painter.drawPath(path)

    def paintEvent(self, event):
        painter = QPainter(self)
        painter.setRenderHint(QPainter.RenderHint.Antialiasing)
        cx = self.width() / 2
        cy = 30.0
        radius = 24.0
        circle = QRectF(cx - radius, cy - radius, radius * 2, radius * 2)
        if self._active:
            painter.setBrush(QColor("#FFFFFF"))
            painter.setPen(QPen(QColor("#DE5B52"), 1.8))
        elif self._hover and self._enabled:
            painter.setBrush(QColor("#E8EBEF"))
            painter.setPen(Qt.PenStyle.NoPen)
        else:
            painter.setBrush(QColor("#EEF0F3"))
            painter.setPen(Qt.PenStyle.NoPen)
        painter.drawEllipse(circle)
        if self._active:
            icon_color = QColor(ACCENT)
        elif self._enabled:
            icon_color = QColor("#363D49")
        else:
            icon_color = QColor("#A3AAB5")
        self._draw_icon(painter, cx, cy, icon_color)
        font = QFont("Segoe UI")
        font.setPixelSize(13)
        font.setWeight(QFont.Weight.DemiBold if self._active else QFont.Weight.Medium)
        painter.setFont(font)
        if self._active:
            painter.setPen(QColor(TEXT))
        elif self._enabled:
            painter.setPen(QColor("#374151"))
        else:
            painter.setPen(QColor("#9CA3AF"))
        painter.drawText(QRectF(0, 62, self.width(), 24), Qt.AlignmentFlag.AlignHCenter | Qt.AlignmentFlag.AlignTop, self._text)


class NoiseModeRow(QWidget):
    modeClicked = Signal(int)

    def __init__(self, parent=None):
        super().__init__(parent)
        self.setFixedHeight(90)
        layout = QHBoxLayout(self)
        layout.setContentsMargins(0, 0, 0, 0)
        layout.setSpacing(14)
        layout.addStretch(1)
        self.anc_button = ModeButton("Noise reduction", 1, "anc")
        self.off_button = ModeButton("Off", 0, "off")
        self.trans_button = ModeButton("Transparent", 2, "transparent")
        self.buttons = [self.anc_button, self.off_button, self.trans_button]
        for button in self.buttons:
            layout.addWidget(button)
            button.clicked.connect(self.modeClicked.emit)
        layout.addStretch(1)
        self._enabled = True

    def paintEvent(self, event):
        painter = QPainter(self)
        painter.setRenderHint(QPainter.RenderHint.Antialiasing)
        if not self.buttons:
            return
        first = self.buttons[0]
        last = self.buttons[-1]
        y = first.geometry().top() + 30
        x1 = first.geometry().center().x()
        x2 = last.geometry().center().x()
        if x2 > x1:
            painter.setPen(QPen(QColor("#E3E6EB"), 1.4))
            painter.drawLine(QPointF(x1, y), QPointF(x2, y))

    def set_mode(self, mode):
        for button in self.buttons:
            button.set_active(button.mode == mode)

    def set_enabled_state(self, enabled, supported_modes=None):
        self._enabled = bool(enabled)
        supported = set(supported_modes or [0, 1, 2])
        for button in self.buttons:
            button.set_enabled_state(self._enabled and button.mode in supported)

    def active_mode(self):
        for button in self.buttons:
            if button._active:
                return button.mode
        return None


class CurvePreview(QWidget):
    def __init__(self, gains=None, parent=None):
        super().__init__(parent)
        self._gains = list(gains or [0] * 10)
        self._active = False
        self.setMinimumHeight(44)
        self.setSizePolicy(QSizePolicy.Policy.Expanding, QSizePolicy.Policy.Fixed)

    def set_gains(self, gains):
        self._gains = list(gains or [0] * 10)
        self.update()

    def set_active(self, active):
        self._active = bool(active)
        self.update()

    def paintEvent(self, event):
        painter = QPainter(self)
        painter.setRenderHint(QPainter.RenderHint.Antialiasing)
        w = float(self.width())
        h = float(self.height())
        if w < 10 or h < 10:
            return
        left, right, top, bottom = 5.0, w - 5.0, 4.0, h - 4.0
        mid_y = (top + bottom) / 2
        painter.setPen(QPen(QColor("#E8EAEE"), 1.0, Qt.PenStyle.DotLine))
        painter.drawLine(QPointF(left, mid_y), QPointF(right, mid_y))
        gains = self._gains if len(self._gains) >= 2 else [0, 0]
        n = len(gains)
        points = []
        for i, gain in enumerate(gains):
            x = left + (right - left) * i / (n - 1)
            y = bottom - ((max(-12, min(12, gain)) + 12) / 24.0) * (bottom - top)
            points.append(QPointF(x, y))
        path = QPainterPath()
        path.moveTo(points[0])
        for i in range(1, len(points)):
            prev = points[i - 1]
            cur = points[i]
            mid_x = (prev.x() + cur.x()) / 2
            path.cubicTo(QPointF(mid_x, prev.y()), QPointF(mid_x, cur.y()), cur)
        color = QColor(ACCENT) if self._active else QColor("#64748B")
        painter.setPen(QPen(color, 2.0, Qt.PenStyle.SolidLine, Qt.PenCapStyle.RoundCap, Qt.PenJoinStyle.RoundJoin))
        painter.setBrush(Qt.BrushStyle.NoBrush)
        painter.drawPath(path)
        painter.setPen(Qt.PenStyle.NoPen)
        painter.setBrush(color)
        for point in (points[0], points[-1]):
            painter.drawEllipse(point, 2.2, 2.2)


class EqPresetCard(ClickableCard):
    def __init__(self, card_name, caption, gains, parent=None):
        super().__init__(parent)
        self.card_name = card_name
        self._active = False
        self._enabled = True
        self.setMinimumWidth(102)
        self.setMaximumWidth(150)
        self.setFixedHeight(114)
        self.setSizePolicy(QSizePolicy.Policy.Expanding, QSizePolicy.Policy.Fixed)
        layout = QVBoxLayout(self)
        layout.setContentsMargins(6, 8, 6, 8)
        layout.setSpacing(5)
        self.title_label = make_label(card_name, color=TEXT, px=13, weight=600, align=Qt.AlignmentFlag.AlignHCenter)
        self.curve = CurvePreview(gains)
        self.curve.setFixedHeight(38)
        self.caption_label = make_label(
            caption, color=MUTED, px=11, align=Qt.AlignmentFlag.AlignHCenter, wrap=True
        )
        layout.addWidget(self.title_label)
        layout.addWidget(self.curve)
        layout.addWidget(self.caption_label)
        layout.addStretch(1)
        self._apply_style()

    def set_active(self, active):
        self._active = bool(active)
        self.curve.set_active(self._active)
        self._apply_style()

    def set_gains(self, gains):
        self.curve.set_gains(gains)

    def setEnabled(self, enabled):
        super().setEnabled(bool(enabled))
        self._enabled = bool(enabled)
        self._apply_style()

    def _apply_style(self):
        if not self._enabled:
            self.setStyleSheet(
                "QFrame#Card { background: #F9FAFB; border: 1px solid #EEF0F3; border-radius: 14px; }"
            )
            self.title_label.setStyleSheet("color: #A0A8B5; background: transparent;")
            self.caption_label.setStyleSheet("color: #B4BAC5; background: transparent;")
            self.setCursor(Qt.CursorShape.ArrowCursor)
        elif self._active:
            self.setStyleSheet(
                "QFrame#Card { background: #FFF9F8; border: 2px solid #D6453D; border-radius: 14px; }"
            )
            self.title_label.setStyleSheet("color: #B93831; background: transparent;")
            self.caption_label.setStyleSheet("color: #9A645F; background: transparent;")
            self.setCursor(Qt.CursorShape.PointingHandCursor)
        else:
            self.setStyleSheet(
                "QFrame#Card { background: #FFFFFF; border: 1px solid #E7E9EE; border-radius: 14px; }"
                "QFrame#Card:hover { border: 1px solid #EDB6B1; background: #FFFDFD; }"
            )
            self.title_label.setStyleSheet("color: #111827; background: transparent;")
            self.caption_label.setStyleSheet("color: #6B7280; background: transparent;")
            self.setCursor(Qt.CursorShape.PointingHandCursor)


class SliderColumn(QWidget):
    valueChanged = Signal()

    def __init__(self, freq_label, parent=None):
        super().__init__(parent)
        self.setFixedWidth(48)
        layout = QVBoxLayout(self)
        layout.setContentsMargins(0, 0, 0, 0)
        layout.setSpacing(3)
        self.value_label = make_label("0", color="#374151", px=12, weight=600, align=Qt.AlignmentFlag.AlignHCenter)
        self.value_label.setFixedHeight(18)
        self.slider = QSlider(Qt.Orientation.Vertical)
        self.slider.setRange(-12, 12)
        self.slider.setSingleStep(1)
        self.slider.setPageStep(2)
        self.slider.setValue(0)
        self.slider.setFixedSize(30, 110)
        self.slider.setCursor(Qt.CursorShape.PointingHandCursor)
        self.slider.setToolTip(f"{freq_label} Hz: 0 dB")
        self.freq_label = freq_label
        self.freq_widget = make_label(freq_label, color=MUTED, px=11, align=Qt.AlignmentFlag.AlignHCenter)
        self.freq_widget.setFixedHeight(16)
        layout.addWidget(self.value_label)
        layout.addWidget(self.slider, 0, Qt.AlignmentFlag.AlignHCenter)
        layout.addWidget(self.freq_widget)
        self.slider.valueChanged.connect(self._on_changed)

    def _on_changed(self, value):
        self.value_label.setText(f"+{value}" if value > 0 else str(value))
        self.slider.setToolTip(f"{self.freq_label} Hz: {value:+d} dB")
        self.valueChanged.emit()

    def value(self):
        return self.slider.value()

    def set_value_silent(self, value):
        value = max(-12, min(12, int(value)))
        self.slider.blockSignals(True)
        self.slider.setValue(value)
        self.slider.blockSignals(False)
        self.value_label.setText(f"+{value}" if value > 0 else str(value))
        self.slider.setToolTip(f"{self.freq_label} Hz: {value:+d} dB")


class SlidersRow(QWidget):
    valuesChanged = Signal()

    def __init__(self, freq_labels, parent=None):
        super().__init__(parent)
        self.setFixedHeight(160)
        layout = QHBoxLayout(self)
        layout.setContentsMargins(10, 6, 10, 4)
        layout.setSpacing(2)
        layout.addStretch(1)
        self.columns = []
        for freq in freq_labels:
            column = SliderColumn(freq)
            column.valueChanged.connect(self.valuesChanged.emit)
            layout.addWidget(column)
            self.columns.append(column)
        layout.addStretch(1)

    def values(self):
        return [column.value() for column in self.columns]

    def set_values(self, gains):
        for column, value in zip(self.columns, gains):
            column.set_value_silent(value)

    def set_enabled_state(self, enabled):
        for column in self.columns:
            column.slider.setEnabled(bool(enabled))

    def paintEvent(self, event):
        painter = QPainter(self)
        painter.setRenderHint(QPainter.RenderHint.Antialiasing)
        if not self.columns:
            return
        column = self.columns[0]
        center_y = column.y() + column.slider.y() + column.slider.height() / 2
        left = 18.0
        right = self.width() - 18.0
        painter.setPen(QPen(QColor("#E2E5EA"), 1.2))
        painter.drawLine(QPointF(left, center_y), QPointF(right, center_y))


class NavButton(QWidget):
    clicked = Signal()

    def __init__(self, code, text, parent=None):
        super().__init__(parent)
        self.setObjectName("NavButton")
        self.setAttribute(Qt.WidgetAttribute.WA_StyledBackground, True)
        self.setCursor(Qt.CursorShape.PointingHandCursor)
        self.setFixedSize(138, 62)
        layout = QVBoxLayout(self)
        layout.setContentsMargins(0, 7, 0, 5)
        layout.setSpacing(3)
        self.icon_label = QLabel(glyph_char(code))
        self.icon_label.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.text_label = QLabel(text)
        self.text_label.setAlignment(Qt.AlignmentFlag.AlignCenter)
        layout.addWidget(self.icon_label)
        layout.addWidget(self.text_label)
        self.set_active(False)

    def set_active(self, active):
        active = bool(active)
        color = ACCENT if active else "#6B7280"
        self.icon_label.setStyleSheet(
            f'font-family: "{MDL2}"; font-size: 20px; color: {color}; background: transparent; border: none;'
        )
        self.text_label.setStyleSheet(
            f"font-size: 12px; font-weight: {600 if active else 500}; color: {color}; background: transparent; border: none;"
        )

    def mouseReleaseEvent(self, event):
        if event.button() == Qt.MouseButton.LeftButton and self.rect().contains(event.position().toPoint()):
            self.clicked.emit()
        super().mouseReleaseEvent(event)


class BottomNav(QWidget):
    tab_clicked = Signal(int)

    def __init__(self, parent=None):
        super().__init__(parent)
        self.setObjectName("BottomNav")
        self.setAttribute(Qt.WidgetAttribute.WA_StyledBackground, True)
        self.setFixedHeight(82)
        layout = QHBoxLayout(self)
        layout.setContentsMargins(16, 6, 16, 6)
        layout.setSpacing(4)
        layout.addStretch(1)
        items = [
            ("E80F", "Home / Device"),
            ("E9E9", "Equalizer"),
            ("E815", "Key Settings"),
            ("E721", "Find"),
            ("E713", "Settings"),
        ]
        self.buttons = []
        for index, (code, text) in enumerate(items):
            button = NavButton(code, text)
            button.clicked.connect(lambda i=index: self.tab_clicked.emit(i))
            layout.addWidget(button)
            self.buttons.append(button)
        layout.addStretch(1)
        self.set_current(0)

    def set_current(self, index):
        for i, button in enumerate(self.buttons):
            button.set_active(i == index)


class TopBar(QWidget):
    tab_requested = Signal(int)
    back_requested = Signal()
    gear_clicked = Signal()
    bell_clicked = Signal()
    user_clicked = Signal()
    logo_clicked = Signal()

    def __init__(self, parent=None):
        super().__init__(parent)
        self.setObjectName("TopBar")
        self.setAttribute(Qt.WidgetAttribute.WA_StyledBackground, True)
        self.setFixedHeight(92)
        layout = QHBoxLayout(self)
        layout.setContentsMargins(28, 10, 24, 10)
        layout.setSpacing(12)

        self.logo_button = QPushButton()
        self.logo_button.setObjectName("LogoButton")
        self.logo_button.setIcon(QIcon(QPixmap(asset_path("logo_header.png"))))
        self.logo_button.setIconSize(QSize(153, 38))
        self.logo_button.setFixedSize(165, 46)
        self.logo_button.setCursor(Qt.CursorShape.PointingHandCursor)
        self.logo_button.setToolTip("Go to Home")
        self.logo_button.clicked.connect(self.logo_clicked.emit)
        layout.addWidget(self.logo_button, 0, Qt.AlignmentFlag.AlignVCenter)
        layout.addStretch(1)

        center = QVBoxLayout()
        center.setContentsMargins(0, 0, 0, 0)
        center.setSpacing(1)
        self.time_label = QLabel()
        self.time_label.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.time_label.setStyleSheet("font-size: 24px; font-weight: 700; color: #111827; background: transparent;")
        center.addWidget(self.time_label)
        self.summary_widget = QWidget()
        self.summary_widget.setAttribute(Qt.WidgetAttribute.WA_TranslucentBackground, True)
        summary_layout = QHBoxLayout(self.summary_widget)
        summary_layout.setContentsMargins(0, 0, 0, 0)
        summary_layout.setSpacing(8)
        summary_layout.addStretch(1)
        self.device_label = QLabel("No device connected")
        self.device_label.setStyleSheet("font-size: 13px; font-weight: 500; color: #4B5563; background: transparent;")
        summary_layout.addWidget(self.device_label)
        self.pill_left = BatteryPill("L")
        self.pill_right = BatteryPill("R")
        self.pill_case = BatteryPill("C")
        self.sep1 = QLabel("|")
        self.sep2 = QLabel("|")
        for sep in (self.sep1, self.sep2):
            sep.setStyleSheet("color: #D1D5DB; font-size: 13px; background: transparent;")
        for widget in (self.pill_left, self.sep1, self.pill_right, self.sep2, self.pill_case):
            summary_layout.addWidget(widget)
        summary_layout.addStretch(1)
        center.addWidget(self.summary_widget)
        layout.addLayout(center)
        layout.addStretch(1)

        buttons_box = QHBoxLayout()
        buttons_box.setContentsMargins(0, 0, 0, 0)
        buttons_box.setSpacing(4)
        self.back_button = self._make_button("E72B", "Back")
        self.gear_button = self._make_button("E713", "Settings")
        self.bell_button = self._make_button("E7E7", "Notifications")
        self.user_button = self._make_button("E77B", "About Ultima Link")
        self.back_button.clicked.connect(self.back_requested.emit)
        self.gear_button.clicked.connect(self.gear_clicked.emit)
        self.bell_button.clicked.connect(self.bell_clicked.emit)
        self.user_button.clicked.connect(self.user_clicked.emit)
        for button in (self.back_button, self.gear_button, self.bell_button, self.user_button):
            buttons_box.addWidget(button)
        layout.addLayout(buttons_box)
        self.back_button.setVisible(False)

        self._tick_timer = QTimer(self)
        self._tick_timer.setInterval(1000)
        self._tick_timer.timeout.connect(self._update_clock)
        self._tick_timer.start()
        self._update_clock()
        self._mode = "disconnected"

    def _make_button(self, code, tooltip):
        button = QPushButton(glyph_char(code))
        button.setObjectName("TopIcon")
        button.setFixedSize(40, 40)
        button.setCursor(Qt.CursorShape.PointingHandCursor)
        button.setToolTip(tooltip)
        return button

    def _update_clock(self):
        text = datetime.now().strftime("%I:%M %p").lstrip("0")
        self.time_label.setText(text)

    def set_back_visible(self, visible):
        self.back_button.setVisible(bool(visible))
        self.user_button.setVisible(not visible)

    def set_status(self, name="", battery=None, connected=False, connecting=None):
        if connecting:
            self.device_label.setText(f"{name or 'Earbuds'}  •  {connecting}")
            self.device_label.setStyleSheet("font-size: 13px; font-weight: 600; color: #B45309; background: transparent;")
            for widget in (self.pill_left, self.sep1, self.pill_right, self.sep2, self.pill_case):
                widget.setVisible(False)
            self._mode = "connecting"
            return
        if connected:
            self.device_label.setText(f"{name or 'Earbuds'}  •  Connected")
            self.device_label.setStyleSheet("font-size: 13px; font-weight: 600; color: #1D8F50; background: transparent;")
            battery = battery or {}
            self.pill_left.set_battery("L", battery.get("left_pct"), battery.get("left_charging"))
            self.pill_right.set_battery("R", battery.get("right_pct"), battery.get("right_charging"))
            self.pill_case.set_battery(
                "Case", battery.get("case_pct"), battery.get("case_charging"), stale=battery.get("case_stale", False)
            )
            for widget in (self.pill_left, self.sep1, self.pill_right, self.sep2, self.pill_case):
                widget.setVisible(True)
            self._mode = "connected"
            return
        if name:
            self.device_label.setText(f"{name}  •  Disconnected")
            self.device_label.setStyleSheet("font-size: 13px; font-weight: 500; color: #6B7280; background: transparent;")
        else:
            self.device_label.setText("No device connected")
            self.device_label.setStyleSheet("font-size: 13px; color: #6B7280; background: transparent;")
        for widget in (self.pill_left, self.sep1, self.pill_right, self.sep2, self.pill_case):
            widget.setVisible(False)
        self._mode = "disconnected"


class SplashScreen(QWidget):
    def __init__(self, parent=None):
        super().__init__(parent)
        self._summary = ""
        self._subtitle = "DESKTOP CLIENT  •  CONNECTING"
        layout = QVBoxLayout(self)
        layout.setContentsMargins(28, 14, 28, 24)
        layout.setSpacing(0)

        top = QHBoxLayout()
        top.setContentsMargins(0, 0, 0, 0)
        top.setSpacing(8)
        self.clock_icon = glyph_label("E81C", 14, "#B8B8B8", 18)
        self.time_label = QLabel()
        self.time_label.setStyleSheet("font-size: 13px; font-weight: 500; color: #C9C9C9; background: transparent;")
        top.addWidget(self.clock_icon)
        top.addWidget(self.time_label)
        top.addStretch(1)
        self.summary_label = QLabel("")
        self.summary_label.setStyleSheet("font-size: 13px; font-weight: 500; color: #C9C9C9; background: transparent;")
        top.addWidget(self.summary_label)
        self.gear_icon = glyph_label("E713", 15, "#C9C9C9", 20)
        top.addSpacing(10)
        top.addWidget(self.gear_icon)
        self.shield_icon = glyph_label("E7BA", 15, "#C9C9C9", 20)
        top.addWidget(self.shield_icon)
        layout.addLayout(top)
        layout.addStretch(1)

        mark = QLabel()
        mark.setAlignment(Qt.AlignmentFlag.AlignCenter)
        pixmap = QPixmap(asset_path("logo_mark_white.png"))
        if not pixmap.isNull():
            mark.setPixmap(pixmap.scaledToHeight(228, Qt.TransformationMode.SmoothTransformation))
        layout.addWidget(mark, 0, Qt.AlignmentFlag.AlignHCenter)
        layout.addSpacing(22)

        word = QLabel()
        word.setAlignment(Qt.AlignmentFlag.AlignCenter)
        word_pixmap = QPixmap(asset_path("logo_word_white.png"))
        if not word_pixmap.isNull():
            word.setPixmap(word_pixmap.scaledToHeight(58, Qt.TransformationMode.SmoothTransformation))
        layout.addWidget(word, 0, Qt.AlignmentFlag.AlignHCenter)
        layout.addSpacing(10)
        self.subtitle_label = QLabel(self._subtitle)
        self.subtitle_label.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.subtitle_label.setStyleSheet(
            "font-size: 11px; font-weight: 600; color: #A8A8A8; letter-spacing: 2px; background: transparent;"
        )
        layout.addWidget(self.subtitle_label)
        layout.addStretch(2)

        self._clock_timer = QTimer(self)
        self._clock_timer.setInterval(1000)
        self._clock_timer.timeout.connect(self._update_clock)
        self._clock_timer.start()
        self._update_clock()

    def _update_clock(self):
        self.time_label.setText(datetime.now().strftime("%I:%M %p").lstrip("0"))

    def set_subtitle(self, text):
        self._subtitle = text
        self.subtitle_label.setText(text)

    def set_summary(self, text):
        self._summary = text
        self.summary_label.setText(text)
        self.summary_label.setVisible(bool(text))

    def paintEvent(self, event):
        painter = QPainter(self)
        painter.setRenderHint(QPainter.RenderHint.Antialiasing)
        rect = self.rect()
        gradient = QRadialGradient(
            QPointF(rect.width() / 2, rect.height() * 0.40),
            max(rect.width(), rect.height()) * 0.62,
        )
        gradient.setColorAt(0.0, QColor("#1C1C1C"))
        gradient.setColorAt(0.40, QColor("#121212"))
        gradient.setColorAt(0.75, QColor("#090909"))
        gradient.setColorAt(1.0, QColor("#040404"))
        painter.fillRect(rect, gradient)


class Toast(QFrame):
    def __init__(self, parent):
        super().__init__(parent)
        self.setObjectName("Toast")
        self.setAttribute(Qt.WidgetAttribute.WA_StyledBackground, True)
        self.setAttribute(Qt.WidgetAttribute.WA_TransparentForMouseEvents, True)
        self.setVisible(False)
        layout = QHBoxLayout(self)
        layout.setContentsMargins(16, 10, 20, 10)
        layout.setSpacing(10)
        self.icon_label = QLabel()
        self.icon_label.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.text_label = QLabel()
        self.text_label.setStyleSheet("color: #FFFFFF; font-size: 13px; font-weight: 500; background: transparent;")
        layout.addWidget(self.icon_label)
        layout.addWidget(self.text_label)
        self._opacity = QGraphicsOpacityEffect(self)
        self.setGraphicsEffect(self._opacity)
        self._fade = QPropertyAnimation(self._opacity, b"opacity", self)
        self._fade.setDuration(280)
        self._fade.setStartValue(1.0)
        self._fade.setEndValue(0.0)
        self._fade.finished.connect(self._hide_now)
        self._timer = QTimer(self)
        self._timer.setSingleShot(True)
        self._timer.timeout.connect(self._start_fade)

    def show_message(self, message, kind="info"):
        colors = {
            "info": ("#111827", "E946"),
            "success": ("#166534", "E930"),
            "error": ("#B93831", "E783"),
        }
        bg, code = colors.get(kind, colors["info"])
        self.setStyleSheet(f"QFrame#Toast {{ background: {bg}; border-radius: 12px; border: none; }}")
        self.icon_label.setText(glyph_char(code))
        self.icon_label.setStyleSheet(
            f'font-family: "{MDL2}"; font-size: 15px; color: #FFFFFF; background: transparent;'
        )
        self.text_label.setText(message)
        self._fade.stop()
        self._opacity.setOpacity(1.0)
        self.adjustSize()
        self.setFixedWidth(min(max(self.sizeHint().width(), 220), 680))
        self.adjustSize()
        self.reposition()
        self.show()
        self.raise_()
        self._timer.start(3200)

    def reposition(self):
        parent = self.parentWidget()
        if parent is None:
            return
        self.move(max(12, (parent.width() - self.width()) // 2), max(12, parent.height() - 132))

    def _start_fade(self):
        self._fade.stop()
        self._fade.setStartValue(1.0)
        self._fade.setEndValue(0.0)
        self._fade.start()

    def _hide_now(self):
        self.hide()
        self._opacity.setOpacity(1.0)

    def hide_now(self):
        self._timer.stop()
        self._fade.stop()
        self.hide()
        self._opacity.setOpacity(1.0)
