package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public interface IBluetoothBrEdr extends IBluetoothBase {
    void addOnBrEdrListener(OnBrEdrListener onBrEdrListener);

    int connectBrEdrDevice(BluetoothDevice bluetoothDevice);

    boolean connectByA2dp(BluetoothDevice bluetoothDevice);

    boolean connectByHfp(BluetoothDevice bluetoothDevice);

    boolean connectByProfiles(BluetoothDevice bluetoothDevice);

    boolean disconnectByProfiles(BluetoothDevice bluetoothDevice);

    boolean disconnectFromA2dp(BluetoothDevice bluetoothDevice);

    boolean disconnectFromHfp(BluetoothDevice bluetoothDevice);

    BluetoothDevice getActivityBluetoothDevice();

    BluetoothDevice getConnectingBrEdrDevice();

    boolean isBrEdrConnecting();

    int isConnectedByA2dp(BluetoothDevice bluetoothDevice);

    int isConnectedByHfp(BluetoothDevice bluetoothDevice);

    int isConnectedByProfile(BluetoothDevice bluetoothDevice);

    void removeOnBrEdrListener(OnBrEdrListener onBrEdrListener);

    boolean setActivityBluetoothDevice(BluetoothDevice bluetoothDevice);
}
