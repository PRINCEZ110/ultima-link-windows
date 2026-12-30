import asyncio
import secrets
import sys

from bleak import BleakClient

sys.path.insert(0, r"C:\Users\lenovo\AppData\Local\Temp\opencode\ultima")
from auth_kat import encrypted_challenge

ADDR = "C6:FB:4E:B0:4A:29"
AE01 = "0000ae01-0000-1000-8000-00805f9b34fb"
AE02 = "0000ae02-0000-1000-8000-00805f9b34fb"
GAP_NAME = "00002a00-0000-1000-8000-00805f9b34fb"
RESET = bytes.fromhex("fedcbac00600020001ef")
PASS = b"\x02pass"

q = None
buf = bytearray()


def notify(_ch, data):
    print("  <<", bytes(data).hex(" "))
    q.put_nowait(bytes(data))


def parse_frame(pkt):
    flags, op, plen = pkt[3], pkt[4], int.from_bytes(pkt[5:7], "big")
    data = pkt[7:-1]
    if flags & 0x80:
        return {"type": "cmd", "flags": flags, "op": op, "sn": data[0], "payload": data[1:]}
    return {"type": "rsp", "flags": flags, "op": op, "status": data[0], "sn": data[1], "payload": data[2:]}


async def recv_packet(timeout=3.0):
    loop = asyncio.get_running_loop()
    deadline = loop.time() + timeout
    while True:
        while buf:
            if buf[0] == 0xFE:
                if len(buf) < 7:
                    break
                plen = int.from_bytes(buf[5:7], "big")
                total = 7 + plen + 1
                if len(buf) < total:
                    break
                pkt = bytes(buf[:total])
                del buf[:total]
                return "rcsp", pkt
            if buf[0] in (0, 1):
                if len(buf) < 17:
                    break
                pkt = bytes(buf[:17])
                del buf[:17]
                return "auth", pkt
            if buf[0] == 2:
                if len(buf) < 5:
                    break
                pkt = bytes(buf[:5])
                del buf[:5]
                return "auth", pkt
            del buf[0]
        remain = deadline - loop.time()
        if remain <= 0:
            return None, None
        buf.extend(await asyncio.wait_for(q.get(), remain))


async def wait_response(op, timeout=3.0):
    loop = asyncio.get_running_loop()
    deadline = loop.time() + timeout
    while True:
        kind, pkt = await recv_packet(max(0.01, deadline - loop.time()))
        if kind is None:
            return None
        frame = parse_frame(pkt)
        if kind == "rcsp" and frame["type"] == "rsp" and frame["op"] == op:
            print("  RSP", frame)
            return frame


async def auth(client):
    await client.write_gatt_char(AE01, RESET, response=False)
    await asyncio.sleep(0.15)
    challenge = b"\x00" + secrets.token_bytes(16)
    await client.write_gatt_char(AE01, challenge, response=False)
    while True:
        kind, pkt = await recv_packet()
        if kind == "auth":
            break
    assert pkt == encrypted_challenge(challenge), "challenge echo mismatch"
    await client.write_gatt_char(AE01, PASS, response=False)
    while True:
        kind, pkt = await recv_packet()
        if kind == "auth":
            break
    assert pkt[0] == 0
    await client.write_gatt_char(AE01, encrypted_challenge(pkt), response=False)
    while True:
        kind, pkt = await recv_packet()
        if kind == "auth":
            break
    assert pkt == PASS
    print("AUTH OK")


def send_frame(client, op, payload, sn=0):
    body = bytes([sn]) + payload
    frame = bytes.fromhex("fedcba") + bytes([0xC0, op]) + len(body).to_bytes(2, "big") + body + b"\xef"
    return client.write_gatt_char(AE01, frame, response=False)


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


async def main():
    global q
    q = asyncio.Queue()
    client = BleakClient(ADDR, timeout=20.0)
    await client.connect()
    await client.start_notify(AE02, notify)
    print("connected")
    try:
        await auth(client)
        print("GET ADV INFO before")
        await send_frame(client, 0xC1, bytes.fromhex("ffffffff"), sn=1)
        rsp = await wait_response(0xC1, 3.0)
        if rsp:
            print("ADV TLVs before:", [(t, v) for t, v in parse_tlvs(rsp["payload"])])

        try:
            print("GAP name:", bytes(await client.read_gatt_char(GAP_NAME)))
        except Exception as e:
            print("GAP read err", e)

        name = "AdoBoom 141".encode()
        ltv = bytes([len(name) + 1, 1]) + name
        print("SET ADV INFO")
        await send_frame(client, 0xC0, ltv, sn=2)
        rsp = await wait_response(0xC0, 3.0)
        if rsp:
            print("SET result:", rsp["status"], list(rsp["payload"]))

        print("GET ADV INFO after")
        await send_frame(client, 0xC1, bytes.fromhex("ffffffff"), sn=3)
        rsp = await wait_response(0xC1, 3.0)
        if rsp:
            print("ADV TLVs after:", [(t, v) for t, v in parse_tlvs(rsp["payload"])])

        try:
            print("GAP name after:", bytes(await client.read_gatt_char(GAP_NAME)))
        except Exception as e:
            print("GAP read err", e)
    finally:
        await client.disconnect()
        print("disconnected")


asyncio.run(main())
