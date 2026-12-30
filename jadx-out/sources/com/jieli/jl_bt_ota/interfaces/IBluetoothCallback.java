package com.jieli.jl_bt_ota.interfaces;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.CommandBase;

/* JADX INFO: loaded from: classes.dex */
public interface IBluetoothCallback {
    void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3);

    void onAdapterStatus(boolean z4, boolean z6);

    void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i3, int i6);

    void onBtDeviceConnection(BluetoothDevice bluetoothDevice, int i3);

    void onConnection(BluetoothDevice bluetoothDevice, int i3);

    void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage);

    void onDiscoveryStatus(boolean z4, boolean z6);

    void onError(BaseError baseError);

    void onHfpStatus(BluetoothDevice bluetoothDevice, int i3);

    void onMandatoryUpgrade(BluetoothDevice bluetoothDevice);

    void onReceiveCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase);
}
