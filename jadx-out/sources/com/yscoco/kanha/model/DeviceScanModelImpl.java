package com.yscoco.kanha.model;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.jieli.bluetooth.impl.rcsp.RCSPController;
import com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback;
import com.yscoco.kanha.constant.DeviceChip;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.constant.SpConstant;
import com.yscoco.kanha.data.BleAdvMsg;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.manager.BluetoothManager;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.sdk.SDKUtils;
import com.yscoco.kanha.sdk.abmate.ABEarbuds;
import com.yscoco.kanha.util.AnrDebugLog;
import com.yscoco.lib.util.BluetoothUtil;
import com.yscoco.lib.util.LicenseUtil;
import com.yscoco.lib.util.LogUtil;
import com.yscoco.lib.util.SpUtil;
import com.yscoco.lib.util.StringUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DeviceScanModelImpl extends BluetoothManager.IBluetoothEventListener implements DeviceScanModel {
    private static final int FETCH_CONNECTED_DEVICE_DELAY_MS = 5000;
    private static final String TAG = "DeviceScanModelImpl";
    private final BTRcspEventCallback btRcspEventCallback;
    private DeviceScanModel.IDeviceListChangeCallback deviceListChangeCallback;
    private DeviceInfo mac2;
    private final BluetoothManager bluetoothManager = BluetoothManager.getInstance();
    private final Map<String, DeviceInfo> deviceInfoMap = new LinkedHashMap();
    private final HashMap<String, DeviceScanModel.IResultCallBack> connectCallBackMap = new HashMap<>();
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable fetchConnectedDeviceTask = new a0.a(17, this);

    public DeviceScanModelImpl() {
        BTRcspEventCallback bTRcspEventCallback = new BTRcspEventCallback() { // from class: com.yscoco.kanha.model.DeviceScanModelImpl.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
                super.onConnection(bluetoothDevice, i3);
                LogUtil.info(DeviceScanModelImpl.TAG, "BTRcspEventCallback onConnection mac = " + bluetoothDevice.getAddress() + " status = " + i3);
                DeviceScanModel.IResultCallBack iResultCallBack = (DeviceScanModel.IResultCallBack) DeviceScanModelImpl.this.connectCallBackMap.get(bluetoothDevice.getAddress());
                if (iResultCallBack == null) {
                    return;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        iResultCallBack.onFail();
                        DeviceScanModelImpl.this.connectCallBackMap.remove(bluetoothDevice.getAddress());
                        return;
                    } else if (i3 != 4) {
                        return;
                    }
                }
                DeviceInfo deviceInfo = (DeviceInfo) DeviceScanModelImpl.this.deviceInfoMap.get(bluetoothDevice.getAddress());
                if (deviceInfo != null) {
                    deviceInfo.setConnected(true);
                    DeviceManager.getInstance().addDevice(deviceInfo);
                    DeviceManager.getInstance().saveDevice(deviceInfo);
                    DeviceManager.getInstance().stopAdvNotify(bluetoothDevice.getAddress());
                }
                iResultCallBack.onSuccess();
                DeviceScanModelImpl.this.connectCallBackMap.remove(bluetoothDevice.getAddress());
            }
        };
        this.btRcspEventCallback = bTRcspEventCallback;
        RCSPController.getInstance().addBTRcspEventCallback(bTRcspEventCallback);
    }

    @SuppressLint({"MissingPermission"})
    private void dealConnectedClassicDevice(BluetoothDevice bluetoothDevice) {
        String name = bluetoothDevice.getName();
        Product productGuessProductByName = guessProductByName(name);
        if (productGuessProductByName == null) {
            return;
        }
        if (StringUtil.isNullOrEmpty(name)) {
            name = productGuessProductByName.getProductName();
        }
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setBleMac(bluetoothDevice.getAddress());
        deviceInfo.setMac(bluetoothDevice.getAddress());
        deviceInfo.setDeviceName(name);
        deviceInfo.setProductId(productGuessProductByName.getProductId());
        deviceInfo.setIconResId(productGuessProductByName.getProductIcon());
        deviceInfo.setImageResId(productGuessProductByName.getProductImage());
        deviceInfo.setProductName(productGuessProductByName.getProductName());
        deviceInfo.setConnected(true);
        this.deviceInfoMap.put(deviceInfo.getMac(), deviceInfo);
    }

    @SuppressLint({"MissingPermission"})
    private void dealDiscoveryDevice(BluetoothDevice bluetoothDevice, BleAdvMsg bleAdvMsg) {
        Product productById;
        if (bluetoothDevice == null || bleAdvMsg == null || !Product.isSupportDevice(bleAdvMsg.getPid()) || (productById = Product.getProductById(bleAdvMsg.getPid())) == null) {
            return;
        }
        ABEarbuds aBEarbuds = new ABEarbuds(bluetoothDevice, bleAdvMsg.getEdrConnectState() == 1, bleAdvMsg.getEdrMac());
        LogUtil.info(TAG, "dealDiscoveryDevice = " + bleAdvMsg);
        String name = bluetoothDevice.getName();
        if (StringUtil.isNullOrEmpty(name)) {
            name = productById.getProductName();
        }
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setMac(bleAdvMsg.getEdrMac());
        deviceInfo.setBleMac(bluetoothDevice.getAddress());
        deviceInfo.setDeviceName(name);
        deviceInfo.setBrandId(bleAdvMsg.getBid());
        deviceInfo.setLicense(bleAdvMsg.getLicense());
        deviceInfo.setProductId(productById.getProductId());
        deviceInfo.setIconResId(productById.getProductIcon());
        deviceInfo.setImageResId(productById.getProductImage());
        deviceInfo.setProductName(productById.getProductName());
        deviceInfo.setConnected(bleAdvMsg.getEdrConnectState() == 1);
        deviceInfo.setAbDevice(aBEarbuds);
        this.deviceInfoMap.put(deviceInfo.getMac(), deviceInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchConnectedDevice() {
        for (BluetoothDevice bluetoothDevice : BluetoothUtil.getBondedDeviceList()) {
            if (bluetoothDevice != null) {
                String address = bluetoothDevice.getAddress();
                if (BluetoothUtil.isConnectClassicBT(address) && !this.deviceInfoMap.containsKey(address)) {
                    dealConnectedClassicDevice(bluetoothDevice);
                }
            }
        }
        notifyDeviceListChange();
    }

    private String getDeviceMac(String str) {
        for (DeviceInfo deviceInfo : this.deviceInfoMap.values()) {
            if (deviceInfo.getBleMac().equals(str)) {
                return deviceInfo.getMac();
            }
        }
        return null;
    }

    private Product guessProductByName(String str) {
        if (StringUtil.isNullOrEmpty(str)) {
            return null;
        }
        for (Product product : Product.values()) {
            String productName = product.getProductName();
            if (!StringUtil.isNullOrEmpty(productName) && (str.equalsIgnoreCase(productName) || str.toLowerCase().contains(productName.toLowerCase()))) {
                return product;
            }
        }
        return null;
    }

    private void notifyDeviceListChange() {
        if (this.deviceListChangeCallback == null) {
            return;
        }
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log(TAG, "notifyDeviceListChange start mapSize=" + this.deviceInfoMap.size());
        this.deviceListChangeCallback.onDeviceListChange(new ArrayList(this.deviceInfoMap.values()));
        AnrDebugLog.logWithDuration(TAG, "notifyDeviceListChange end", jStart);
    }

    @Override // com.yscoco.kanha.model.DeviceScanModel
    public void connectDevice(String str, final DeviceScanModel.IResultCallBack iResultCallBack) {
        Product productById;
        if (!BluetoothUtil.isBluetoothAddress(str)) {
            iResultCallBack.onFail();
            return;
        }
        final DeviceInfo deviceInfo = this.deviceInfoMap.get(str);
        if (deviceInfo == null || (productById = Product.getProductById(deviceInfo.getProductId())) == null) {
            return;
        }
        RCSPController rCSPController = RCSPController.getInstance();
        BluetoothDevice usingDevice = rCSPController.getUsingDevice();
        if (usingDevice != null && !usingDevice.getAddress().equals(str)) {
            rCSPController.disconnectDevice(usingDevice);
        }
        this.bluetoothManager.stopLeScan();
        if (productById.getDeviceChip().equals(DeviceChip.JL)) {
            this.connectCallBackMap.put(str, iResultCallBack);
            RCSPController.getInstance().connectDevice(BluetoothUtil.getBluetoothDevice(str));
        }
        if (productById.getDeviceChip().equals(DeviceChip.BT)) {
            SDKUtils.getInstance().setAbc(0);
            SDKUtils.getInstance().connect(deviceInfo, new SDKUtils.ConnectListener() { // from class: com.yscoco.kanha.model.DeviceScanModelImpl.2
                @Override // com.yscoco.kanha.sdk.SDKUtils.ConnectListener
                public void onConnectFailed() {
                    iResultCallBack.onFail();
                    Log.i("999888999", "onConnectFailed: ");
                }

                @Override // com.yscoco.kanha.sdk.SDKUtils.ConnectListener
                public void onConnected() {
                    deviceInfo.setConnected(true);
                    DeviceManager.getInstance().addDevice(deviceInfo);
                    DeviceManager.getInstance().saveDevice(deviceInfo);
                    iResultCallBack.onSuccess();
                }
            });
        }
    }

    @Override // com.yscoco.kanha.manager.BluetoothManager.IBluetoothEventListener
    public void onBleDiscovery(BluetoothDevice bluetoothDevice, BleAdvMsg bleAdvMsg) {
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log(TAG, "onBleDiscovery start thread=" + Thread.currentThread().getName());
        dealDiscoveryDevice(bluetoothDevice, bleAdvMsg);
        notifyDeviceListChange();
        AnrDebugLog.logWithDuration(TAG, "onBleDiscovery end mapSize=" + this.deviceInfoMap.size(), jStart);
    }

    @Override // com.yscoco.kanha.manager.BluetoothManager.IBluetoothEventListener
    public void onBondChange(BluetoothDevice bluetoothDevice, int i3) {
        super.onBondChange(bluetoothDevice, i3);
        String address = bluetoothDevice.getAddress();
        DeviceScanModel.IResultCallBack iResultCallBack = this.connectCallBackMap.get(address);
        if (iResultCallBack == null || this.deviceInfoMap.get(address) == null || i3 == 12 || i3 != 10) {
            return;
        }
        iResultCallBack.onFail();
        this.connectCallBackMap.remove(address);
    }

    @Override // com.yscoco.kanha.model.DeviceScanModel
    public void onClean() {
        stopBleScan();
        RCSPController.getInstance().removeBTRcspEventCallback(this.btRcspEventCallback);
    }

    @Override // com.yscoco.kanha.model.DeviceScanModel
    public void startBleScan(DeviceScanModel.IDeviceListChangeCallback iDeviceListChangeCallback) {
        this.deviceInfoMap.clear();
        this.deviceListChangeCallback = iDeviceListChangeCallback;
        this.handler.removeCallbacks(this.fetchConnectedDeviceTask);
        this.handler.postDelayed(this.fetchConnectedDeviceTask, 5000L);
        this.bluetoothManager.addBluetoothEventListener(this);
        this.bluetoothManager.scanLeDevice();
    }

    @Override // com.yscoco.kanha.model.DeviceScanModel
    public void stopBleScan() {
        this.bluetoothManager.stopLeScan();
        this.bluetoothManager.removeBluetoothEventListener(this);
        this.deviceInfoMap.clear();
        this.handler.removeCallbacks(this.fetchConnectedDeviceTask);
    }

    @Override // com.yscoco.kanha.model.DeviceScanModel
    public void validateDevice(final String str, final DeviceScanModel.IResultCallBack iResultCallBack) {
        if (!BluetoothUtil.isBluetoothAddress(str)) {
            iResultCallBack.onFail();
            return;
        }
        DeviceInfo deviceInfo = this.deviceInfoMap.get(str);
        if (deviceInfo == null) {
            return;
        }
        if (!SpUtil.getInstance().getBoolean(SpConstant.getLicenseSpKey(str), false)) {
            LicenseUtil.validate(String.valueOf(deviceInfo.getBrandId()), String.valueOf(deviceInfo.getProductId()), deviceInfo.getLicense(), new LicenseUtil.IValidateCallback() { // from class: com.yscoco.kanha.model.DeviceScanModelImpl.3
                @Override // com.yscoco.lib.util.LicenseUtil.IValidateCallback
                public void onFail() {
                    LogUtil.info(DeviceScanModelImpl.TAG, "validate fail");
                    iResultCallBack.onFail();
                }

                @Override // com.yscoco.lib.util.LicenseUtil.IValidateCallback
                public void onPass(int i3) {
                    LogUtil.info(DeviceScanModelImpl.TAG, "validate code = " + i3);
                    if (i3 == 200) {
                        SpUtil.getInstance().putBoolean(SpConstant.getLicenseSpKey(str), true);
                    }
                    iResultCallBack.onSuccess();
                }
            });
        } else {
            LogUtil.info(TAG, "validate success cache");
            iResultCallBack.onSuccess();
        }
    }
}
