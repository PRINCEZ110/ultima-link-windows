package com.yscoco.kanha.model;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.device.DevBroadcastMsg;
import com.jieli.bluetooth.impl.rcsp.RCSPController;
import com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.data.DevicePopInfo;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.lib.util.LogUtil;

/* JADX INFO: loaded from: classes.dex */
public class DevicePopModelImpl implements DevicePopModel {
    private static final String TAG = "DevicePopModelImpl";
    private final BTRcspEventCallback btRcspEventCallback;
    private final RCSPController controller;
    private DevicePopModel.IDataCallback<DevicePopInfo> devicePopInfoListener;
    private boolean isNeedPop;

    public DevicePopModelImpl() {
        RCSPController rCSPController = RCSPController.getInstance();
        this.controller = rCSPController;
        BTRcspEventCallback bTRcspEventCallback = new BTRcspEventCallback() { // from class: com.yscoco.kanha.model.DevicePopModelImpl.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
                super.onConnection(bluetoothDevice, i3);
                LogUtil.info(DevicePopModelImpl.TAG, "BTRcspEventCallback onConnection mac = " + bluetoothDevice.getAddress() + " status = " + i3);
                if (i3 != 0) {
                    if (i3 == 1) {
                        DevicePopModelImpl.this.isNeedPop = true;
                        DevicePopModelImpl.this.notifyDevicePopInfo(bluetoothDevice, DeviceManager.getInstance().getProduct(bluetoothDevice.getAddress()));
                        return;
                    } else if (i3 != 2) {
                        return;
                    }
                }
                DevicePopModelImpl.this.isNeedPop = false;
                DevicePopModelImpl.this.notifyDevicePopInfo(bluetoothDevice, DeviceManager.getInstance().getProduct(bluetoothDevice.getAddress()));
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback
            public void onDeviceBroadcast(BluetoothDevice bluetoothDevice, DevBroadcastMsg devBroadcastMsg) {
                super.onDeviceBroadcast(bluetoothDevice, devBroadcastMsg);
            }
        };
        this.btRcspEventCallback = bTRcspEventCallback;
        rCSPController.addBTRcspEventCallback(bTRcspEventCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDevicePopInfo(BluetoothDevice bluetoothDevice, Product product) {
        DeviceInfo deviceInfo = DeviceManager.getInstance().getDeviceInfo(bluetoothDevice.getAddress());
        if (deviceInfo == null) {
            return;
        }
        DevicePopInfo devicePopInfo = new DevicePopInfo(product, deviceInfo);
        DevicePopModel.IDataCallback<DevicePopInfo> iDataCallback = this.devicePopInfoListener;
        if (iDataCallback != null) {
            iDataCallback.onResult(devicePopInfo);
        }
    }

    @Override // com.yscoco.kanha.model.DevicePopModel
    public boolean isNeedPop() {
        return this.isNeedPop;
    }

    @Override // com.yscoco.kanha.model.DevicePopModel
    public void onClean() {
        this.controller.removeBTRcspEventCallback(this.btRcspEventCallback);
    }

    @Override // com.yscoco.kanha.model.DevicePopModel
    public void recordPop() {
        this.isNeedPop = false;
    }

    @Override // com.yscoco.kanha.model.DevicePopModel
    public void setDevicePopInfoListener(DevicePopModel.IDataCallback<DevicePopInfo> iDataCallback) {
        this.devicePopInfoListener = iDataCallback;
    }
}
