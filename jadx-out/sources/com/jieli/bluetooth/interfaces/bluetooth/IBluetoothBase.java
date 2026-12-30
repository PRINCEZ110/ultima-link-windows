package com.jieli.bluetooth.interfaces.bluetooth;

import com.jieli.bluetooth.bean.BluetoothOption;

/* JADX INFO: loaded from: classes.dex */
public interface IBluetoothBase {
    void destroy();

    String getFunctionType();

    void setBluetoothOption(BluetoothOption bluetoothOption);
}
