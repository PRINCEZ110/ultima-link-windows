package com.jieli.bluetooth.tool;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.file_op.DelDevFileCmd;
import com.jieli.bluetooth.bean.command.file_op.DeviceFormatCmd;
import com.jieli.bluetooth.bean.parameter.DelDevFileParam;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.utils.CommandBuilder;
import com.jieli.filebrowse.bean.PathData;
import com.jieli.filebrowse.interfaces.FileBrowseOperator;
import com.jieli.filebrowse.interfaces.OperatCallback;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FileBrowseOperatorImpl implements FileBrowseOperator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JL_BluetoothManager f5863b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5862a = getClass().getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f5864c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: com.jieli.bluetooth.tool.FileBrowseOperatorImpl$1, reason: invalid class name */
    public class AnonymousClass1 implements RcspCommandCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PathData f5865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ byte[] f5866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ OperatCallback f5867c;

        public AnonymousClass1(PathData pathData, byte[] bArr, OperatCallback operatCallback) {
            this.f5865a = pathData;
            this.f5866b = bArr;
            this.f5867c = operatCallback;
        }

        public final /* synthetic */ void a(PathData pathData, byte[] bArr, OperatCallback operatCallback) {
            FileBrowseOperatorImpl.this.sendPathDataCmd(pathData, bArr, operatCallback);
        }

        @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
        public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
            if (commandBase.getStatus() == 3 && this.f5865a.getRepeatTimes() > 0) {
                PathData pathData = this.f5865a;
                pathData.setRepeatTimes(pathData.getRepeatTimes() - 1);
                Handler handler = FileBrowseOperatorImpl.this.f5864c;
                final PathData pathData2 = this.f5865a;
                final byte[] bArr = this.f5866b;
                final OperatCallback operatCallback = this.f5867c;
                handler.postDelayed(new Runnable() { // from class: com.jieli.bluetooth.tool.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5895a.a(pathData2, bArr, operatCallback);
                    }
                }, 500L);
                return;
            }
            if (commandBase.getStatus() == 0) {
                OperatCallback operatCallback2 = this.f5867c;
                if (operatCallback2 != null) {
                    operatCallback2.onSuccess();
                    return;
                }
                return;
            }
            OperatCallback operatCallback3 = this.f5867c;
            if (operatCallback3 != null) {
                operatCallback3.onError(12296);
            }
        }

        @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
        public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
            OperatCallback operatCallback = this.f5867c;
            if (operatCallback != null) {
                operatCallback.onError(baseError.getSubCode());
            }
        }
    }

    public FileBrowseOperatorImpl(JL_BluetoothManager jL_BluetoothManager) {
        this.f5863b = jL_BluetoothManager;
    }

    @Override // com.jieli.filebrowse.interfaces.FileBrowseOperator
    public boolean dataHasPacket() {
        return false;
    }

    @Override // com.jieli.filebrowse.interfaces.FileBrowseOperator
    public void deleteFile(int i3, byte b3, int i6, boolean z4, final OperatCallback operatCallback) {
        DelDevFileCmd delDevFileCmd = new DelDevFileCmd(new DelDevFileParam(i3, b3, i6, z4));
        JL_BluetoothManager jL_BluetoothManager = this.f5863b;
        jL_BluetoothManager.sendRcspCommand(jL_BluetoothManager.getConnectedDevice(), delDevFileCmd, new RcspCommandCallback() { // from class: com.jieli.bluetooth.tool.FileBrowseOperatorImpl.2
            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (operatCallback == null) {
                    return;
                }
                if (commandBase.getStatus() != 0) {
                    operatCallback.onError(commandBase.getStatus());
                } else {
                    operatCallback.onSuccess();
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onError(baseError.getSubCode());
                }
            }
        });
    }

    @Override // com.jieli.filebrowse.interfaces.FileBrowseOperator
    public void formatDevice(int i3, final OperatCallback operatCallback) {
        DeviceFormatCmd deviceFormatCmd = new DeviceFormatCmd(new DeviceFormatCmd.Param(i3));
        JL_BluetoothManager jL_BluetoothManager = this.f5863b;
        jL_BluetoothManager.sendRcspCommand(jL_BluetoothManager.getConnectedDevice(), deviceFormatCmd, new RcspCommandCallback() { // from class: com.jieli.bluetooth.tool.FileBrowseOperatorImpl.3
            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (operatCallback == null) {
                    return;
                }
                if (commandBase.getStatus() != 0) {
                    operatCallback.onError(commandBase.getStatus());
                } else {
                    operatCallback.onSuccess();
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                OperatCallback operatCallback2 = operatCallback;
                if (operatCallback2 != null) {
                    operatCallback2.onError(baseError.getSubCode());
                }
            }
        });
    }

    @Override // com.jieli.filebrowse.interfaces.FileBrowseOperator
    public void sendPathDataCmd(PathData pathData, byte[] bArr, OperatCallback operatCallback) {
        CommandBase commandBaseBuildSendPathDataCmd = CommandBuilder.buildSendPathDataCmd(pathData);
        JL_BluetoothManager jL_BluetoothManager = this.f5863b;
        jL_BluetoothManager.sendRcspCommand(jL_BluetoothManager.getConnectedDevice(), commandBaseBuildSendPathDataCmd, new AnonymousClass1(pathData, bArr, operatCallback));
    }
}
