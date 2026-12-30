package com.jieli.bluetooth.interfaces.rcsp.data;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;

/* JADX INFO: loaded from: classes.dex */
public interface OnDataEventCallback {
    void onBegin(BluetoothDevice bluetoothDevice, int i3);

    void onError(BluetoothDevice bluetoothDevice, BaseError baseError);

    void onProgress(BluetoothDevice bluetoothDevice, float f);

    void onStop(BluetoothDevice bluetoothDevice, int i3, byte[] bArr);
}
