import os
import sys
from pathlib import Path


def asset_root():
    if getattr(sys, "frozen", False) and hasattr(sys, "_MEIPASS"):
        return Path(sys._MEIPASS) / "assets"
    return Path(__file__).resolve().parent.parent / "assets"


def asset_path(name):
    return str(asset_root() / name)
