package com.jieli.bluetooth.interfaces.rcsp.record;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.record.RecordState;

/* JADX INFO: loaded from: classes.dex */
public interface OnRecordStateCallback {
    void onStateChange(BluetoothDevice bluetoothDevice, RecordState recordState);
}
