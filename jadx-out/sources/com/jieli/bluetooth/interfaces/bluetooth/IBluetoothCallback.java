package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattService;
import android.os.ParcelUuid;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface IBluetoothCallback extends IBluetoothEventListener {
    void onBleConnection(BluetoothDevice bluetoothDevice, int i3);

    void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i3, int i6);

    void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr);

    void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z4);

    void onBleServiceDiscovery(BluetoothDevice bluetoothDevice, int i3, List<BluetoothGattService> list);

    void onBleWriteStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i3);

    void onBrEdrConnection(BluetoothDevice bluetoothDevice, int i3);

    void onBtDeviceConnectStatus(BluetoothDevice bluetoothDevice, int i3);

    void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i3, int i6, int i7, int i8);

    void onDeviceUuidsDiscovery(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr);

    void onSppDataNotification(BluetoothDevice bluetoothDevice, byte[] bArr);
}
