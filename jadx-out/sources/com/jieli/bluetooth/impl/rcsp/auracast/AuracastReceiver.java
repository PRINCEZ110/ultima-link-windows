package com.jieli.bluetooth.impl.rcsp.auracast;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.bean.auracast.AuracastRecord;
import com.jieli.bluetooth.bean.auracast.ScanOption;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.bean.command.auracast.param.NotifyAuracastBroadcastParam;
import com.jieli.bluetooth.bean.command.auracast.param.NotifyAuracastBroadcastStateParam;
import com.jieli.bluetooth.bean.command.auracast.param.ScanParam;
import com.jieli.bluetooth.bean.command.auracast.response.GetOperatingSourceResponse;
import com.jieli.bluetooth.bean.command.auracast.response.ScanResponse;
import com.jieli.bluetooth.bean.configuration.DeviceConfiguration;
import com.jieli.bluetooth.bean.configuration.DongleConfiguration;
import com.jieli.bluetooth.bean.configuration.SoundBoxConfiguration;
import com.jieli.bluetooth.bean.configuration.TwsHeadsetConfiguration;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.AuracastReceiverCallback;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastRecordListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class AuracastReceiver implements IAuracastReceiver {
    public static long ADD_SOURCE_TIMEOUT = 30000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f5353n = 13568;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f5354o = 13569;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f5356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IAuracastDevice f5357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RcspOpImpl f5358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IAuracastRecorder f5359e;
    public final AuracastReceiverCallbackManager f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<AuracastBroadcast> f5360g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AuracastBroadcast f5361h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AddSourceWrapper f5362i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ScanOption f5363j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f5364k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final OnRcspCallback f5365l;
    public final OnAuracastRecordListener m;

    public AuracastReceiver(Context context, IAuracastDevice iAuracastDevice) {
        String simpleName = getClass().getSimpleName();
        this.f5355a = simpleName;
        Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.b
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f5398a.a(message);
            }
        });
        this.f5364k = handler;
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastReceiver.8
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
                if (AuracastReceiver.this.b(bluetoothDevice) && i3 != 1 && AuracastReceiver.this.isScanning()) {
                    AuracastReceiver.this.f5360g.clear();
                    AuracastReceiver.this.a(bluetoothDevice, false, true, (ScanOption) null);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                AuracastAssistantCmd auracastAssistantCmd;
                AuracastAssistantCmd.Param param;
                AuracastBroadcast auracastBroadcast;
                AuracastBroadcast auracastBroadcast2;
                if (AuracastReceiver.this.b(bluetoothDevice) && commandBase.getId() == 53 && (param = (auracastAssistantCmd = (AuracastAssistantCmd) commandBase).getParam()) != null) {
                    int op = param.getOp();
                    if (op == 1) {
                        if (AuracastReceiver.this.isScanning() && (param instanceof ScanParam)) {
                            boolean z4 = ((ScanParam) param).getAction() == 1;
                            AuracastReceiver.this.a(bluetoothDevice, z4, true, z4 ? new ScanOption(0L) : null);
                            auracastAssistantCmd.setStatus(0);
                            auracastAssistantCmd.setParam(null);
                            AuracastReceiver.this.f5358d.sendRcspResponse(bluetoothDevice, auracastAssistantCmd);
                            return;
                        }
                        return;
                    }
                    if (op != 2) {
                        if (op == 5 && (param instanceof NotifyAuracastBroadcastStateParam) && (auracastBroadcast2 = ((NotifyAuracastBroadcastStateParam) param).getAuracastBroadcast()) != null) {
                            AuracastReceiver.this.a(bluetoothDevice, auracastBroadcast2);
                            return;
                        }
                        return;
                    }
                    if (AuracastReceiver.this.isScanning() && (param instanceof NotifyAuracastBroadcastParam) && (auracastBroadcast = ((NotifyAuracastBroadcastParam) param).getAuracastBroadcast()) != null) {
                        int iIndexOf = AuracastReceiver.this.f5360g.indexOf(auracastBroadcast);
                        if (iIndexOf == -1) {
                            AuracastReceiver.this.f5360g.add(auracastBroadcast);
                        } else {
                            AuracastReceiver.this.f5360g.remove(iIndexOf);
                            AuracastReceiver.this.f5360g.add(iIndexOf, auracastBroadcast);
                        }
                        if (AuracastReceiver.this.f5363j == null || !AuracastReceiver.this.f5363j.isFilterBroadcast() || iIndexOf == -1) {
                            JL_Log.d(AuracastReceiver.this.f5355a, "onReceiveCommand", "receive broadcast >>> " + auracastBroadcast + ", size : " + AuracastReceiver.this.f5360g.size());
                            AuracastReceiver.this.f.onBroadcastFound(auracastBroadcast);
                        }
                    }
                }
            }
        };
        this.f5365l = onRcspCallback;
        OnAuracastRecordListener onAuracastRecordListener = new OnAuracastRecordListener() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastReceiver.9
            @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastRecordListener
            public void onRecordChange(int i3, AuracastRecord auracastRecord) {
                AuracastReceiver.this.f.onRecordChange(i3, auracastRecord);
            }
        };
        this.m = onAuracastRecordListener;
        this.f5356b = context;
        this.f5357c = iAuracastDevice;
        RcspOpImpl rcspOp = iAuracastDevice.getRcspOp();
        this.f5358d = rcspOp;
        if (!AuracastRecordHelper.isInit()) {
            AuracastRecordHelper.init(context);
        }
        AuracastRecordHelper auracastRecordHelper = AuracastRecordHelper.getInstance();
        this.f5359e = auracastRecordHelper;
        this.f5360g = new ArrayList();
        this.f = new AuracastReceiverCallbackManager(handler);
        rcspOp.registerOnRcspCallback(onRcspCallback);
        auracastRecordHelper.addOnAuracastRecordListener(onAuracastRecordListener);
        JL_Log.i(simpleName, "init", "clazz : " + this);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void addAuracastReceiverCallback(AuracastReceiverCallback auracastReceiverCallback) {
        this.f.addCallback(auracastReceiverCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void addAuracstRecord(AuracastRecord auracastRecord) {
        this.f5359e.addAuracstRecord(auracastRecord);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void addOnAuracastRecordListener(OnAuracastRecordListener onAuracastRecordListener) {
        this.f5359e.addOnAuracastRecordListener(onAuracastRecordListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void addSource(AuracastBroadcast auracastBroadcast, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        BluetoothDevice device = getDevice();
        JL_Log.d(this.f5355a, "addSource", "device : " + c(device) + ", callback : " + onRcspActionCallback + ", \n" + auracastBroadcast);
        if (!auracastBroadcast.isValid()) {
            CommonUtil.callbackErrorEvent(this.f5355a, "addSource", onRcspActionCallback, device, new BaseError(4097, "AuracastBroadcast is invalid."));
            return;
        }
        byte[] broadcastCode = auracastBroadcast.getBroadcastCode();
        if (auracastBroadcast.isEncrypted() && (broadcastCode == null || broadcastCode.length != 16)) {
            n.s(ErrorCode.SUB_ERR_BAD_CODE, this.f5355a, "addSource", onRcspActionCallback, device);
            return;
        }
        if (this.f5362i == null) {
            this.f5362i = new AddSourceWrapper(auracastBroadcast.cloneObject().setSyncState(-1), onRcspActionCallback);
            this.f5364k.removeMessages(f5354o);
            this.f5364k.sendEmptyMessageDelayed(f5354o, ADD_SOURCE_TIMEOUT);
            this.f5358d.sendRcspCommand(device, AuracastAssistantCmd.buildAddSourceCmd(auracastBroadcast), new BooleanRcspActionCallback(this.f5355a, "addSource", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastReceiver.5
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    AuracastReceiver.this.a("addSource", bluetoothDevice, baseError);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                    if (AuracastReceiver.this.f5362i != null) {
                        AuracastReceiver.this.f5362i.getBroadcast().setSyncState(1);
                    }
                }
            }));
            return;
        }
        JL_Log.d(this.f5355a, "addSource", "Adding source. " + this.f5362i);
        n.s(12305, this.f5355a, "addSource", onRcspActionCallback, device);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void checkScanStatus(final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        a(getDevice(), 2, new OnRcspActionCallback<Integer>() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastReceiver.2
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                CommonUtil.callbackErrorEvent(AuracastReceiver.this.f5355a, "checkScanStatus", onRcspActionCallback, bluetoothDevice, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice, Integer num) {
                boolean z4 = num.intValue() == 1;
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice, Boolean.valueOf(z4));
                }
                if (AuracastReceiver.this.isScanning() != z4) {
                    AuracastReceiver.this.a(bluetoothDevice, z4, true, z4 ? new ScanOption(0L) : null);
                }
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void clearRecords() {
        this.f5359e.clearRecords();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void destroy() {
        this.f5361h = null;
        a("release", getDevice(), new BaseError(4113, CommonUtil.formatString("object(%s[%s]) has been released.", this.f5355a, this)));
        this.f5360g.clear();
        stopScan(null);
        a(getDevice(), false, (ScanOption) null);
        this.f.release();
        this.f5359e.removeOnAuracastRecordListener(this.m);
        this.f5358d.unregisterOnRcspCallback(this.f5365l);
        JL_Log.i(this.f5355a, "destroy", "clazz : " + this);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public AuracastRecord findAuracastRecord(String str, AuracastBroadcast auracastBroadcast) {
        return this.f5359e.findAuracastRecord(str, auracastBroadcast);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public List<AuracastRecord> getAuracastRecords(String str) {
        return this.f5359e.getAuracastRecords(str);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public BluetoothDevice getDevice() {
        return this.f5357c.getDevice();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public List<AuracastBroadcast> getDiscoveredBroadcast() {
        return new ArrayList(this.f5360g);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public AuracastBroadcast getListeningBroadcast() {
        return this.f5361h;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public AuracastBroadcast getOperationBroadcast() {
        AddSourceWrapper addSourceWrapper = this.f5362i;
        if (addSourceWrapper == null) {
            return null;
        }
        return addSourceWrapper.getBroadcast();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public boolean isScanning() {
        return a(getDevice(), 5);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public boolean isSupportAuracastReceiver() {
        DeviceConfiguration deviceConfigure = this.f5358d.getStatusManager().getDeviceConfigure(getDevice());
        if (deviceConfigure instanceof TwsHeadsetConfiguration) {
            TwsHeadsetConfiguration twsHeadsetConfiguration = (TwsHeadsetConfiguration) deviceConfigure;
            return twsHeadsetConfiguration.isSupportAuracast() && twsHeadsetConfiguration.isSupportAuracastReceiver();
        }
        if (deviceConfigure instanceof SoundBoxConfiguration) {
            SoundBoxConfiguration soundBoxConfiguration = (SoundBoxConfiguration) deviceConfigure;
            return soundBoxConfiguration.isSupportAuracast() && soundBoxConfiguration.isSupportAuracastReceiver();
        }
        if (deviceConfigure instanceof DongleConfiguration) {
            DongleConfiguration dongleConfiguration = (DongleConfiguration) deviceConfigure;
            if (dongleConfiguration.isSupportAuracast() && dongleConfiguration.isSupportAuracastReceiver()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void removeAuracastReceiverCallback(AuracastReceiverCallback auracastReceiverCallback) {
        this.f.removeCallback(auracastReceiverCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void removeAuracastRecord(AuracastRecord auracastRecord) {
        this.f5359e.removeAuracastRecord(auracastRecord);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public boolean removeAuracastRecords(String str) {
        return this.f5359e.removeAuracastRecords(str);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void removeOnAuracastRecordListener(OnAuracastRecordListener onAuracastRecordListener) {
        this.f5359e.removeOnAuracastRecordListener(onAuracastRecordListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void removeSource(OnRcspActionCallback<Boolean> onRcspActionCallback) {
        JL_Log.d(this.f5355a, "removeSource", "callback : " + onRcspActionCallback);
        this.f5358d.sendRcspCommand(getDevice(), AuracastAssistantCmd.buildRemoveSourceCmd(), new BooleanRcspActionCallback(this.f5355a, "removeSource", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void requestListeningSource(OnRcspActionCallback<AuracastBroadcast> onRcspActionCallback) {
        this.f5358d.sendRcspCommand(getDevice(), AuracastAssistantCmd.buildGetOperatingSourceCmd(), new CustomRcspActionCallback(this.f5355a, "requestListeningSource", onRcspActionCallback, new IResponseParser<AuracastBroadcast>() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastReceiver.6
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public AuracastBroadcast obtainResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase == null || commandBase.getStatus() != 0) {
                    return null;
                }
                AuracastAssistantCmd.Response response = ((AuracastAssistantCmd) commandBase).getResponse();
                if (!(response instanceof GetOperatingSourceResponse)) {
                    return null;
                }
                AuracastBroadcast auracastBroadcast = ((GetOperatingSourceResponse) response).getAuracastBroadcast();
                JL_Log.d(AuracastReceiver.this.f5355a, "requestListeningSource", "handleBroadcastState");
                AuracastReceiver.this.a(bluetoothDevice, auracastBroadcast);
                return auracastBroadcast;
            }
        }));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void startScan(final ScanOption scanOption, final OnRcspActionCallback<Integer> onRcspActionCallback) {
        if (isScanning()) {
            n.s(12305, this.f5355a, "startScan", onRcspActionCallback, getDevice());
        } else {
            a(getDevice(), 1, new OnRcspActionCallback<Integer>() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastReceiver.3
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    CommonUtil.callbackErrorEvent(AuracastReceiver.this.f5355a, "startScan", onRcspActionCallback, bluetoothDevice, baseError);
                    AuracastReceiver.this.a(bluetoothDevice, false, (ScanOption) null);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Integer num) {
                    boolean z4 = true;
                    if (num.intValue() != 0 && num.intValue() != 1) {
                        z4 = false;
                    }
                    OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                    if (onRcspActionCallback2 != null) {
                        onRcspActionCallback2.onSuccess(bluetoothDevice, num);
                    }
                    AuracastReceiver.this.a(bluetoothDevice, z4, scanOption);
                }
            });
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void stopScan(final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (isScanning()) {
            a(getDevice(), 0, new OnRcspActionCallback<Integer>() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastReceiver.4
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                    CommonUtil.callbackErrorEvent(AuracastReceiver.this.f5355a, "stopScan", onRcspActionCallback, bluetoothDevice, baseError);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice, Integer num) {
                    boolean z4 = num.intValue() == 0;
                    OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                    if (onRcspActionCallback2 != null) {
                        onRcspActionCallback2.onSuccess(bluetoothDevice, Boolean.valueOf(z4));
                    }
                    if (z4) {
                        AuracastReceiver.this.a(bluetoothDevice, false, (ScanOption) null);
                    }
                }
            });
        } else {
            n.s(4113, this.f5355a, "stopScan", onRcspActionCallback, getDevice());
        }
    }

    public final boolean b(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.deviceEquals(getDevice(), bluetoothDevice);
    }

    public final String c(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.printBtDeviceInfo(this.f5356b, bluetoothDevice);
    }

    public final /* synthetic */ boolean a(Message message) {
        int i3 = message.what;
        if (i3 == 13568) {
            JL_Log.i(this.f5355a, "MSG_SEARCH_BROADCAST_TIMEOUT", "try to stop scan.");
            stopScan(null);
            return true;
        }
        if (i3 != 13569) {
            return true;
        }
        AddSourceWrapper addSourceWrapper = this.f5362i;
        if (addSourceWrapper == null) {
            return false;
        }
        AuracastBroadcast broadcast = addSourceWrapper.getBroadcast();
        JL_Log.w(this.f5355a, "MSG_ADD_SOURCE_TIMEOUT", "Add Source Timeout. " + broadcast);
        requestListeningSource(new OnRcspActionCallback<AuracastBroadcast>() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastReceiver.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                AuracastReceiver.this.a("MSG_ADD_SOURCE_TIMEOUT", bluetoothDevice, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice, AuracastBroadcast auracastBroadcast) {
                if (AuracastReceiver.this.a(auracastBroadcast) && auracastBroadcast.isSyncOk()) {
                    return;
                }
                onError(bluetoothDevice, new BaseError(12304, "Add Source Timeout. " + AuracastReceiver.this.f5362i));
            }
        });
        return true;
    }

    public final boolean a(AuracastBroadcast auracastBroadcast) {
        AddSourceWrapper addSourceWrapper = this.f5362i;
        if (addSourceWrapper == null) {
            return false;
        }
        return addSourceWrapper.getBroadcast().equals(auracastBroadcast);
    }

    private int a(BluetoothDevice bluetoothDevice) {
        return this.f5358d.getStatusManager().getWorkState(bluetoothDevice);
    }

    private void a(BluetoothDevice bluetoothDevice, int i3, boolean z4) {
        this.f5358d.getStatusManager().updateWorkState(bluetoothDevice, CHexConver.writeBitValue(a(bluetoothDevice), i3, z4));
    }

    private boolean a(BluetoothDevice bluetoothDevice, int i3) {
        return CHexConver.readBitValue(a(bluetoothDevice), i3);
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<Integer> onRcspActionCallback) {
        this.f5358d.sendRcspCommand(bluetoothDevice, AuracastAssistantCmd.buildScanAuracastBroadcastCmd(i3), new CustomRcspActionCallback(this.f5355a, "checkScanStatus", onRcspActionCallback, new IResponseParser<Integer>() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastReceiver.7
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public Integer obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (!(commandBase instanceof AuracastAssistantCmd) || commandBase.getStatus() != 0) {
                    return null;
                }
                AuracastAssistantCmd.Response response = ((AuracastAssistantCmd) commandBase).getResponse();
                if (response instanceof ScanResponse) {
                    return Integer.valueOf(((ScanResponse) response).getStatus());
                }
                return null;
            }
        }));
    }

    public final void a(String str, AuracastBroadcast auracastBroadcast) {
        if (!AuracastRecordHelper.isInit() || auracastBroadcast == null) {
            return;
        }
        if (findAuracastRecord(str, auracastBroadcast) != null || auracastBroadcast.isSyncOk()) {
            addAuracstRecord(AuracastRecord.buildRecord(str, auracastBroadcast, System.currentTimeMillis()));
            AuracastRecord auracastRecordFindAuracastRecord = findAuracastRecord(str, auracastBroadcast);
            if (auracastRecordFindAuracastRecord != null && auracastBroadcast.isEncrypted() && auracastBroadcast.getSyncState() == 0 && auracastBroadcast.getErrorCode() == 4) {
                removeAuracastRecord(auracastRecordFindAuracastRecord);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0077  */
    public final void a(BluetoothDevice bluetoothDevice, AuracastBroadcast auracastBroadcast) {
        int iSyncError2SdkError;
        JL_Log.d(this.f5355a, "handleBroadcastState", "device : " + c(bluetoothDevice) + ", " + auracastBroadcast);
        if (auracastBroadcast == null) {
            return;
        }
        String address = bluetoothDevice.getAddress();
        if (auracastBroadcast.isSyncOk()) {
            this.f5361h = auracastBroadcast;
        } else {
            this.f5361h = null;
        }
        if (a(auracastBroadcast)) {
            int syncState = auracastBroadcast.getSyncState();
            this.f5362i.getBroadcast().setSyncState(syncState);
            if (syncState != 0 && syncState != 2) {
                iSyncError2SdkError = -255;
            } else if (syncState == 2) {
                AuracastBroadcast broadcast = this.f5362i.getBroadcast();
                if (broadcast.isEncrypted()) {
                    this.f5361h.setBroadcastCode(broadcast.getBroadcastCode());
                    auracastBroadcast.setBroadcastCode(broadcast.getBroadcastCode());
                }
                iSyncError2SdkError = 0;
            } else {
                iSyncError2SdkError = AuracastBroadcast.syncError2SdkError(auracastBroadcast.getErrorCode());
            }
        } else {
            iSyncError2SdkError = -255;
        }
        a(address, auracastBroadcast);
        this.f.onBroadcastState(bluetoothDevice, auracastBroadcast);
        if (iSyncError2SdkError != -255) {
            a("handleBroadcastState", bluetoothDevice, new BaseError(iSyncError2SdkError));
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, boolean z4, ScanOption scanOption) {
        a(bluetoothDevice, z4, false, scanOption);
    }

    public final void a(BluetoothDevice bluetoothDevice, boolean z4, boolean z6, ScanOption scanOption) {
        JL_Log.d(this.f5355a, "cbScanState", "device : " + bluetoothDevice + ", isScanning : " + z4 + ", fromDevice : " + z6 + ", option : " + scanOption);
        a(bluetoothDevice, 5, z4);
        this.f5364k.removeMessages(f5353n);
        if (z4) {
            this.f5363j = scanOption;
            this.f5360g.clear();
            long timeout = scanOption == null ? 0L : scanOption.getTimeout();
            if (timeout > 0) {
                this.f5364k.sendEmptyMessageDelayed(f5353n, timeout);
            }
            this.f.onSearchStarted(z6 ? 1 : 0);
            return;
        }
        this.f5363j = null;
        this.f.onSearchStopped(z6 ? 1 : 0);
    }

    public final void a(String str, BluetoothDevice bluetoothDevice, BaseError baseError) {
        AddSourceWrapper addSourceWrapper = this.f5362i;
        if (addSourceWrapper == null || baseError == null) {
            return;
        }
        this.f5364k.removeMessages(f5354o);
        OnRcspActionCallback<Boolean> callback = addSourceWrapper.getCallback();
        this.f5362i = null;
        if (baseError.getSubCode() == 0) {
            JL_Log.d(this.f5355a, str, "add source success. callback : " + callback);
            if (callback != null) {
                callback.onSuccess(bluetoothDevice, Boolean.TRUE);
                return;
            }
            return;
        }
        CommonUtil.callbackErrorEvent(this.f5355a, str, callback, bluetoothDevice, baseError);
    }
}
