import json
import os
from copy import deepcopy
from datetime import datetime
from pathlib import Path


DEFAULTS = {
    "last_device": None,
    "saved_devices": [],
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
            self.data["last_device"] = self._clean_device_entry(device)
        else:
            self.data["last_device"] = None

        saved = []
        seen = set()
        for item in self.data.get("saved_devices", []):
            cleaned = self._clean_device_entry(item)
            if cleaned is None:
                continue
            key = cleaned["address"].upper()
            if key in seen:
                continue
            seen.add(key)
            saved.append(cleaned)
        if self.data["last_device"] is not None:
            last_key = self.data["last_device"]["address"].upper()
            if last_key not in seen:
                saved.insert(0, dict(self.data["last_device"]))
        elif saved:
            self.data["last_device"] = dict(saved[0])
        self.data["saved_devices"] = saved

    @staticmethod
    def _clean_device_entry(device):
        if not isinstance(device, dict):
            return None
        address = str(device.get("address") or "").strip()
        if not address:
            return None
        entry = {
            "address": address,
            "name": str(device.get("name") or "").strip() or "Ultima Earbuds",
            "last_seen": str(device.get("last_seen") or ""),
        }
        pid = device.get("product_id")
        if isinstance(pid, int) and not isinstance(pid, bool):
            entry["product_id"] = pid
        case_pct = device.get("case_pct")
        if isinstance(case_pct, int) and not isinstance(case_pct, bool) and 1 <= case_pct <= 100:
            entry["case_pct"] = case_pct
            entry["case_charging"] = bool(device.get("case_charging", False))
        return entry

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

    def get_saved_devices(self):
        return [dict(item) for item in self.data.get("saved_devices", [])]

    def remember_device(self, address, name, product_id=None):
        address = str(address or "").strip()
        if not address:
            return
        key = address.upper()
        saved = self.data.setdefault("saved_devices", [])
        existing = next((item for item in saved if item.get("address", "").upper() == key), None)
        resolved_pid = product_id if isinstance(product_id, int) and not isinstance(product_id, bool) else None
        if resolved_pid is None and isinstance(existing, dict):
            prev_pid = existing.get("product_id")
            if isinstance(prev_pid, int) and not isinstance(prev_pid, bool):
                resolved_pid = prev_pid
        entry = {
            "address": address,
            "name": str(name or "").strip() or "Ultima Earbuds",
            "last_seen": now_iso(),
        }
        if resolved_pid is not None:
            entry["product_id"] = resolved_pid
        if isinstance(existing, dict):
            for field in ("case_pct", "case_charging"):
                if field in existing:
                    entry[field] = existing[field]
        self.data["last_device"] = dict(entry)
        self.data["saved_devices"] = [dict(entry)] + [
            item for item in saved if item.get("address", "").upper() != key
        ]
        self.save()

    def set_case_battery(self, address, pct, charging=False):
        key = str(address or "").strip().upper()
        if not key:
            return
        try:
            pct = int(pct)
        except (TypeError, ValueError):
            return
        if pct <= 0 or pct > 100:
            return
        charging = bool(charging)
        changed = False
        targets = []
        device = self.data.get("last_device")
        if isinstance(device, dict):
            targets.append(device)
        targets.extend(self.data.get("saved_devices", []))
        for item in targets:
            if not isinstance(item, dict):
                continue
            if str(item.get("address") or "").strip().upper() != key:
                continue
            if item.get("case_pct") != pct or bool(item.get("case_charging", False)) != charging:
                item["case_pct"] = pct
                item["case_charging"] = charging
                changed = True
        if changed:
            self.save()

    def rename_device(self, name, address=None):
        clean_name = str(name or "").strip()
        if not clean_name:
            return
        stamp = now_iso()
        target_key = str(address or "").strip().upper()
        device = self.data.get("last_device")
        if not target_key and isinstance(device, dict):
            target_key = str(device.get("address") or "").strip().upper()
        if isinstance(device, dict):
            if not target_key or device.get("address", "").upper() == target_key:
                device["name"] = clean_name
                device["last_seen"] = stamp
        for item in self.data.get("saved_devices", []):
            if item.get("address", "").upper() == target_key:
                item["name"] = clean_name
                item["last_seen"] = stamp
        self.save()

    def remove_device(self, address):
        key = str(address or "").strip().upper()
        if not key:
            return self.get_saved_devices()
        saved = [item for item in self.data.get("saved_devices", []) if item.get("address", "").upper() != key]
        self.data["saved_devices"] = saved
        last = self.data.get("last_device")
        if isinstance(last, dict) and last.get("address", "").upper() == key:
            self.data["last_device"] = dict(saved[0]) if saved else None
        self.save()
        return self.get_saved_devices()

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
