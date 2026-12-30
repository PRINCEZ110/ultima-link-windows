import asyncio
import secrets
import sys

from bleak import BleakClient

sys.path.insert(0, r"C:\Users\lenovo\AppData\Local\Temp\opencode\ultima")
from auth_kat import encrypted_challenge

AE01 = "0000ae01-0000-1000-8000-00805f9b34fb"
AE02 = "0000ae02-0000-1000-8000-00805f9b34fb"
GAP_NAME = "00002a00-0000-1000-8000-00805f9b34fb"
RESET = bytes.fromhex("fedcbac00600020001ef")
PASS = b"\x02pass"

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


def parse_tlvs(data):
    out = []
    i = 0
    while i + 2 <= len(data):
        ln = data[i]
        if ln == 0:
            break
        typ = data[i + 1]
        val = data[i + 2:i + 1 + ln]
        out.append((typ, val))
        i += 1 + ln
    return out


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
    return bytes([vm["mode"]]) + vm["left_max"].to_bytes(2, "big") + vm["right_max"].to_bytes(2, "big") + vm["left_cur"].to_bytes(2, "big") + vm["right_cur"].to_bytes(2, "big")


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
    freqs = [int.from_bytes(data[1 + i * 2:3 + i * 2], "big") for i in range(n)]
    pos = 1 + n * 2
    presets = []
    while pos < len(data) and len(presets) < 7 and pos + 1 + n <= len(data):
        raw_mode = data[pos]
        gains = [b - 256 if b > 127 else b for b in data[pos + 1:pos + 1 + n]]
        presets.append({"mode": raw_mode & 0x7F, "dynamic": bool(raw_mode & 0x80), "gains": gains})
        pos += 1 + n
    return {"freqs": freqs, "presets": presets}


class JieliBle:
    def __init__(self, address, debug=False):
        self.address = address
        self.debug = debug
        self.client = None
        self._q = None
        self._buf = bytearray()
        self._sn = 0
        self.authenticated = False

    def _log(self, *a):
        if self.debug:
            print(*a)

    def _notify(self, _ch, data):
        raw = bytes(data)
        self._log("  <<", raw.hex(" "))
        self._q.put_nowait(raw)

    def _next_sn(self):
        self._sn = (self._sn + 1) & 0xFF
        return self._sn

    async def connect(self):
        self._q = asyncio.Queue()
        self._buf.clear()
        self.client = BleakClient(self.address, timeout=20.0)
        await self.client.connect()
        await self.client.start_notify(AE02, self._notify)

    async def disconnect(self):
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
            kind, pkt = await self._recv_packet(remain)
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
            raise RuntimeError(f"challenge verify failed: {pkt!r}")
        await self.client.write_gatt_char(AE01, PASS, response=False)
        pkt = await self._recv_auth(3.0)
        if pkt is None or pkt[0] != 0:
            raise RuntimeError(f"bad device challenge: {pkt!r}")
        await self.client.write_gatt_char(AE01, encrypted_challenge(pkt), response=False)
        pkt = await self._recv_auth(3.0)
        if pkt != PASS:
            raise RuntimeError(f"auth failed: {pkt!r}")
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
            kind, pkt = await self._recv_packet(remain)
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

    async def request(self, op, payload=b"", sn=None, timeout=3.0):
        if sn is None:
            sn = self._next_sn()
        body = bytes([sn]) + payload
        frame = bytes.fromhex("fedcba") + bytes([0xC0, op]) + len(body).to_bytes(2, "big") + body + b"\xef"
        self._log("  >>", frame.hex(" "))
        await self.client.write_gatt_char(AE01, frame, response=False)
        return await self._wait_response(op, sn, timeout)

    async def modify_adv_info(self, typ, value):
        payload = bytes([len(value) + 1, typ]) + value
        rsp = await self.request(OP_ADV_SETTINGS, payload)
        if rsp is None:
            raise RuntimeError("no response to modify adv info")
        result = rsp["payload"][0] if rsp["payload"] else -1
        return rsp["status"], result

    async def get_sys_info(self, mask, function=0xFF):
        payload = bytes([function]) + mask.to_bytes(4, "big")
        rsp = await self.request(OP_GET_SYS_INFO, payload)
        if rsp is None or rsp["status"] != 0:
            raise RuntimeError(f"get sys info failed: {rsp}")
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
            raise RuntimeError("no response to set voice mode")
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
        gains = gains or [0] * 10
        raw = bytes([(mode | 0x80) if dynamic else mode])
        if dynamic:
            raw += bytes([len(gains)]) + bytes(g & 0xFF for g in gains)
        else:
            raw += bytes(g & 0xFF for g in gains)
        payload = b"\xff" + bytes([len(raw) + 1, 4]) + raw
        rsp = await self.request(OP_SET_SYS_INFO, payload)
        if rsp is None:
            raise RuntimeError("no response to set eq")
        return rsp["status"], rsp["payload"]

    async def find_device(self, op=1, timeout_sec=60, way=0, player=1):
        payload = bytes([1, op]) + timeout_sec.to_bytes(2, "big") + bytes([way, player])
        rsp = await self.request(OP_SEARCH_DEVICE, payload)
        if rsp is None:
            raise RuntimeError("no response to search device")
        result = rsp["payload"][0] if rsp["payload"] else -1
        return rsp["status"], result

    async def stop_find_device(self):
        return await self.find_device(op=0, timeout_sec=0, way=0, player=0)

    async def get_adv_info(self):
        rsp = await self.request(OP_ADV_GET_INFO, b"\xff\xff\xff\xff")
        if rsp is None or rsp["status"] != 0:
            raise RuntimeError(f"get adv info failed: {rsp}")
        return parse_tlvs(rsp["payload"])

    async def get_adv_name(self):
        for typ, val in await self.get_adv_info():
            if typ == 1:
                return val.decode("utf-8", "replace")
        return None

    async def set_adv_name(self, name):
        data = name.encode("utf-8")
        rsp = await self.request(OP_ADV_SETTINGS, bytes([len(data) + 1, 1]) + data)
        if rsp is None:
            raise RuntimeError("no response to set adv name")
        result = rsp["payload"][0] if rsp["payload"] else -1
        return rsp["status"], result

    async def reboot(self, timeout=2.0):
        return await self.request(OP_REBOOT, b"\x00", timeout=timeout)

    async def read_gap_name(self):
        return bytes(await self.client.read_gatt_char(GAP_NAME))
