import asyncio
import secrets

from bleak import BleakClient

from auth_kat import encrypted_challenge

AE00 = "0000ae00-0000-1000-8000-00805f9b34fb"
AE01 = "0000ae01-0000-1000-8000-00805f9b34fb"
AE02 = "0000ae02-0000-1000-8000-00805f9b34fb"
GAP_NAME = "00002a00-0000-1000-8000-00805f9b34fb"
RESET = bytes.fromhex("fedcbac00600020001ef")
PASS = b"\x02pass"

OP_GET_TARGET_INFO = 3
OP_GET_SYS_INFO = 7
OP_SET_SYS_INFO = 8
OP_SEARCH_DEVICE = 25
OP_ADV_SETTINGS = 192
OP_ADV_GET_INFO = 193
OP_ADV_DEVICE_NOTIFY = 194
OP_REBOOT = 231

VOICE_MODES = {0: "Off", 1: "ANC", 2: "Transparency"}
WORK_MODES = {1: "Normal", 2: "Game"}
EQ_MODES = {0: "Standard", 1: "Rock", 2: "Pop", 3: "Classical", 4: "Jazz", 5: "Country", 6: "Custom"}
EQ_FREQS = [31, 62, 125, 280, 600, 400, 1800, 4500, 8000, 13000]
KEY_ACTIONS = {0: "No action", 1: "Single tap", 2: "Double tap", 3: "Long press", 4: "Triple tap"}
KEY_SIDES = {1: "Left", 2: "Right"}
KEY_FUNCTIONS = {
    0: "No action",
    3: "Previous track",
    4: "Next track",
    5: "Play / Pause",
    6: "Answer call",
    7: "End call",
    8: "Call back",
    9: "Volume up",
    10: "Volume down",
    11: "Take photo",
    255: "ANC switching",
}
SDK_TYPES = {
    0: "AC692N AI Soundbox",
    1: "AC692N ST Soundbox",
    2: "AC693N TWS Headset",
    3: "AC695N Charging Case",
    4: "AC697N / AC693N TWS Headset",
    5: "AC696N Soundbox",
    6: "AC696N TWS Soundbox",
    7: "AC695N Sound Card",
    8: "AC695N Watch",
    9: "JL701N Watch",
    10: "JL701N Soundbox",
    254: "Common SDK",
}


class JieliError(RuntimeError):
    pass


def function_label(value):
    return KEY_FUNCTIONS.get(value, f"Device function {value}")


def action_label(value):
    return KEY_ACTIONS.get(value, f"Action {value}")


def side_label(value):
    return KEY_SIDES.get(value, f"Button {value}")


def format_mac(data):
    if not data or len(data) < 6:
        return None
    return ":".join(f"{b:02X}" for b in data[:6])


def format_version(data):
    if not data or len(data) < 2:
        return None
    code = int.from_bytes(data[:2], "big")
    return f"{(code >> 12) & 15}.{(code >> 8) & 15}.{(code >> 4) & 15}.{code & 15}"


def parse_tlvs(data):
    out = []
    i = 0
    while i + 2 <= len(data):
        ln = data[i]
        if ln == 0:
            break
        typ = data[i + 1]
        val = data[i + 2:i + 1 + ln]
        if len(val) != ln - 1:
            break
        out.append((typ, val))
        i += 1 + ln
    return out


def parse_battery(data):
    if not data or len(data) < 3:
        return None
    values = data[:3]
    return {
        "left_pct": values[0] & 0x7F,
        "left_charging": bool(values[0] & 0x80),
        "right_pct": values[1] & 0x7F,
        "right_charging": bool(values[1] & 0x80),
        "case_pct": values[2] & 0x7F,
        "case_charging": bool(values[2] & 0x80),
    }


def parse_voice_mode(data):
    if len(data) != 9:
        return None
    return {
        "mode": data[0],
        "left_max": int.from_bytes(data[1:3], "big"),
        "right_max": int.from_bytes(data[3:5], "big"),
        "left_cur": int.from_bytes(data[5:7], "big"),
        "right_cur": int.from_bytes(data[7:9], "big"),
    }


def pack_voice_mode(vm):
    return (
        bytes([vm["mode"]])
        + vm["left_max"].to_bytes(2, "big")
        + vm["right_max"].to_bytes(2, "big")
        + vm["left_cur"].to_bytes(2, "big")
        + vm["right_cur"].to_bytes(2, "big")
    )


def parse_eq_current(data):
    if not data:
        return None
    dynamic = bool(data[0] & 0x80)
    mode = data[0] & 0x7F
    if dynamic and len(data) >= 2:
        n = data[1]
        gains = [b - 256 if b > 127 else b for b in data[2:2 + n]]
    else:
        gains = [b - 256 if b > 127 else b for b in data[1:11]]
    return {"mode": mode, "dynamic": dynamic, "gains": gains}


def parse_eq_preset(data):
    if not data:
        return None
    n = data[0]
    if n <= 0 or n > 16:
        return None
    freqs = [int.from_bytes(data[1 + i * 2:3 + i * 2], "big") for i in range(n)]
    pos = 1 + n * 2
    presets = []
    while pos < len(data) and len(presets) < 7 and pos + 1 + n <= len(data):
        raw_mode = data[pos]
        gains = [b - 256 if b > 127 else b for b in data[pos + 1:pos + 1 + n]]
        presets.append({"mode": raw_mode & 0x7F, "dynamic": bool(raw_mode & 0x80), "gains": gains})
        pos += 1 + n
    return {"freqs": freqs, "presets": presets}


def parse_adv_info(tlvs):
    raw = {typ: val for typ, val in tlvs}
    info = {
        "name": None,
        "battery": None,
        "keys": [],
        "work_mode": None,
        "product_raw": None,
        "anc_modes_mask": None,
        "voice_modes_supported": [0, 1, 2],
        "adaptive_supported": False,
        "raw": raw,
    }
    if 1 in raw:
        info["name"] = raw[1].split(b"\x00", 1)[0].decode("utf-8", "replace").strip() or None
    if 0 in raw:
        info["battery"] = parse_battery(raw[0])
    if 2 in raw:
        value = raw[2]
        for i in range(0, len(value) - 2, 3):
            info["keys"].append((value[i], value[i + 1], value[i + 2]))
    if 5 in raw and raw[5]:
        info["work_mode"] = raw[5][0]
    if 6 in raw:
        info["product_raw"] = raw[6].hex(" ")
    if 10 in raw and raw[10]:
        mask = int.from_bytes(raw[10][:4], "big") if len(raw[10]) >= 4 else raw[10][0]
        info["anc_modes_mask"] = mask
        supported = [mode for mode, bit in ((0, 0x01), (1, 0x02), (2, 0x04)) if mask & bit]
        if supported:
            info["voice_modes_supported"] = supported
        info["adaptive_supported"] = bool(mask & 0x08)
    return info


def parse_notify_param(data):
    if not data or len(data) < 18:
        return None
    return {
        "vid": int.from_bytes(data[0:2], "big"),
        "uid": int.from_bytes(data[2:4], "big"),
        "pid": int.from_bytes(data[4:6], "big"),
        "device_type": data[6] >> 4,
        "version": data[6] & 15,
        "edr_addr": format_mac(data[7:13]),
        "action": data[13],
        "battery": parse_battery(data[14:17]),
        "seq": data[17],
        "connect_way": (data[18] & 1) if len(data) > 18 else None,
        "has_charging_case": bool(data[18] & 2) if len(data) > 18 else None,
    }


def parse_target_info(tlvs):
    raw = {typ: val for typ, val in tlvs}
    info = {
        "raw": raw,
        "protocol_version": None,
        "firmware_version": None,
        "bootloader_version": None,
        "sdk_type": None,
        "sdk_name": None,
        "classic_address": None,
        "ble_address": None,
        "ble_only": None,
        "mtu_send": None,
        "mtu_receive": None,
        "expand_raw": None,
        "features": {},
    }
    if 0 in raw and raw[0]:
        info["protocol_version"] = f"{raw[0][0] >> 4}.{raw[0][0] & 15}"
    if 2 in raw and len(raw[2]) >= 6:
        info["classic_address"] = format_mac(raw[2][:6])
    if 5 in raw:
        info["firmware_version"] = format_version(raw[5])
    if 6 in raw and raw[6]:
        info["sdk_type"] = raw[6][0]
        info["sdk_name"] = SDK_TYPES.get(info["sdk_type"], f"SDK {info['sdk_type']}")
    if 7 in raw:
        info["bootloader_version"] = format_version(raw[7])
    if 13 in raw:
        mtu = raw[13]
        if len(mtu) >= 4:
            info["mtu_send"] = int.from_bytes(mtu[0:2], "big")
            info["mtu_receive"] = int.from_bytes(mtu[2:4], "big")
        elif len(mtu) >= 2:
            info["mtu_send"] = info["mtu_receive"] = int.from_bytes(mtu[0:2], "big")
    if 17 in raw and len(raw[17]) >= 7:
        info["ble_only"] = raw[17][0] == 1
        info["ble_address"] = format_mac(raw[17][1:7])
    if 19 in raw and raw[19]:
        a = raw[19][0]
        b = raw[19][1] if len(raw[19]) > 1 else 0
        info["expand_raw"] = raw[19].hex(" ")
        info["features"] = {
            "md5": bool(a & 0x01),
            "game_mode": bool(a & 0x02),
            "find_device": bool(a & 0x04),
            "sound_card": bool(a & 0x08),
            "no_eq": bool(a & 0x10),
            "external_flash": bool(a & 0x20),
            "anc": bool(a & 0x40),
            "hearing_assist": bool(b & 0x01),
            "adaptive_anc": bool(b & 0x02),
            "device_config": bool(b & 0x04),
            "wind_noise_detection": bool(b & 0x20),
            "vocal_booster": bool(b & 0x40),
            "dual_connection": bool(b & 0x80),
        }
    return info


class JieliBle:
    def __init__(self, address, debug=False, on_notify=None, on_disconnect=None):
        self.address = address
        self.debug = debug
        self.client = None
        self._q = None
        self._buf = bytearray()
        self._sn = 0
        self.authenticated = False
        self._closing = False
        self.on_notify = on_notify
        self.on_disconnect = on_disconnect

    def _log(self, *args):
        if self.debug:
            print(*args)

    def _notify(self, _channel, data):
        raw = bytes(data)
        self._log("  <<", raw.hex(" "))
        if self._q is not None:
            self._q.put_nowait(raw)
        param = self._extract_notify(raw)
        if param is not None and self.on_notify is not None:
            try:
                self.on_notify(param)
            except Exception as exc:
                self._log("notify callback error", exc)

    def _extract_notify(self, raw):
        if len(raw) < 8 or raw[:3] != b"\xfe\xdc\xba":
            return None
        flags, op = raw[3], raw[4]
        plen = int.from_bytes(raw[5:7], "big")
        if len(raw) < 7 + plen + 1:
            return None
        body = raw[7:7 + plen]
        if flags & 0x80 and op == OP_ADV_DEVICE_NOTIFY and body:
            return parse_notify_param(body[1:])
        return None

    def _disconnected(self, _client):
        self.authenticated = False
        if not self._closing and self.on_disconnect is not None:
            try:
                self.on_disconnect()
            except Exception as exc:
                self._log("disconnect callback error", exc)

    def _next_sn(self):
        self._sn = (self._sn + 1) & 0xFF
        return self._sn

    async def connect(self):
        self._q = asyncio.Queue()
        self._buf.clear()
        self._closing = False
        self.client = BleakClient(self.address, timeout=20.0, disconnected_callback=self._disconnected)
        await self.client.connect()
        await self.client.start_notify(AE02, self._notify)

    async def disconnect(self):
        self._closing = True
        if self.client is not None:
            try:
                await self.client.stop_notify(AE02)
            except Exception:
                pass
            try:
                await self.client.disconnect()
            except Exception:
                pass
            self.client = None
        self.authenticated = False

    async def _recv_packet(self, timeout):
        loop = asyncio.get_running_loop()
        deadline = loop.time() + timeout
        while True:
            while self._buf:
                if self._buf[0] == 0xFE:
                    if len(self._buf) < 7:
                        break
                    plen = int.from_bytes(self._buf[5:7], "big")
                    total = 7 + plen + 1
                    if len(self._buf) < total:
                        break
                    pkt = bytes(self._buf[:total])
                    del self._buf[:total]
                    return "rcsp", pkt
                if self._buf[0] in (0, 1):
                    if len(self._buf) < 17:
                        break
                    pkt = bytes(self._buf[:17])
                    del self._buf[:17]
                    return "auth", pkt
                if self._buf[0] == 2:
                    if len(self._buf) < 5:
                        break
                    pkt = bytes(self._buf[:5])
                    del self._buf[:5]
                    return "auth", pkt
                del self._buf[0]
            remain = deadline - loop.time()
            if remain <= 0:
                return None, None
            try:
                self._buf.extend(await asyncio.wait_for(self._q.get(), remain))
            except asyncio.TimeoutError:
                return None, None

    async def _recv_auth(self, timeout=3.0):
        loop = asyncio.get_running_loop()
        deadline = loop.time() + timeout
        while True:
            remain = deadline - loop.time()
            if remain <= 0:
                return None
            try:
                kind, pkt = await self._recv_packet(remain)
            except asyncio.TimeoutError:
                return None
            if kind is None:
                return None
            if kind == "auth":
                return pkt
            self._log("  skip during auth", pkt.hex(" "))

    async def auth(self):
        await self.client.write_gatt_char(AE01, RESET, response=False)
        await asyncio.sleep(0.1)
        challenge = b"\x00" + secrets.token_bytes(16)
        await self.client.write_gatt_char(AE01, challenge, response=False)
        pkt = await self._recv_auth(3.0)
        if pkt != encrypted_challenge(challenge):
            raise JieliError("Device challenge verification failed")
        await self.client.write_gatt_char(AE01, PASS, response=False)
        pkt = await self._recv_auth(3.0)
        if pkt is None or pkt[0] != 0:
            raise JieliError("Device did not return an authentication challenge")
        await self.client.write_gatt_char(AE01, encrypted_challenge(pkt), response=False)
        pkt = await self._recv_auth(3.0)
        if pkt != PASS:
            raise JieliError("Authentication was rejected by the device")
        self.authenticated = True

    @staticmethod
    def _parse_rcsp(pkt):
        flags, op = pkt[3], pkt[4]
        data = pkt[7:-1]
        if flags & 0x80:
            return {"kind": "cmd", "flags": flags, "op": op, "sn": data[0], "payload": data[1:]}
        return {"kind": "rsp", "flags": flags, "op": op, "status": data[0], "sn": data[1], "payload": data[2:]}

    async def _wait_response(self, op, sn, timeout=3.0):
        loop = asyncio.get_running_loop()
        deadline = loop.time() + timeout
        while True:
            remain = deadline - loop.time()
            if remain <= 0:
                return None
            try:
                kind, pkt = await self._recv_packet(remain)
            except asyncio.TimeoutError:
                return None
            if kind is None:
                return None
            if kind != "rcsp":
                self._log("  unexpected auth packet", pkt.hex(" "))
                continue
            frame = self._parse_rcsp(pkt)
            self._log("  frame", frame)
            if frame["kind"] == "rsp" and frame["op"] == op and frame["sn"] == sn:
                return frame
            if frame["kind"] == "cmd" and frame["op"] == OP_ADV_DEVICE_NOTIFY:
                continue

    def _frame(self, op, payload=b"", sn=None):
        if sn is None:
            sn = self._next_sn()
        body = bytes([sn]) + payload
        frame = bytes.fromhex("fedcba") + bytes([0xC0, op]) + len(body).to_bytes(2, "big") + body + b"\xef"
        self._log("  >>", frame.hex(" "))
        return frame, sn

    async def send(self, op, payload=b""):
        frame, _sn = self._frame(op, payload)
        await self.client.write_gatt_char(AE01, frame, response=False)

    async def request(self, op, payload=b"", sn=None, timeout=3.0):
        frame, sn = self._frame(op, payload, sn)
        await self.client.write_gatt_char(AE01, frame, response=False)
        return await self._wait_response(op, sn, timeout)

    async def modify_adv_info(self, typ, value):
        payload = bytes([len(value) + 1, typ]) + value
        rsp = await self.request(OP_ADV_SETTINGS, payload)
        if rsp is None:
            raise JieliError("No response from earbuds")
        result = rsp["payload"][0] if rsp["payload"] else -1
        if rsp["status"] != 0 or result not in (0,):
            raise JieliError(f"Device rejected the change (status {rsp['status']}, result {result})")
        return rsp["status"], result

    async def get_sys_info(self, mask, function=0xFF):
        payload = bytes([function]) + mask.to_bytes(4, "big")
        rsp = await self.request(OP_GET_SYS_INFO, payload)
        if rsp is None or rsp["status"] != 0:
            raise JieliError("Could not read settings from earbuds")
        data = rsp["payload"]
        return (data[0] if data else None), parse_tlvs(data[1:])

    async def get_all_voice_modes(self):
        _, attrs = await self.get_sys_info(0x4000)
        modes = []
        for typ, val in attrs:
            if typ == 14 and val:
                count = val[0]
                for i in range(count):
                    vm = parse_voice_mode(val[1 + i * 9:10 + i * 9])
                    if vm:
                        modes.append(vm)
        return modes

    async def get_current_voice_mode(self):
        _, attrs = await self.get_sys_info(0x2000)
        for typ, val in attrs:
            if typ == 13:
                return parse_voice_mode(val)
        return None

    async def set_voice_mode(self, vm):
        payload = b"\xff" + bytes([10, 13]) + pack_voice_mode(vm)
        rsp = await self.request(OP_SET_SYS_INFO, payload)
        if rsp is None:
            raise JieliError("No response from earbuds")
        if rsp["status"] != 0:
            raise JieliError(f"Device rejected the noise control mode (status {rsp['status']})")
        return rsp["status"], rsp["payload"]

    async def set_work_mode(self, mode):
        return await self.modify_adv_info(5, bytes([mode]))

    async def get_eq_info(self):
        _, attrs = await self.get_sys_info(0x1010)
        out = {"current": None, "preset": None}
        for typ, val in attrs:
            if typ == 4:
                out["current"] = parse_eq_current(val)
            elif typ == 12:
                out["preset"] = parse_eq_preset(val)
        return out

    async def set_eq(self, mode, gains=None, dynamic=False):
        gains = list(gains) if gains is not None else [0] * 10
        raw = bytes([(mode | 0x80) if dynamic else mode])
        if dynamic:
            raw += bytes([len(gains)]) + bytes(g & 0xFF for g in gains)
        else:
            raw += bytes(g & 0xFF for g in gains)
        payload = b"\xff" + bytes([len(raw) + 1, 4]) + raw
        rsp = await self.request(OP_SET_SYS_INFO, payload)
        if rsp is None:
            raise JieliError("No response from earbuds")
        if rsp["status"] != 0:
            raise JieliError(f"Device rejected the equalizer setting (status {rsp['status']})")
        return rsp["status"], rsp["payload"]

    async def find_device(self, op=1, timeout_sec=10, way=0, player=1):
        payload = bytes([1, op]) + int(timeout_sec).to_bytes(2, "big") + bytes([way, player])
        rsp = await self.request(OP_SEARCH_DEVICE, payload)
        if rsp is None:
            raise JieliError("No response from earbuds")
        result = rsp["payload"][0] if rsp["payload"] else 0
        if rsp["status"] != 0 or result != 0:
            raise JieliError(f"Find device failed (status {rsp['status']}, result {result})")
        return rsp["status"], result

    async def stop_find_device(self):
        return await self.find_device(op=0, timeout_sec=0, way=0, player=0)

    async def get_adv_info(self):
        rsp = await self.request(OP_ADV_GET_INFO, b"\xff\xff\xff\xff")
        if rsp is None or rsp["status"] != 0:
            raise JieliError("Could not read device information")
        return parse_tlvs(rsp["payload"])

    async def get_adv_state(self):
        return parse_adv_info(await self.get_adv_info())

    async def get_adv_name(self):
        for typ, val in await self.get_adv_info():
            if typ == 1:
                return val.split(b"\x00", 1)[0].decode("utf-8", "replace")
        return None

    async def set_adv_name(self, name):
        data = name.encode("utf-8")
        if not data or len(data) > 32:
            raise JieliError("Device name must be between 1 and 32 bytes")
        rsp = await self.request(OP_ADV_SETTINGS, bytes([len(data) + 1, 1]) + data)
        if rsp is None:
            raise JieliError("No response from earbuds")
        result = rsp["payload"][0] if rsp["payload"] else -1
        if rsp["status"] != 0 or result != 0:
            raise JieliError(f"Device rejected the new name (status {rsp['status']}, result {result})")
        return rsp["status"], result

    async def set_key_setting(self, key_num, action, function):
        return await self.modify_adv_info(2, bytes([key_num & 0xFF, action & 0xFF, function & 0xFF]))

    async def get_target_info(self):
        rsp = await self.request(OP_GET_TARGET_INFO, bytes.fromhex("ffffffff00"), timeout=4.0)
        if rsp is None or rsp["status"] != 0:
            raise JieliError("Could not read firmware information")
        return parse_target_info(parse_tlvs(rsp["payload"]))

    async def reboot(self):
        await self.send(OP_REBOOT, b"\x00")

    async def read_gap_name(self):
        return bytes(await self.client.read_gatt_char(GAP_NAME))
