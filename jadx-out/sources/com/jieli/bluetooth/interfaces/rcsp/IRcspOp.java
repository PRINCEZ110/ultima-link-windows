package com.jieli.bluetooth.interfaces.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.configuration.DeviceConfiguration;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener;

/* JADX INFO: loaded from: classes.dex */
public interface IRcspOp {
    void configure(BluetoothOption bluetoothOption);

    BluetoothOption getBluetoothOption();

    DeviceConfiguration getDeviceConfiguration(BluetoothDevice bluetoothDevice);

    DeviceInfo getDeviceInfo();

    DeviceInfo getDeviceInfo(BluetoothDevice bluetoothDevice);

    boolean isRcspInit();

    boolean isRcspInit(BluetoothDevice bluetoothDevice);

    void registerOnRcspCallback(OnRcspCallback onRcspCallback);

    void registerOnRcspEventListener(OnRcspEventListener onRcspEventListener);

    void release();

    void sendCommandAsync(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, RcspCommandCallback rcspCommandCallback);

    void sendCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase, RcspCommandCallback rcspCommandCallback);

    void sendRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, RcspCommandCallback rcspCommandCallback);

    void sendRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase, RcspCommandCallback rcspCommandCallback);

    void sendRcspResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase);

    void switchConnectedDevice(BluetoothDevice bluetoothDevice);

    void unregisterOnRcspCallback(OnRcspCallback onRcspCallback);

    void unregisterOnRcspEventListener(OnRcspEventListener onRcspEventListener);
}
