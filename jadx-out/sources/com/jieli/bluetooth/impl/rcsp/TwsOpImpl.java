package com.jieli.bluetooth.impl.rcsp;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.jieli.bluetooth.bean.base.AttrBean;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.VoiceMode;
import com.jieli.bluetooth.bean.command.double_connect.QueryPhoneBtInfoCmd;
import com.jieli.bluetooth.bean.command.tws.GetADVInfoCmd;
import com.jieli.bluetooth.bean.command.tws.NotifyAdvInfoCmd;
import com.jieli.bluetooth.bean.command.tws.RequestAdvOpCmd;
import com.jieli.bluetooth.bean.command.tws.SetADVInfoCmd;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.device.double_connect.ConnectedBtInfo;
import com.jieli.bluetooth.bean.device.double_connect.DeviceBtInfo;
import com.jieli.bluetooth.bean.device.double_connect.DoubleConnectionState;
import com.jieli.bluetooth.bean.device.voice.AdaptiveData;
import com.jieli.bluetooth.bean.device.voice.SceneDenoising;
import com.jieli.bluetooth.bean.device.voice.SmartNoPick;
import com.jieli.bluetooth.bean.device.voice.VocalBooster;
import com.jieli.bluetooth.bean.device.voice.VoiceFunc;
import com.jieli.bluetooth.bean.device.voice.WindNoiseDetection;
import com.jieli.bluetooth.bean.parameter.GetADVInfoParam;
import com.jieli.bluetooth.bean.parameter.NotifyAdvInfoParam;
import com.jieli.bluetooth.bean.parameter.RequestAdvOpParam;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;
import com.jieli.bluetooth.bean.response.SetADVResponse;
import com.jieli.bluetooth.constant.AttrAndFunCode;
import com.jieli.bluetooth.interfaces.rcsp.ITwsOp;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CommonResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnAdaptiveANCListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnTwsEventListener;
import com.jieli.bluetooth.tool.callback.TwsEventListenerHelper;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommandBuilder;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.bluetooth.utils.ParseDataUtil;
import com.jieli.bluetooth.utils.TwsUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class TwsOpImpl extends LightControlImpl implements ITwsOp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TwsEventListenerHelper f5321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, AdaptiveANCState> f5322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OnRcspCallback f5323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnRcspEventListener f5324d;

    public static class AdaptiveANCState {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f5331c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f5332d = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final OnAdaptiveANCListener f5334b;

        public AdaptiveANCState(OnAdaptiveANCListener onAdaptiveANCListener) {
            this.f5334b = onAdaptiveANCListener;
        }

        public OnAdaptiveANCListener getListener() {
            return this.f5334b;
        }

        public int getState() {
            return this.f5333a;
        }

        public void setState(int i3) {
            this.f5333a = i3;
        }

        public String toString() {
            return "AdaptiveANCState{state=" + this.f5333a + ", listener=" + this.f5334b + '}';
        }
    }

    public class ModifySettingsCallback implements OnRcspActionCallback<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final OnRcspActionCallback<Integer> f5335a;

        public ModifySettingsCallback(OnRcspActionCallback<Integer> onRcspActionCallback) {
            this.f5335a = onRcspActionCallback;
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
        public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
            OnRcspActionCallback<Integer> onRcspActionCallback = this.f5335a;
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onError(bluetoothDevice, baseError);
            }
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
        public void onSuccess(BluetoothDevice bluetoothDevice, Integer num) {
            if (num == null) {
                num = 0;
            }
            OnRcspActionCallback<Integer> onRcspActionCallback = this.f5335a;
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onSuccess(bluetoothDevice, num);
            }
            if (num.intValue() == 0) {
                TwsOpImpl.this.getAllDeviceSettingsInfo(bluetoothDevice, null);
            }
        }
    }

    public TwsOpImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
        this.f5322b = new HashMap();
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.bluetooth.impl.rcsp.TwsOpImpl.5
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
                if (i3 == 1 || bluetoothDevice == null) {
                    return;
                }
                TwsOpImpl.this.f5322b.remove(bluetoothDevice.getAddress());
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                TwsOpImpl.this.a(bluetoothDevice, commandBase);
            }
        };
        this.f5323c = onRcspCallback;
        OnRcspEventListener onRcspEventListener = new OnRcspEventListener() { // from class: com.jieli.bluetooth.impl.rcsp.TwsOpImpl.6
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener, com.jieli.bluetooth.interfaces.rcsp.callback.IRcspEventListener
            public void onVoiceFunctionChange(BluetoothDevice bluetoothDevice, VoiceFunc voiceFunc) {
                if (voiceFunc == null || voiceFunc.getType() != 1) {
                    return;
                }
                AdaptiveANCState adaptiveANCStateA = TwsOpImpl.this.a(bluetoothDevice);
                AdaptiveData adaptiveData = (AdaptiveData) voiceFunc;
                if (adaptiveANCStateA == null || adaptiveANCStateA.getState() != 1) {
                    return;
                }
                TwsOpImpl.this.a(bluetoothDevice, adaptiveData.getCode());
            }
        };
        this.f5324d = onRcspEventListener;
        this.f5321a = new TwsEventListenerHelper();
        registerOnRcspCallback(onRcspCallback);
        registerOnRcspEventListener(onRcspEventListener);
    }

    public void addOnTwsEventListener(OnTwsEventListener onTwsEventListener) {
        this.f5321a.addCallback(onTwsEventListener);
    }

    public void configDeviceName(BluetoothDevice bluetoothDevice, String str, OnRcspActionCallback<Integer> onRcspActionCallback) {
        if (!TextUtils.isEmpty(str)) {
            modifyDeviceSettingsInfo(bluetoothDevice, 1, str.getBytes(), new ModifySettingsCallback(onRcspActionCallback));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097, "Device name cannot be empty."));
        }
    }

    public void configKeySettings(BluetoothDevice bluetoothDevice, List<ADVInfoResponse.KeySettings> list, OnRcspActionCallback<Integer> onRcspActionCallback) {
        if (list == null || list.isEmpty()) {
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097, "List of key settings cannot be empty."));
                return;
            }
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator<ADVInfoResponse.KeySettings> it = list.iterator();
        while (it.hasNext()) {
            try {
                byteArrayOutputStream.write(it.next().toData());
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        }
        modifyDeviceSettingsInfo(bluetoothDevice, 2, byteArrayOutputStream.toByteArray(), new ModifySettingsCallback(onRcspActionCallback));
    }

    public void configLedSettings(BluetoothDevice bluetoothDevice, List<ADVInfoResponse.LedSettings> list, OnRcspActionCallback<Integer> onRcspActionCallback) {
        if (list == null || list.isEmpty()) {
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097, "List of led settings cannot be empty."));
                return;
            }
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator<ADVInfoResponse.LedSettings> it = list.iterator();
        while (it.hasNext()) {
            try {
                byteArrayOutputStream.write(it.next().toData());
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        }
        modifyDeviceSettingsInfo(bluetoothDevice, 3, byteArrayOutputStream.toByteArray(), new ModifySettingsCallback(onRcspActionCallback));
    }

    public void controlAdvBroadcast(BluetoothDevice bluetoothDevice, boolean z4, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        BooleanRcspActionCallback booleanRcspActionCallback = new BooleanRcspActionCallback("controlAdvBroadcast", onRcspActionCallback);
        if (z4) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetDeviceNotifyADVInfoCmd(1), booleanRcspActionCallback);
        } else {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildStopDeviceNotifyADVInfoCmd(), booleanRcspActionCallback);
        }
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BasicOpImpl, com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public void destroy() {
        this.f5322b.clear();
        this.f5321a.release();
        unregisterOnRcspCallback(this.f5323c);
        unregisterOnRcspEventListener(this.f5324d);
        super.destroy();
    }

    public ADVInfoResponse getADVInfo(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.statusManager.getAdvInfo(bluetoothDevice);
    }

    public void getAdaptiveANCData(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (isSupportAdaptiveANC(bluetoothDevice)) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetAdaptiveDataCmd(), new BooleanRcspActionCallback("getAdaptiveANCData", onRcspActionCallback));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4118, "Unsupported function."));
        }
    }

    public void getAllDeviceSettingsInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<ADVInfoResponse> onRcspActionCallback) {
        getDeviceSettingsInfo(bluetoothDevice, -1, onRcspActionCallback);
    }

    public void getAllVoiceModes(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetAllVoiceModes(), new BooleanRcspActionCallback("getAllVoiceModes", onRcspActionCallback));
    }

    public void getCurrentVoiceMode(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetCurrentVoiceMode(), new BooleanRcspActionCallback("getCurrentVoiceMode", onRcspActionCallback));
    }

    public void getDeviceSettingsInfo(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<ADVInfoResponse> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetADVInfoCmd(i3), new CustomRcspActionCallback("getDeviceSettingsInfo", onRcspActionCallback, new CommonResponseParser<ADVInfoResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.TwsOpImpl.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public ADVInfoResponse obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                GetADVInfoCmd getADVInfoCmd = (GetADVInfoCmd) commandBase;
                ADVInfoResponse aDVInfoResponse = (ADVInfoResponse) getADVInfoCmd.getResponse();
                int mask = getADVInfoCmd.getParam() == 0 ? 0 : ((GetADVInfoParam) getADVInfoCmd.getParam()).getMask();
                TwsOpImpl.this.f5321a.onDeviceSettingsInfo(bluetoothDevice2, mask, aDVInfoResponse);
                if (mask == -1) {
                    TwsOpImpl.this.statusManager.updateDeviceAdvInfo(bluetoothDevice2, aDVInfoResponse);
                    DeviceInfo deviceInfo = TwsOpImpl.this.getDeviceInfo(bluetoothDevice2);
                    if (deviceInfo != null) {
                        deviceInfo.setVid(aDVInfoResponse.getVid()).setPid(aDVInfoResponse.getPid()).setUid(aDVInfoResponse.getUid());
                        TwsOpImpl.this.statusManager.updateDeviceTargetInfo(bluetoothDevice2, deviceInfo);
                    }
                }
                return aDVInfoResponse;
            }
        }));
    }

    public void getSceneDenoising(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetSceneDenoisingCmd(), new BooleanRcspActionCallback("getSceneDenoising", onRcspActionCallback));
    }

    public void getSmartNoPick(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetSmartNoPickCmd(), new BooleanRcspActionCallback("getSmartNoPick", onRcspActionCallback));
    }

    public void getVocalBooster(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetVocalBoosterCmd(), new BooleanRcspActionCallback("getVocalBooster", onRcspActionCallback));
    }

    public void getWindNoiseDetection(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetWindNoiseDetectionCmd(), new BooleanRcspActionCallback("getWindNoiseDetection", onRcspActionCallback));
    }

    public boolean isSupportAdaptiveANC(BluetoothDevice bluetoothDevice) {
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        return deviceInfo != null && deviceInfo.isSupportAdaptiveANC();
    }

    public boolean isSupportDoubleConnection(BluetoothDevice bluetoothDevice) {
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        return deviceInfo != null && deviceInfo.isSupportDoubleConnection();
    }

    public boolean isSupportSceneDenoising(BluetoothDevice bluetoothDevice) {
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        return deviceInfo != null && deviceInfo.isSupportSceneDenoising();
    }

    public boolean isSupportSmartNoPick(BluetoothDevice bluetoothDevice) {
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        return deviceInfo != null && deviceInfo.isSupportSmartNoPick();
    }

    public boolean isSupportVocalBooster(BluetoothDevice bluetoothDevice) {
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        return deviceInfo != null && deviceInfo.isSupportVocalBooster();
    }

    public boolean isSupportWindNoiseDetection(BluetoothDevice bluetoothDevice) {
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        return deviceInfo != null && deviceInfo.isSupportWindNoiseDetection();
    }

    public void modifyDeviceSettingsInfo(BluetoothDevice bluetoothDevice, int i3, byte[] bArr, OnRcspActionCallback<Integer> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetADVInfoCmd(ParseDataUtil.packLTVPacket(i3, bArr)), new CustomRcspActionCallback("modifyDeviceSettingsInfo", onRcspActionCallback, new CommonResponseParser<Integer>() { // from class: com.jieli.bluetooth.impl.rcsp.TwsOpImpl.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public Integer obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                SetADVResponse setADVResponse = (SetADVResponse) ((SetADVInfoCmd) commandBase).getResponse();
                if (setADVResponse == null) {
                    return null;
                }
                return Integer.valueOf(setADVResponse.getResult());
            }
        }));
    }

    public void queryConnectedPhoneBtInfo(BluetoothDevice bluetoothDevice, DeviceBtInfo deviceBtInfo, OnRcspActionCallback<ConnectedBtInfo> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildQueryConnectedPhoneBtInfoCmd(deviceBtInfo), new CustomRcspActionCallback("queryConnectedPhoneBtInfo", onRcspActionCallback, new CommonResponseParser<ConnectedBtInfo>() { // from class: com.jieli.bluetooth.impl.rcsp.TwsOpImpl.4
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public ConnectedBtInfo obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                QueryPhoneBtInfoCmd.Response response;
                if (commandBase == null || commandBase.getStatus() != 0 || commandBase.getId() != 49 || (response = ((QueryPhoneBtInfoCmd) commandBase).getResponse()) == null) {
                    return null;
                }
                return response.getConnectedBtInfo();
            }
        }));
    }

    public void queryDoubleConnectionState(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        getDevSysInfo(bluetoothDevice, -1, 134217728, onRcspActionCallback);
    }

    public void removeOnTwsEventListener(OnTwsEventListener onTwsEventListener) {
        this.f5321a.removeCallback(onTwsEventListener);
    }

    public void setAdaptiveANCData(BluetoothDevice bluetoothDevice, AdaptiveData adaptiveData, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (adaptiveData == null) {
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097, "AdaptiveData is null."));
            }
        } else if (isSupportAdaptiveANC(bluetoothDevice)) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetAdaptiveDataCmd(adaptiveData), new BooleanRcspActionCallback("setAdaptiveANCData", onRcspActionCallback));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4118, "Unsupported function."));
        }
    }

    public void setCurrentVoiceMode(BluetoothDevice bluetoothDevice, VoiceMode voiceMode, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetCurrentVoiceMode(voiceMode), new BooleanRcspActionCallback("setCurrentVoiceMode", onRcspActionCallback));
    }

    public void setDoubleConnectionState(BluetoothDevice bluetoothDevice, DoubleConnectionState doubleConnectionState, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (doubleConnectionState == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        AttrBean attrBeanC = n.c(AttrAndFunCode.SYS_INFO_ATTR_DOUBLE_CONNECT);
        attrBeanC.setAttrData(doubleConnectionState.toData());
        arrayList.add(attrBeanC);
        setDevSysInfo(bluetoothDevice, -1, arrayList, onRcspActionCallback);
    }

    public void setSceneDenoising(BluetoothDevice bluetoothDevice, SceneDenoising sceneDenoising, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (sceneDenoising != null) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetSceneDenoisingCmd(sceneDenoising), new BooleanRcspActionCallback("setSceneDenoising", onRcspActionCallback));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097, "SceneDenoising is null."));
        }
    }

    public void setSmartNoPickParam(BluetoothDevice bluetoothDevice, SmartNoPick smartNoPick, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (smartNoPick != null) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetSmartNoPickCmd(smartNoPick), new BooleanRcspActionCallback("setSmartNoPickParam", onRcspActionCallback));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097, "SmartNoPick is null."));
        }
    }

    public void setVocalBooster(BluetoothDevice bluetoothDevice, VocalBooster vocalBooster, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (vocalBooster != null) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetVocalBoosterCmd(vocalBooster), new BooleanRcspActionCallback("setVocalBooster", onRcspActionCallback));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097, "VocalBooster is null."));
        }
    }

    public void setWindNoiseDetection(BluetoothDevice bluetoothDevice, WindNoiseDetection windNoiseDetection, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (windNoiseDetection != null) {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetWindNoiseDetectionCmd(windNoiseDetection), new BooleanRcspActionCallback("setWindNoiseDetection", onRcspActionCallback));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097, "WindNoiseDetection is null."));
        }
    }

    public void startAdaptiveANC(BluetoothDevice bluetoothDevice, OnAdaptiveANCListener onAdaptiveANCListener) {
        if (bluetoothDevice == null) {
            if (onAdaptiveANCListener != null) {
                onAdaptiveANCListener.onFinish(4097);
                return;
            }
            return;
        }
        if (!isSupportAdaptiveANC(bluetoothDevice)) {
            if (onAdaptiveANCListener != null) {
                onAdaptiveANCListener.onFinish(4118);
                return;
            }
            return;
        }
        AdaptiveANCState adaptiveANCStateA = a(bluetoothDevice);
        if (adaptiveANCStateA != null && adaptiveANCStateA.getState() != 0) {
            JL_Log.i(this.tag, "startAdaptiveANC", "Adaptive ANC is in progress.");
            if (onAdaptiveANCListener != null) {
                onAdaptiveANCListener.onFinish(4113);
                return;
            }
            return;
        }
        AdaptiveData adaptiveData = new AdaptiveData();
        adaptiveData.setOn(true);
        adaptiveData.setState(1);
        AdaptiveANCState adaptiveANCState = new AdaptiveANCState(onAdaptiveANCListener);
        adaptiveANCState.setState(1);
        this.f5322b.put(bluetoothDevice.getAddress(), adaptiveANCState);
        setAdaptiveANCData(bluetoothDevice, adaptiveData, new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.TwsOpImpl.3
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                TwsOpImpl.this.a(bluetoothDevice2, baseError.getSubCode());
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, Boolean bool) {
                AdaptiveANCState adaptiveANCStateA2 = TwsOpImpl.this.a(bluetoothDevice2);
                if (adaptiveANCStateA2 == null || adaptiveANCStateA2.getListener() == null) {
                    return;
                }
                adaptiveANCStateA2.getListener().onStart();
            }
        });
    }

    public void updateConnectedTime(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<Integer> onRcspActionCallback) {
        modifyDeviceSettingsInfo(bluetoothDevice, 7, CHexConver.intToBigBytes(i3), onRcspActionCallback);
    }

    public void updateFunctionValue(BluetoothDevice bluetoothDevice, int i3, byte b3, OnRcspActionCallback<Integer> onRcspActionCallback) {
        modifyDeviceSettingsInfo(bluetoothDevice, i3, new byte[]{b3}, new ModifySettingsCallback(onRcspActionCallback));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (bluetoothDevice == null || commandBase == null) {
            return;
        }
        int id = commandBase.getId();
        boolean z4 = false;
        if (id != 194) {
            if (id != 196) {
                return;
            }
            RequestAdvOpCmd requestAdvOpCmd = (RequestAdvOpCmd) commandBase;
            RequestAdvOpParam requestAdvOpParam = (RequestAdvOpParam) requestAdvOpCmd.getParam();
            if (requestAdvOpParam == null) {
                return;
            }
            this.f5321a.onDeviceRequestOp(bluetoothDevice, requestAdvOpParam.getOp());
            requestAdvOpCmd.setStatus(0);
            requestAdvOpCmd.setParam(null);
            sendCommandResponse(bluetoothDevice, requestAdvOpCmd, null);
            return;
        }
        NotifyAdvInfoParam notifyAdvInfoParam = (NotifyAdvInfoParam) ((NotifyAdvInfoCmd) commandBase).getParam();
        if (notifyAdvInfoParam == null) {
            return;
        }
        this.f5321a.onDeviceBroadcast(bluetoothDevice, TwsUtil.convertBroadcastFromAdvInfo(notifyAdvInfoParam));
        ADVInfoResponse aDVInfoResponseConvertADVInfoFromBroadcast = TwsUtil.convertADVInfoFromBroadcast(notifyAdvInfoParam);
        ADVInfoResponse advInfo = this.statusManager.getAdvInfo(bluetoothDevice);
        boolean z6 = aDVInfoResponseConvertADVInfoFromBroadcast.getLeftDeviceQuantity() > 0 && aDVInfoResponseConvertADVInfoFromBroadcast.getRightDeviceQuantity() > 0;
        if (advInfo != null) {
            if (advInfo.getLeftDeviceQuantity() > 0 && advInfo.getRightDeviceQuantity() > 0) {
                z4 = true;
            }
            if (!TwsUtil.equalsADVInfo(advInfo, aDVInfoResponseConvertADVInfoFromBroadcast)) {
                this.statusManager.updateDeviceAdvInfo(bluetoothDevice, TwsUtil.mergeADVInfo(advInfo, aDVInfoResponseConvertADVInfoFromBroadcast));
            }
            JL_Log.d(this.tag, "handleTwsCmd", "isTwsConnected : " + z6 + ", cacheTwsConnected : " + z4);
            if (z4 != z6) {
                this.f5321a.onTwsStatusChange(bluetoothDevice, z6);
            }
        } else {
            this.statusManager.updateDeviceAdvInfo(bluetoothDevice, aDVInfoResponseConvertADVInfoFromBroadcast);
            this.f5321a.onTwsStatusChange(bluetoothDevice, z6);
        }
        this.deviceAddrManager.updateHistoryBtDeviceInfo(bluetoothDevice, notifyAdvInfoParam.getVid(), notifyAdvInfoParam.getUid(), notifyAdvInfoParam.getPid());
        this.deviceAddrManager.updateHistoryBtDeviceInfo(bluetoothDevice, notifyAdvInfoParam.getVersion(), notifyAdvInfoParam.getDeviceType());
    }

    public final AdaptiveANCState a(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.f5322b.get(bluetoothDevice.getAddress());
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3) {
        AdaptiveANCState adaptiveANCStateA = a(bluetoothDevice);
        if (adaptiveANCStateA != null) {
            if (adaptiveANCStateA.getListener() != null) {
                adaptiveANCStateA.getListener().onFinish(i3);
            }
            this.f5322b.remove(bluetoothDevice.getAddress());
        }
    }
}
