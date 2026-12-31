import json
import os
from copy import deepcopy
from datetime import datetime
from pathlib import Path


DEFAULTS = {
    "last_device": None,
    "eq_profiles": [],
    "auto_reconnect": True,
    "minimize_to_tray": True,
    "battery_alerts": True,
    "battery_threshold": 20,
    "find_timeout": 10,
}


def config_path():
    base = os.environ.get("APPDATA")
    root = Path(base) if base else Path.home() / "AppData" / "Roaming"
    return root / "UltimaLink" / "config.json"


def now_iso():
    return datetime.now().astimezone().isoformat(timespec="seconds")


class Config:
    def __init__(self, path=None):
        self.path = Path(path) if path is not None else config_path()
        self.data = deepcopy(DEFAULTS)
        self.load()

    def load(self):
        if not self.path.exists():
            return
        try:
            raw = json.loads(self.path.read_text(encoding="utf-8"))
        except Exception:
            return
        if not isinstance(raw, dict):
            return
        for key, default in DEFAULTS.items():
            if key not in raw:
                continue
            value = raw[key]
            if isinstance(default, bool):
                if isinstance(value, bool):
                    self.data[key] = value
            elif isinstance(default, int):
                if isinstance(value, int) and not isinstance(value, bool):
                    self.data[key] = value
            elif isinstance(default, list):
                if isinstance(value, list):
                    self.data[key] = value
            elif key == "last_device":
                if value is None or isinstance(value, dict):
                    self.data[key] = value
            else:
                self.data[key] = value
        self._sanitize()

    def _sanitize(self):
        self.data["battery_threshold"] = max(5, min(50, int(self.data.get("battery_threshold", 20))))
        if self.data.get("find_timeout") not in (5, 10, 30, 60):
            self.data["find_timeout"] = 10
        profiles = []
        for item in self.data.get("eq_profiles", []):
            if not isinstance(item, dict):
                continue
            name = str(item.get("name", "")).strip()
            gains = item.get("gains")
            if not name or not isinstance(gains, list) or len(gains) != 10:
                continue
            try:
                clean = [max(-12, min(12, int(g))) for g in gains]
            except (TypeError, ValueError):
                continue
            profiles.append({"name": name[:40], "gains": clean})
        self.data["eq_profiles"] = profiles
        device = self.data.get("last_device")
        if isinstance(device, dict):
            address = device.get("address")
            if not address:
                self.data["last_device"] = None
            else:
                entry = {
                    "address": str(address),
                    "name": str(device.get("name") or "Ultima Earbuds"),
                    "last_seen": str(device.get("last_seen") or ""),
                }
                pid = device.get("product_id")
                if isinstance(pid, int) and not isinstance(pid, bool):
                    entry["product_id"] = pid
                self.data["last_device"] = entry

    def save(self):
        try:
            self.path.parent.mkdir(parents=True, exist_ok=True)
            tmp = self.path.with_suffix(".tmp")
            tmp.write_text(json.dumps(self.data, indent=2, ensure_ascii=False), encoding="utf-8")
            tmp.replace(self.path)
        except Exception as exc:
            print("Could not save settings:", exc)

    def get(self, key, default=None):
        return self.data.get(key, default)

    def set(self, key, value):
        self.data[key] = value
        if key == "battery_threshold":
            self.data[key] = max(5, min(50, int(value)))
        self.save()

    def remember_device(self, address, name, product_id=None):
        entry = {
            "address": address,
            "name": name,
            "last_seen": now_iso(),
        }
        if isinstance(product_id, int) and not isinstance(product_id, bool):
            entry["product_id"] = product_id
        self.data["last_device"] = entry
        self.save()

    def rename_device(self, name):
        device = self.data.get("last_device")
        if isinstance(device, dict):
            device["name"] = name
            device["last_seen"] = now_iso()
            self.save()

    def add_profile(self, name, gains):
        name = name.strip()[:40]
        clean = [max(-12, min(12, int(g))) for g in gains]
        profiles = self.data.setdefault("eq_profiles", [])
        for item in profiles:
            if item["name"].lower() == name.lower():
                item["name"] = name
                item["gains"] = clean
                self.save()
                return profiles
        profiles.append({"name": name, "gains": clean})
        self.save()
        return profiles

    def delete_profile(self, name):
        profiles = self.data.setdefault("eq_profiles", [])
        self.data["eq_profiles"] = [item for item in profiles if item["name"] != name]
        self.save()
        return self.data["eq_profiles"]

    def get_profile(self, name):
        for item in self.data.get("eq_profiles", []):
            if item["name"] == name:
                return list(item["gains"])
        return None
