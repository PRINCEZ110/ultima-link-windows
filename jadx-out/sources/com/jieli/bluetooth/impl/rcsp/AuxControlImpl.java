package com.jieli.bluetooth.impl.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.rcsp.IAuxOp;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.utils.CommandBuilder;

/* JADX INFO: loaded from: classes.dex */
class AuxControlImpl extends RTCImpl implements IAuxOp {
    public AuxControlImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IAuxOp
    public void auxPlayOrPause(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildAuxPlayOrPauseCmd(), new BooleanRcspActionCallback("auxPlayOrPause", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IAuxOp
    public void getAuxStatusInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetAuxPlayStatueCmd(), new BooleanRcspActionCallback("getAuxStatusInfo", onRcspActionCallback));
    }
}
