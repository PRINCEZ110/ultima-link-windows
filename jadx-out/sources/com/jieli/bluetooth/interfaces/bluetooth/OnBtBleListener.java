package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class OnBtBleListener extends BluetoothGattCallback {
    public abstract void onBleBond(BluetoothDevice bluetoothDevice, int i3);

    public abstract void onBleConnection(BluetoothDevice bluetoothDevice, int i3);

    public abstract void onBleDataNotify(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr);

    public abstract void onBleMtuChanged(BluetoothDevice bluetoothDevice, int i3, int i6);

    public abstract void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z4);

    public abstract void onBleWriteStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i3);

    public abstract void onConnectionUpdatedCallback(BluetoothGatt bluetoothGatt, int i3, int i6, int i7, int i8);

    public abstract void onSwitchBleDevice(BluetoothDevice bluetoothDevice);
}
