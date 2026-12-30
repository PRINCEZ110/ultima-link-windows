package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public interface IBluetoothProxy {
    BluetoothDevice getConnectedDevice();

    boolean isDeviceConnected(BluetoothDevice bluetoothDevice);

    void notifyBtDeviceConnection(BluetoothDevice bluetoothDevice, int i3);

    void notifyReceiveDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr);

    boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr);
}
