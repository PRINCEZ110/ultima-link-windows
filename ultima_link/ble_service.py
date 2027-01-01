import asyncio
import threading

from bleak import BleakScanner
from PySide6.QtCore import QObject, Signal

from jieli_ble import JieliBle, JieliError, VOICE_MODES

from .products import PRODUCTS, parse_manufacturer_pid, resolve_product


class BleService(QObject):
    result = Signal(int, bool, object)
    disconnected = Signal(bool, dict)
    battery_updated = Signal(dict)

    def __init__(self, parent=None):
        super().__init__(parent)
        self._loop = None
        self._thread = None
        self._client = None
        self._lock = None
        self._info = None
        self._connecting = False
        self._manual_disconnect = True
        self._closing = False
        self._request_id = 0
        self._callbacks = {}
        self._device_pids = {}
        self.result.connect(self._dispatch_result)

    def start(self):
        if self._thread is not None:
            return
        ready = threading.Event()

        def runner():
            self._loop = asyncio.new_event_loop()
            asyncio.set_event_loop(self._loop)
            self._lock = asyncio.Lock()
            ready.set()
            self._loop.run_forever()
            pending = asyncio.all_tasks(self._loop)
            for task in pending:
                task.cancel()
            if pending:
                try:
                    self._loop.run_until_complete(asyncio.gather(*pending, return_exceptions=True))
                except Exception:
                    pass
            self._loop.close()

        self._thread = threading.Thread(target=runner, name="UltimaLinkBLE", daemon=True)
        self._thread.start()
        ready.wait(3.0)

    def stop(self):
        self._closing = True
        if self._loop is None:
            return
        try:
            future = asyncio.run_coroutine_threadsafe(self._close_client(), self._loop)
            future.result(timeout=3.0)
        except Exception:
            pass
        self._loop.call_soon_threadsafe(self._loop.stop)
        if self._thread is not None:
            self._thread.join(timeout=3.0)
        self._thread = None
        self._loop = None

    @property
    def info(self):
        return dict(self._info) if self._info else None

    @property
    def is_connected(self):
        return self._client is not None and self._client.authenticated and not self._connecting

    def _dispatch_result(self, request_id, ok, value):
        callback = self._callbacks.pop(request_id, None)
        if callback is None:
            return
        try:
            callback(ok, value)
        except Exception as exc:
            print("BLE callback error:", exc)

    def _submit(self, coroutine_factory, callback=None):
        if self._loop is None:
            if callback is not None:
                callback(False, "Bluetooth service is not running")
            return -1
        self._request_id += 1
        request_id = self._request_id
        if callback is not None:
            self._callbacks[request_id] = callback

        async def guarded():
            async with self._lock:
                return await coroutine_factory()

        try:
            future = asyncio.run_coroutine_threadsafe(guarded(), self._loop)
        except RuntimeError as exc:
            self._callbacks.pop(request_id, None)
            if callback is not None:
                callback(False, str(exc))
            return -1

        def finished(done):
            try:
                value = done.result()
                ok = True
            except Exception as exc:
                value = self._friendly_error(exc)
                ok = False
            if not self._closing:
                self.result.emit(request_id, ok, value)

        future.add_done_callback(finished)
        return request_id

    @staticmethod
    def _friendly_error(exc):
        text = str(exc) or exc.__class__.__name__
        lowered = text.lower()
        if "not found" in lowered:
            return "Device not found. Make sure the earbuds are on and nearby."
        if "timed out" in lowered or "timeout" in lowered:
            return "The earbuds did not respond in time."
        if "not connected" in lowered or "disconnected" in lowered:
            return "The earbuds are not connected."
        if "access is denied" in lowered or "access denied" in lowered:
            return "Bluetooth access was denied by Windows."
        return text.replace("BluetoothGATTService", "Bluetooth service")

    def scan(self, callback):
        async def task():
            found = await BleakScanner.discover(timeout=7.0, return_adv=True)
            devices = []
            for address, pair in found.items():
                device, adv = pair
                name = device.name or adv.local_name or ""
                service_uuids = [uuid.lower() for uuid in (adv.service_uuids or [])]
                jieli = any(uuid.startswith("0000ae00") for uuid in service_uuids)
                pid = parse_manufacturer_pid(adv.manufacturer_data)
                if pid is not None:
                    self._device_pids[address.upper()] = pid
                product = resolve_product(product_id=pid, name=name)
                label = name.lower()
                ultima = jieli or (pid in PRODUCTS) or (product is not None) or any(
                    token in label for token in ("ultima", "boom", "ado")
                )
                if not name and not jieli and product is None:
                    continue
                devices.append({
                    "address": address,
                    "name": name or (product["name"] if product else "Bluetooth device"),
                    "rssi": adv.rssi if adv.rssi is not None else -127,
                    "is_ultima": ultima,
                    "is_jieli": jieli,
                    "service_uuids": service_uuids,
                    "product_id": pid if pid in PRODUCTS else (product["product_id"] if product else None),
                    "product_name": product["name"] if product else None,
                    "product_image": product["image"] if product else None,
                })
            devices.sort(key=lambda item: (not item["is_ultima"], -item["rssi"], item["name"].lower()))
            return devices

        return self._submit(task, callback)

    async def _probe_adv_pid(self, address, timeout=2.0):
        target = address.upper()
        found_event = asyncio.Event()
        result = {"pid": None}

        def callback(dev, adv):
            if dev.address.upper() != target:
                return
            pid = parse_manufacturer_pid(adv.manufacturer_data)
            if pid is not None:
                result["pid"] = pid
                found_event.set()

        try:
            scanner = BleakScanner(detection_callback=callback)
            await scanner.start()
            try:
                await asyncio.wait_for(found_event.wait(), timeout)
            except asyncio.TimeoutError:
                pass
            finally:
                await scanner.stop()
        except Exception:
            return None
        return result["pid"]

    async def _close_client(self):
        client = self._client
        self._client = None
        if client is not None:
            try:
                await client.disconnect()
            except Exception:
                pass

    def _on_notify(self, param):
        battery = param.get("battery")
        if battery:
            self.battery_updated.emit(param)

    def _on_disconnect(self):
        if self._closing or self._connecting or self._manual_disconnect:
            return
        info = dict(self._info) if self._info else {}
        self._client = None
        self.disconnected.emit(False, info)

    def connect_device(self, address, fallback_name="", callback=None, product_id=None):
        self._manual_disconnect = False

        async def task():
            self._connecting = True
            await self._close_client()
            self._info = None
            pid = product_id if product_id in PRODUCTS else self._device_pids.get(address.upper())
            if pid is None:
                probed = await self._probe_adv_pid(address, timeout=2.0)
                if probed is not None:
                    self._device_pids[address.upper()] = probed
                    if probed in PRODUCTS:
                        pid = probed
            last_error = None
            for attempt in range(2):
                client = JieliBle(address, on_notify=self._on_notify, on_disconnect=self._on_disconnect)
                try:
                    await client.connect()
                    await client.auth()
                    self._client = client
                    state = await self._read_initial_state(client)
                    name = state["adv"].get("name") or fallback_name or "Ultima Earbuds"
                    product = resolve_product(product_id=pid, name=name)
                    resolved_pid = pid if pid in PRODUCTS else (product["product_id"] if product else None)
                    self._info = {"address": address, "name": name, "product_id": resolved_pid}
                    self._connecting = False
                    self._manual_disconnect = False
                    return {"address": address, "name": name, "product_id": resolved_pid, "state": state}
                except Exception as exc:
                    last_error = exc
                    self._client = None
                    try:
                        await client.disconnect()
                    except Exception:
                        pass
                    if attempt == 0:
                        await asyncio.sleep(0.7)
            self._connecting = False
            self._manual_disconnect = True
            raise last_error

        return self._submit(task, callback)

    async def _read_initial_state(self, client):
        state = {
            "adv": await client.get_adv_state(),
            "voice_modes": [],
            "voice_current": None,
            "eq": {"current": None, "preset": None},
            "target": None,
        }
        try:
            state["voice_modes"] = await client.get_all_voice_modes()
        except Exception:
            pass
        try:
            state["voice_current"] = await client.get_current_voice_mode()
        except Exception:
            pass
        try:
            state["eq"] = await client.get_eq_info()
        except Exception:
            pass
        try:
            state["target"] = await client.get_target_info()
        except Exception:
            state["target"] = None
        return state

    def disconnect_device(self, callback=None):
        self._manual_disconnect = True

        async def task():
            info = dict(self._info) if self._info else {}
            await self._close_client()
            self._info = None
            return info

        def done(ok, value):
            if ok:
                self.disconnected.emit(True, value or {})
            if callback is not None:
                callback(ok, value)

        return self._submit(task, done)

    def refresh(self, callback=None):
        async def task():
            if self._client is None:
                raise JieliError("The earbuds are not connected.")
            return await self._read_initial_state(self._client)

        return self._submit(task, callback)

    def refresh_adv(self, callback=None):
        async def task():
            if self._client is None:
                raise JieliError("The earbuds are not connected.")
            return await self._client.get_adv_state()

        return self._submit(task, callback)

    def set_voice_mode(self, mode, callback=None):
        async def task():
            client = self._client
            if client is None:
                raise JieliError("The earbuds are not connected.")

            async def read_current():
                try:
                    return await client.get_current_voice_mode()
                except JieliError:
                    await asyncio.sleep(0.15)
                    return await client.get_current_voice_mode()

            current = await read_current()
            if current is None:
                modes = await client.get_all_voice_modes()
                current = next((item for item in modes if item["mode"] == mode), None)
                if current is None:
                    raise JieliError("The earbuds did not report their noise control settings.")
            else:
                current = dict(current)
                current["mode"] = mode
            await client.set_voice_mode(current)
            await asyncio.sleep(0.35)
            actual = await read_current()
            if actual is None:
                raise JieliError("Could not confirm the noise control mode.")
            return actual

        return self._submit(task, callback)

    def set_work_mode(self, mode, callback=None):
        async def task():
            client = self._client
            if client is None:
                raise JieliError("The earbuds are not connected.")
            await client.set_work_mode(mode)
            await asyncio.sleep(0.25)
            adv = await client.get_adv_state()
            return adv

        return self._submit(task, callback)

    def set_eq(self, mode, gains=None, callback=None):
        async def task():
            client = self._client
            if client is None:
                raise JieliError("The earbuds are not connected.")
            await client.set_eq(mode, gains)
            await asyncio.sleep(0.3)
            return await client.get_eq_info()

        return self._submit(task, callback)

    def set_key_setting(self, key_num, action, function, callback=None):
        async def task():
            client = self._client
            if client is None:
                raise JieliError("The earbuds are not connected.")
            await client.set_key_setting(key_num, action, function)
            await asyncio.sleep(0.25)
            return await client.get_adv_state()

        return self._submit(task, callback)

    def set_key_settings(self, changes, callback=None):
        async def task():
            client = self._client
            if client is None:
                raise JieliError("The earbuds are not connected.")
            for key_num, action, function in changes:
                await client.set_key_setting(key_num, action, function)
                await asyncio.sleep(0.18)
            await asyncio.sleep(0.2)
            return await client.get_adv_state()

        return self._submit(task, callback)

    def find_device(self, way, timeout_sec, callback=None):
        async def task():
            client = self._client
            if client is None:
                raise JieliError("The earbuds are not connected.")
            return await client.find_device(op=1, timeout_sec=timeout_sec, way=way, player=1)

        return self._submit(task, callback)

    def stop_find_device(self, callback=None):
        async def task():
            client = self._client
            if client is None:
                raise JieliError("The earbuds are not connected.")
            return await client.stop_find_device()

        return self._submit(task, callback)

    def rename_and_reboot(self, name, callback=None):
        async def task():
            client = self._client
            if client is None:
                raise JieliError("The earbuds are not connected.")
            await client.set_adv_name(name)
            if self._info is not None:
                self._info["name"] = name
            await asyncio.sleep(0.25)
            await client.reboot()
            await asyncio.sleep(0.15)
            return name

        return self._submit(task, callback)
