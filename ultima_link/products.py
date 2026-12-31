import re
from pathlib import Path

from PySide6.QtCore import Qt
from PySide6.QtGui import QPixmap

from .assets import asset_path

COMPANY_ID = 53794  # 0xD222 (from Ultima Link Android Constant.COMPANY_ID)

# Supported JieLi (DeviceChip.JL) products from com.yscoco.kanha.constant.Product
PRODUCTS = {
    2: {
        "product_id": 2,
        "code": "BOOM_141",
        "name": "Ultima Boom 141 ANC",
        "short_name": "Ultima Boom 141",
        "image": "devices/ultima_boom_141.png",
        "device_type": "tws",
        "type_label": "TWS",
        "anc": True,
        "aliases": ("boom 141", "boom_141", "boom141", "adoboom 141", "adoboom141"),
    },
    1: {
        "product_id": 1,
        "code": "TW_538",
        "name": "Ultima Prime 1.0 ANC",
        "short_name": "Ultima Prime 1.0",
        "image": "devices/ultima_prime_1.png",
        "device_type": "tws",
        "type_label": "TWS",
        "anc": True,
        "aliases": ("ultima prime 1.0", "ultima prime1", "prime 1.0", "prime1", "prime 1", "tw_538", "tw538"),
    },
    4: {
        "product_id": 4,
        "code": "BOOM_181",
        "name": "Ultima Boom 181",
        "short_name": "Ultima Boom 181",
        "image": "devices/ultima_boom_181.png",
        "device_type": "tws",
        "type_label": "TWS",
        "anc": True,
        "aliases": ("boom 181", "boom_181", "boom181"),
    },
    3: {
        "product_id": 3,
        "code": "BOOM_311",
        "name": "Ultima Boom 311",
        "short_name": "Ultima Boom 311",
        "image": "devices/ultima_boom_311.png",
        "device_type": "tws",
        "type_label": "TWS",
        "anc": False,
        "aliases": ("boom 311", "boom_311", "boom311"),
    },
    11: {
        "product_id": 11,
        "code": "X1",
        "name": "Ultima Boom X1",
        "short_name": "Ultima Boom X1",
        "image": "devices/ultima_boom_x1.png",
        "device_type": "tws",
        "type_label": "TWS",
        "anc": False,
        "aliases": ("boom x1", "ultima x1", "x1"),
    },
    6: {
        "product_id": 6,
        "code": "N1",
        "name": "Ultima N1",
        "short_name": "N1",
        "image": "devices/ultima_n1.png",
        "device_type": "tws",
        "type_label": "TWS",
        "anc": False,
        "aliases": ("ultima n1", "n1"),
    },
    8: {
        "product_id": 8,
        "code": "x2",
        "name": "Ultima x2",
        "short_name": "x2",
        "image": "devices/ultima_x2.png",
        "device_type": "tws",
        "type_label": "TWS",
        "anc": True,
        "aliases": ("ultima x2", "x2"),
    },
    9: {
        "product_id": 9,
        "code": "AK",
        "name": "Ultima AK",
        "short_name": "AK",
        "image": "devices/ultima_ak.png",
        "device_type": "tws",
        "type_label": "TWS",
        "anc": False,
        "aliases": ("ultima ak", "ak"),
    },
    12: {
        "product_id": 12,
        "code": "HNC69MB",
        "name": "HNC69MB",
        "short_name": "HNC69MB",
        "image": "devices/ultima_hnc69mb.png",
        "device_type": "head_mounted",
        "type_label": "Headphones",
        "anc": False,
        "aliases": ("hnc69mb", "hnc69"),
    },
    15: {
        "product_id": 15,
        "code": "GL06",
        "name": "Melody",
        "short_name": "Melody",
        "image": "devices/ultima_melody.png",
        "device_type": "speaker",
        "type_label": "Speaker",
        "anc": False,
        "aliases": ("ultima melody", "melody", "gl06"),
    },
}

_ALIAS_INDEX = sorted(
    (
        (alias, product)
        for product in PRODUCTS.values()
        for alias in product["aliases"]
    ),
    key=lambda pair: len(pair[0]),
    reverse=True,
)


def parse_manufacturer_pid(manufacturer_data):
    """Extract the Ultima product_id from BLE manufacturer advertisement data."""
    if not manufacturer_data:
        return None
    raw = manufacturer_data.get(COMPANY_ID)
    if not raw or len(raw) < 4:
        return None
    return int.from_bytes(raw[2:4], "big")


def get_product_by_id(product_id):
    if product_id is None:
        return None
    try:
        pid = int(product_id)
    except (TypeError, ValueError):
        return None
    return PRODUCTS.get(pid)


def guess_product_by_name(name):
    if not name:
        return None
    normalized = " ".join(str(name).lower().replace("_", " ").replace("-", " ").split())
    if not normalized:
        return None
    for alias, product in _ALIAS_INDEX:
        pattern = rf"(?<![a-z0-9]){re.escape(alias.replace('_', ' '))}(?![a-z0-9])"
        if re.search(pattern, normalized):
            return product
    return None


def resolve_product(product_id=None, name=None):
    """Resolve a supported Ultima JL product by hardware PID first, then device name."""
    product = get_product_by_id(product_id)
    if product is not None:
        return product
    return guess_product_by_name(name)


def product_image_path(product_id=None, name=None, fallback="earbuds_small.png"):
    product = resolve_product(product_id=product_id, name=name)
    if product is not None:
        candidate = Path(asset_path(product["image"]))
        if candidate.exists():
            return str(candidate)
    if fallback:
        return asset_path(fallback)
    return ""


_GENERIC_NAMES = frozenset({
    "",
    "ultima earbuds",
    "ultima device",
    "ultima audio device",
    "bluetooth device",
    "earbuds",
    "no earbuds paired",
    "no device connected",
})


def _norm_label(text):
    return " ".join(str(text or "").lower().replace("_", " ").replace("-", " ").split())


def is_custom_device_name(name, product_id=None):
    """Return True if `name` is a user-renamed/custom name rather than the default model name."""
    raw = str(name or "").strip()
    norm = _norm_label(raw)
    if norm in _GENERIC_NAMES:
        return False
    product = get_product_by_id(product_id) if product_id is not None else guess_product_by_name(raw)
    if product is None:
        return True
    defaults = {
        _norm_label(product["name"]),
        _norm_label(product["short_name"]),
        _norm_label(product["code"]),
    }
    if product["code"] == "TW_538":
        defaults.add("ultima prime1")
        defaults.add("prime1")
    return norm not in defaults


def display_device_name(product_id=None, name=None, fallback="Ultima Earbuds"):
    """Return the renamed name if renamed, otherwise the actual model name."""
    raw = str(name or "").strip()
    if raw and is_custom_device_name(raw, product_id=product_id):
        return raw
    product = resolve_product(product_id=product_id, name=raw)
    if product is not None:
        return product["name"]
    if raw and _norm_label(raw) not in _GENERIC_NAMES:
        return raw
    return fallback


def product_model_label(product_id=None, name=None, fallback="Ultima Device"):
    product = resolve_product(product_id=product_id, name=name)
    if product is not None:
        return product["name"]
    return fallback


def load_product_pixmap(product_id=None, name=None, max_width=140, max_height=120, fallback="earbuds_small.png"):
    path = product_image_path(product_id=product_id, name=name, fallback=fallback)
    if not path:
        return QPixmap()
    pixmap = QPixmap(path)
    if pixmap.isNull():
        return pixmap
    return pixmap.scaled(
        max_width,
        max_height,
        Qt.AspectRatioMode.KeepAspectRatio,
        Qt.TransformationMode.SmoothTransformation,
    )
