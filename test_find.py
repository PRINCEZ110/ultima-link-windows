import asyncio
import sys

sys.path.insert(0, r"C:\Users\lenovo\AppData\Local\Temp\opencode\ultima")
from jieli_ble import JieliBle

ADDR = "C6:FB:4E:B0:4A:29"


async def main():
    ble = JieliBle(ADDR, debug="-v" in sys.argv)
    await ble.connect()
    try:
        await ble.auth()
        print("status before:", await ble.request(25, b"\x02\x00\x00\x00\x00\x00"))
        print("start:", await ble.find_device(op=1, timeout_sec=5, way=0, player=1))
        await asyncio.sleep(1.5)
        print("status during:", await ble.request(25, b"\x02\x00\x00\x00\x00\x00"))
        await asyncio.sleep(1.0)
        print("stop:", await ble.stop_find_device())
    finally:
        await ble.disconnect()


asyncio.run(main())
