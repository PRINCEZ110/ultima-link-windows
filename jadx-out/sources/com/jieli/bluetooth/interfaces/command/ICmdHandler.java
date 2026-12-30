package com.jieli.bluetooth.interfaces.command;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;

/* JADX INFO: loaded from: classes.dex */
public interface ICmdHandler {
    CommandBase parseDataToCmd(BluetoothDevice bluetoothDevice, BasePacket basePacket);
}
