import asyncio
import secrets
import sys

from bleak import BleakClient
try:
    from auth_kat import encrypted_challenge
except ImportError:
    sys.path.insert(0, r"C:\Users\lenovo\AppData\Local\Temp\opencode\ultima")
    from auth_kat import encrypted_challenge

ADDR = "C6:FB:4E:B0:4A:29"
AE00 = "0000ae00-0000-1000-8000-00805f9b34fb"
AE01 = "0000ae01-0000-1000-8000-00805f9b34fb"
AE02 = "0000ae02-0000-1000-8000-00805f9b34fb"
RESET = bytes.fromhex("fedcbac00600020001ef")
PASS = b"\x02pass"

q: asyncio.Queue
buf = bytearray()


def notify(_ch, data: bytearray):
    print("  << NOTIFY", bytes(data).hex(" "))
    q.put_nowait(bytes(data))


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
            print("  unknown byte in stream:", hex(buf[0]))
            del buf[0]
        remain = deadline - loop.time()
        if remain <= 0:
            return None, None
        data = await asyncio.wait_for(q.get(), remain)
        buf.extend(data)


async def recv_auth(timeout=3.0):
    while True:
        kind, pkt = await recv_packet(timeout)
        if kind is None:
            return None
        if kind == "auth":
            return pkt
        print("  (skip rcsp during auth)", pkt.hex(" "))


async def main():
    global q
    q = asyncio.Queue()
    client = BleakClient(ADDR, timeout=20.0)
    print("connecting...")
    await client.connect()
    print("connected", client.is_connected)
    await client.start_notify(AE02, notify)
    print("notify enabled")

    print("write RESET")
    await client.write_gatt_char(AE01, RESET, response=False)
    await asyncio.sleep(0.15)

    challenge = b"\x00" + secrets.token_bytes(16)
    print("write CHALLENGE", challenge.hex(" "))
    await client.write_gatt_char(AE01, challenge, response=False)

    pkt = await recv_auth(3.0)
    print("got", pkt.hex(" ") if pkt else None)
    if not pkt or pkt[0] != 1:
        print("unexpected first auth reply")
        await client.disconnect()
        return
    expected = encrypted_challenge(challenge)
    print("expected", expected.hex(" "))
    print("device echo matches:", pkt == expected)
    if pkt != expected:
        await client.disconnect()
        return

    print("write PASS")
    await client.write_gatt_char(AE01, PASS, response=False)
    pkt = await recv_auth(3.0)
    print("got challenge", pkt.hex(" ") if pkt else None)
    if not pkt or pkt[0] != 0:
        await client.disconnect()
        return

    resp = encrypted_challenge(pkt)
    print("write RESPONSE", resp.hex(" "))
    await client.write_gatt_char(AE01, resp, response=False)
    pkt = await recv_auth(3.0)
    print("got final", pkt.hex(" ") if pkt else None)
    if pkt != PASS:
        print("AUTH FAILED")
        await client.disconnect()
        return
    print("AUTH SUCCESS")

    k, _ = await recv_packet(1.0)
    print("extra after auth:", k)

    name = "AdoBoom 141".encode()
    ltv = bytes([len(name) + 1, 1]) + name
    payload = bytes([0x00]) + ltv
    frame = bytes.fromhex("fedcba") + bytes([0xC0, 0xC0]) + len(payload).to_bytes(2, "big") + payload + b"\xef"
    print("write RENAME frame", frame.hex(" "))
    await client.write_gatt_char(AE01, frame, response=False)
    for i in range(4):
        kind, pkt = await recv_packet(2.0)
        if kind is None:
            print("  no more packets")
            break
        print("  got", kind, pkt.hex(" "))

    try:
        val = await client.read_gatt_char("00002a00-0000-1000-8000-00805f9b34fb")
        print("GAP device name:", bytes(val))
    except Exception as e:
        print("read GAP name failed", e)

    await client.disconnect()
    print("disconnected")


asyncio.run(main())
