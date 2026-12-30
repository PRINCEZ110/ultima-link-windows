package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.base.BaseError;

/* JADX INFO: loaded from: classes.dex */
public interface OnBtDiscoveryListener {
    void onDiscoveryDevice(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage);

    void onDiscoveryError(BaseError baseError);

    void onDiscoveryStatusChange(boolean z4, boolean z6);

    void onShowProductDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage);
}
