package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.os.ParcelUuid;
import com.jieli.bluetooth.bean.base.BaseError;

/* JADX INFO: loaded from: classes.dex */
public interface OnBtDevicePairListener {
    void onAdapterStatus(boolean z4, boolean z6);

    void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i3);

    void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr);

    void onPairError(BluetoothDevice bluetoothDevice, BaseError baseError);
}
