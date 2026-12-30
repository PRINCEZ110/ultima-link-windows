package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.VoiceData;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;

/* JADX INFO: loaded from: classes.dex */
public interface IBluetoothEventListener {
    void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3);

    void onAdapterStatus(boolean z4, boolean z6);

    void onBondStatus(BluetoothDevice bluetoothDevice, int i3);

    void onConnection(BluetoothDevice bluetoothDevice, int i3);

    void onDeviceCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase);

    void onDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr);

    void onDeviceResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase);

    void onDeviceVadEnd(BluetoothDevice bluetoothDevice);

    void onDeviceVoiceData(BluetoothDevice bluetoothDevice, VoiceData voiceData);

    @Deprecated
    void onDeviceVoiceData(BluetoothDevice bluetoothDevice, byte[] bArr);

    @Deprecated
    void onDiscovery(BluetoothDevice bluetoothDevice);

    void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage);

    void onDiscoveryStatus(boolean z4, boolean z6);

    void onError(BaseError baseError);

    void onHfpStatus(BluetoothDevice bluetoothDevice, int i3);

    void onShowDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage);

    void onSppStatus(BluetoothDevice bluetoothDevice, int i3);

    void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice);
}
