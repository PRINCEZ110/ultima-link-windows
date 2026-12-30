package com.yscoco.kanha.model;

import android.bluetooth.BluetoothDevice;
import com.blankj.utilcode.util.e;
import com.jieli.bluetooth.impl.rcsp.RCSPController;
import com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback;
import com.yscoco.kanha.constant.DeviceChip;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.sdk.SDKUtils;
import com.yscoco.lib.util.BluetoothUtil;
import com.yscoco.lib.util.LogUtil;

/* JADX INFO: loaded from: classes.dex */
public class DeviceListModelImpl extends BTRcspEventCallback implements DeviceListModel, DeviceManager.IDeviceEventListener {
    private static final String TAG = "DeviceListModelImpl";
    private DeviceListModel.IConnectCallBack connectCallBack;
    private String connectingDevice;
    private final RCSPController controller;
    private DeviceListModel.IDeviceListCallBack deviceChangeCallBack;

    public DeviceListModelImpl() {
        RCSPController rCSPController = RCSPController.getInstance();
        this.controller = rCSPController;
        this.connectingDevice = "";
        rCSPController.addBTRcspEventCallback(this);
        DeviceManager.getInstance().addDeviceEventListener(this);
    }

    @Override // com.yscoco.kanha.model.DeviceListModel
    public void connectDevice(String str, final DeviceListModel.IConnectCallBack iConnectCallBack) {
        this.connectCallBack = iConnectCallBack;
        this.connectingDevice = str;
        DeviceManager.getInstance().setCurrentMac(str);
        RCSPController rCSPController = RCSPController.getInstance();
        BluetoothDevice usingDevice = rCSPController.getUsingDevice();
        if (usingDevice != null && !usingDevice.getAddress().equals(str)) {
            rCSPController.disconnectDevice(usingDevice);
        }
        if (RCSPController.getInstance().isDeviceConnected(BluetoothUtil.getBluetoothDevice(str)) && usingDevice != null && usingDevice.getAddress().equals(str)) {
            iConnectCallBack.onSuccess();
            this.connectCallBack = null;
        }
        final DeviceInfo deviceInfo = DeviceManager.getInstance().getDeviceInfo(str);
        LogUtil.info(TAG, "mac = " + str);
        LogUtil.info(TAG, "bleMac = " + deviceInfo.getBleMac());
        BluetoothDevice bluetoothDevice = BluetoothUtil.getBluetoothDevice(str);
        Product product = DeviceManager.getInstance().getProduct(str);
        if (product.getDeviceChip().equals(DeviceChip.BT)) {
            SDKUtils.getInstance().connect(deviceInfo, new SDKUtils.ConnectListener() { // from class: com.yscoco.kanha.model.DeviceListModelImpl.1
                @Override // com.yscoco.kanha.sdk.SDKUtils.ConnectListener
                public void onConnectFailed() {
                    iConnectCallBack.onFail();
                }

                @Override // com.yscoco.kanha.sdk.SDKUtils.ConnectListener
                public void onConnected() {
                    e.e("kankalog", "onConnected");
                    deviceInfo.setConnected(true);
                    DeviceManager.getInstance().addDevice(deviceInfo);
                    DeviceManager.getInstance().saveDevice(deviceInfo);
                    DeviceManager.getInstance().setCurrentMac(deviceInfo.getMac());
                    iConnectCallBack.onSuccess();
                }
            });
            return;
        }
        if (!product.getDeviceChip().equals(DeviceChip.JL) || DeviceManager.getInstance().getCurrentDeviceInfo() == null) {
            return;
        }
        if (usingDevice == null || !usingDevice.getAddress().equals(deviceInfo.getMac()) || !rCSPController.isDeviceConnected()) {
            rCSPController.connectDevice(bluetoothDevice);
            return;
        }
        DeviceListModel.IConnectCallBack iConnectCallBack2 = this.connectCallBack;
        if (iConnectCallBack2 != null) {
            iConnectCallBack2.onSuccess();
        }
        this.connectCallBack = null;
    }

    @Override // com.yscoco.kanha.model.DeviceListModel
    public void deleteDevice(String str) {
        DeviceManager.getInstance().removeDevice(str);
        getDeviceInfoList(this.deviceChangeCallBack);
        this.controller.disconnectDevice(BluetoothUtil.getBluetoothDevice(str));
        SDKUtils.getInstance().disconnect();
        SDKUtils.getInstance().setAbc(1);
    }

    @Override // com.yscoco.kanha.manager.DeviceManager.IDeviceEventListener
    public void deviceChange(DeviceInfo deviceInfo) {
    }

    @Override // com.yscoco.kanha.model.DeviceListModel
    public void getDeviceInfoList(DeviceListModel.IDeviceListCallBack iDeviceListCallBack) {
        this.deviceChangeCallBack = iDeviceListCallBack;
        if (iDeviceListCallBack != null) {
            iDeviceListCallBack.onResult(DeviceManager.getInstance().getDeviceInfoList());
        }
    }

    @Override // com.yscoco.kanha.manager.DeviceManager.IDeviceEventListener
    public void onBlueTurnConnectionChange(DeviceInfo deviceInfo, int i3) {
    }

    @Override // com.yscoco.kanha.model.DeviceListModel
    public void onClean() {
        this.controller.removeBTRcspEventCallback(this);
        DeviceManager.getInstance().removeDeviceEventListener(this);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
        super.onConnection(bluetoothDevice, i3);
        if (bluetoothDevice.getAddress().equals(this.connectingDevice)) {
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 4) {
                            return;
                        }
                    }
                }
                DeviceManager.getInstance().setCurrentMac(bluetoothDevice.getAddress());
                DeviceListModel.IConnectCallBack iConnectCallBack = this.connectCallBack;
                if (iConnectCallBack != null) {
                    iConnectCallBack.onSuccess();
                }
                this.connectCallBack = null;
                return;
            }
            DeviceListModel.IConnectCallBack iConnectCallBack2 = this.connectCallBack;
            if (iConnectCallBack2 != null) {
                iConnectCallBack2.onFail();
            }
            this.connectCallBack = null;
        }
    }

    @Override // com.yscoco.kanha.manager.DeviceManager.IDeviceEventListener
    public void onConnectionChange(DeviceInfo deviceInfo, int i3) {
        LogUtil.info(TAG, "onConnectionChange " + i3 + "");
        DeviceListModel.IDeviceListCallBack iDeviceListCallBack = this.deviceChangeCallBack;
        if (iDeviceListCallBack != null) {
            iDeviceListCallBack.onResult(DeviceManager.getInstance().getDeviceInfoList());
        }
    }

    @Override // com.yscoco.kanha.manager.DeviceManager.IDeviceEventListener
    public void onCustomDataReceived(byte[] bArr) {
    }
}
