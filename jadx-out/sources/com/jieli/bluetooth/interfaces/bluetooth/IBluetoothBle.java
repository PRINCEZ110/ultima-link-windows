package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import com.jieli.bluetooth.bean.ble.BleCharacteristic;
import com.jieli.bluetooth.bean.ble.BleConnectParam;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface IBluetoothBle extends IBluetoothBase {
    void addOnBtBleListener(OnBtBleListener onBtBleListener);

    int connectBLEDevice(BluetoothDevice bluetoothDevice);

    int connectBLEDevice(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam);

    boolean disconnectBLEDevice(BluetoothDevice bluetoothDevice);

    boolean enableBLEDeviceNotification(BluetoothGatt bluetoothGatt, BleCharacteristic bleCharacteristic);

    int getBleMtu(BluetoothDevice bluetoothDevice);

    BluetoothDevice getConnectedBleDevice();

    List<BluetoothDevice> getConnectedBleDevices();

    BluetoothDevice getConnectingBleDevice();

    BluetoothGatt getDeviceGatt(BluetoothDevice bluetoothDevice);

    boolean isBleConnecting();

    boolean isConnectedBleDevice(BluetoothDevice bluetoothDevice);

    boolean isConnectedGattDevice(BluetoothDevice bluetoothDevice);

    boolean isConnectedGattOverBrEdrDevice(BluetoothDevice bluetoothDevice);

    void removeOnBtBleListener(OnBtBleListener onBtBleListener);

    boolean requestBleMtu(BluetoothDevice bluetoothDevice, int i3);

    void setConnectedBleDevice(BluetoothDevice bluetoothDevice);

    void writeDataByBleAsync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback);

    boolean writeDataByBleSync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr);
}
