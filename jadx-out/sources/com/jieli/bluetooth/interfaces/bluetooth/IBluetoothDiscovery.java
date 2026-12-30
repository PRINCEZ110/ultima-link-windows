package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public interface IBluetoothDiscovery extends IBluetoothBase {
    void addOnBtDiscoveryListener(OnBtDiscoveryListener onBtDiscoveryListener);

    ArrayList<BluetoothDevice> getDiscoveredBluetoothDevices();

    int getScanType();

    boolean isBleScanning();

    boolean isDeviceScanning();

    boolean isScanning();

    void removeOnBtDiscoveryListener(OnBtDiscoveryListener onBtDiscoveryListener);

    int startBLEScan(long j2);

    int startDeviceScan(long j2);

    int stopBLEScan();

    int stopDeviceScan();
}
