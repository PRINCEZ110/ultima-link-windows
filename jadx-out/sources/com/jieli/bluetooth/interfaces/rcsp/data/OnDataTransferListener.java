package com.jieli.bluetooth.interfaces.rcsp.data;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;

/* JADX INFO: loaded from: classes.dex */
public interface OnDataTransferListener {
    void onError(BluetoothDevice bluetoothDevice, BaseError baseError);

    void onReceiveData(BluetoothDevice bluetoothDevice, int i3, byte[] bArr);
}
