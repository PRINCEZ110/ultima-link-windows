package com.jieli.bluetooth.interfaces.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.response.SearchDevStatusResponse;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;

/* JADX INFO: loaded from: classes.dex */
public interface IRcspControl {
    void searchDev(BluetoothDevice bluetoothDevice, int i3, int i6, int i7, int i8, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void stopSearchDevice(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void syncSearchDeviceStatus(BluetoothDevice bluetoothDevice, OnRcspActionCallback<SearchDevStatusResponse> onRcspActionCallback);
}
