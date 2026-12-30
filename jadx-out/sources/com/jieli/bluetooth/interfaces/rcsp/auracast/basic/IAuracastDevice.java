package com.jieli.bluetooth.interfaces.rcsp.auracast.basic;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.auracast.state.DeviceStateData;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;

/* JADX INFO: loaded from: classes.dex */
public interface IAuracastDevice {
    void addOnAuracastDeviceListener(OnAuracastDeviceListener onAuracastDeviceListener);

    void destroy();

    BluetoothDevice getDevice();

    DeviceStateData getDeviceState();

    RcspOpImpl getRcspOp();

    boolean isSupportAuracast();

    void readDeviceStatus(int[] iArr, OnRcspActionCallback<DeviceStateData> onRcspActionCallback);

    void removeOnAuracastDeviceListener(OnAuracastDeviceListener onAuracastDeviceListener);
}
