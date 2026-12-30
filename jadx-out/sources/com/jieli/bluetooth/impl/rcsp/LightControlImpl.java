package com.jieli.bluetooth.impl.rcsp;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.device.light.LightControlInfo;
import com.jieli.bluetooth.interfaces.rcsp.ILightOp;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.utils.CommandBuilder;

/* JADX INFO: loaded from: classes.dex */
class LightControlImpl extends FMControlImpl implements ILightOp {
    public LightControlImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.ILightOp
    public void getLightControlInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetLightControlInfoCmd(), new BooleanRcspActionCallback("getLightControlInfo", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.ILightOp
    public void setLightControlInfo(BluetoothDevice bluetoothDevice, LightControlInfo lightControlInfo, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (lightControlInfo != null) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetLightControlInfoCmd(lightControlInfo.toByteArray()), new BooleanRcspActionCallback("setLightControlInfo", onRcspActionCallback));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097));
        }
    }
}
