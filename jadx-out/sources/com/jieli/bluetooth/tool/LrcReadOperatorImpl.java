package com.jieli.bluetooth.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.file_op.StartLrcGetCmd;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.filebrowse.interfaces.OperatCallback;
import com.jieli.filebrowse.interfaces.lrc.LrcReadOperator;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class LrcReadOperatorImpl implements LrcReadOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5883a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JL_BluetoothManager f5884b;

    public LrcReadOperatorImpl(JL_BluetoothManager jL_BluetoothManager) {
        this.f5884b = jL_BluetoothManager;
    }

    @Override // com.jieli.filebrowse.interfaces.lrc.LrcReadOperator
    public void startLrcRead(final OperatCallback operatCallback) {
        JL_BluetoothManager jL_BluetoothManager = this.f5884b;
        jL_BluetoothManager.sendRcspCommand(jL_BluetoothManager.getConnectedDevice(), new StartLrcGetCmd(), new RcspCommandCallback() { // from class: com.jieli.bluetooth.tool.LrcReadOperatorImpl.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f5885a = 0;

            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                int i3;
                if (commandBase.getStatus() == 3 && (i3 = this.f5885a) < 3) {
                    this.f5885a = i3 + 1;
                    LrcReadOperatorImpl.this.f5884b.sendRcspCommand(bluetoothDevice, new StartLrcGetCmd(), this);
                } else {
                    if (commandBase.getStatus() == 0) {
                        OperatCallback operatCallback2 = operatCallback;
                        if (operatCallback2 != null) {
                            operatCallback2.onSuccess();
                            return;
                        }
                        return;
                    }
                    OperatCallback operatCallback3 = operatCallback;
                    if (operatCallback3 != null) {
                        operatCallback3.onError(commandBase.getStatus());
                    }
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onError(baseError.getCode());
                }
            }
        });
    }
}
