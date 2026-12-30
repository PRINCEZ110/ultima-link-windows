package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.history.HistoryBluetoothDevice;
import com.jieli.bluetooth.interfaces.IActionCallback;
import com.jieli.bluetooth.interfaces.OnReconnectHistoryRecordListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IBluetoothManager extends IBluetoothProxy {
    boolean addEventListener(IBluetoothEventListener iBluetoothEventListener);

    void clearHistoryDeviceRecord();

    void configure(BluetoothOption bluetoothOption);

    void connect(BluetoothDevice bluetoothDevice);

    void connect(BluetoothDevice bluetoothDevice, int i3);

    void destroy();

    void disconnect();

    void disconnect(BluetoothDevice bluetoothDevice);

    boolean disconnectByProfiles(BluetoothDevice bluetoothDevice);

    boolean fastConnect();

    BluetoothOption getBluetoothOption();

    List<BluetoothDevice> getConnectedDeviceList();

    ArrayList<BluetoothDevice> getFoundedBluetoothDevices();

    List<HistoryBluetoothDevice> getHistoryBluetoothDeviceList();

    String getMappedDeviceAddress(String str);

    boolean isBluetoothEnabled();

    boolean isConnectedBtDevice(BluetoothDevice bluetoothDevice);

    boolean isConnectedByProfile(BluetoothDevice bluetoothDevice);

    boolean isMatchDevice(String str, String str2);

    boolean isReconnecting();

    boolean isUseBtDevice(BluetoothDevice bluetoothDevice);

    boolean openOrCloseBluetooth(boolean z4);

    void reconnectHistoryBluetoothDevice(HistoryBluetoothDevice historyBluetoothDevice, long j2, OnReconnectHistoryRecordListener onReconnectHistoryRecordListener);

    boolean removeEventListener(IBluetoothEventListener iBluetoothEventListener);

    void removeHistoryDevice(HistoryBluetoothDevice historyBluetoothDevice, IActionCallback<HistoryBluetoothDevice> iActionCallback);

    int scan(int i3);

    int scan(int i3, int i6);

    void sendCommandAsync(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, RcspCommandCallback rcspCommandCallback);

    @Deprecated
    void sendCommandAsync(CommandBase commandBase, int i3, CommandCallback commandCallback);

    void sendCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase);

    @Deprecated
    void sendCommandResponse(CommandBase commandBase);

    void sendData(BluetoothDevice bluetoothDevice, CommandBase commandBase, byte[] bArr);

    @Deprecated
    void sendData(CommandBase commandBase, byte[] bArr);

    void startConnectByBreProfiles(BluetoothDevice bluetoothDevice);

    boolean stopReconnect();

    int stopScan();

    void switchConnectedDevice(BluetoothDevice bluetoothDevice);

    void synchronizationBtDeviceStatus();

    int unPair(BluetoothDevice bluetoothDevice);
}
