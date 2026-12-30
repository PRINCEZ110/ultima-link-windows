package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface OnBtSppListener {
    void onSppConnection(BluetoothDevice bluetoothDevice, int i3);

    void onSppDataNotify(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr);

    void onSwitchSppDevice(BluetoothDevice bluetoothDevice);
}
