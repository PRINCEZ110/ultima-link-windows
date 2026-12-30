import asyncio
import sys

from bleak import BleakScanner

sys.path.insert(0, r"C:\Users\lenovo\AppData\Local\Temp\opencode\ultima")
from jieli_ble import JieliBle

ADDR = "C6:FB:4E:B0:4A:29"
TARGET = "AdoBoom 141"


async def main():
    c = JieliBle(ADDR, debug=True)
    await c.connect()
    try:
        await c.auth()
        print("AUTH OK")
        print("stored ADV name:", repr(await c.get_adv_name()))
        print("GAP name:", repr((await c.read_gap_name()).decode("utf-8", "replace")))
        status, result = await c.set_adv_name(TARGET)
        print("set name status/result:", status, result)
        print("stored ADV name now:", repr(await c.get_adv_name()))
        rsp = await c.reboot()
        print("reboot response:", rsp)
    finally:
        await c.disconnect()
    print("waiting for reboot...")
    await asyncio.sleep(8)

    found = {}
    stop = asyncio.Event()

    def cb(dev, adv):
        if dev.address.upper() == ADDR:
            prev = found.get(dev.address)
            cur = (dev.name, adv.local_name)
            if prev != cur:
                found[dev.address] = cur
                print("ADV", dev.address, "name=", repr(dev.name), "local=", repr(adv.local_name), "rssi=", adv.rssi)

    scanner = BleakScanner(detection_callback=cb)
    await scanner.start()
    try:
        await asyncio.wait_for(stop.wait(), 12)
    except asyncio.TimeoutError:
        pass
    await scanner.stop()
    print("result:", found)


asyncio.run(main())
