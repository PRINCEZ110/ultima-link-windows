package com.jieli.filebrowse.impl;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.file_op.StartLrcGetCmd;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.filebrowse.interfaces.OperatCallback;
import com.jieli.filebrowse.interfaces.lrc.LrcReadOperator;

/* JADX INFO: loaded from: classes.dex */
public class RcspLrcReadImpl implements LrcReadOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6108a = "RcspLrcReadImpl";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RcspOpImpl f6109b;

    public RcspLrcReadImpl(RcspOpImpl rcspOpImpl) {
        this.f6109b = rcspOpImpl;
    }

    @Override // com.jieli.filebrowse.interfaces.lrc.LrcReadOperator
    public void startLrcRead(final OperatCallback operatCallback) {
        this.f6109b.sendRcspCommand(a(), new StartLrcGetCmd(), new RcspCommandCallback() { // from class: com.jieli.filebrowse.impl.RcspLrcReadImpl.1
            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase == null) {
                    return;
                }
                int status = commandBase.getStatus();
                if (status != 0) {
                    onErrCode(bluetoothDevice, BaseError.buildResponseBadStatus(status, commandBase.getId(), commandBase.getOpCodeSn()));
                    return;
                }
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onSuccess();
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                if (baseError == null) {
                    return;
                }
                JL_Log.i(RcspLrcReadImpl.this.f6108a, "startLrcRead", "onErrCode : " + baseError);
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onError(baseError.getSubCode());
                }
            }
        });
    }

    public final BluetoothDevice a() {
        return this.f6109b.getConnectedDevice();
    }
}
