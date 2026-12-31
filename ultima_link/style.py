from datetime import datetime

from .assets import asset_path

BG = "#F3F5F8"
CARD = "#FFFFFF"
TEXT = "#111827"
MUTED = "#6B7280"
SUBTLE = "#9CA3AF"
BORDER = "#E5E8ED"
ACCENT = "#D6453D"
ACCENT_DARK = "#B93831"
ACCENT_SOFT = "#FDECEA"
GREEN = "#22A55B"
AMBER = "#D97706"

APP_QSS = """
QWidget { color: #111827; font-size: 13px; }
QWidget#AppRoot, QDialog { background: #F3F5F8; }
QWidget#Transparent { background: transparent; }
QFrame#Card {
    background: #FFFFFF;
    border: 1px solid #E7E9EE;
    border-radius: 16px;
}
QFrame#SoftCard {
    background: #F8F9FB;
    border: 1px solid #ECEEF2;
    border-radius: 14px;
}
QLabel#PageTitle { font-size: 28px; font-weight: 700; color: #111827; }
QLabel#PageSubtitle { font-size: 14px; color: #6B7280; }
QLabel#SectionTitle { font-size: 19px; font-weight: 600; color: #111827; }
QLabel#CardTitle { font-size: 16px; font-weight: 600; color: #111827; }
QLabel#TileTitle { font-size: 15px; font-weight: 600; color: #111827; }
QLabel#Muted { color: #6B7280; font-size: 13px; }
QLabel#Small { color: #6B7280; font-size: 12px; }
QLabel#Tiny { color: #8A94A6; font-size: 11px; }
QLabel#Value { color: #4B5563; font-size: 13px; }
QLabel#DeviceName { font-size: 30px; font-weight: 700; color: #111827; }
QLabel#StatusConnected { color: #1D8F50; font-size: 13px; font-weight: 600; }
QLabel#StatusDisconnected { color: #6B7280; font-size: 13px; font-weight: 600; }
QLabel#StatusConnecting { color: #B45309; font-size: 13px; font-weight: 600; }
QLabel#ModeTitle { font-size: 18px; font-weight: 600; color: #111827; }
QLabel#InfoKey { color: #6B7280; font-size: 13px; }
QLabel#InfoVal { color: #111827; font-size: 13px; font-weight: 600; }
QLabel#AccentBadge {
    color: #B93831; background: #FDECEA; border-radius: 10px;
    padding: 4px 10px; font-size: 11px; font-weight: 600;
}
QLabel#NeutralBadge {
    color: #4B5563; background: #F1F3F6; border-radius: 10px;
    padding: 4px 10px; font-size: 11px; font-weight: 600;
}
QPushButton { outline: none; }
QPushButton#Primary {
    background: #D6453D; color: #FFFFFF; border: none; border-radius: 10px;
    padding: 10px 20px; font-size: 13px; font-weight: 600;
}
QPushButton#Primary:hover { background: #BF3A33; }
QPushButton#Primary:pressed { background: #A8322C; }
QPushButton#Primary:disabled { background: #E7E9EE; color: #9CA3AF; }
QPushButton#Secondary {
    background: #FFFFFF; color: #1F2937; border: 1px solid #D7DBE2;
    border-radius: 10px; padding: 9px 18px; font-size: 13px; font-weight: 600;
}
QPushButton#Secondary:hover { background: #F8F9FB; border-color: #C3C9D2; }
QPushButton#Secondary:pressed { background: #F1F3F6; }
QPushButton#Secondary:disabled { color: #9CA3AF; border-color: #E7E9EE; background: #F9FAFB; }
QPushButton#Ghost {
    background: transparent; color: #B93831; border: none; border-radius: 8px;
    padding: 8px 12px; font-size: 13px; font-weight: 600;
}
QPushButton#Ghost:hover { background: #FDECEA; }
QPushButton#Ghost:disabled { color: #9CA3AF; }
QPushButton#LogoButton, QPushButton#LogoButton:hover, QPushButton#LogoButton:pressed {
    background: transparent; border: none; padding: 0px; margin: 0px;
}
QWidget#TopBar {
    background: #FFFFFF;
    border-bottom: 1px solid #E5E8ED;
}
QWidget#BottomNav {
    background: #FFFFFF;
    border-top: 1px solid #E5E8ED;
}
QWidget#NavButton { background: transparent; border: none; border-radius: 12px; }
QWidget#NavButton:hover { background: #F4F6F8; }
QFrame#ActionRow { background: transparent; border: none; border-radius: 10px; }
QFrame#ActionRow:hover { background: #F7F8FA; }
QFrame#Card[clickable="true"]:hover { border: 1px solid #F0C4C0; }
QSlider { background: transparent; }
QPushButton#TopIcon {
    background: transparent; border: none; border-radius: 19px;
    color: #1F2937; font-family: "Segoe MDL2 Assets"; font-size: 20px;
    padding: 0px;
}
QPushButton#TopIcon:hover { background: #F1F3F6; color: #111827; }
QPushButton#TopIcon:pressed { background: #E7E9EE; }
QLineEdit, QComboBox, QSpinBox {
    background: #FFFFFF; border: 1px solid #D7DBE2; border-radius: 10px;
    padding: 8px 12px; min-height: 20px; color: #111827;
    selection-background-color: #D6453D; selection-color: #FFFFFF;
}
QLineEdit:focus, QComboBox:focus, QSpinBox:focus { border: 1px solid #D6453D; }
QLineEdit:disabled, QComboBox:disabled, QSpinBox:disabled {
    background: #F8F9FB; color: #9CA3AF; border-color: #E7E9EE;
}
QComboBox::drop-down { border: none; width: 28px; }
QComboBox::down-arrow { image: url("__ASSET_CHEVRON_DOWN__"); width: 12px; height: 12px; }
QComboBox QAbstractItemView {
    background: #FFFFFF; border: 1px solid #E5E8ED; border-radius: 8px;
    selection-background-color: #FDECEA; selection-color: #111827;
    outline: 0; padding: 4px;
}
QSpinBox { padding-right: 4px; }
QSpinBox::up-button, QSpinBox::down-button { width: 18px; border: none; background: transparent; }
QScrollArea { border: none; background: transparent; }
QScrollBar:vertical { background: transparent; width: 10px; margin: 3px 2px; }
QScrollBar::handle:vertical { background: #CDD2DA; border-radius: 4px; min-height: 32px; }
QScrollBar::handle:vertical:hover { background: #B5BCC8; }
QScrollBar::add-line:vertical, QScrollBar::sub-line:vertical { height: 0px; }
QScrollBar::add-page:vertical, QScrollBar::sub-page:vertical { background: transparent; }
QSlider::groove:vertical {
    width: 4px; background: #E2E5EA; border-radius: 2px;
}
QSlider::handle:vertical {
    width: 16px; height: 16px; margin: 0 -6px; border-radius: 8px;
    background: #D6453D; border: 2px solid #FFFFFF;
}
QSlider::handle:vertical:hover { background: #B93831; }
QSlider::sub-page:vertical, QSlider::add-page:vertical { background: transparent; }
QSlider::handle:vertical:disabled { background: #B9C0CA; }
QListWidget { background: transparent; border: none; outline: 0; }
QListWidget::item { border: none; padding: 0px; margin: 3px 0px; }
QListWidget::item:selected { background: transparent; }
QToolTip {
    background: #111827; color: #FFFFFF; border: none; padding: 6px 9px;
    border-radius: 6px; font-size: 12px;
}
QMessageBox { background: #FFFFFF; }
QMessageBox QLabel { color: #111827; font-size: 13px; }
QMessageBox QPushButton {
    background: #FFFFFF; color: #1F2937; border: 1px solid #D7DBE2;
    border-radius: 8px; padding: 7px 18px; min-width: 72px; font-weight: 600;
}
QMessageBox QPushButton:hover { background: #F8F9FB; }
QMessageBox QPushButton:default { background: #D6453D; color: #FFFFFF; border: none; }
QMessageBox QPushButton:default:hover { background: #BF3A33; }
QMenu {
    background: #FFFFFF; border: 1px solid #E5E8ED; border-radius: 8px; padding: 6px;
}
QMenu::item { padding: 8px 22px 8px 12px; border-radius: 6px; color: #111827; }
QMenu::item:selected { background: #FDECEA; color: #111827; }
QMenu::separator { height: 1px; background: #EEF0F3; margin: 5px 4px; }
"""


def app_stylesheet():
    chevron = asset_path("chevron_down.png").replace("\\", "/")
    return APP_QSS.replace("__ASSET_CHEVRON_DOWN__", chevron)


def format_last_seen(iso_text):
    if not iso_text:
        return None
    try:
        dt = datetime.fromisoformat(iso_text)
    except Exception:
        return None
    local = dt.astimezone() if dt.tzinfo else dt
    month = local.strftime("%b")
    day = local.day
    hour = local.strftime("%I").lstrip("0") or "12"
    minute = local.strftime("%M")
    ampm = local.strftime("%p")
    return f"{month} {day}, {local.year} at {hour}:{minute} {ampm}"
