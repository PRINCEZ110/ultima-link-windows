import asyncio
from bleak import BleakScanner

async def main():
    def cb(dev, adv):
        if dev.address.upper() == "C6:FB:4E:B0:4A:29":
            print("addr", dev.address, "dev.name", repr(dev.name), "local_name", repr(adv.local_name), "rssi", adv.rssi, "data", adv.manufacturer_data)
    scanner = BleakScanner(detection_callback=cb)
    await scanner.start()
    await asyncio.sleep(8)
    await scanner.stop()

asyncio.run(main())
