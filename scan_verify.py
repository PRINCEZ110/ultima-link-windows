import asyncio
from bleak import BleakScanner

async def main():
    seen = {}
    def cb(dev, adv):
        if dev.address.upper() == "C6:FB:4E:B0:4A:29":
            seen[(dev.name, adv.local_name)] = adv.rssi
    s = BleakScanner(detection_callback=cb)
    await s.start()
    await asyncio.sleep(6)
    await s.stop()
    print(seen)

asyncio.run(main())
