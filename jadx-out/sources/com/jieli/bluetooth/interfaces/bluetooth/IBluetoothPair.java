package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IBluetoothPair extends IBluetoothBase {
    void addOnBtDevicePairListener(OnBtDevicePairListener onBtDevicePairListener);

    List<BluetoothDevice> getPairedDevices();

    boolean isPaired(BluetoothDevice bluetoothDevice);

    boolean isPairing(BluetoothDevice bluetoothDevice);

    int pair(BluetoothDevice bluetoothDevice);

    int pair(BluetoothDevice bluetoothDevice, int i3);

    void removeOnBtDevicePairListener(OnBtDevicePairListener onBtDevicePairListener);

    boolean tryToPair(BluetoothDevice bluetoothDevice);

    boolean tryToPair(BluetoothDevice bluetoothDevice, int i3);

    boolean tryToUnPair(BluetoothDevice bluetoothDevice);

    int unPair(BluetoothDevice bluetoothDevice);
}
