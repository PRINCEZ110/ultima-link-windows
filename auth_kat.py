from functools import reduce

DEFAULT_KEY = bytes.fromhex("06775f87918dd423005df1d8cf0c142b")
ADDRESS = bytes.fromhex("112233332211")
EXP = tuple(pow(45, i, 257) % 256 for i in range(256))
LOG = tuple(EXP.index(i) for i in range(256))
PERM = (8, 11, 12, 15, 2, 1, 6, 5, 10, 9, 14, 13, 0, 7, 4, 3)


def _keys(key):
    work = list(key) + [reduce(int.__xor__, key)]
    keys = [list(key)]
    for j in range(1, 17):
        work = [((b << 3) | (b >> 5)) & 255 for b in work]
        keys.append([(work[(j + i) % 17] + EXP[EXP[(17 * (j + 1) + i + 1) % 256]]) & 255
                     for i in range(16)])
    return keys


def _mix(data, key, reverse=False):
    return [(a ^ b if bool((0x9999 >> i) & 1) != reverse else a + b) & 255
            for i, (a, b) in enumerate(zip(data, key))]


def _safer(data, keys, tweak=False):
    initial, data = list(data), list(data)
    for round_index in range(8):
        if tweak and round_index == 2:
            data = _mix(data, initial)
        data = _mix(data, keys[round_index * 2])
        data = [EXP[b] if (0x9999 >> i) & 1 else LOG[b] for i, b in enumerate(data)]
        data = _mix(data, keys[round_index * 2 + 1], True)
        for layer in range(4):
            for i in range(0, 16, 2):
                a, b = data[i:i + 2]
                data[i:i + 2] = [(2 * a + b) & 255, (a + b) & 255]
            if layer < 3:
                data = [data[i] for i in PERM]
    return bytes(_mix(data, keys[16]))


def encrypted_challenge(challenge, key=DEFAULT_KEY):
    if len(challenge) != 17 or challenge[0] != 0 or len(key) != 16:
        raise ValueError("Authentication requires a 17-byte challenge and 16-byte key")
    data = challenge[1:]
    first = _safer(data, _keys(key))
    combined = [((a ^ b) + ADDRESS[i % 6]) & 255 for i, (a, b) in enumerate(zip(first, data))]
    constants = (233, 229, 223, 193, 179, 167, 149, 131) * 2
    modified = [((b + constants[i]) if i in (0, 2, 4, 6, 9, 11, 13, 15)
                 else b ^ constants[i]) & 255 for i, b in enumerate(key)]
    return b"\x01" + _safer(combined, _keys(modified), True)


if __name__ == "__main__":
    tests = [
        ("00" * 16, "019e43df377b3a46ce751634667e215de5"),
        (bytes(range(16)).hex(), "01e5807e887bde07630b4d0e715b3e8991"),
        ("0b30557a9fc4e90e33587da2c7ec1136", "01f7cdc0ba16a935a8c229a1763c687d80"),
        ("b6e080ecaff322916d88fad5aa34c2ac", "011d8897ac4604d332e8175e81bb292524"),
    ]
    for inp, expected in tests:
        got = encrypted_challenge(b"\x00" + bytes.fromhex(inp)).hex()
        print(inp[:8], got, "OK" if got == expected else f"MISMATCH expected {expected}")
