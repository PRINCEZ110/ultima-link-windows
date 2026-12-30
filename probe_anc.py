import asyncio
import sys

sys.path.insert(0, r"C:\Users\lenovo\AppData\Local\Temp\opencode\ultima")
from jieli_ble import JieliBle, VOICE_MODES

ADDR = "C6:FB:4E:B0:4A:29"


async def main():
    ble = JieliBle(ADDR, debug="-v" in sys.argv)
    await ble.connect()
    try:
        await ble.auth()
        all_modes = await ble.get_all_voice_modes()
        cur = await ble.get_current_voice_mode()
        print("all_voice_modes:", all_modes)
        print("current_voice_mode:", cur)
        if cur:
            print("current_name:", VOICE_MODES.get(cur["mode"], "?"))
    finally:
        await ble.disconnect()


asyncio.run(main())
