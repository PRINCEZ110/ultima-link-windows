package com.jieli.bluetooth.impl.rcsp.task;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bluetrum.devicemanager.g;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.data.DataCmd;
import com.jieli.bluetooth.bean.command.file_op.ReadFileFromDeviceCmd;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.file.op.ReadFileByClusterParam;
import com.jieli.bluetooth.bean.file.op.ReadFileByNameParam;
import com.jieli.bluetooth.bean.file.op.ReadFileByNameParam2;
import com.jieli.bluetooth.bean.file.op.ReadFileParam;
import com.jieli.bluetooth.bean.parameter.DataParam;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.CryptoUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ReadFileTask extends TaskBase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f5603e = 0;
    public static final int f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f5604g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f5605h = 8705;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f5606i = 8706;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HandlerThread f5607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f5608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler.Callback f5609c;
    protected final CacheVar cacheVar;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnRcspCallback f5610d;
    protected final ReadFileParam param;
    protected byte[] readData;
    protected int readDataSize;

    public static class CacheVar {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public OutputStream f5617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public short f5619c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5620d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public short f5621e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f5622g;

        public CacheVar() {
            this.f5618b = 0;
            this.f5619c = (short) 0;
            this.f5620d = 0;
            this.f5621e = (short) 0;
            this.f = 0;
            this.f5622g = false;
        }

        public void a() {
            OutputStream outputStream = this.f5617a;
            if (outputStream == null) {
                return;
            }
            try {
                outputStream.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            } finally {
                this.f5617a = null;
            }
        }

        public void b() {
            a();
            this.f5618b = 0;
            this.f5619c = (short) 0;
            this.f5620d = 0;
            this.f5621e = (short) 0;
            this.f = 0;
            this.f5622g = false;
        }
    }

    public ReadFileTask(RcspOpImpl rcspOpImpl, ReadFileParam readFileParam, OnTaskStateListener onTaskStateListener) {
        super(rcspOpImpl, onTaskStateListener);
        this.cacheVar = new CacheVar();
        this.readData = new byte[0];
        this.readDataSize = 0;
        this.f5609c = new g(2, this);
        this.f5610d = new OnRcspCallback() { // from class: com.jieli.bluetooth.impl.rcsp.task.ReadFileTask.4
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
                if (ReadFileTask.this.isRunning && BluetoothUtil.deviceEquals(ReadFileTask.this.getDevice(), bluetoothDevice) && i3 != 1) {
                    ReadFileTask.this.onFailed("onConnection", 8198);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (ReadFileTask.this.isRunning && BluetoothUtil.deviceEquals(ReadFileTask.this.getDevice(), bluetoothDevice) && commandBase != null && commandBase.getId() == 36) {
                    ReadFileFromDeviceCmd readFileFromDeviceCmd = (ReadFileFromDeviceCmd) commandBase;
                    ReadFileFromDeviceCmd.Param param = (ReadFileFromDeviceCmd.Param) readFileFromDeviceCmd.getParam();
                    if (param == null) {
                        return;
                    }
                    byte b3 = param.op;
                    if (b3 == -128) {
                        ReadFileFromDeviceCmd.StopParam stopParam = (ReadFileFromDeviceCmd.StopParam) param;
                        if (ReadFileTask.this.f5608b == null || !ReadFileTask.this.f5608b.sendMessage(ReadFileTask.this.f5608b.obtainMessage(ReadFileTask.f5606i, stopParam.ret, 0))) {
                            ReadFileTask.this.onFailed("OP_STOP", ErrorCode.SUB_ERR_MISSING_DATA);
                        }
                    } else if (b3 == -127) {
                        ReadFileTask.this.c(((ReadFileFromDeviceCmd.CancelParam) param).reason);
                    }
                    readFileFromDeviceCmd.setParam(null);
                    readFileFromDeviceCmd.setStatus(0);
                    ReadFileTask.this.rcspOp.sendCommandResponse(bluetoothDevice, readFileFromDeviceCmd, null);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                DataParam param;
                byte[] data;
                if (!ReadFileTask.this.isRunning || !BluetoothUtil.deviceEquals(ReadFileTask.this.getDevice(), bluetoothDevice) || commandBase == null || commandBase.getId() != 1 || (param = ((DataCmd) commandBase).getParam()) == null || (data = param.getData()) == null || data.length == 0) {
                    return;
                }
                if (ReadFileTask.this.f5608b == null || !ReadFileTask.this.f5608b.sendMessage(ReadFileTask.this.f5608b.obtainMessage(ReadFileTask.f5606i, data))) {
                    ReadFileTask.this.onFailed("onDeviceData", ErrorCode.SUB_ERR_MISSING_DATA);
                }
            }
        };
        this.param = readFileParam;
    }

    private void c() {
        this.cacheVar.b();
        this.rcspOp.registerOnRcspCallback(this.f5610d);
        setFileWorkState(getDevice(), true);
        HandlerThread handlerThread = new HandlerThread("ReadFileThread");
        this.f5607a = handlerThread;
        handlerThread.start();
        this.f5608b = new Handler(this.f5607a.getLooper(), this.f5609c);
        callbackStart();
    }

    private void d(int i3) {
        if (this.isRunning) {
            if (i3 != 0) {
                onFailed("onStop", ErrorCode.SUB_ERR_RESPONSE_BAD_RESULT, CommonUtil.formatString("Device reply a bad result. result : %d.", Integer.valueOf(i3)));
                return;
            }
            OutputStream outputStream = this.cacheVar.f5617a;
            if (outputStream instanceof ByteArrayOutputStream) {
                byte[] byteArray = ((ByteArrayOutputStream) outputStream).toByteArray();
                this.readData = byteArray;
                this.readDataSize = byteArray.length;
            }
            int i6 = this.readDataSize;
            int i7 = this.cacheVar.f5618b;
            if (i6 != i7) {
                onFailed("onStop", ErrorCode.SUB_ERR_MISSING_DATA, CommonUtil.formatString("Data loss. Firmware return data size[%d], Actual received data size[%d].", Integer.valueOf(i7), Integer.valueOf(this.readDataSize)));
                return;
            }
            a(false);
            callbackProgress(100);
            callbackStop();
        }
    }

    public final void b(final int i3, final String str) {
        if (isRun() && this.cacheVar.f5622g) {
            JL_Log.d(this.tag, "cancelBigFileTransfer", "cancel task : " + i3 + ", " + str);
            this.cacheVar.f5622g = true;
            this.rcspOp.sendRcspCommand(getDevice(), new ReadFileFromDeviceCmd(new ReadFileFromDeviceCmd.CancelParam(CHexConver.intToByte(i3))), new BooleanRcspActionCallback("cancelBigFileTransfer", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.task.ReadFileTask.3
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    ReadFileTask.this.onFailed("cancelBigFileTransfer", baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                    int i6 = i3;
                    if (i6 != 0) {
                        ReadFileTask.this.onFailed("cancelBigFileTransfer", i6, str);
                    } else {
                        ReadFileTask.this.c(0);
                    }
                }
            }));
        }
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public int cancel(int i3) {
        if (!this.isRunning) {
            return 0;
        }
        b(0, "User cancels task.");
        return 0;
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public BluetoothDevice getDevice() {
        return this.param.getDevice();
    }

    public byte[] getReadData() {
        return this.readData;
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public boolean handleTaskMessage(Message message) {
        if (message.what == 4386) {
            onFailed("MSG_WAITING_FOR_DATA_TIMEOUT", 12304, "Waiting for data to time out.");
        }
        return super.handleTaskMessage(message);
    }

    public void onFailed(String str, int i3) {
        onFailed(str, i3, ErrorCode.code2Msg(i3));
    }

    public void release() {
        a(true);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.task.TaskBase
    public int start() {
        int iCheckDeviceIsReady = checkDeviceIsReady();
        if (iCheckDeviceIsReady != 0) {
            return iCheckDeviceIsReady;
        }
        c();
        try {
            if (ReadFileParam.BYTE_ARRAY_STREAM.equals(this.param.getOutput())) {
                this.cacheVar.f5617a = new ByteArrayOutputStream();
            } else {
                this.cacheVar.f5617a = new FileOutputStream(this.param.getOutput());
            }
            d();
            return 0;
        } catch (FileNotFoundException e7) {
            e7.printStackTrace();
            onFailed("start", 4097, "File not found. file path : " + this.param.getOutput());
            return 4097;
        }
    }

    public void onFailed(String str, int i3, String str2) {
        if (this.isRunning) {
            JL_Log.w(this.tag, "onFailed", CommonUtil.formatString("%s : code = %d, %s.", str, Integer.valueOf(i3), str2));
            release();
            callbackError(i3, str2);
        }
    }

    public final /* synthetic */ boolean a(Message message) {
        if (message == null) {
            return false;
        }
        int i3 = message.what;
        if (i3 != 8705) {
            if (i3 != 8706) {
                return true;
            }
            d(message.arg1);
            return true;
        }
        Object obj = message.obj;
        if (!(obj instanceof byte[])) {
            return true;
        }
        a((byte[]) obj);
        return true;
    }

    public final void a(boolean z4) {
        this.cacheVar.b();
        if (z4) {
            this.readData = new byte[0];
            this.readDataSize = 0;
        }
        this.f5608b.removeCallbacksAndMessages(null);
        HandlerThread handlerThread = this.f5607a;
        if (handlerThread != null && !handlerThread.isInterrupted()) {
            this.f5607a.quit();
        }
        this.f5607a = null;
        setFileWorkState(getDevice(), false);
    }

    public final void c(int i3) {
        release();
        callbackCancel(i3);
    }

    public final void d() {
        ReadFileFromDeviceCmd.Param startWithClusterParam;
        int way = this.param.getWay();
        if (way == 1) {
            ReadFileByClusterParam readFileByClusterParam = (ReadFileByClusterParam) this.param;
            startWithClusterParam = new ReadFileFromDeviceCmd.StartWithClusterParam(readFileByClusterParam.getDevHandle(), readFileByClusterParam.getOffset(), readFileByClusterParam.getOffset());
        } else if (way != 2) {
            ReadFileByNameParam readFileByNameParam = (ReadFileByNameParam) this.param;
            startWithClusterParam = new ReadFileFromDeviceCmd.StartWithNameParam(readFileByNameParam.getOffset(), readFileByNameParam.getFileName(), readFileByNameParam.isUnicode());
        } else {
            ReadFileByNameParam2 readFileByNameParam2 = (ReadFileByNameParam2) this.param;
            startWithClusterParam = new ReadFileFromDeviceCmd.StartWithDevAndNameParam(readFileByNameParam2.getDevHandle(), readFileByNameParam2.getOffset(), readFileByNameParam2.getFilename(), readFileByNameParam2.isUnicode());
        }
        this.rcspOp.sendRcspCommand(getDevice(), new ReadFileFromDeviceCmd(startWithClusterParam), new CustomRcspActionCallback("startReadFile", new OnRcspActionCallback<ReadFileFromDeviceCmd.StartResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.task.ReadFileTask.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                ReadFileTask.this.onFailed("startReadFile", baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice, ReadFileFromDeviceCmd.StartResponse startResponse) {
                if (startResponse == null) {
                    onError(bluetoothDevice, new BaseError(12292, ErrorCode.code2Msg(12292)));
                    return;
                }
                ReadFileTask readFileTask = ReadFileTask.this;
                CacheVar cacheVar = readFileTask.cacheVar;
                cacheVar.f5618b = startResponse.size;
                cacheVar.f5621e = (short) 0;
                readFileTask.startTimeoutTask(4386, TaskBase.TIMEOUT);
            }
        }, new IResponseParser<ReadFileFromDeviceCmd.StartResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.task.ReadFileTask.2
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public ReadFileFromDeviceCmd.StartResponse obtainResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase != null && commandBase.getStatus() == 0 && (commandBase.getResponse() instanceof ReadFileFromDeviceCmd.StartResponse)) {
                    return (ReadFileFromDeviceCmd.StartResponse) commandBase.getResponse();
                }
                return null;
            }
        }));
    }

    public final void a(byte[] bArr) {
        byte[] bArr2;
        ByteBuffer byteBuffer;
        if (!this.isRunning || this.cacheVar.f5617a == null || bArr == null || bArr.length < 4) {
            return;
        }
        removeTimeoutTask(4386);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        int i3 = byteBufferWrap.getInt();
        String str = this.tag;
        StringBuilder sbP = n.p(i3, "offset = ", ", lastOffset = ");
        sbP.append(this.cacheVar.f5620d);
        sbP.append(", data size = ");
        sbP.append(bArr.length);
        JL_Log.d(str, "onReceiveData", sbP.toString());
        CacheVar cacheVar = this.cacheVar;
        if (cacheVar.f5620d == 0) {
            cacheVar.f5620d = i3;
        }
        int i6 = cacheVar.f5620d;
        if (i6 != i3) {
            b(1, CommonUtil.formatString("Offset does not match. sdk count offset = %d, firmware return offset = %d.", Integer.valueOf(i6), Integer.valueOf(i3)));
            return;
        }
        int i7 = (int) (((i6 * 1.0f) / cacheVar.f5618b) * 100.0f);
        if (cacheVar.f != i7) {
            cacheVar.f = i7;
            callbackProgress(i7);
        }
        DeviceInfo deviceInfo = getDeviceInfo();
        if (deviceInfo != null && deviceInfo.getFileOpConfiguration().isSupportPackageCrc16()) {
            short s4 = byteBufferWrap.getShort();
            bArr2 = new byte[byteBufferWrap.remaining()];
            byteBuffer = byteBufferWrap.get(bArr2);
            CacheVar cacheVar2 = this.cacheVar;
            cacheVar2.f5621e = CryptoUtil.CRC16(bArr2, cacheVar2.f5621e);
            JL_Log.d(this.tag, "onReceiveData", CommonUtil.formatString("crc = %d, %x, lastCrc = %d, %x", Short.valueOf(s4), Short.valueOf(s4), Short.valueOf(this.cacheVar.f5621e), Short.valueOf(this.cacheVar.f5621e)));
            short s6 = this.cacheVar.f5621e;
            if (s4 != s6) {
                b(2, CommonUtil.formatString("CRC error. data crc = %x, firmware return crc = %x", Short.valueOf(s6), Short.valueOf(s4)));
                return;
            }
        } else {
            bArr2 = new byte[byteBufferWrap.remaining()];
            byteBuffer = byteBufferWrap.get(bArr2);
        }
        try {
            this.cacheVar.f5617a.write(bArr2);
            this.cacheVar.f = i3 + bArr2.length;
            JL_Log.d(this.tag, "onReceiveData", "buf size = " + bArr2.length + ", lastOffset = " + this.cacheVar.f);
            startTimeoutTask(4386, TaskBase.TIMEOUT);
            byteBuffer.rewind();
        } catch (IOException e7) {
            e7.printStackTrace();
            b(1, "IO exception : " + e7.getMessage());
        }
    }
}
