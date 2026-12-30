package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.os.ParcelUuid;

/* JADX INFO: loaded from: classes.dex */
public interface OnBrEdrListener {
    void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3);

    void onBrEdrConnection(BluetoothDevice bluetoothDevice, int i3);

    void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr);

    void onEdrService(boolean z4, int i3, BluetoothProfile bluetoothProfile);

    void onHfpStatus(BluetoothDevice bluetoothDevice, int i3);
}
