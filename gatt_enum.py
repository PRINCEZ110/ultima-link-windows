import asyncio
from bleak import BleakClient

ADDR = "C6:FB:4E:B0:4A:29"


async def main():
    client = BleakClient(ADDR, timeout=20.0)
    print("connecting...")
    await client.connect()
    print("connected:", client.is_connected)
    for svc in client.services:
        print("SERVICE", svc.uuid, svc.description, "handle", getattr(svc, "handle", "?"))
        for ch in svc.characteristics:
            print("  CHAR", ch.uuid, ch.properties, "handle", getattr(ch, "handle", "?"), "desc", ch.description)
            for d in ch.descriptors:
                print("    DESC", d.uuid, d.handle)
    await client.disconnect()
    print("disconnected")


asyncio.run(main())
