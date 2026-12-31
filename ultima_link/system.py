import os
import sys
from pathlib import Path

try:
    import winreg
except ImportError:
    winreg = None

RUN_KEY = r"Software\Microsoft\Windows\CurrentVersion\Run"
RUN_VALUE = "UltimaLink"
SOUND_SETTINGS_URI = "ms-settings:sound"


def startup_command():
    if getattr(sys, "frozen", False):
        return f'"{sys.executable}" --minimized'
    script = Path(sys.argv[0]).resolve()
    return f'"{sys.executable}" "{script}" --minimized'


def is_startup_enabled():
    if winreg is None:
        return False
    try:
        with winreg.OpenKey(winreg.HKEY_CURRENT_USER, RUN_KEY, 0, winreg.KEY_READ) as key:
            value, value_type = winreg.QueryValueEx(key, RUN_VALUE)
            return value_type in (winreg.REG_SZ, winreg.REG_EXPAND_SZ) and bool(str(value).strip())
    except FileNotFoundError:
        return False
    except OSError:
        return False


def set_startup_enabled(enabled):
    if winreg is None:
        raise RuntimeError("Windows startup settings are only available on Windows.")
    with winreg.OpenKey(winreg.HKEY_CURRENT_USER, RUN_KEY, 0, winreg.KEY_SET_VALUE) as key:
        if enabled:
            winreg.SetValueEx(key, RUN_VALUE, 0, winreg.REG_SZ, startup_command())
        else:
            try:
                winreg.DeleteValue(key, RUN_VALUE)
            except FileNotFoundError:
                pass
    return enabled


def open_sound_settings():
    if hasattr(os, "startfile"):
        os.startfile(SOUND_SETTINGS_URI)
    else:
        raise RuntimeError("Windows sound settings are only available on Windows.")
