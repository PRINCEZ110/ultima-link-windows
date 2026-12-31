CARD_ORDER = [
    "Signature",
    "Balanced",
    "Bass Boost",
    "Pop",
    "Rock",
    "Classical",
    "Jazz",
    "Country",
    "Custom",
]

CARD_TO_MODE = {
    "Signature": 0,
    "Balanced": 6,
    "Bass Boost": 6,
    "Pop": 2,
    "Rock": 1,
    "Classical": 3,
    "Jazz": 4,
    "Country": 5,
    "Custom": 6,
}

DEVICE_PRESET_TO_CARD = {
    0: "Signature",
    1: "Rock",
    2: "Pop",
    3: "Classical",
    4: "Jazz",
    5: "Country",
}

SOFTWARE_CURVES = {
    "Balanced": [3, 2, 1, 0, 0, 0, 0, 1, 1, 2],
    "Bass Boost": [6, 5, 4, 2, 1, 0, 0, -1, -2, -3],
}

DEFAULT_CURVES = {
    "Signature": [-3, 7, -1, -5, -1, -2, -3, 6, -1, 5],
    "Pop": [3, 1, 0, -2, -4, -4, -2, 0, 1, 2],
    "Rock": [-2, 0, 2, 4, -2, -2, 0, 0, 4, 4],
    "Classical": [0, 8, 8, 4, 0, 0, 0, 0, 2, 2],
    "Jazz": [0, 0, 0, 4, 4, 4, 0, 2, 3, 4],
    "Country": [-2, 0, 0, 2, 2, 0, 0, 0, 4, 4],
    "Balanced": SOFTWARE_CURVES["Balanced"],
    "Bass Boost": SOFTWARE_CURVES["Bass Boost"],
    "Custom": [0] * 10,
}

FREQ_LABELS = ["31", "62", "125", "280", "600", "400", "1.8k", "4.5k", "8k", "13k"]

CARD_CAPTIONS = {
    "Signature": "Signature sound",
    "Balanced": "Even, natural",
    "Bass Boost": "Deep low end",
    "Pop": "Bright vocals",
    "Rock": "Bold & dynamic",
    "Classical": "Open & detailed",
    "Jazz": "Warm club",
    "Country": "Clear mids",
    "Custom": "Your tuning",
}


def _find_preset_gains(eq, mode):
    preset = ((eq or {}).get("preset") or {}).get("presets") or []
    for item in preset:
        if item.get("mode") == mode and not item.get("dynamic"):
            gains = item.get("gains") or []
            if len(gains) == 10:
                return list(gains)
    return None


def current_gains(eq):
    cur = (eq or {}).get("current") or {}
    gains = cur.get("gains") or []
    if len(gains) == 10:
        return list(gains)
    return [0] * 10


def card_for_state(eq):
    cur = (eq or {}).get("current")
    if not cur:
        return "Signature"
    mode = cur.get("mode", 0)
    gains = current_gains(eq)
    if cur.get("dynamic"):
        return "Custom"
    if mode != 6:
        return DEVICE_PRESET_TO_CARD.get(mode, "Custom")
    for name, curve in SOFTWARE_CURVES.items():
        if gains == curve:
            return name
    return "Custom"


def gains_for_card(card, eq, profiles=None):
    if card in SOFTWARE_CURVES:
        return list(SOFTWARE_CURVES[card])
    mode = CARD_TO_MODE.get(card, 6)
    if card == "Custom":
        if ((eq or {}).get("current") or {}).get("mode") == 6:
            return current_gains(eq)
        return [0] * 10
    gains = _find_preset_gains(eq, mode)
    if gains is not None:
        return gains
    return list(DEFAULT_CURVES.get(card, [0] * 10))


def card_for_profile_match(gains):
    for name, curve in SOFTWARE_CURVES.items():
        if list(gains) == curve:
            return name
    return "Custom"


EQ_MODE_NAMES = {
    0: "Standard",
    1: "Rock",
    2: "Pop",
    3: "Classical",
    4: "Jazz",
    5: "Country",
    6: "Custom",
}
