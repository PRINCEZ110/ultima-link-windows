import asyncio
from bleak import BleakScanner, BleakClient


async def main():
    print("scanning 8s...")
    devices = await BleakScanner.discover(timeout=8.0, return_adv=True)
    for addr, (d, adv) in devices.items():
        print(addr, d.name, adv.rssi, "uuids=", adv.service_uuids, "mfg=", {k: v.hex() for k, v in adv.manufacturer_data.items()})
    print("total", len(devices))


asyncio.run(main())


