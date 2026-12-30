package com.jieli.bluetooth.tool.handler;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;

/* JADX INFO: loaded from: classes.dex */
public interface OnRcspHandlerListener {
    void onError(BluetoothDevice bluetoothDevice, BaseError baseError);

    void onReceivedCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase);
}
