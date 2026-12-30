import asyncio, sys
sys.path.insert(0, r"C:\Users\lenovo\AppData\Local\Temp\opencode\ultima")
from jieli_ble import JieliBle

async def main():
    c = JieliBle("C6:FB:4E:B0:4A:29", debug=False)
    await c.connect()
    try:
        await c.auth()
        rsp = await c.request(3, bytes.fromhex("ffffffff00"), timeout=4.0)
        print("target info rsp:", rsp)
        if rsp:
            open(r"C:\Users\lenovo\AppData\Local\Temp\opencode\ultima\target_info_payload.bin","wb").write(rsp["payload"])
            print("len", len(rsp["payload"]), "hex", rsp["payload"].hex(" "))
    finally:
        await c.disconnect()

asyncio.run(main())
