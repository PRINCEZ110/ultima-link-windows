import sys

from PySide6.QtCore import QTimer
from PySide6.QtGui import QFont, QIcon
from PySide6.QtWidgets import QApplication

from ultima_link import APP_NAME
from ultima_link.assets import asset_path
from ultima_link.config import Config
from ultima_link.style import app_stylesheet
from ultima_link.window import MainWindow


def build_application(argv=None):
    args = list(sys.argv if argv is None else argv)
    app = QApplication(args)
    app.setApplicationName(APP_NAME)
    app.setApplicationDisplayName(APP_NAME)
    app.setOrganizationName("Ultima Link")
    app.setStyle("Fusion")
    font = QFont("Segoe UI")
    font.setPointSize(10)
    app.setFont(font)
    app.setStyleSheet(app_stylesheet())
    icon = QIcon(asset_path("icon.ico"))
    if icon.isNull():
        icon = QIcon(asset_path("icon.png"))
    app.setWindowIcon(icon)
    return app


def main(argv=None):
    args = list(sys.argv if argv is None else [sys.argv[0]] + list(argv))
    minimized = "--minimized" in args[1:]
    app = build_application(args)
    config = Config()
    window = MainWindow(config)
    window.start_tray()
    app.aboutToQuit.connect(window.shutdown)

    if minimized and window.tray_running():
        QTimer.singleShot(0, window.start_services)
    else:
        window.show()
        QTimer.singleShot(80, window.start_services)
    return app.exec()


if __name__ == "__main__":
    sys.exit(main())
