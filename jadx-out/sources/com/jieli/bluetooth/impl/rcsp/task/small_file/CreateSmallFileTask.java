package com.jieli.bluetooth.impl.rcsp.task.small_file;

import a3.n;
import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.bean.file.small.SmallFileData;
import com.jieli.bluetooth.bean.file.small.SmallFileInfo;
import com.jieli.bluetooth.bean.file.small.param.AddSmallFileParam;
import com.jieli.bluetooth.bean.file.small.response.AddSmallFileResponse;
import com.jieli.bluetooth.bean.file.small.response.UpdateSmallFileResponse;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.impl.rcsp.task.TaskBase;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.CryptoUtil;
import com.jieli.bluetooth.utils.JL_Log;

/* JADX INFO: loaded from: classes.dex */
public class CreateSmallFileTask extends TaskBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SmallFileInfo f5637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OnRcspCallback f5638b;
    protected final BluetoothDevice device;
    protected final Param param;

    public static class Param {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f5645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public short f5646e;

        public Param(int i3, byte[] bArr) {
            this(i3, 0, bArr);
        }

        public byte[] getData() {
            return this.f5645d;
        }

        public int getDataLen() {
            return this.f5645d.length;
        }

        public int getFileType() {
            return this.f5642a;
        }

        public int getOffset() {
            return this.f5643b;
        }

        public short getPacketCrc() {
            return this.f5646e;
        }

        public int getPacketLen() {
            return this.f5644c;
        }

        public void setOffset(int i3) {
            this.f5643b = i3;
        }

        public void setPacketCrc(short s4) {
            this.f5646e = s4;
        }

        public void setPacketLen(int i3) {
            this.f5644c = i3;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Param{fileType=");
            sb.append(SmallFileData.printSmallFileType(this.f5642a));
            sb.append(", offset=");
            sb.append(this.f5643b);
            sb.append(", packetLen=");
            sb.append(this.f5644c);
            sb.append(", data=");
            sb.append(getDataLen());
            sb.append(", packetCrc=");
            return n.k(sb, this.f5646e, '}');
        }

        public Param(int i3, int i6, byte[] bArr) {
            this.f5642a = i3;
            this.f5643b = i6;
            this.f5645d = bArr;
        }
    }

    public CreateSmallFileTask(RcspOpImpl rcspOpImpl, BluetoothDevice bluetoothDevice, Param param, OnTaskStateListener onTaskStateListener) {
        super(rcspOpImpl, onTaskStateListener);
        this.f5638b = new OnRcspCallback() { // from class: com.jieli.bluetooth.impl.rcsp.task.small_file.CreateSmallFileTask.3
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice2, int i3) {
                if (CreateSmallFileTask.this.isRun() && CreateSmallFileTask.this.device.equals(bluetoothDevice2) && i3 != 1) {
                    CreateSmallFileTask.this.onFailed("onConnectStateChange", 8198);
                }
            }
        };
        this.device = bluetoothDevice;
        this.param = param;
    }

    private void c() {
        this.rcspOp.registerOnRcspCallback(this.f5638b);
        setFileWorkState(this.device, true);
        callbackStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (isRun()) {
            release();
            callbackStop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFailed(String str, int i3, String str2) {
        if (isRun()) {
            JL_Log.w(this.tag, "onFailed", CommonUtil.formatString("%s ---> code : %d(0x%X), %s.", str, Integer.valueOf(i3), Integer.valueOf(i3), str2));
            release();
            callbackError(i3, str2);
        }
    }

    private void release() {
        this.rcspOp.unregisterOnRcspCallback(this.f5638b);
        setFileWorkState(this.device, false);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public int cancel(int i3) {
        JL_Log.i(this.tag, "cancel", "Unsupported Feature.");
        return 4118;
    }

    public SmallFileTransferCmd.Param createParam(int i3, short s4, byte[] bArr) {
        return new AddSmallFileParam(this.param.f5642a, i3, this.param.getDataLen(), s4, bArr);
    }

    public SmallFileInfo getSmallFileInfo() {
        return this.f5637a;
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public int start() {
        int iCheckDeviceIsReady = checkDeviceIsReady();
        if (iCheckDeviceIsReady != 0) {
            return iCheckDeviceIsReady;
        }
        if (this.rcspOp.getDeviceInfo(this.device) == null) {
            JL_Log.i(this.tag, "start", "Device is disconnected.");
            return 8198;
        }
        if (this.param.getDataLen() == 0 || this.param.getOffset() >= this.param.getDataLen()) {
            JL_Log.i(this.tag, "start", "Invalid Parameter.");
            return 4097;
        }
        int maxReceiveMtu = this.rcspOp.getStatusManager().getMaxReceiveMtu(this.device);
        if (this.param.getPacketLen() == 0 || this.param.getPacketLen() > maxReceiveMtu) {
            this.param.setPacketLen(maxReceiveMtu);
        }
        JL_Log.d(this.tag, "start", "" + this.param);
        c();
        a(this.param.getOffset(), (short) 0);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFailed(String str, int i3) {
        onFailed(str, i3, ErrorCode.code2Msg(i3));
    }

    public final void a(int i3, short s4) {
        if (isRun()) {
            int iMin = Math.min(this.param.getDataLen() - i3, this.param.f5644c);
            if (iMin < 0) {
                onFailed("writeData", 20482);
                return;
            }
            byte[] bArr = new byte[iMin];
            System.arraycopy(this.param.getData(), i3, bArr, 0, iMin);
            int i6 = i3 + iMin;
            short sCRC16 = CryptoUtil.CRC16(bArr, s4);
            JL_Log.d(this.tag, "writeData", CommonUtil.formatString("offset : %d, packetLen : %d, lastOffset : %d, lastCrc : %d(0x%X), crc : %d(0x%X)", Integer.valueOf(i3), Integer.valueOf(iMin), Integer.valueOf(i6), Short.valueOf(s4), Short.valueOf(s4), Short.valueOf(sCRC16), Short.valueOf(sCRC16)));
            this.param.setOffset(i6);
            this.param.setPacketCrc(sCRC16);
            this.rcspOp.sendRcspCommand(this.device, new SmallFileTransferCmd(createParam(i3, sCRC16, bArr)), new CustomRcspActionCallback("writeData", new OnRcspActionCallback<SmallFileTransferCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.task.small_file.CreateSmallFileTask.1
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    CreateSmallFileTask.this.onFailed("writeData", baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, SmallFileTransferCmd.Response response) {
                    if (response == null) {
                        onError(bluetoothDevice, new BaseError(12293));
                        return;
                    }
                    boolean z4 = response instanceof AddSmallFileResponse;
                    if (!z4 && !(response instanceof UpdateSmallFileResponse)) {
                        onError(bluetoothDevice, new BaseError(4097));
                        return;
                    }
                    int result = z4 ? ((AddSmallFileResponse) response).getResult() : ((UpdateSmallFileResponse) response).getResult();
                    if (result != 0) {
                        onError(bluetoothDevice, BaseError.buildResponseBadResult(result, 40));
                        return;
                    }
                    int dataLen = (CreateSmallFileTask.this.param.f5643b * 100) / CreateSmallFileTask.this.param.getDataLen();
                    CreateSmallFileTask.this.callbackProgress(dataLen);
                    if (dataLen < 100) {
                        CreateSmallFileTask createSmallFileTask = CreateSmallFileTask.this;
                        createSmallFileTask.a(createSmallFileTask.param.f5643b, CreateSmallFileTask.this.param.getPacketCrc());
                    } else {
                        CreateSmallFileTask.this.f5637a = new SmallFileInfo(CreateSmallFileTask.this.param.f5642a, 0, z4 ? ((AddSmallFileResponse) response).getFileId() : ((UpdateSmallFileResponse) response).getFileId(), CreateSmallFileTask.this.param.getDataLen());
                        JL_Log.i(((TaskBase) CreateSmallFileTask.this).tag, "writeData", "Small file data transfer completed.");
                        CreateSmallFileTask.this.d();
                    }
                }
            }, new IResponseParser<SmallFileTransferCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.task.small_file.CreateSmallFileTask.2
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    return 0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public SmallFileTransferCmd.Response obtainResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    if ((commandBase instanceof SmallFileTransferCmd) && commandBase.getStatus() == 0) {
                        return (SmallFileTransferCmd.Response) ((SmallFileTransferCmd) commandBase).getResponse();
                    }
                    return null;
                }
            }));
        }
    }
}
