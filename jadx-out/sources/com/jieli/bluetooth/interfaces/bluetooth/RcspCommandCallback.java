package com.jieli.bluetooth.interfaces.bluetooth;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;

/* JADX INFO: loaded from: classes.dex */
public interface RcspCommandCallback {
    void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase);

    void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError);
}
