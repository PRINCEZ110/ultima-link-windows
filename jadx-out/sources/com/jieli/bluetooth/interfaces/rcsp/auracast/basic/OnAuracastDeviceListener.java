package com.jieli.bluetooth.interfaces.rcsp.auracast.basic;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.auracast.state.DeviceStateData;

/* JADX INFO: loaded from: classes.dex */
public interface OnAuracastDeviceListener {
    void onAuracstDeviceStateChange(BluetoothDevice bluetoothDevice, int[] iArr, DeviceStateData deviceStateData);
}
