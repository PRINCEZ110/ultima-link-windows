package com.jieli.bluetooth.impl.rcsp.translation;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Message;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.configuration.GetDevConfigureCmd;
import com.jieli.bluetooth.bean.command.translation.TranslationModeCmd;
import com.jieli.bluetooth.bean.configuration.DeviceConfiguration;
import com.jieli.bluetooth.bean.configuration.DongleConfiguration;
import com.jieli.bluetooth.bean.configuration.SoundBoxConfiguration;
import com.jieli.bluetooth.bean.configuration.TwsHeadsetConfiguration;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.record.RecordParam;
import com.jieli.bluetooth.bean.record.RecordState;
import com.jieli.bluetooth.bean.translation.AudioData;
import com.jieli.bluetooth.bean.translation.CacheBufInfo;
import com.jieli.bluetooth.bean.translation.TranslationMode;
import com.jieli.bluetooth.bean.translation.TranslationResult;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.constant.JLChipFlag;
import com.jieli.bluetooth.impl.rcsp.BaseFunction;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.impl.rcsp.record.RecordOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.record.OnRecordStateCallback;
import com.jieli.bluetooth.interfaces.rcsp.translation.AITranslationCallback;
import com.jieli.bluetooth.interfaces.rcsp.translation.IAITranslationApi;
import com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp;
import com.jieli.bluetooth.interfaces.rcsp.translation.TranslationCallback;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CommandBuilder;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.CryptoUtil;
import com.jieli.bluetooth.utils.JL_Log;
import com.yscoco.lib.util.LicenseUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class TranslationImpl extends BaseFunction implements ITranslationOp {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f5667k = 20000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f5668l = 26183;
    public static final int m = 26184;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f5669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IAITranslationApi f5670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CallbackManager f5671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RecordOpImpl f5672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TranslationParam f5673e;
    public final ByteArrayOutputStream f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArrayList<AudioData> f5674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final PushDataWrapper f5675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final OnRecordStateCallback f5676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final OnRcspCallback f5677j;

    /* JADX INFO: renamed from: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl$14, reason: invalid class name */
    public class AnonymousClass14 extends OnRcspCallback {
        public AnonymousClass14() {
        }

        public final /* synthetic */ void a(BluetoothDevice bluetoothDevice, TranslationMode translationMode) {
            TranslationImpl.this.a(bluetoothDevice, translationMode);
        }

        public final /* synthetic */ void b(BluetoothDevice bluetoothDevice, TranslationMode translationMode) {
            TranslationImpl.this.a(bluetoothDevice, translationMode);
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
        public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
            TranslationParam translationParam;
            JL_Log.d(((BaseFunction) TranslationImpl.this).tag, "onConnectStateChange", "device : " + bluetoothDevice + ", " + BluetoothUtil.printConnectionState(i3));
            if (i3 == 1 || (translationParam = TranslationImpl.this.f5673e) == null || !translationParam.isSameDevice(bluetoothDevice)) {
                return;
            }
            JL_Log.i(((BaseFunction) TranslationImpl.this).tag, "onConnectStateChange", "It is translating. callbackError --> " + translationParam);
            TranslationImpl.this.a(bluetoothDevice, 8198, ErrorCode.code2Msg(8198));
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
        public void onRcspCommand(final BluetoothDevice bluetoothDevice, CommandBase commandBase) {
            TranslationModeCmd translationModeCmd;
            TranslationModeCmd.Param param;
            CacheBufInfo cacheBufInfo;
            if (bluetoothDevice == null || commandBase == null || commandBase.getId() != 52 || (param = (translationModeCmd = (TranslationModeCmd) commandBase).getParam()) == null) {
                return;
            }
            int op = param.getOp();
            final int i3 = 1;
            if (op == 0) {
                translationModeCmd.setStatus(1);
                translationModeCmd.setParam(null);
                ((BaseFunction) TranslationImpl.this).rcspOp.sendRcspResponse(bluetoothDevice, translationModeCmd);
                return;
            }
            final int i6 = 0;
            if (op == 1) {
                translationModeCmd.setStatus(0);
                translationModeCmd.setParam(new TranslationModeCmd.Param(1, new byte[]{0}));
                ((BaseFunction) TranslationImpl.this).rcspOp.sendRcspResponse(bluetoothDevice, translationModeCmd);
                final TranslationMode mode = ((TranslationModeCmd.SetModeParam) param).getMode();
                if (mode == null) {
                    return;
                }
                TranslationImpl.this.runInMainThread(new Runnable(this) { // from class: com.jieli.bluetooth.impl.rcsp.translation.b

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ TranslationImpl.AnonymousClass14 f5707b;

                    {
                        this.f5707b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i3) {
                            case 0:
                                this.f5707b.b(bluetoothDevice, mode);
                                break;
                            default:
                                this.f5707b.a(bluetoothDevice, mode);
                                break;
                        }
                    }
                });
                return;
            }
            if (op == 2) {
                final TranslationMode mode2 = ((TranslationModeCmd.NotifyModeParam) param).getMode();
                if (mode2 == null) {
                    return;
                }
                TranslationImpl.this.runInMainThread(new Runnable(this) { // from class: com.jieli.bluetooth.impl.rcsp.translation.b

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ TranslationImpl.AnonymousClass14 f5707b;

                    {
                        this.f5707b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                this.f5707b.b(bluetoothDevice, mode2);
                                break;
                            default:
                                this.f5707b.a(bluetoothDevice, mode2);
                                break;
                        }
                    }
                });
                return;
            }
            if (op == 3) {
                AudioData audioData = ((TranslationModeCmd.PushAudioDataParam) param).getAudioData();
                if (audioData == null) {
                    return;
                }
                TranslationImpl.this.a(bluetoothDevice, audioData);
                return;
            }
            if (op == 5 && (cacheBufInfo = ((TranslationModeCmd.NotifyCacheInfoParam) param).getCacheBufInfo()) != null) {
                JL_Log.d(((BaseFunction) TranslationImpl.this).tag, "handleCacheBufInfo by device", cacheBufInfo.toString());
                TranslationImpl.this.a(bluetoothDevice, cacheBufInfo);
            }
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
        public void onRcspInit(BluetoothDevice bluetoothDevice, int i3) {
        }
    }

    /* JADX INFO: renamed from: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl$2, reason: invalid class name */
    public class AnonymousClass2 implements OnRcspActionCallback<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TranslationMode f5687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TranslationCallback f5688b;

        public AnonymousClass2(TranslationMode translationMode, TranslationCallback translationCallback) {
            this.f5687a = translationMode;
            this.f5688b = translationCallback;
        }

        public final /* synthetic */ void a(Integer num, BluetoothDevice bluetoothDevice, TranslationMode translationMode) {
            if (num.intValue() == 0) {
                TranslationImpl.this.a(bluetoothDevice, translationMode);
            } else {
                onError(bluetoothDevice, BaseError.buildResponseBadResult(num.intValue(), 52));
            }
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
        public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
            if (baseError == null) {
                return;
            }
            TranslationImpl.this.f5673e = null;
            TranslationImpl.this.a(this.f5688b, bluetoothDevice, baseError.getSubCode(), baseError.getMessage());
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
        public void onSuccess(final BluetoothDevice bluetoothDevice, final Integer num) {
            TranslationImpl translationImpl = TranslationImpl.this;
            final TranslationMode translationMode = this.f5687a;
            translationImpl.runInMainThread(new Runnable() { // from class: com.jieli.bluetooth.impl.rcsp.translation.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5710a.a(num, bluetoothDevice, translationMode);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl$3, reason: invalid class name */
    public class AnonymousClass3 implements OnRcspActionCallback<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TranslationMode f5690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ OnRcspActionCallback f5691b;

        public AnonymousClass3(TranslationMode translationMode, OnRcspActionCallback onRcspActionCallback) {
            this.f5690a = translationMode;
            this.f5691b = onRcspActionCallback;
        }

        public final /* synthetic */ void a(Integer num, BluetoothDevice bluetoothDevice, TranslationMode translationMode, OnRcspActionCallback onRcspActionCallback) {
            if (num.intValue() != 0) {
                onError(bluetoothDevice, BaseError.buildResponseBadResult(num.intValue(), 52));
                return;
            }
            TranslationImpl.this.a(bluetoothDevice, translationMode);
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onSuccess(bluetoothDevice, num);
            }
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
        public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
            if (baseError == null) {
                return;
            }
            OnRcspActionCallback onRcspActionCallback = this.f5691b;
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onError(bluetoothDevice, baseError);
            }
            TranslationImpl.this.a(bluetoothDevice, baseError.getSubCode(), baseError.getMessage());
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
        public void onSuccess(final BluetoothDevice bluetoothDevice, final Integer num) {
            TranslationImpl translationImpl = TranslationImpl.this;
            final TranslationMode translationMode = this.f5690a;
            final OnRcspActionCallback onRcspActionCallback = this.f5691b;
            translationImpl.runInMainThread(new Runnable() { // from class: com.jieli.bluetooth.impl.rcsp.translation.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5714a.a(num, bluetoothDevice, translationMode, onRcspActionCallback);
                }
            });
        }
    }

    public static class CallbackManager extends CbBasicHelper<TranslationCallback> implements TranslationCallback {
        public CallbackManager(Handler handler) {
            super(handler);
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.translation.TranslationCallback
        public void onError(final BluetoothDevice bluetoothDevice, final int i3, final String str) {
            postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.impl.rcsp.translation.e
                @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
                public final void onCallback(Object obj) {
                    ((TranslationCallback) obj).onError(bluetoothDevice, i3, str);
                }
            });
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.translation.TranslationCallback
        public void onModeChange(BluetoothDevice bluetoothDevice, TranslationMode translationMode) {
            postCbEvent(new f(bluetoothDevice, translationMode, 1));
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.translation.TranslationCallback
        public void onReceiveAudioData(BluetoothDevice bluetoothDevice, AudioData audioData) {
            postCbEvent(new f(bluetoothDevice, audioData, 0));
        }
    }

    public TranslationImpl(RcspOpImpl rcspOpImpl, IAITranslationApi iAITranslationApi) {
        this(rcspOpImpl, iAITranslationApi, null);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public void addTranslationCallback(TranslationCallback translationCallback) {
        this.f5671c.addCallback(translationCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BaseFunction, com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice, com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void destroy() {
        super.destroy();
        if (isWorking()) {
            exitMode(null);
        }
        this.rcspOp.unregisterOnRcspCallback(this.f5677j);
        this.f5671c.release();
        d(getDevice());
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public void enterMode(TranslationMode translationMode, TranslationCallback translationCallback) {
        JL_Log.d(this.tag, "enterMode", translationMode.toString());
        BluetoothDevice device = getDevice();
        if (device == null) {
            a(translationCallback, (BluetoothDevice) null, 8198);
            return;
        }
        if (!isSupportTranslation()) {
            a(translationCallback, device, 4118);
            return;
        }
        if (c(device)) {
            a(translationCallback, device, 12305);
        } else if (translationMode.getMode() == 0) {
            a(translationCallback, device, 4097, "Mode can not be idle mode.");
        } else {
            this.f5673e = new TranslationParam(device, translationMode, translationCallback);
            a(device, translationMode, new AnonymousClass2(translationMode, translationCallback));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public void exitMode(OnRcspActionCallback<Integer> onRcspActionCallback) {
        a(getDevice(), onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public BluetoothDevice getDevice() {
        return this.f5669a;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public TranslationMode getTranslationMode() {
        return b(getDevice());
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BaseFunction
    public boolean handleUIMessage(Message message) {
        int i3 = message.what;
        if (i3 == 26183) {
            Object obj = message.obj;
            if (!(obj instanceof BluetoothDevice)) {
                return false;
            }
            a("MSG_WAIT_CACHE_BUF_INFO_TIMEOUT", (BluetoothDevice) obj, new BaseError(12304));
        } else if (i3 == 26184) {
            a(message.arg1);
        }
        return super.handleUIMessage(message);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public boolean isInit() {
        return isSupportTranslation();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public boolean isSupportCallTranslationWithStereo() {
        DeviceConfiguration deviceConfigurationB = b();
        if (deviceConfigurationB instanceof TwsHeadsetConfiguration) {
            return ((TwsHeadsetConfiguration) deviceConfigurationB).isSupportCallTranslationWithStereo();
        }
        if (deviceConfigurationB instanceof SoundBoxConfiguration) {
            return ((SoundBoxConfiguration) deviceConfigurationB).isSupportCallTranslationWithStereo();
        }
        if (deviceConfigurationB instanceof DongleConfiguration) {
            return ((DongleConfiguration) deviceConfigurationB).isSupportCallTranslationWithStereo();
        }
        return false;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public boolean isSupportTranslation() {
        DeviceConfiguration deviceConfigurationB = b();
        if (deviceConfigurationB instanceof TwsHeadsetConfiguration) {
            return ((TwsHeadsetConfiguration) deviceConfigurationB).isSupportTranslation();
        }
        if (deviceConfigurationB instanceof SoundBoxConfiguration) {
            return ((SoundBoxConfiguration) deviceConfigurationB).isSupportTranslation();
        }
        if (deviceConfigurationB instanceof DongleConfiguration) {
            return ((DongleConfiguration) deviceConfigurationB).isSupportTranslation();
        }
        return false;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public boolean isUseA2DPPlay() {
        DeviceConfiguration deviceConfigurationB = b();
        if (deviceConfigurationB instanceof TwsHeadsetConfiguration) {
            return ((TwsHeadsetConfiguration) deviceConfigurationB).isUseA2dpPlay();
        }
        if (deviceConfigurationB instanceof SoundBoxConfiguration) {
            return ((SoundBoxConfiguration) deviceConfigurationB).isUseA2dpPlay();
        }
        if (deviceConfigurationB instanceof DongleConfiguration) {
            return ((DongleConfiguration) deviceConfigurationB).isUseA2dpPlay();
        }
        return false;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public boolean isWorking() {
        return c(getDevice());
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public void removeTranslationCallback(TranslationCallback translationCallback) {
        this.f5671c.removeCallback(translationCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public void requestTranslationMode(OnRcspActionCallback<TranslationMode> onRcspActionCallback) {
        BluetoothDevice device = getDevice();
        if (device == null) {
            CommonUtil.callbackErrorEvent(this.tag, "requestTranslationMode", onRcspActionCallback, null, new BaseError(4097, "getDevice() return null."));
        } else if (isSupportTranslation()) {
            this.rcspOp.sendRcspCommand(device, TranslationModeCmd.buildReadModeCmd(), new CustomRcspActionCallback(this.tag, "requestTranslationMode", onRcspActionCallback, new IResponseParser<TranslationMode>() { // from class: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl.1
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    return 0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public TranslationMode obtainResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    if (commandBase == null || commandBase.getStatus() != 0 || !(commandBase instanceof TranslationModeCmd)) {
                        return null;
                    }
                    TranslationModeCmd.Response response = ((TranslationModeCmd) commandBase).getResponse();
                    if (!(response instanceof TranslationModeCmd.ReadModeResponse)) {
                        return null;
                    }
                    TranslationMode mode = ((TranslationModeCmd.ReadModeResponse) response).getMode();
                    TranslationImpl.this.b(bluetoothDevice, mode);
                    return mode;
                }
            }));
        } else {
            n.s(4118, this.tag, "requestTranslationMode", onRcspActionCallback, device);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.translation.ITranslationOp
    public void writeAudioData(AudioData audioData, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        BluetoothDevice device = getDevice();
        if (audioData == null) {
            CommonUtil.callbackErrorEvent(this.tag, "writeAudioData", onRcspActionCallback, device, new BaseError(4097, "getDevice() return null."));
            return;
        }
        if (!isSupportTranslation()) {
            n.s(4118, this.tag, "writeAudioData", onRcspActionCallback, device);
            return;
        }
        if (audioData.getAudioData().length == 0) {
            n.s(24578, this.tag, "writeAudioData", onRcspActionCallback, device);
            return;
        }
        if (this.f5675h.isSendAudioData()) {
            n.s(12305, this.tag, "writeAudioData", onRcspActionCallback, device);
            return;
        }
        this.f5675h.setAudioData(audioData).setCallback(onRcspActionCallback);
        if (BluetoothConstant.ENABLE_AUTO_SEND_DATA) {
            a(device);
        } else {
            f(device);
        }
    }

    public TranslationImpl(RcspOpImpl rcspOpImpl, IAITranslationApi iAITranslationApi, BluetoothDevice bluetoothDevice) {
        super(rcspOpImpl);
        this.f5675h = new PushDataWrapper();
        this.f5676i = new OnRecordStateCallback() { // from class: com.jieli.bluetooth.impl.rcsp.translation.a
            @Override // com.jieli.bluetooth.interfaces.rcsp.record.OnRecordStateCallback
            public final void onStateChange(BluetoothDevice bluetoothDevice2, RecordState recordState) {
                this.f5705a.a(bluetoothDevice2, recordState);
            }
        };
        AnonymousClass14 anonymousClass14 = new AnonymousClass14();
        this.f5677j = anonymousClass14;
        this.f5670b = iAITranslationApi;
        this.f5669a = bluetoothDevice == null ? rcspOpImpl.getConnectedDevice() : bluetoothDevice;
        this.f5671c = new CallbackManager(this.uiHandler);
        this.f = new ByteArrayOutputStream();
        this.f5674g = new CopyOnWriteArrayList<>();
        rcspOpImpl.registerOnRcspCallback(anonymousClass14);
    }

    public final void e(BluetoothDevice bluetoothDevice) {
        JL_Log.d(this.tag, "stopRecordTask", "device : " + bluetoothDevice + ", mRecordOp : " + this.f5672d);
        RecordOpImpl recordOpImpl = this.f5672d;
        if (recordOpImpl != null) {
            recordOpImpl.removeOnRecordStateCallback(this.f5676i);
            this.f5672d.destroy();
            this.f5672d = null;
        }
    }

    public final void f(BluetoothDevice bluetoothDevice) {
        if (this.f5675h.isSendAudioData() && c(bluetoothDevice)) {
            int offset = this.f5675h.getOffset();
            int dataLen = this.f5675h.getDataLen();
            OnRcspActionCallback<Boolean> callback = this.f5675h.getCallback();
            if (offset < dataLen) {
                a(bluetoothDevice, this.f5675h.getAudioData().getSource(), new OnRcspActionCallback<CacheBufInfo>() { // from class: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl.10
                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                        TranslationImpl.this.a("transferAudioData", bluetoothDevice2, baseError);
                    }

                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onSuccess(BluetoothDevice bluetoothDevice2, CacheBufInfo cacheBufInfo) {
                        TranslationImpl.this.a(bluetoothDevice2, cacheBufInfo);
                    }
                });
                return;
            }
            this.f5675h.reset();
            if (callback != null) {
                callback.onSuccess(bluetoothDevice, Boolean.TRUE);
            }
        }
    }

    public final boolean c(BluetoothDevice bluetoothDevice) {
        TranslationMode translationModeB = b(bluetoothDevice);
        return (translationModeB == null || translationModeB.getMode() == 0) ? false : true;
    }

    public final void d(BluetoothDevice bluetoothDevice) {
        JL_Log.d(this.tag, "processIdleMode", "device : " + bluetoothDevice);
        e(bluetoothDevice);
        d();
        c();
    }

    public final DeviceConfiguration b() {
        return this.rcspOp.getDeviceConfiguration(getDevice());
    }

    public final TranslationMode b(BluetoothDevice bluetoothDevice) {
        DeviceInfo deviceInfo = this.rcspOp.getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            return null;
        }
        return deviceInfo.getTranslationMode();
    }

    public final void c(final BluetoothDevice bluetoothDevice, TranslationMode translationMode) {
        IAITranslationApi iAITranslationApi = this.f5670b;
        if (iAITranslationApi == null) {
            JL_Log.i(this.tag, "processAiTranslationTask", "No IAITranslationApi. You need to handle it yourself.");
        } else {
            iAITranslationApi.startTranslating(translationMode, new AITranslationCallback() { // from class: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl.13
                @Override // com.jieli.bluetooth.interfaces.rcsp.translation.AITranslationCallback
                public void onStart() {
                    JL_Log.d(((BaseFunction) TranslationImpl.this).tag, "startTranslating", "onStart");
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.translation.AITranslationCallback
                public void onStop(int i3, String str) {
                    if (TranslationImpl.this.c(bluetoothDevice)) {
                        JL_Log.i(((BaseFunction) TranslationImpl.this).tag, "startTranslating", "onStop ---> reason : " + i3 + ", message : " + str);
                        if (i3 == 0) {
                            TranslationImpl.this.a(bluetoothDevice, (OnRcspActionCallback<Integer>) null);
                        } else {
                            TranslationImpl.this.a(bluetoothDevice, i3, str);
                        }
                    }
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.translation.AITranslationCallback
                public void onTranslateError(long j2, int i3, String str) {
                    if (TranslationImpl.this.c(bluetoothDevice)) {
                        JL_Log.w(((BaseFunction) TranslationImpl.this).tag, "startTranslating", "onTranslateError ---> id : " + j2 + ", code : " + i3 + ", message : " + str);
                    }
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.translation.AITranslationCallback
                public void onTranslateResult(TranslationResult translationResult) {
                    if (TranslationImpl.this.c(bluetoothDevice)) {
                        JL_Log.d(((BaseFunction) TranslationImpl.this).tag, "startTranslating", "onTranslateResult ---> " + translationResult);
                        AudioData translationTTSData = translationResult.getTranslationTTSData();
                        if (translationTTSData != null) {
                            TranslationImpl.this.f5674g.add(translationTTSData);
                            TranslationImpl.this.a();
                        }
                    }
                }
            });
        }
    }

    public final void e() {
        removeTimeoutTask(m);
    }

    public final void b(BluetoothDevice bluetoothDevice, OnRcspActionCallback<DeviceConfiguration> onRcspActionCallback) {
        DeviceConfiguration deviceConfigure = this.rcspOp.getStatusManager().getDeviceConfigure(bluetoothDevice);
        if (deviceConfigure != null) {
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onSuccess(bluetoothDevice, deviceConfigure);
                return;
            }
            return;
        }
        DeviceInfo deviceInfo = this.rcspOp.getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            n.s(8198, this.tag, "readDeviceConfiguration", onRcspActionCallback, bluetoothDevice);
        } else if (!deviceInfo.getSysExpandFunc().isSupportDevConfigure()) {
            n.s(4118, this.tag, "readDeviceConfiguration", onRcspActionCallback, bluetoothDevice);
        } else {
            this.rcspOp.sendRcspCommand(bluetoothDevice, new GetDevConfigureCmd(), new CustomRcspActionCallback("readDeviceConfiguration", onRcspActionCallback, new IResponseParser<DeviceConfiguration>() { // from class: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl.4
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    return 0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public DeviceConfiguration obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    if (commandBase == null || commandBase.getStatus() != 0 || !(commandBase instanceof GetDevConfigureCmd)) {
                        return null;
                    }
                    DeviceConfiguration deviceConfiguration = ((GetDevConfigureCmd.Response) ((GetDevConfigureCmd) commandBase).getResponse()).getDeviceConfiguration();
                    ((BaseFunction) TranslationImpl.this).rcspOp.getStatusManager().updateDeviceConfigure(bluetoothDevice2, deviceConfiguration);
                    return deviceConfiguration;
                }
            }));
        }
    }

    public final void d(BluetoothDevice bluetoothDevice, TranslationMode translationMode) {
        if (this.f5670b == null) {
            JL_Log.i(this.tag, "processRecordTask", "No IAITranslationApi. You need to handle it yourself.");
            return;
        }
        int recordingStrategy = translationMode.getRecordingStrategy();
        if (recordingStrategy == 0) {
            JL_Log.i(this.tag, "processRecordTask", "Process recordings yourself.");
            return;
        }
        if (this.f5672d == null) {
            RecordOpImpl recordOpImpl = new RecordOpImpl(this.rcspOp);
            this.f5672d = recordOpImpl;
            recordOpImpl.addOnRecordStateCallback(this.f5676i);
        }
        if (recordingStrategy == 1) {
            this.f5672d.startRecord(bluetoothDevice, new RecordParam(translationMode.getAudioType(), translationMode.getSampleRate() / LicenseUtil.VALIDATE_LINE, 1), new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl.12
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    if (baseError == null) {
                        return;
                    }
                    TranslationImpl.this.a(bluetoothDevice2, baseError.getSubCode(), baseError.getMessage());
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice2, Boolean bool) {
                    if (TranslationImpl.this.c(bluetoothDevice2)) {
                        return;
                    }
                    TranslationImpl.this.e(bluetoothDevice2);
                }
            });
        }
    }

    public final void c() {
        JL_Log.d(this.tag, "resetParam", "");
        this.f.reset();
        this.f5674g.clear();
        this.f5675h.reset();
        removeTimeoutTask(f5668l);
        this.f5673e = null;
    }

    public final void a(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Integer> onRcspActionCallback) {
        if (bluetoothDevice == null) {
            n.s(8198, this.tag, "exitMode", onRcspActionCallback, null);
            return;
        }
        if (!isSupportTranslation()) {
            n.s(4118, this.tag, "exitMode", onRcspActionCallback, bluetoothDevice);
        } else if (!c(bluetoothDevice)) {
            n.s(4113, this.tag, "exitMode", onRcspActionCallback, bluetoothDevice);
        } else {
            TranslationMode translationMode = new TranslationMode(0);
            a(bluetoothDevice, translationMode, new AnonymousClass3(translationMode, onRcspActionCallback));
        }
    }

    public final void d() {
        JL_Log.d(this.tag, "stopAiTranslationTask", "aiTranslationApi : " + this.f5670b);
        IAITranslationApi iAITranslationApi = this.f5670b;
        if (iAITranslationApi == null || !iAITranslationApi.isWorking()) {
            return;
        }
        this.f5670b.stopTranslating();
    }

    public final void b(BluetoothDevice bluetoothDevice, TranslationMode translationMode) {
        setWorkState(bluetoothDevice, 4, translationMode.getMode() != 0);
        DeviceInfo deviceInfo = this.rcspOp.getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null) {
            deviceInfo.setTranslationMode(translationMode);
        }
        TranslationParam translationParam = this.f5673e;
        if (translationParam != null && translationParam.isSameDevice(bluetoothDevice)) {
            translationParam.getCallback().onModeChange(bluetoothDevice, translationMode);
        } else {
            this.f5671c.onModeChange(bluetoothDevice, translationMode);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, TranslationMode translationMode, OnRcspActionCallback<Integer> onRcspActionCallback) {
        JL_Log.d(this.tag, "setMode", "device : " + bluetoothDevice + ", " + translationMode);
        this.rcspOp.sendRcspCommand(bluetoothDevice, TranslationModeCmd.buildSetModeCmd(translationMode), new CustomRcspActionCallback(this.tag, "setMode", onRcspActionCallback, new IResponseParser<Integer>() { // from class: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl.5
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public Integer obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (commandBase == null || commandBase.getStatus() != 0 || !(commandBase instanceof TranslationModeCmd)) {
                    return -1;
                }
                TranslationModeCmd.Response response = ((TranslationModeCmd) commandBase).getResponse();
                if (response instanceof TranslationModeCmd.SetModeResponse) {
                    return Integer.valueOf(((TranslationModeCmd.SetModeResponse) response).getResult());
                }
                return -1;
            }
        }));
    }

    public final void b(BluetoothDevice bluetoothDevice, AudioData audioData) {
        IAITranslationApi iAITranslationApi;
        TranslationParam translationParam = this.f5673e;
        if (translationParam != null && translationParam.isSameDevice(bluetoothDevice)) {
            translationParam.getCallback().onReceiveAudioData(bluetoothDevice, audioData);
        } else {
            this.f5671c.onReceiveAudioData(bluetoothDevice, audioData);
        }
        TranslationMode translationMode = getTranslationMode();
        if (translationMode == null || translationMode.getMode() <= 1 || (iAITranslationApi = this.f5670b) == null || !iAITranslationApi.isWorking()) {
            return;
        }
        this.f5670b.writeAudio(audioData);
    }

    public final void a(BluetoothDevice bluetoothDevice, AudioData audioData, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.rcspOp.sendRcspCommand(bluetoothDevice, TranslationModeCmd.buildPushAudioDataCmd(audioData), new BooleanRcspActionCallback(this.tag, "pushAudioData", onRcspActionCallback));
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<CacheBufInfo> onRcspActionCallback) {
        this.rcspOp.sendRcspCommand(bluetoothDevice, TranslationModeCmd.buildCheckCacheInfoCmd(i3), new CustomRcspActionCallback(this.tag, "checkCacheBufInfo", onRcspActionCallback, new IResponseParser<CacheBufInfo>() { // from class: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl.6
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public CacheBufInfo obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (commandBase == null || commandBase.getStatus() != 0 || !(commandBase instanceof TranslationModeCmd)) {
                    return null;
                }
                TranslationModeCmd.Response response = ((TranslationModeCmd) commandBase).getResponse();
                if (response instanceof TranslationModeCmd.CheckCacheInfoResponse) {
                    return ((TranslationModeCmd.CheckCacheInfoResponse) response).getCacheBufInfo();
                }
                return null;
            }
        }));
    }

    public final void a() {
        int size = this.f5674g.size();
        boolean zIsSendAudioData = this.f5675h.isSendAudioData();
        JL_Log.d(this.tag, "executePushTask", "size : " + size + ", isSendAudioData : " + zIsSendAudioData);
        if (size == 0 || zIsSendAudioData) {
            return;
        }
        final AudioData audioDataRemove = this.f5674g.remove(0);
        JL_Log.d(this.tag, "executePushTask", "audio data source : " + audioDataRemove.getSource() + ", audio data crc : " + CommonUtil.formatInt(audioDataRemove.getCrc()));
        writeAudioData(audioDataRemove, new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl.7
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                JL_Log.w(((BaseFunction) TranslationImpl.this).tag, "executePushTask", "Failed to send audio data. error : " + baseError);
                TranslationImpl.this.a();
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                JL_Log.d(((BaseFunction) TranslationImpl.this).tag, "executePushTask", "Audio data sent successfully.\naudio data source : " + audioDataRemove.getSource() + ", audio data crc : " + CommonUtil.formatInt(audioDataRemove.getCrc()));
                TranslationImpl.this.a();
            }
        });
    }

    public final void b(int i3) {
        if (isWorking()) {
            e();
            Handler handler = this.uiHandler;
            handler.sendMessageDelayed(handler.obtainMessage(m, i3, 0), i3);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, final List<AudioData> list, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (list.isEmpty()) {
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onSuccess(bluetoothDevice, Boolean.TRUE);
            }
        } else {
            if (this.f5675h.isSendAudioData() && c(bluetoothDevice)) {
                a(bluetoothDevice, list.remove(0), new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl.8
                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                        CommonUtil.callbackErrorEvent(((BaseFunction) TranslationImpl.this).tag, "pushAudioDataList", onRcspActionCallback, bluetoothDevice2, baseError);
                    }

                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onSuccess(BluetoothDevice bluetoothDevice2, Boolean bool) {
                        TranslationImpl.this.a(bluetoothDevice2, (List<AudioData>) list, (OnRcspActionCallback<Boolean>) onRcspActionCallback);
                    }
                });
                return;
            }
            JL_Log.d(this.tag, "pushAudioDataList", "Exit the task of sending audio.");
            list.clear();
            n.s(4113, this.tag, "pushAudioDataList", onRcspActionCallback, bluetoothDevice);
        }
    }

    public final void a(String str, BluetoothDevice bluetoothDevice, BaseError baseError) {
        if (this.f5675h.isSendAudioData()) {
            OnRcspActionCallback<Boolean> callback = this.f5675h.getCallback();
            this.f5675h.reset();
            CommonUtil.callbackErrorEvent(this.tag, str, callback, bluetoothDevice, baseError);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, CacheBufInfo cacheBufInfo) {
        if (this.f5675h.isSendAudioData() && c(bluetoothDevice)) {
            if (cacheBufInfo == null) {
                a("handleCacheBufInfo", bluetoothDevice, new BaseError(ErrorCode.SUB_ERR_RESPONSE_BAD_RESULT));
                return;
            }
            JL_Log.d(this.tag, "handleCacheBufInfo", "thread : " + Thread.currentThread().getName() + ", " + cacheBufInfo);
            int leftSize = cacheBufInfo.getLeftSize();
            removeTimeoutTask(f5668l);
            if (leftSize == 0) {
                addTimeoutTask(f5668l, bluetoothDevice, f5667k);
                return;
            }
            AudioData audioData = this.f5675h.getAudioData();
            int blockMtu = audioData.getBlockMtu();
            int offset = this.f5675h.getOffset();
            int iMin = Math.min(this.f5675h.getDataLen() - offset, leftSize);
            ArrayList arrayList = new ArrayList();
            int i3 = iMin % blockMtu == 0 ? iMin / blockMtu : (iMin / blockMtu) + 1;
            int i6 = 0;
            while (i6 < iMin) {
                int iMin2 = Math.min(iMin - i6, blockMtu);
                int i7 = offset + i6;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(audioData.getAudioData(), i7, i7 + iMin2);
                int i8 = i3 - 1;
                arrayList.add(new AudioData(audioData.getSource(), audioData.getType(), i8, CryptoUtil.CRC16(bArrCopyOfRange, (short) 0), bArrCopyOfRange));
                i6 += iMin2;
                i3 = i8;
            }
            this.f5675h.setOffset(offset + i6);
            a(bluetoothDevice, arrayList, new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl.9
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    TranslationImpl.this.a("pushAudioDataList", bluetoothDevice2, baseError);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice2, Boolean bool) {
                    TranslationImpl.this.f(bluetoothDevice2);
                }
            });
        }
    }

    public final void a(BluetoothDevice bluetoothDevice) {
        if (this.f5675h.isSendAudioData() && c(bluetoothDevice)) {
            final int offset = this.f5675h.getOffset();
            int dataLen = this.f5675h.getDataLen();
            if (offset >= dataLen) {
                OnRcspActionCallback<Boolean> callback = this.f5675h.getCallback();
                this.f5675h.reset();
                if (callback != null) {
                    callback.onSuccess(bluetoothDevice, Boolean.TRUE);
                    return;
                }
                return;
            }
            AudioData audioData = this.f5675h.getAudioData();
            final int iMin = Math.min(dataLen - offset, audioData.getBlockMtu());
            a(bluetoothDevice, new AudioData(audioData.getSource(), audioData.getType(), Arrays.copyOfRange(audioData.getAudioData(), offset, offset + iMin)), new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl.11
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    TranslationImpl.this.a("autoSendData", bluetoothDevice2, baseError);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice2, Boolean bool) {
                    TranslationImpl.this.f5675h.setOffset(offset + iMin);
                    long sendDelay = TranslationImpl.this.f5675h.getSendDelay(System.currentTimeMillis(), iMin);
                    if (sendDelay > 0) {
                        try {
                            Thread.sleep(sendDelay);
                        } catch (InterruptedException e7) {
                            e7.printStackTrace();
                        }
                    }
                    TranslationImpl.this.a(bluetoothDevice2);
                }
            });
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, TranslationMode translationMode) {
        b(bluetoothDevice, translationMode);
        JL_Log.d(this.tag, "handleTranslationMode", "device : " + bluetoothDevice + ", " + translationMode);
        int mode = translationMode.getMode();
        if (mode == 0) {
            d(bluetoothDevice);
        } else {
            if (mode != 1) {
                if (mode == 2) {
                    d(bluetoothDevice, translationMode);
                }
                c(bluetoothDevice, translationMode);
                return;
            }
            d(bluetoothDevice, translationMode);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, AudioData audioData) {
        short sCRC16 = CryptoUtil.CRC16(audioData.getAudioData(), (short) 0);
        short crc = audioData.getCrc();
        if (sCRC16 == crc) {
            try {
                this.f.write(audioData.getAudioData());
                if (audioData.getCount() == 0) {
                    byte[] byteArray = this.f.toByteArray();
                    this.f.reset();
                    b(bluetoothDevice, new AudioData(audioData.getSource(), audioData.getType(), byteArray));
                    return;
                }
                return;
            } catch (IOException e7) {
                JL_Log.w(this.tag, "OP_PUSH_AUDIO_DATA", "failed to write data. " + e7.getMessage());
                return;
            }
        }
        JL_Log.w(this.tag, "OP_PUSH_AUDIO_DATA", CommonUtil.formatString("Data CRC check error. device give crc : %s, sdk calc crc : %s.", CommonUtil.formatInt(crc), CommonUtil.formatInt(sCRC16)));
    }

    public final void a(TranslationCallback translationCallback, BluetoothDevice bluetoothDevice, int i3) {
        a(translationCallback, bluetoothDevice, i3, ErrorCode.code2Msg(i3));
    }

    public final void a(TranslationCallback translationCallback, BluetoothDevice bluetoothDevice, int i3, String str) {
        if (translationCallback == null) {
            return;
        }
        JL_Log.w(this.tag, "postErrorEvent", "device : " + bluetoothDevice + ", code : " + CommonUtil.formatInt(i3) + ", message : " + str);
        translationCallback.onError(bluetoothDevice, i3, str);
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, String str) {
        JL_Log.w(this.tag, "callbackError", "device : " + bluetoothDevice + ", code : " + CommonUtil.formatInt(i3) + ", " + str);
        TranslationParam translationParam = this.f5673e;
        if (translationParam != null && translationParam.isSameDevice(bluetoothDevice)) {
            translationParam.getCallback().onError(bluetoothDevice, i3, str);
        } else {
            this.f5671c.onError(bluetoothDevice, i3, str);
        }
        c();
        if (c(bluetoothDevice)) {
            a(bluetoothDevice, (OnRcspActionCallback<Integer>) null);
        }
    }

    public final void a(int i3) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write("JL".getBytes());
            byteArrayOutputStream.write(JLChipFlag.COMMON_SDK);
            byteArrayOutputStream.write(0);
        } catch (IOException unused) {
        }
        this.rcspOp.sendRcspCommand(getDevice(), CommandBuilder.buildCustomCmdWithoutResponse(byteArrayOutputStream.toByteArray()), new BooleanRcspActionCallback(this.tag, "sendHeartbeatCmd", null));
        b(i3);
    }

    public final /* synthetic */ void a(BluetoothDevice bluetoothDevice, RecordState recordState) {
        int state = recordState.getState();
        if (state != 0) {
            if (state != 2) {
                return;
            }
            b(bluetoothDevice, new AudioData(1, recordState.getRecordParam().getVoiceType(), recordState.getVoiceDataBlock()));
            return;
        }
        int reason = recordState.getReason();
        JL_Log.d(this.tag, "RECORD_STATE_IDLE", "reason : " + reason);
        if (reason == 0) {
            a(bluetoothDevice, (OnRcspActionCallback<Integer>) null);
        } else {
            BaseError baseErrorBuildResponseBadResult = BaseError.buildResponseBadResult(reason, 5);
            a(bluetoothDevice, baseErrorBuildResponseBadResult.getSubCode(), baseErrorBuildResponseBadResult.getMessage());
        }
    }
}
