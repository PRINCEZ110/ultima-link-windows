package com.jieli.bluetooth.impl.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.interfaces.rcsp.ISoundCardOp;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.utils.CommandBuilder;

/* JADX INFO: loaded from: classes.dex */
class SoundCardImpl extends TwsOpImpl implements ISoundCardOp {
    public SoundCardImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
    }

    public void getSoundCardEqInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetSoundCardEqInfo(), new BooleanRcspActionCallback("getSoundCardEqInfo", onRcspActionCallback));
    }

    public void getSoundCardStatusInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetSoundCardStatusInfo(), new BooleanRcspActionCallback("getSoundCardStatusInfo", onRcspActionCallback));
    }

    public void setSoundCardEqInfo(BluetoothDevice bluetoothDevice, byte[] bArr, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetSoundCardEqValue(bArr), new BooleanRcspActionCallback("setSoundCardEqInfo", onRcspActionCallback));
    }

    public void setSoundCardFunction(BluetoothDevice bluetoothDevice, byte b3, int i3, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetSoundCardInfo(b3, i3), new BooleanRcspActionCallback("setSoundCardFunction", onRcspActionCallback));
    }
}
