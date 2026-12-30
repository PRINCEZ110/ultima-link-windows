import asyncio
from winrt.windows.devices.bluetooth import BluetoothDevice

async def main():
    for addr in (0xC6FB4EF4F3B1,):
        dev = await BluetoothDevice.from_bluetooth_address_async(addr)
        print("device", dev)
        if dev:
            print("name", repr(dev.name), "id", dev.device_id, "conn", dev.connection_status, "class", getattr(dev, "bluetooth_address_type", None))

asyncio.run(main())
