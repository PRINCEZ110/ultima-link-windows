package com.jieli.bluetooth.interfaces.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;

/* JADX INFO: loaded from: classes.dex */
public interface IVolumeOp {
    void adjustVolume(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void getCurrentVolume(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void getHighAndBassValue(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback);

    int getMaxVolume(BluetoothDevice bluetoothDevice);

    void setHighAndBassValue(BluetoothDevice bluetoothDevice, int i3, int i6, OnRcspActionCallback<Boolean> onRcspActionCallback);
}
