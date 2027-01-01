import os
import sys

from PySide6.QtCore import QTimer
from PySide6.QtGui import QFont, QIcon
from PySide6.QtNetwork import QLocalServer, QLocalSocket
from PySide6.QtWidgets import QApplication

from ultima_link import APP_NAME
from ultima_link.assets import asset_path
from ultima_link.config import Config
from ultima_link.style import app_stylesheet
from ultima_link.window import MainWindow

INSTANCE_MESSAGE = b"activate"


def _instance_server_name():
    user = os.environ.get("USERNAME") or os.environ.get("USER") or "user"
    safe = "".join(ch if (ch.isalnum() or ch in "-_.") else "_" for ch in user)
    return f"UltimaLink-single-instance-{safe}"


def _activate_existing_instance(name):
    socket = QLocalSocket()
    socket.connectToServer(name)
    if not socket.waitForConnected(500):
        return False
    socket.write(INSTANCE_MESSAGE)
    socket.flush()
    socket.waitForBytesWritten(500)
    socket.disconnectFromServer()
    return True


def _start_instance_server(app, window, name):
    server = QLocalServer(app)
    server.setSocketOptions(QLocalServer.SocketOption.UserAccessOption)

    def handle_new_connection():
        while server.hasPendingConnections():
            connection = server.nextPendingConnection()
            if connection is None:
                continue
            connection.waitForReadyRead(300)
            data = bytes(connection.readAll())
            connection.disconnectFromServer()
            connection.deleteLater()
            if INSTANCE_MESSAGE in data:
                window.activate_from_existing_instance()

    server.newConnection.connect(handle_new_connection)
    if not server.listen(name):
        QLocalServer.removeServer(name)
        if not server.listen(name):
            return None
    return server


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
    instance_name = _instance_server_name()
    if _activate_existing_instance(instance_name):
        return 0
    config = Config()
    window = MainWindow(config)
    server = _start_instance_server(app, window, instance_name)
    window.instance_server = server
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
