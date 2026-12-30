package com.jieli.filebrowse.impl;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.file_op.DelDevFileCmd;
import com.jieli.bluetooth.bean.command.file_op.DeviceFormatCmd;
import com.jieli.bluetooth.bean.parameter.DelDevFileParam;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.utils.CommandBuilder;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.filebrowse.bean.PathData;
import com.jieli.filebrowse.interfaces.FileBrowseOperator;
import com.jieli.filebrowse.interfaces.OperatCallback;

/* JADX INFO: loaded from: classes.dex */
public class RcspFileBrowseImpl implements FileBrowseOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6100a = "RcspFileBrowseImpl";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RcspOpImpl f6101b;

    public RcspFileBrowseImpl(RcspOpImpl rcspOpImpl) {
        this.f6101b = rcspOpImpl;
    }

    @Override // com.jieli.filebrowse.interfaces.FileBrowseOperator
    public boolean dataHasPacket() {
        return false;
    }

    @Override // com.jieli.filebrowse.interfaces.FileBrowseOperator
    public void deleteFile(int i3, byte b3, int i6, boolean z4, final OperatCallback operatCallback) {
        this.f6101b.sendRcspCommand(a(), new DelDevFileCmd(new DelDevFileParam(i3, b3, i6, z4)), new RcspCommandCallback() { // from class: com.jieli.filebrowse.impl.RcspFileBrowseImpl.2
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
                JL_Log.i(RcspFileBrowseImpl.this.f6100a, "deleteFile", "onErrCode : " + baseError);
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onError(baseError.getSubCode());
                }
            }
        });
    }

    @Override // com.jieli.filebrowse.interfaces.FileBrowseOperator
    public void formatDevice(int i3, final OperatCallback operatCallback) {
        this.f6101b.sendRcspCommand(a(), new DeviceFormatCmd(new DeviceFormatCmd.Param(i3)), new RcspCommandCallback() { // from class: com.jieli.filebrowse.impl.RcspFileBrowseImpl.3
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
                JL_Log.i(RcspFileBrowseImpl.this.f6100a, "formatDevice", "onErrCode : " + baseError);
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onError(baseError.getSubCode());
                }
            }
        });
    }

    @Override // com.jieli.filebrowse.interfaces.FileBrowseOperator
    public void sendPathDataCmd(PathData pathData, byte[] bArr, final OperatCallback operatCallback) {
        this.f6101b.sendRcspCommand(a(), CommandBuilder.buildSendPathDataCmd(pathData), new RcspCommandCallback() { // from class: com.jieli.filebrowse.impl.RcspFileBrowseImpl.1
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
                JL_Log.i(RcspFileBrowseImpl.this.f6100a, "sendPathDataCmd", "onErrCode : " + baseError);
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onError(baseError.getSubCode());
                }
            }
        });
    }

    public final BluetoothDevice a() {
        return this.f6101b.getConnectedDevice();
    }
}
