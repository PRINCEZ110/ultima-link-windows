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
        cur = eq["current"]
        print("current:", cur and {**cur, "mode": EQ_MODES.get(cur["mode"], cur["mode"])})
        preset = eq["preset"]
        if preset:
            print("freqs:", preset["freqs"])
            for p in preset["presets"]:
                print(f"  {p['mode']} {EQ_MODES.get(p['mode'], '?'):8} dynamic={p['dynamic']} gains={p['gains']}")
        else:
            print("preset: None")
    finally:
        await ble.disconnect()


asyncio.run(main())
