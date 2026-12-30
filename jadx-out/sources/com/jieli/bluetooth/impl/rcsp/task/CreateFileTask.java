package com.jieli.bluetooth.impl.rcsp.task;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.os.Message;
import android.text.TextUtils;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.data.DataCmd;
import com.jieli.bluetooth.bean.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.bluetooth.bean.command.file_op.CancelLargeFileTransferCmd;
import com.jieli.bluetooth.bean.command.file_op.DeviceExtendParamCmd;
import com.jieli.bluetooth.bean.command.file_op.LargeFileTransferGetNameCmd;
import com.jieli.bluetooth.bean.command.file_op.LargeFileTransferOpCmd;
import com.jieli.bluetooth.bean.command.file_op.NotifyPrepareEnvCmd;
import com.jieli.bluetooth.bean.command.file_op.StartLargeFileTransferCmd;
import com.jieli.bluetooth.bean.command.file_op.StopLargeFileTransferCmd;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.file.op.CreateFileParam;
import com.jieli.bluetooth.bean.parameter.DataParam;
import com.jieli.bluetooth.bean.parameter.StartLargeFileTransferParam;
import com.jieli.bluetooth.bean.response.StartLargeFileTransferResponse;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanFlashOpCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.CryptoUtil;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.filebrowse.FileBrowseManager;
import com.jieli.filebrowse.bean.Folder;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class CreateFileTask extends TaskBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CacheVar f5574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OnRcspCallback f5575b;
    protected ExecutorService executor;
    protected final CreateFileParam param;

    public static final class CacheVar {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RandomAccessFile f5584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public short f5586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5587d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f5588e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5589g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final LinkedBlockingQueue<SendData> f5590h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f5591i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f5592j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f5593k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f5594l;

        public CacheVar() {
            this.f5585b = false;
            this.f5586c = (short) 0;
            this.f5589g = 0;
            this.f5590h = new LinkedBlockingQueue<>();
            this.f5593k = -1L;
        }

        public void a() {
            RandomAccessFile randomAccessFile = this.f5584a;
            if (randomAccessFile != null) {
                try {
                    try {
                        randomAccessFile.close();
                        this.f5584a = null;
                    } catch (IOException e7) {
                        throw new RuntimeException(e7);
                    }
                } catch (Throwable th) {
                    this.f5584a = null;
                    throw th;
                }
            }
        }

        public void b() {
            this.f5587d = 0;
            this.f5588e = 0L;
            this.f = 0;
            this.f5589g = 0;
            this.f5591i = false;
            this.f5592j = 0L;
            this.f5593k = -1L;
            this.f5594l = false;
            this.f5590h.clear();
            a();
        }
    }

    public static class SendData {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f5596b;

        public SendData(int i3, byte[] bArr) {
            this.f5595a = i3;
            this.f5596b = bArr;
        }
    }

    public CreateFileTask(RcspOpImpl rcspOpImpl, CreateFileParam createFileParam, OnTaskStateListener onTaskStateListener) {
        super(rcspOpImpl, onTaskStateListener);
        this.f5574a = new CacheVar();
        this.f5575b = new OnRcspCallback() { // from class: com.jieli.bluetooth.impl.rcsp.task.CreateFileTask.8
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
                if (!CreateFileTask.this.isRun() || bluetoothDevice == null || !CreateFileTask.this.getDevice().equals(bluetoothDevice) || i3 == 1) {
                    return;
                }
                CreateFileTask.this.onFailed("onConnection", 8198);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (CreateFileTask.this.isRun() && CreateFileTask.this.getDevice().equals(bluetoothDevice) && commandBase != null) {
                    switch (commandBase.getId()) {
                        case 28:
                            StopLargeFileTransferCmd stopLargeFileTransferCmd = (StopLargeFileTransferCmd) commandBase;
                            StopLargeFileTransferCmd.Param param = (StopLargeFileTransferCmd.Param) stopLargeFileTransferCmd.getParam();
                            if (param != null) {
                                int reason = param.getReason();
                                stopLargeFileTransferCmd.setParam(null);
                                stopLargeFileTransferCmd.setStatus(0);
                                CreateFileTask.this.rcspOp.sendCommandResponse(bluetoothDevice, stopLargeFileTransferCmd, null);
                                CreateFileTask.this.c(reason);
                                break;
                            }
                            break;
                        case 29:
                            LargeFileTransferOpCmd largeFileTransferOpCmd = (LargeFileTransferOpCmd) commandBase;
                            LargeFileTransferOpCmd.Param param2 = (LargeFileTransferOpCmd.Param) largeFileTransferOpCmd.getParam();
                            if (param2 instanceof LargeFileTransferOpCmd.ReadDataParam) {
                                LargeFileTransferOpCmd.ReadDataParam readDataParam = (LargeFileTransferOpCmd.ReadDataParam) param2;
                                CreateFileTask.this.a(largeFileTransferOpCmd.getId(), readDataParam.getOffset(), readDataParam.getBufSize());
                                break;
                            }
                            break;
                        case 30:
                            CancelLargeFileTransferCmd cancelLargeFileTransferCmd = (CancelLargeFileTransferCmd) commandBase;
                            CreateFileTask.this.g();
                            cancelLargeFileTransferCmd.setParam(null);
                            cancelLargeFileTransferCmd.setStatus(0);
                            CreateFileTask.this.rcspOp.sendCommandResponse(bluetoothDevice, cancelLargeFileTransferCmd, null);
                            break;
                        case 32:
                            CreateFileTask.this.a((LargeFileTransferGetNameCmd) commandBase);
                            break;
                    }
                }
            }
        };
        this.param = createFileParam;
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public int cancel(int i3) {
        if (!this.isRunning) {
            return 4113;
        }
        this.rcspOp.sendRcspCommand(getDevice(), new CancelLargeFileTransferCmd(), new BooleanRcspActionCallback("cancel", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.task.CreateFileTask.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                CreateFileTask.this.onFailed("cancel", baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                CreateFileTask.this.g();
            }
        }));
        return 0;
    }

    public final void g() {
        release();
        callbackCancel(0);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public BluetoothDevice getDevice() {
        return this.param.getDevice();
    }

    public final void h() {
        this.f5574a.b();
        this.rcspOp.registerOnRcspCallback(this.f5575b);
        setFileWorkState(getDevice(), true);
        callbackStart();
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public boolean handleTaskMessage(Message message) {
        if (message.what == 4386) {
            onFailed("MSG_WAITING_FOR_DATA_TIMEOUT", 12304, "Waiting for data to time out.");
        }
        return super.handleTaskMessage(message);
    }

    public final void i() {
        if (this.isRunning) {
            this.rcspOp.sendRcspCommand(getDevice(), new NotifyPrepareEnvCmd(new NotifyPrepareEnvCmd.NotifyPrepareTransferLargeFileParam()), new BooleanRcspActionCallback("prepareBigFileTransferEnv", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.task.CreateFileTask.3
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    CreateFileTask.this.onFailed("prepareBigFileTransferEnv", baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                    DeviceInfo deviceInfo = CreateFileTask.this.getDeviceInfo();
                    String str = CreateFileTask.this.tag;
                    StringBuilder sb = new StringBuilder("isSupportPackageCrc16 = ");
                    sb.append(deviceInfo == null || deviceInfo.getFileOpConfiguration().isSupportPackageCrc16());
                    JL_Log.d(str, "prepareBigFileTransferEnv", sb.toString());
                    if (deviceInfo == null || deviceInfo.getFileOpConfiguration().isSupportPackageCrc16()) {
                        CreateFileTask.this.j();
                    } else {
                        CreateFileTask.this.k();
                    }
                }
            }));
        }
    }

    public final void j() {
        if (this.isRunning) {
            this.rcspOp.sendRcspCommand(getDevice(), new DeviceExtendParamCmd(new DeviceExtendParamCmd.FileTransferParam(this.param.getStorage().getDevHandler(), true)), new CustomRcspActionCallback("readExternParam", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.task.CreateFileTask.4
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    CreateFileTask.this.onFailed("readExternParam", baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                    CreateFileTask.this.f5574a.f5585b = bool.booleanValue();
                    CreateFileTask.this.k();
                }
            }, new IResponseParser<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.task.CreateFileTask.5
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    return 0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public Boolean obtainResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    return (commandBase == null || !(commandBase.getResponse() instanceof DeviceExtendParamCmd.FileTransferResponse)) ? Boolean.FALSE : Boolean.valueOf(((DeviceExtendParamCmd.FileTransferResponse) commandBase.getResponse()).hasCrc16);
                }
            }));
        }
    }

    public final void k() {
        if (this.isRunning) {
            File file = this.param.getFile();
            JL_Log.d(this.tag, "startTransferActual", "path : " + file.getPath());
            if (!file.exists() || file.isDirectory() || file.length() == 0) {
                onFailed("startTransferActual", 4097, "Path is invalid. path = " + file.getPath());
                return;
            }
            String output = this.param.getOutput();
            String name = CommonUtil.formatString("%08x", Integer.valueOf((file.getName() + file.lastModified()).hashCode())) + ".tmp\u0000";
            if (!TextUtils.isEmpty(output)) {
                String str = File.separator;
                if (output.contains(str)) {
                    name = output.substring(0, output.lastIndexOf(str)) + str + name;
                }
            }
            if (this.param.getStorage().getIndex() == 7) {
                name = file.getName();
            }
            byte[] bytes = name.getBytes();
            JL_Log.d(this.tag, "startTransferActual", CommonUtil.formatString("filePath = %s, crc = %x, %d.", name, Short.valueOf(this.f5574a.f5586c), Short.valueOf(this.f5574a.f5586c)));
            CacheVar cacheVar = this.f5574a;
            a(bytes, cacheVar.f5589g, cacheVar.f5586c);
        }
    }

    public void onFailed(String str, int i3) {
        onFailed(str, i3, ErrorCode.code2Msg(i3));
    }

    public void release() {
        if (this.param.getStorage().isFlash()) {
            CacheVar cacheVar = this.f5574a;
            if (cacheVar.f5594l) {
                cacheVar.f5594l = false;
                this.rcspOp.sendRcspCommand(getDevice(), ExternalFlashIOCtrlCmd.buildCreateFileStopCmd(), null);
            }
        }
        this.f5574a.b();
        this.rcspOp.unregisterOnRcspCallback(this.f5575b);
        ExecutorService executorService = this.executor;
        if (executorService != null && !executorService.isShutdown()) {
            this.executor.shutdownNow();
        }
        setFileWorkState(getDevice(), false);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public int start() {
        int iCheckDeviceIsReady = checkDeviceIsReady();
        if (iCheckDeviceIsReady != 0) {
            return iCheckDeviceIsReady;
        }
        ExecutorService executorService = this.executor;
        if (executorService == null || executorService.isShutdown()) {
            this.executor = Executors.newSingleThreadExecutor();
        }
        JL_Log.d(this.tag, "start", this.param.toString());
        h();
        c();
        return 0;
    }

    public final void c(int i3) {
        if (this.isRunning) {
            long jA = a(this.f5574a.f5588e);
            JL_Log.i(this.tag, "onStop", "Transfer file take time -->" + jA + ", reason = " + i3);
            if (i3 != 0) {
                BaseError baseErrorA = a(i3, 28);
                onFailed("onStop", baseErrorA.getSubCode(), baseErrorA.getMessage());
                return;
            }
            JL_Log.i(this.tag, "onStop", "Transfer of large file is complete.");
            Folder currentReadFile = FileBrowseManager.getInstance().getCurrentReadFile(this.param.getStorage());
            if (currentReadFile != null) {
                currentReadFile.setLoadFinished(false);
            }
            release();
            callbackProgress(100);
            callbackStop();
        }
    }

    public final long d() {
        return System.currentTimeMillis();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00f9 -> B:50:0x00fc). Please report as a decompilation issue!!! */
    public final /* synthetic */ void e() {
        FileInputStream fileInputStream;
        File file = this.param.getFile();
        if (file.exists() && !file.isDirectory()) {
            long j2 = 0;
            if (file.length() != 0) {
                long jD = d();
                FileInputStream fileInputStream2 = null;
                try {
                    try {
                        try {
                            this.f5574a.f5584a = new RandomAccessFile(file, "r");
                            this.f5574a.f5589g = (int) file.length();
                            fileInputStream = new FileInputStream(file);
                            try {
                                long jAvailable = fileInputStream.available();
                                byte[] bArr = new byte[2048];
                                short sCRC16 = 0;
                                while (true) {
                                    int i3 = fileInputStream.read(bArr);
                                    if (i3 == -1) {
                                        break;
                                    }
                                    byte[] bArr2 = new byte[i3];
                                    System.arraycopy(bArr, 0, bArr2, 0, i3);
                                    sCRC16 = CryptoUtil.CRC16(bArr2, sCRC16);
                                    j2 += (long) i3;
                                }
                                long jA = a(jD);
                                this.f5574a.f5586c = sCRC16;
                                JL_Log.i(this.tag, "countFileCrc", CommonUtil.formatString("Take data time = %d, file len = %d, file size = %d, data size = %d, crc = %x, %d", Long.valueOf(jA), Long.valueOf(file.length()), Long.valueOf(jAvailable), Long.valueOf(j2), Short.valueOf(sCRC16), Short.valueOf(sCRC16)));
                                CacheVar cacheVar = this.f5574a;
                                if (cacheVar.f5589g != j2) {
                                    cacheVar.f5589g = (int) j2;
                                }
                                if (this.param.getStorage().isFlash()) {
                                    a("/" + file.getName(), (int) file.length());
                                } else {
                                    i();
                                }
                                fileInputStream.close();
                                return;
                            } catch (Exception e7) {
                                e = e7;
                                fileInputStream2 = fileInputStream;
                                onFailed("countFileCrc", 20482, "IO Exception : " + e.getMessage());
                                if (fileInputStream2 != null) {
                                    fileInputStream2.close();
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                if (fileInputStream == null) {
                                    throw th2;
                                }
                                try {
                                    fileInputStream.close();
                                    throw th2;
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream = fileInputStream2;
                        }
                    } catch (Exception e9) {
                        e = e9;
                    }
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
        }
        onFailed("countFileCrc", 4097, CommonUtil.formatString("Path is invalid. path = " + file.getPath(), new Object[0]));
    }

    public final void f() {
        if (this.f5574a.f5590h.isEmpty()) {
            this.f5574a.f5591i = false;
            if (this.isRunning) {
                startTimeoutTask(4386, TaskBase.TIMEOUT);
                return;
            }
            return;
        }
        SendData sendDataPoll = this.f5574a.f5590h.poll();
        if (sendDataPoll == null) {
            return;
        }
        a(sendDataPoll.f5595a, sendDataPoll.f5596b, new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.task.CreateFileTask.7
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                CreateFileTask.this.onFailed("nextSendTask", baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                CreateFileTask.this.f();
            }
        });
    }

    public void onFailed(String str, int i3, String str2) {
        if (this.isRunning) {
            JL_Log.w(this.tag, "onFailed", CommonUtil.formatString("%s : code = %d, %s.", str, Integer.valueOf(i3), str2));
            release();
            callbackError(i3, str2);
        }
    }

    public final long a(long j2) {
        return d() - j2;
    }

    public final BaseError a(int i3, int i6) {
        int i7;
        if (i3 == 1) {
            i7 = ErrorCode.SUB_ERR_WRITE_DATA;
        } else if (i3 == 2) {
            i7 = ErrorCode.SUB_ERR_DATA_OVER_LIMIT;
        } else if (i3 != 3) {
            i7 = i3 != 4 ? 12303 : ErrorCode.SUB_ERR_INSUFFICIENT_SPACE;
        } else {
            i7 = ErrorCode.SUB_ERR_CRC_CHECK;
        }
        return i7 == 12303 ? BaseError.buildResponseBadResult(i6, i3) : new BaseError(i7);
    }

    public final void a(final int i3, final int i6, final int i7) {
        final int i8 = this.f5574a.f5587d;
        if (this.isRunning && i8 > 0 && this.executor != null) {
            long jA = a(this.f5574a.f5592j);
            if (this.f5574a.f5593k == i6) {
                JL_Log.w(this.tag, "onDataPush", CommonUtil.formatString("Received same packet.Skip! offset : %s, buffer size : %s, take time = %d", CommonUtil.formatInt(i6), CommonUtil.formatInt(i7), Long.valueOf(jA)));
                return;
            }
            removeTimeoutTask(4386);
            if (i6 > 512) {
                int i9 = this.f5574a.f5589g;
                float f = i9 == 0 ? 0.0f : (i6 * 100.0f) / i9;
                callbackProgress((int) (f <= 100.0f ? f : 100.0f));
            }
            try {
                try {
                    this.executor.execute(new Runnable() { // from class: com.jieli.bluetooth.impl.rcsp.task.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f5623a.a(i6, i7, i8, i3);
                        }
                    });
                } catch (Exception e7) {
                    e = e7;
                    onFailed("onDataPush", 20482, "Exception = " + e.getMessage());
                }
            } catch (Exception e8) {
                e = e8;
            }
        } else {
            JL_Log.w(this.tag, "onDataPush", CommonUtil.formatString("isRunning = %s, mtu = %d, executor = %s.", Boolean.valueOf(this.isRunning), Integer.valueOf(i8), this.executor));
        }
    }

    public final void c() {
        ExecutorService executorService;
        if (!this.isRunning || (executorService = this.executor) == null) {
            return;
        }
        try {
            executorService.execute(new a0.a(11, this));
        } catch (Exception e7) {
            onFailed("countFileCrc", 20482, "IO Exception : " + e7.getMessage());
        }
    }

    public final /* synthetic */ void a(int i3, int i6, int i7, int i8) {
        byte[] bArr;
        try {
            CacheVar cacheVar = this.f5574a;
            long j2 = i3;
            cacheVar.f5593k = j2;
            cacheVar.f5592j = d();
            this.f5574a.f5584a.seek(j2);
            int iMin = Math.min(i6, this.f5574a.f5589g - i3);
            byte[] bArr2 = new byte[iMin];
            int i9 = this.f5574a.f5584a.read(bArr2);
            if (i9 == -1) {
                onFailed("onDataPush", 20482, CommonUtil.formatString("Read data error. offset = %d, packetSize = %d, read size = %d.", Integer.valueOf(i3), Integer.valueOf(iMin), Integer.valueOf(i9)));
                return;
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, 0, i9);
            int i10 = 0;
            int i11 = 0;
            while (i10 < i9) {
                int iMin2 = Math.min(i7, i9 - i10);
                int i12 = i10 + iMin2;
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArrCopyOfRange, i10, i12);
                if (this.param.isSdkSupportCrc() && this.f5574a.f5585b) {
                    bArr = new byte[iMin2 + 3];
                    short sCRC16 = CryptoUtil.CRC16(bArrCopyOfRange2, (short) 0);
                    bArr[1] = (byte) ((sCRC16 >> 8) & 255);
                    bArr[2] = (byte) (sCRC16 & 255);
                    System.arraycopy(bArrCopyOfRange2, 0, bArr, 3, iMin2);
                } else {
                    bArr = new byte[iMin2 + 1];
                    System.arraycopy(bArrCopyOfRange2, 0, bArr, 1, iMin2);
                }
                bArr[0] = CHexConver.intToByte(i11);
                this.f5574a.f5590h.add(new SendData(i8, bArr));
                i11++;
                i10 = i12;
            }
            if (this.f5574a.f5591i) {
                return;
            }
            f();
        } catch (IOException e7) {
            onFailed("onDataPush", 20482, "IO Exception = " + e7.getMessage());
        }
    }

    public final void a(LargeFileTransferGetNameCmd largeFileTransferGetNameCmd) {
        if (!this.isRunning || largeFileTransferGetNameCmd == null) {
            return;
        }
        startTimeoutTask(4386, TaskBase.TIMEOUT);
        largeFileTransferGetNameCmd.setParam(new LargeFileTransferGetNameCmd.Param(this.param.getFile().getName(), this.f5574a.f).setOtherEncode(this.param.isOtherEncode()).setEncodeType(this.param.getEncodeType()));
        largeFileTransferGetNameCmd.setStatus(this.f5574a.f >= this.param.getMaxRenameNum() ? 1 : 0);
        this.rcspOp.sendCommandResponse(getDevice(), largeFileTransferGetNameCmd, null);
        if (this.param.getStorage().isFlash()) {
            return;
        }
        if (this.f5574a.f >= this.param.getMaxRenameNum()) {
            onFailed("onGetName", ErrorCode.SUB_ERR_RENAME_FILE);
        } else {
            this.f5574a.f++;
        }
    }

    public final void a(String str, int i3) {
        if (this.isRunning) {
            this.rcspOp.sendRcspCommand(getDevice(), ExternalFlashIOCtrlCmd.buildCreateFileStartCmd(i3, str), new BooleanFlashOpCallback("startCreateFlashFile", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.task.CreateFileTask.2
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    CreateFileTask.this.onFailed("startCreateFlashFile", baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                    CreateFileTask.this.f5574a.f5594l = true;
                    CreateFileTask.this.i();
                }
            }));
        }
    }

    public final void a(byte[] bArr, int i3, short s4) {
        long jD = d();
        CacheVar cacheVar = this.f5574a;
        cacheVar.f5588e = jD;
        cacheVar.f5592j = jD;
        this.rcspOp.sendRcspCommand(getDevice(), new StartLargeFileTransferCmd(new StartLargeFileTransferParam(bArr, i3, s4)), new RcspCommandCallback() { // from class: com.jieli.bluetooth.impl.rcsp.task.CreateFileTask.6
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                BaseError baseErrorBuildResponseBadStatus;
                StartLargeFileTransferResponse startLargeFileTransferResponse = (StartLargeFileTransferResponse) ((StartLargeFileTransferCmd) commandBase).getResponse();
                if (startLargeFileTransferResponse == null) {
                    onErrCode(bluetoothDevice, new BaseError(12292).setOpCode(commandBase.getId()).setSn(commandBase.getOpCodeSn()));
                    return;
                }
                if (commandBase.getStatus() == 0) {
                    short transferMtu = startLargeFileTransferResponse.getTransferMtu();
                    if (transferMtu <= 0) {
                        onErrCode(bluetoothDevice, new BaseError(12292, n.e(transferMtu, "Device mtu is error. transfer mtu = ")).setOpCode(commandBase.getId()).setSn(commandBase.getOpCodeSn()));
                        return;
                    } else {
                        CreateFileTask.this.f5574a.f5587d = transferMtu;
                        CreateFileTask.this.startTimeoutTask(4386, TaskBase.TIMEOUT);
                        return;
                    }
                }
                short transferMtu2 = startLargeFileTransferResponse.getTransferMtu();
                if (transferMtu2 != 0) {
                    baseErrorBuildResponseBadStatus = CreateFileTask.this.a(transferMtu2, commandBase.getId());
                    baseErrorBuildResponseBadStatus.setSn(commandBase.getOpCodeSn());
                } else {
                    baseErrorBuildResponseBadStatus = BaseError.buildResponseBadStatus(commandBase.getStatus(), commandBase.getId(), commandBase.getOpCodeSn());
                }
                onErrCode(bluetoothDevice, baseErrorBuildResponseBadStatus);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                CreateFileTask.this.onFailed("startBigFileTransfer", baseError.getSubCode(), baseError.getMessage());
            }
        });
    }

    public final void a(int i3, byte[] bArr, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        DataParam dataParam = new DataParam(bArr);
        dataParam.setXmOpCode(i3);
        this.rcspOp.sendRcspCommand(getDevice(), new DataCmd(dataParam), new BooleanRcspActionCallback("sendData", onRcspActionCallback));
    }
}
