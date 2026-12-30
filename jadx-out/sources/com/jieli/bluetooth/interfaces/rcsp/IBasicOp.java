package com.jieli.bluetooth.interfaces.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.AttrBean;
import com.jieli.bluetooth.bean.configuration.DeviceConfiguration;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IBasicOp {
    void destroy();

    void getCurrentDevModeInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void getDevStorageInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void getDevSysInfo(BluetoothDevice bluetoothDevice, int i3, int i6, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void readDeviceConfiguration(BluetoothDevice bluetoothDevice, OnRcspActionCallback<DeviceConfiguration> onRcspActionCallback);

    void rebootDevice(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void requestDeviceInfo(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<DeviceInfo> onRcspActionCallback);

    void setDevSysInfo(BluetoothDevice bluetoothDevice, int i3, List<AttrBean> list, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void switchDeviceMode(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<Boolean> onRcspActionCallback);
}
