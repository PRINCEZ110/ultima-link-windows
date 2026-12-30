package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public interface OnFlowStateCallback<T> {
    void onError(BluetoothDevice bluetoothDevice, int i3, String str);

    void onProgress(BluetoothDevice bluetoothDevice, int i3);

    void onStart(BluetoothDevice bluetoothDevice);

    void onStop(BluetoothDevice bluetoothDevice, T t6);
}
