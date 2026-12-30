package com.jieli.bluetooth.impl.rcsp.task.small_file;

import a3.n;
import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.bean.file.small.SmallFileData;
import com.jieli.bluetooth.bean.file.small.param.ReadSmallFileParam;
import com.jieli.bluetooth.bean.file.small.response.ReadSmallFileResponse;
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
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ReadSmallFileTask extends TaskBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f5647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Param f5648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteArrayOutputStream f5649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SmallFileData f5650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OnRcspCallback f5651e;

    public static class Param {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5659c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5660d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5661e;

        public Param(int i3, int i6, int i7) {
            this.f5657a = i3;
            this.f5658b = i6;
            this.f5659c = i7;
        }

        public int getFileId() {
            return this.f5658b;
        }

        public int getFileSize() {
            return this.f5659c;
        }

        public int getFileType() {
            return this.f5657a;
        }

        public int getOffset() {
            return this.f5660d;
        }

        public int getPacketLen() {
            return this.f5661e;
        }

        public void setOffset(int i3) {
            this.f5660d = i3;
        }

        public void setPacketLen(int i3) {
            this.f5661e = i3;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Param{fileType=");
            sb.append(SmallFileData.printSmallFileType(this.f5657a));
            sb.append(", fileId=");
            sb.append(this.f5658b);
            sb.append(", fileSize=");
            sb.append(this.f5659c);
            sb.append(", offset=");
            sb.append(this.f5660d);
            sb.append(", packetLen=");
            return n.k(sb, this.f5661e, '}');
        }
    }

    public ReadSmallFileTask(RcspOpImpl rcspOpImpl, BluetoothDevice bluetoothDevice, Param param, OnTaskStateListener onTaskStateListener) {
        super(rcspOpImpl, onTaskStateListener);
        this.f5649c = new ByteArrayOutputStream();
        this.f5651e = new OnRcspCallback() { // from class: com.jieli.bluetooth.impl.rcsp.task.small_file.ReadSmallFileTask.3
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice2, int i3) {
                if (ReadSmallFileTask.this.isRun() && ReadSmallFileTask.this.f5647a.equals(bluetoothDevice2) && i3 != 1) {
                    ReadSmallFileTask.this.onFailed("onConnectStateChange", 8198);
                }
            }
        };
        this.f5647a = bluetoothDevice;
        this.f5648b = param;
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
        this.rcspOp.unregisterOnRcspCallback(this.f5651e);
        setFileWorkState(this.f5647a, false);
        this.f5649c.reset();
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public int cancel(int i3) {
        JL_Log.i(this.tag, "cancel", "Unsupported Feature.");
        return 4118;
    }

    public SmallFileData getSmallFileData() {
        return this.f5650d;
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public int start() {
        int iCheckDeviceIsReady = checkDeviceIsReady();
        if (iCheckDeviceIsReady != 0) {
            return iCheckDeviceIsReady;
        }
        if (this.rcspOp.getDeviceInfo(this.f5647a) == null) {
            JL_Log.i(this.tag, "start", "Device is disconnected.");
            return 8198;
        }
        if (this.f5648b.f5659c == 0 || this.f5648b.getOffset() >= this.f5648b.f5659c) {
            JL_Log.i(this.tag, "start", "Invalid Parameter.");
            return 4097;
        }
        int maxCommunicationMtu = this.rcspOp.getStatusManager().getMaxCommunicationMtu(this.f5647a) - 20;
        if (this.f5648b.getPacketLen() == 0 || this.f5648b.getPacketLen() > maxCommunicationMtu) {
            this.f5648b.setPacketLen(maxCommunicationMtu);
        }
        JL_Log.d(this.tag, "start", "" + this.f5648b);
        c();
        this.f5649c.reset();
        a(this.f5648b.getOffset(), (short) 0);
        return 0;
    }

    private void c() {
        this.rcspOp.registerOnRcspCallback(this.f5651e);
        setFileWorkState(this.f5647a, true);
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
    public void onFailed(String str, int i3) {
        onFailed(str, i3, ErrorCode.code2Msg(i3));
    }

    public final void a(final int i3, final short s4) {
        if (isRun()) {
            int iMin = Math.min(this.f5648b.f5659c - i3, this.f5648b.f5661e);
            if (iMin > 0) {
                int i6 = i3 == this.f5648b.f5660d ? 1 : 0;
                JL_Log.d(this.tag, "readData", CommonUtil.formatString("offset : %d, packetLen : %d, flag : %d, lastCrc : %d(0x%X)", Integer.valueOf(i3), Integer.valueOf(iMin), Integer.valueOf(i6), Short.valueOf(s4), Short.valueOf(s4)));
                this.rcspOp.sendRcspCommand(this.f5647a, SmallFileTransferCmd.buildReadFileCmd(new ReadSmallFileParam(this.f5648b.f5657a, this.f5648b.f5658b, i3, iMin, i6)), new CustomRcspActionCallback("readData", new OnRcspActionCallback<ReadSmallFileResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.task.small_file.ReadSmallFileTask.1
                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                        ReadSmallFileTask.this.onFailed("readData", baseError.getSubCode(), baseError.getMessage());
                    }

                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onSuccess(BluetoothDevice bluetoothDevice, ReadSmallFileResponse readSmallFileResponse) {
                        if (readSmallFileResponse == null) {
                            onError(bluetoothDevice, new BaseError(12293));
                            return;
                        }
                        int result = readSmallFileResponse.getResult();
                        if (result != 0) {
                            onError(bluetoothDevice, BaseError.buildResponseBadResult(result, 40));
                            return;
                        }
                        short sCRC16 = CryptoUtil.CRC16(readSmallFileResponse.getFileData(), s4);
                        short crc = readSmallFileResponse.getCrc();
                        int length = readSmallFileResponse.getFileData().length;
                        JL_Log.d(((TaskBase) ReadSmallFileTask.this).tag, "readData", CommonUtil.formatString("calcCrc : %d(0x%X), crc : %d(0x%X), dataLen : %d", Short.valueOf(sCRC16), Short.valueOf(sCRC16), Short.valueOf(crc), Short.valueOf(crc), Integer.valueOf(length)));
                        if (sCRC16 != crc) {
                            onError(bluetoothDevice, new BaseError(ErrorCode.SUB_ERR_CRC_CHECK));
                            return;
                        }
                        try {
                            ReadSmallFileTask.this.f5649c.write(readSmallFileResponse.getFileData());
                            int i7 = i3 + length;
                            int i8 = (i7 * 100) / ReadSmallFileTask.this.f5648b.f5659c;
                            ReadSmallFileTask.this.callbackProgress(i8);
                            if (i8 < 100) {
                                ReadSmallFileTask.this.a(i7, sCRC16);
                                return;
                            }
                            ReadSmallFileTask.this.f5650d = new SmallFileData(ReadSmallFileTask.this.f5648b.getFileType(), ReadSmallFileTask.this.f5649c.toByteArray());
                            JL_Log.i(((TaskBase) ReadSmallFileTask.this).tag, "readData", "Reading small file data completed.");
                            ReadSmallFileTask.this.d();
                        } catch (IOException e7) {
                            JL_Log.w(((TaskBase) ReadSmallFileTask.this).tag, "readData", "IOException : " + e7);
                            onError(bluetoothDevice, new BaseError(20482));
                        }
                    }
                }, new IResponseParser<ReadSmallFileResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.task.small_file.ReadSmallFileTask.2
                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                    public int hasResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                        return 0;
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                    public ReadSmallFileResponse obtainResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                        if (!(commandBase instanceof SmallFileTransferCmd) || commandBase.getStatus() != 0) {
                            return null;
                        }
                        SmallFileTransferCmd.Response response = (SmallFileTransferCmd.Response) ((SmallFileTransferCmd) commandBase).getResponse();
                        if (response instanceof ReadSmallFileResponse) {
                            return (ReadSmallFileResponse) response;
                        }
                        return null;
                    }
                }));
                return;
            }
            onFailed("readData", 20482);
        }
    }
}
