package com.jieli.bluetooth.impl.rcsp.record;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.data.DataCmd;
import com.jieli.bluetooth.bean.command.speech.StartSpeechCmd;
import com.jieli.bluetooth.bean.command.speech.StopSpeechCmd;
import com.jieli.bluetooth.bean.parameter.DataParam;
import com.jieli.bluetooth.bean.parameter.StartSpeechParam;
import com.jieli.bluetooth.bean.parameter.StopSpeechParam;
import com.jieli.bluetooth.bean.record.RecordParam;
import com.jieli.bluetooth.bean.record.RecordState;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.rcsp.BaseFunction;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.record.IRecordOp;
import com.jieli.bluetooth.interfaces.rcsp.record.OnRecordStateCallback;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class RecordOpImpl extends BaseFunction implements IRecordOp {
    public static volatile RecordOpImpl f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CallbackManager f5553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecordState f5554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ByteArrayOutputStream f5555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BluetoothDevice f5556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OnRcspCallback f5557e;

    public static class CallbackManager extends CbBasicHelper<OnRecordStateCallback> implements OnRecordStateCallback {
        public CallbackManager(Handler handler) {
            super(handler);
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.record.OnRecordStateCallback
        public void onStateChange(final BluetoothDevice bluetoothDevice, final RecordState recordState) {
            postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.impl.rcsp.record.a
                @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
                public final void onCallback(Object obj) {
                    ((OnRecordStateCallback) obj).onStateChange(bluetoothDevice, recordState);
                }
            });
        }
    }

    public RecordOpImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
        this.f5555c = new ByteArrayOutputStream();
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.bluetooth.impl.rcsp.record.RecordOpImpl.3
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
                if (RecordOpImpl.this.isRecording(bluetoothDevice) && BluetoothUtil.deviceEquals(RecordOpImpl.this.f5556d, bluetoothDevice) && i3 != 1) {
                    RecordOpImpl.this.a(bluetoothDevice, 8198, ErrorCode.code2Msg(8198));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase == null) {
                    return;
                }
                boolean zIsRecording = RecordOpImpl.this.isRecording(bluetoothDevice);
                int id = commandBase.getId();
                if (id == 4) {
                    if (zIsRecording) {
                        return;
                    }
                    StartSpeechCmd startSpeechCmd = (StartSpeechCmd) commandBase;
                    StartSpeechParam startSpeechParam = (StartSpeechParam) startSpeechCmd.getParam();
                    if (startSpeechParam == null) {
                        return;
                    }
                    RecordOpImpl.this.a(bluetoothDevice, new RecordParam(startSpeechParam.getType(), startSpeechParam.getFreq(), startSpeechParam.getWay()));
                    startSpeechCmd.setParam(null);
                    startSpeechCmd.setStatus(0);
                    ((BaseFunction) RecordOpImpl.this).rcspOp.sendRcspResponse(bluetoothDevice, startSpeechCmd);
                    return;
                }
                if (id == 5 && zIsRecording && BluetoothUtil.deviceEquals(RecordOpImpl.this.f5556d, bluetoothDevice)) {
                    StopSpeechCmd stopSpeechCmd = (StopSpeechCmd) commandBase;
                    StopSpeechParam stopSpeechParam = (StopSpeechParam) stopSpeechCmd.getParam();
                    if (stopSpeechParam == null) {
                        return;
                    }
                    RecordOpImpl.this.a(bluetoothDevice, stopSpeechParam.getReason());
                    stopSpeechCmd.setParam(null);
                    stopSpeechCmd.setStatus(0);
                    ((BaseFunction) RecordOpImpl.this).rcspOp.sendRcspResponse(bluetoothDevice, stopSpeechCmd);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                DataParam param;
                byte[] data;
                if (commandBase == null || commandBase.getId() != 1 || !RecordOpImpl.this.isRecording(bluetoothDevice) || !BluetoothUtil.deviceEquals(RecordOpImpl.this.f5556d, bluetoothDevice) || !(commandBase instanceof DataCmd) || (param = ((DataCmd) commandBase).getParam()) == null || (data = param.getData()) == null || data.length == 0) {
                    return;
                }
                RecordOpImpl.this.a(bluetoothDevice, data);
            }
        };
        this.f5557e = onRcspCallback;
        this.f5554b = new RecordState();
        this.f5553a = new CallbackManager(this.uiHandler);
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
    }

    public static RecordOpImpl getInstance(RcspOpImpl rcspOpImpl) {
        if (f == null) {
            synchronized (RecordOpImpl.class) {
                try {
                    if (f == null) {
                        f = new RecordOpImpl(rcspOpImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.record.IRecordOp
    public void addOnRecordStateCallback(OnRecordStateCallback onRecordStateCallback) {
        this.f5553a.addCallback(onRecordStateCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BaseFunction, com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice, com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void destroy() {
        super.destroy();
        if (isRecording(this.f5556d)) {
            stopRecord(this.f5556d, 0, null);
        }
        this.f5554b.reset();
        this.f5555c.reset();
        this.f5556d = null;
        this.rcspOp.unregisterOnRcspCallback(this.f5557e);
        this.f5553a.release();
        f = null;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.record.IRecordOp
    public boolean isRecording(BluetoothDevice bluetoothDevice) {
        return this.f5554b.getState() != 0 || isFlowRunning(bluetoothDevice, 3);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.record.IRecordOp
    public void removeOnRecordStateCallback(OnRecordStateCallback onRecordStateCallback) {
        this.f5553a.removeCallback(onRecordStateCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.record.IRecordOp
    public void startRecord(BluetoothDevice bluetoothDevice, RecordParam recordParam, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (bluetoothDevice == null || recordParam == null) {
            CommonUtil.callbackErrorEvent(this.tag, "startRecord", onRcspActionCallback, bluetoothDevice, new BaseError(4097, "RecordParam can not be null."));
        } else if (isRecording(bluetoothDevice)) {
            CommonUtil.callbackErrorEvent(this.tag, "startRecord", onRcspActionCallback, bluetoothDevice, new BaseError(12305, "It is Recording!"));
        } else {
            a(bluetoothDevice, recordParam);
            this.rcspOp.sendRcspCommand(bluetoothDevice, new StartSpeechCmd(new StartSpeechParam(CHexConver.intToByte(recordParam.getVoiceType()), CHexConver.intToByte(recordParam.getSampleRate()), CHexConver.intToByte(recordParam.getVadWay()))), new BooleanRcspActionCallback("startRecord", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.record.RecordOpImpl.1
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                    if (onRcspActionCallback2 != null) {
                        onRcspActionCallback2.onError(bluetoothDevice2, baseError);
                    }
                    RecordOpImpl.this.a(bluetoothDevice2, baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice2, Boolean bool) {
                    OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                    if (onRcspActionCallback2 != null) {
                        onRcspActionCallback2.onSuccess(bluetoothDevice2, bool);
                    }
                }
            }));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.record.IRecordOp
    public void stopRecord(BluetoothDevice bluetoothDevice, final int i3, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (bluetoothDevice == null) {
            n.s(4097, this.tag, "stopRecord", onRcspActionCallback, null);
            return;
        }
        if (!isRecording(bluetoothDevice)) {
            CommonUtil.callbackErrorEvent(this.tag, "stopRecord", onRcspActionCallback, bluetoothDevice, new BaseError(4113, "Not Recording."));
            return;
        }
        StopSpeechParam stopSpeechParam = new StopSpeechParam();
        stopSpeechParam.setReason(CHexConver.intToByte(i3));
        JL_Log.d(this.tag, "stopRecord", "device : " + bluetoothDevice + ", reason : " + i3);
        this.rcspOp.sendRcspCommand(bluetoothDevice, new StopSpeechCmd(stopSpeechParam), new BooleanRcspActionCallback("stopRecord", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.record.RecordOpImpl.2
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onError(bluetoothDevice2, baseError);
                }
                RecordOpImpl.this.a(bluetoothDevice2, baseError.getSubCode(), baseError.getMessage());
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, Boolean bool) {
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, bool);
                }
                RecordOpImpl.this.a(bluetoothDevice2, i3);
            }
        }));
    }

    public final void a(BluetoothDevice bluetoothDevice, RecordState recordState) {
        JL_Log.d(this.tag, "cbRecordState", "device : " + bluetoothDevice + ", " + recordState);
        this.f5553a.onStateChange(bluetoothDevice, recordState);
    }

    public final void a(BluetoothDevice bluetoothDevice, RecordParam recordParam) {
        if (isRecording(bluetoothDevice)) {
            JL_Log.w(this.tag, "cbRecordStart", "Recording. state = " + this.f5554b.getState());
            return;
        }
        this.f5556d = bluetoothDevice;
        this.f5554b.setState(1).setRecordParam(recordParam).setVoiceDataBlock(new byte[0]).setVoiceData(new byte[0]);
        this.f5555c.reset();
        setWorkState(bluetoothDevice, 3, true);
        a(bluetoothDevice, this.f5554b);
    }

    public final void a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (bArr.length != 0 && isRecording(bluetoothDevice)) {
            try {
                this.f5555c.write(bArr);
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            this.f5554b.setState(2).setVoiceDataBlock(bArr);
            a(bluetoothDevice, this.f5554b);
            return;
        }
        JL_Log.w(this.tag, "cbRecordWorking", "Not Recording. state = " + this.f5554b.getState());
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3) {
        if (!isRecording(bluetoothDevice)) {
            JL_Log.w(this.tag, "cbRecordStop", "Not Recording. reason = " + i3);
            return;
        }
        this.f5554b.setState(0).setVoiceDataBlock(new byte[0]).setReason(i3).setVoiceData(this.f5555c.toByteArray());
        setWorkState(bluetoothDevice, 3, false);
        this.f5555c.reset();
        this.f5556d = null;
        a(bluetoothDevice, this.f5554b);
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, String str) {
        if (!isRecording(bluetoothDevice)) {
            JL_Log.w(this.tag, "cbRecordError", "Not Recording. code = " + i3 + ", explain = " + str);
            return;
        }
        this.f5554b.setState(0).setVoiceDataBlock(new byte[0]).setVoiceData(new byte[0]).setReason(i3).setMessage(CommonUtil.formatString("Code: %d, %s", Integer.valueOf(i3), str));
        setWorkState(bluetoothDevice, 3, false);
        this.f5555c.reset();
        this.f5556d = null;
        a(bluetoothDevice, this.f5554b);
    }
}
