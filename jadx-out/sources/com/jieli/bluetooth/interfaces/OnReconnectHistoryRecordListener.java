package com.jieli.bluetooth.interfaces;

import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.history.HistoryBluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public interface OnReconnectHistoryRecordListener {
    void onFailed(HistoryBluetoothDevice historyBluetoothDevice, BaseError baseError);

    void onSuccess(HistoryBluetoothDevice historyBluetoothDevice);
}
