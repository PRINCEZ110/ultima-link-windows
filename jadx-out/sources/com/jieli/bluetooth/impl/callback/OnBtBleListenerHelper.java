package com.jieli.bluetooth.impl.callback;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class OnBtBleListenerHelper extends BaseCbManager<OnBtBleListener> {
    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean addListener(OnBtBleListener onBtBleListener) {
        return super.addListener(onBtBleListener);
    }

    public void onBleBond(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new a(bluetoothDevice, i3, 3));
    }

    public void onBleConnection(BluetoothDevice bluetoothDevice, int i3) {
        callbackEvent(new a(bluetoothDevice, i3, 4));
    }

    public void onBleDataNotify(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
        callbackEvent(new l(bluetoothDevice, uuid, uuid2, bArr, 0), false);
    }

    public void onBleMtuChanged(BluetoothDevice bluetoothDevice, int i3, int i6) {
        callbackEvent(new m(bluetoothDevice, i3, i6, 0));
    }

    public void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z4) {
        callbackEvent(new j(bluetoothDevice, uuid, uuid2, z4, 0));
    }

    public void onBleWriteStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i3) {
        callbackEvent(new i(bluetoothDevice, uuid, uuid2, bArr, i3, 0));
    }

    public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        callbackEvent(new h(0, bluetoothGatt, bluetoothGattCharacteristic), false);
    }

    public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        callbackEvent(new f(bluetoothGatt, bluetoothGattCharacteristic, i3, 1));
    }

    public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
        callbackEvent(new f(bluetoothGatt, bluetoothGattCharacteristic, i3, 0));
    }

    public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i3, int i6) {
        callbackEvent(new g(bluetoothGatt, i3, i6, 0));
    }

    public void onConnectionUpdatedCallback(BluetoothGatt bluetoothGatt, int i3, int i6, int i7, int i8) {
        callbackEvent(new k(bluetoothGatt, i3, i6, i7, i8, 0));
    }

    public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
        callbackEvent(new n(bluetoothGatt, bluetoothGattDescriptor, i3));
    }

    public void onMtuChanged(BluetoothGatt bluetoothGatt, int i3, int i6) {
        callbackEvent(new g(bluetoothGatt, i3, i6, 1));
    }

    public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i3) {
        callbackEvent(new e(i3, 0, bluetoothGatt));
    }

    public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i3) {
        callbackEvent(new e(i3, 1, bluetoothGatt));
    }

    public void onSwitchBleDevice(BluetoothDevice bluetoothDevice) {
        callbackEvent(new d(bluetoothDevice, 0));
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    @Override // com.jieli.bluetooth.impl.callback.BaseCbManager
    public /* bridge */ /* synthetic */ boolean removeListener(OnBtBleListener onBtBleListener) {
        return super.removeListener(onBtBleListener);
    }
}
