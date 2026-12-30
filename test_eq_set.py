import asyncio
import sys

sys.path.insert(0, r"C:\Users\lenovo\AppData\Local\Temp\opencode\ultima")
from jieli_ble import JieliBle, EQ_MODES

ADDR = "C6:FB:4E:B0:4A:29"


async def main():
    ble = JieliBle(ADDR, debug="-v" in sys.argv)
    await ble.connect()
    try:
        await ble.auth()
        eq = await ble.get_eq_info()
        orig = eq["current"]
        print("orig:", orig, EQ_MODES.get(orig["mode"]))
        print("set Standard:", await ble.set_eq(0))
        await asyncio.sleep(0.3)
        cur = (await ble.get_eq_info())["current"]
        print("after set Standard:", cur, EQ_MODES.get(cur["mode"]))
        print("restore:", await ble.set_eq(orig["mode"], orig["gains"]))
        await asyncio.sleep(0.3)
        cur = (await ble.get_eq_info())["current"]
        print("after restore:", cur, EQ_MODES.get(cur["mode"]))
    finally:
        await ble.disconnect()


asyncio.run(main())
