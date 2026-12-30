import asyncio
import sys

sys.path.insert(0, r"C:\Users\lenovo\AppData\Local\Temp\opencode\ultima")
from jieli_ble import JieliBle, VOICE_MODES, WORK_MODES

ADDR = "C6:FB:4E:B0:4A:29"


async def main():
    ble = JieliBle(ADDR, debug="-v" in sys.argv)
    await ble.connect()
    try:
        await ble.auth()
        modes = {m["mode"]: m for m in await ble.get_all_voice_modes()}
        print("modes:", modes)
        original = 0
        for target in (1, 2, 0):
            status, payload = await ble.set_voice_mode(modes[target])
            await asyncio.sleep(0.4)
            cur = await ble.get_current_voice_mode()
            print(f"set {VOICE_MODES[target]}: status={status} payload={payload.hex()} -> current={cur and VOICE_MODES.get(cur['mode'])}")
        adv = dict(await ble.get_adv_info())
        original_work = adv.get(5, b"\x01")[0]
        print("work mode original:", WORK_MODES.get(original_work, original_work))
        for target in (2, 1):
            status, result = await ble.set_work_mode(target)
            await asyncio.sleep(0.4)
            adv = dict(await ble.get_adv_info())
            cur = adv.get(5, b"\x00")[0]
            print(f"set work {WORK_MODES[target]}: status={status} result={result} -> current={WORK_MODES.get(cur, cur)}")
        if original_work not in (1, 2):
            await ble.set_work_mode(original_work)
    finally:
        await ble.disconnect()


asyncio.run(main())
