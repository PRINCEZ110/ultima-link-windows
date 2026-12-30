package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.device.DevBroadcastMsg;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;

/* JADX INFO: loaded from: classes.dex */
public interface ITwsEventListener {
    void onDeviceBroadcast(BluetoothDevice bluetoothDevice, DevBroadcastMsg devBroadcastMsg);

    void onDeviceRequestOp(BluetoothDevice bluetoothDevice, int i3);

    void onDeviceSettingsInfo(BluetoothDevice bluetoothDevice, int i3, ADVInfoResponse aDVInfoResponse);

    void onTwsStatusChange(BluetoothDevice bluetoothDevice, boolean z4);
}
