package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.history.HistoryBluetoothDevice;
import com.jieli.bluetooth.interfaces.IActionCallback;
import com.jieli.bluetooth.interfaces.OnReconnectHistoryRecordListener;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface IBluetoothOperation extends IBluetoothDiscovery, IBluetoothPair, IBluetoothBrEdr, IBluetoothBle, IBluetoothSpp {
    void checkBleIsConnected();

    boolean checkDeviceIsCertify(BluetoothDevice bluetoothDevice);

    int connectBtDevice(BluetoothDevice bluetoothDevice);

    int connectBtDevice(BluetoothDevice bluetoothDevice, int i3);

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    void destroy();

    boolean deviceHasA2dp(BluetoothDevice bluetoothDevice);

    boolean deviceHasHfp(BluetoothDevice bluetoothDevice);

    boolean disableBluetooth();

    void disconnectBtDevice(BluetoothDevice bluetoothDevice);

    boolean enableBluetooth();

    boolean fastConnect();

    HistoryBluetoothDevice findHistoryBluetoothDevice(String str);

    BluetoothOption getBluetoothOption();

    BluetoothDevice getCacheEdrDevice(BluetoothDevice bluetoothDevice);

    BluetoothGatt getConnectedBluetoothGatt();

    BluetoothDevice getConnectedDevice();

    List<BluetoothDevice> getConnectedDeviceList();

    List<BluetoothDevice> getConnectedSppList();

    BluetoothDevice getConnectingDevice();

    BluetoothGatt getDeviceGatt(BluetoothDevice bluetoothDevice);

    List<BluetoothDevice> getDevicesConnectedByProfile();

    List<BluetoothDevice> getPairedBLEDevices();

    BluetoothDevice getRemoteDevice(String str);

    boolean isBluetoothEnabled();

    boolean isConnectedBLEDevice(BluetoothDevice bluetoothDevice);

    boolean isConnectedDevice(BluetoothDevice bluetoothDevice);

    boolean isConnecting();

    boolean isReconnecting();

    void reconnectHistoryBluetoothDevice(HistoryBluetoothDevice historyBluetoothDevice, long j2, OnReconnectHistoryRecordListener onReconnectHistoryRecordListener);

    boolean registerBluetoothCallback(IBluetoothCallback iBluetoothCallback);

    void removeHistoryDevice(HistoryBluetoothDevice historyBluetoothDevice, IActionCallback<HistoryBluetoothDevice> iActionCallback);

    void setConnectedDevice(BluetoothDevice bluetoothDevice);

    int startConnectByBreProfiles(BluetoothDevice bluetoothDevice);

    boolean stopReconnect();

    void syncHistoryBtDeviceRecord();

    void synchronizationBtDeviceStatus();

    boolean unregisterBluetoothCallback(IBluetoothCallback iBluetoothCallback);

    boolean writeDataToBLEDevice(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr);
}
