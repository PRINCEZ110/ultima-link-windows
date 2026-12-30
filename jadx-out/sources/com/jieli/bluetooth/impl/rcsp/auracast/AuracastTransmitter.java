package com.jieli.bluetooth.impl.rcsp.auracast;

import a3.n;
import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.auracast.state.DeviceStateData;
import com.jieli.bluetooth.bean.auracast.transmitter.TransmitterSettings;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.bean.command.auracast.response.ReadAuracastBroadcastSettingsResponse;
import com.jieli.bluetooth.bean.command.auracast.response.ResultResponse;
import com.jieli.bluetooth.bean.command.auracast.response.SetAuracastBroadcastSettingsResponse;
import com.jieli.bluetooth.bean.command.auracast.response.SetResult;
import com.jieli.bluetooth.bean.configuration.DeviceConfiguration;
import com.jieli.bluetooth.bean.configuration.DongleConfiguration;
import com.jieli.bluetooth.bean.configuration.SoundBoxConfiguration;
import com.jieli.bluetooth.bean.configuration.TwsHeadsetConfiguration;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice;
import com.jieli.bluetooth.interfaces.rcsp.auracast.basic.OnAuracastDeviceListener;
import com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter;
import com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.OnAuracastTransmitterCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class AuracastTransmitter implements IAuracastTransmitter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IAuracastDevice f5386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RcspOpImpl f5387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CallbackManager f5388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OnAuracastDeviceListener f5389e;

    public static class CallbackManager extends CbBasicHelper<OnAuracastTransmitterCallback> implements OnAuracastTransmitterCallback {
        public CallbackManager() {
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.OnAuracastTransmitterCallback
        public void onLoginChange(final BluetoothDevice bluetoothDevice, final boolean z4) {
            postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.i
                @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
                public final void onCallback(Object obj) {
                    ((OnAuracastTransmitterCallback) obj).onLoginChange(bluetoothDevice, z4);
                }
            });
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.OnAuracastTransmitterCallback
        public void onTransmitterSettings(BluetoothDevice bluetoothDevice, int[] iArr, TransmitterSettings transmitterSettings) {
            postCbEvent(new a(bluetoothDevice, iArr, transmitterSettings, 1));
        }
    }

    public class ResultRcspCallback extends CustomRcspActionCallback<Integer> {
        public ResultRcspCallback(String str, String str2, OnRcspActionCallback<Integer> onRcspActionCallback) {
            super(str, str2, onRcspActionCallback, new IResponseParser<Integer>() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastTransmitter.ResultRcspCallback.1
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    return 0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public Integer obtainResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    if (!(commandBase instanceof AuracastAssistantCmd) || commandBase.getStatus() != 0) {
                        return -1;
                    }
                    AuracastAssistantCmd.Response response = ((AuracastAssistantCmd) commandBase).getResponse();
                    if (!(response instanceof ResultResponse)) {
                        return -1;
                    }
                    ResultResponse resultResponse = (ResultResponse) response;
                    int result = resultResponse.getResult();
                    int op = resultResponse.getOp();
                    if (op == 32) {
                        auracastTransmitter.a(bluetoothDevice, result == 0 || result == 2);
                    } else if (op == 33 && result == 0) {
                        auracastTransmitter.a(bluetoothDevice, false);
                    }
                    return Integer.valueOf(result);
                }
            });
        }
    }

    public AuracastTransmitter(IAuracastDevice iAuracastDevice) {
        String simpleName = getClass().getSimpleName();
        this.f5385a = simpleName;
        OnAuracastDeviceListener onAuracastDeviceListener = new OnAuracastDeviceListener() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.h
            @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.OnAuracastDeviceListener
            public final void onAuracstDeviceStateChange(BluetoothDevice bluetoothDevice, int[] iArr, DeviceStateData deviceStateData) {
                this.f5408a.a(bluetoothDevice, iArr, deviceStateData);
            }
        };
        this.f5389e = onAuracastDeviceListener;
        this.f5386b = iAuracastDevice;
        this.f5387c = iAuracastDevice.getRcspOp();
        this.f5388d = new CallbackManager();
        iAuracastDevice.addOnAuracastDeviceListener(onAuracastDeviceListener);
        JL_Log.i(simpleName, "init", "clazz : " + this);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void addOnAuracastTransmitterCallback(OnAuracastTransmitterCallback onAuracastTransmitterCallback) {
        this.f5388d.addCallback(onAuracastTransmitterCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void destroy() {
        this.f5388d.release();
        this.f5386b.removeOnAuracastDeviceListener(this.f5389e);
        JL_Log.i(this.f5385a, "destroy", "clazz : " + this);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public BluetoothDevice getDevice() {
        return this.f5386b.getDevice();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public TransmitterSettings getTransmitterSettings() {
        DeviceInfo deviceInfo = this.f5387c.getDeviceInfo(getDevice());
        if (deviceInfo == null) {
            return null;
        }
        return deviceInfo.getTransmitterSettings();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public boolean isLogin() {
        DeviceStateData deviceState = this.f5386b.getDeviceState();
        return deviceState != null && deviceState.getLoginState() == 1;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public boolean isSupportAuracastTransmitter() {
        DeviceConfiguration deviceConfigure = this.f5387c.getStatusManager().getDeviceConfigure(getDevice());
        if (deviceConfigure instanceof TwsHeadsetConfiguration) {
            TwsHeadsetConfiguration twsHeadsetConfiguration = (TwsHeadsetConfiguration) deviceConfigure;
            return twsHeadsetConfiguration.isSupportAuracast() && twsHeadsetConfiguration.isSupportAuracastTransmitter();
        }
        if (deviceConfigure instanceof SoundBoxConfiguration) {
            SoundBoxConfiguration soundBoxConfiguration = (SoundBoxConfiguration) deviceConfigure;
            return soundBoxConfiguration.isSupportAuracast() && soundBoxConfiguration.isSupportAuracastTransmitter();
        }
        if (deviceConfigure instanceof DongleConfiguration) {
            DongleConfiguration dongleConfiguration = (DongleConfiguration) deviceConfigure;
            if (dongleConfiguration.isSupportAuracast() && dongleConfiguration.isSupportAuracastTransmitter()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void login(String str, OnRcspActionCallback<Integer> onRcspActionCallback) {
        BluetoothDevice device = getDevice();
        if (isSupportAuracastTransmitter()) {
            this.f5387c.sendRcspCommand(device, AuracastAssistantCmd.buildLoginCmd(str), new ResultRcspCallback(this.f5385a, "login", onRcspActionCallback));
        } else {
            n.s(4118, this.f5385a, "login", onRcspActionCallback, device);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void modifyLoginPassword(String str, String str2, OnRcspActionCallback<Integer> onRcspActionCallback) {
        BluetoothDevice device = getDevice();
        if (isSupportAuracastTransmitter()) {
            this.f5387c.sendRcspCommand(device, AuracastAssistantCmd.buildModifyLoginPwdCmd(str, str2), new ResultRcspCallback(this.f5385a, "modifyLoginPassword", onRcspActionCallback));
        } else {
            n.s(4118, this.f5385a, "modifyLoginPassword", onRcspActionCallback, device);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void readConfiguration(int[] iArr, OnRcspActionCallback<TransmitterSettings> onRcspActionCallback) {
        BluetoothDevice device = getDevice();
        if (isSupportAuracastTransmitter()) {
            this.f5387c.sendRcspCommand(device, AuracastAssistantCmd.buildReadDeviceStateCmd(iArr), new CustomRcspActionCallback(this.f5385a, "readConfiguration", onRcspActionCallback, new IResponseParser<TransmitterSettings>() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastTransmitter.1
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    return 0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public TransmitterSettings obtainResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    if (!(commandBase instanceof AuracastAssistantCmd) || commandBase.getStatus() != 0) {
                        return null;
                    }
                    AuracastAssistantCmd.Response response = ((AuracastAssistantCmd) commandBase).getResponse();
                    if (!(response instanceof ReadAuracastBroadcastSettingsResponse)) {
                        return null;
                    }
                    ReadAuracastBroadcastSettingsResponse readAuracastBroadcastSettingsResponse = (ReadAuracastBroadcastSettingsResponse) response;
                    TransmitterSettings transmitterSettings = readAuracastBroadcastSettingsResponse.getTransmitterSettings();
                    DeviceInfo deviceInfo = AuracastTransmitter.this.f5387c.getDeviceInfo(bluetoothDevice);
                    if (deviceInfo != null) {
                        deviceInfo.setTransmitterSettings(transmitterSettings);
                    }
                    AuracastTransmitter.this.f5388d.onTransmitterSettings(bluetoothDevice, readAuracastBroadcastSettingsResponse.getTypeArray(), transmitterSettings);
                    return transmitterSettings;
                }
            }));
        } else {
            n.s(4118, this.f5385a, "readConfiguration", onRcspActionCallback, device);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void reboot(OnRcspActionCallback<Boolean> onRcspActionCallback) {
        BluetoothDevice device = getDevice();
        if (isSupportAuracastTransmitter()) {
            this.f5387c.sendRcspCommand(device, AuracastAssistantCmd.buildRebootCmd(), new BooleanRcspActionCallback(this.f5385a, "reboot", onRcspActionCallback));
        } else {
            n.s(4118, this.f5385a, "reboot", onRcspActionCallback, device);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void removeOnAuracastTransmitterCallback(OnAuracastTransmitterCallback onAuracastTransmitterCallback) {
        this.f5388d.removeCallback(onAuracastTransmitterCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void reset(OnRcspActionCallback<Boolean> onRcspActionCallback) {
        BluetoothDevice device = getDevice();
        if (isSupportAuracastTransmitter()) {
            this.f5387c.sendRcspCommand(device, AuracastAssistantCmd.buildResetCmd(), new BooleanRcspActionCallback(this.f5385a, "reset", onRcspActionCallback));
        } else {
            n.s(4118, this.f5385a, "reset", onRcspActionCallback, device);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void setConfiguration(TransmitterSettings transmitterSettings, OnRcspActionCallback<List<SetResult>> onRcspActionCallback) {
        BluetoothDevice device = getDevice();
        if (isSupportAuracastTransmitter()) {
            this.f5387c.sendRcspCommand(device, AuracastAssistantCmd.buildSetAuracastBroadcastSettingsCmd(transmitterSettings), new CustomRcspActionCallback(this.f5385a, "setConfiguration", onRcspActionCallback, new IResponseParser<List<SetResult>>() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastTransmitter.2
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    return 0;
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public List<SetResult> obtainResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                    if (!(commandBase instanceof AuracastAssistantCmd) || commandBase.getStatus() != 0) {
                        return new ArrayList();
                    }
                    AuracastAssistantCmd.Response response = ((AuracastAssistantCmd) commandBase).getResponse();
                    return !(response instanceof SetAuracastBroadcastSettingsResponse) ? new ArrayList() : ((SetAuracastBroadcastSettingsResponse) response).getResults();
                }
            }));
        } else {
            n.s(4118, this.f5385a, "setConfiguration", onRcspActionCallback, device);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void shutdown(OnRcspActionCallback<Boolean> onRcspActionCallback) {
        BluetoothDevice device = getDevice();
        if (isSupportAuracastTransmitter()) {
            this.f5387c.sendRcspCommand(device, AuracastAssistantCmd.buildShutdownCmd(), new BooleanRcspActionCallback(this.f5385a, "shutdown", onRcspActionCallback));
        } else {
            n.s(4118, this.f5385a, "shutdown", onRcspActionCallback, device);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, boolean z4) {
        DeviceStateData deviceState = this.f5386b.getDeviceState();
        if (deviceState == null) {
            deviceState = new DeviceStateData();
        }
        deviceState.setLoginState(z4 ? 1 : 0);
        DeviceInfo deviceInfo = this.f5387c.getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null) {
            deviceInfo.setDeviceStateData(deviceState);
        }
        this.f5388d.onLoginChange(bluetoothDevice, z4);
    }

    public final /* synthetic */ void a(BluetoothDevice bluetoothDevice, int[] iArr, DeviceStateData deviceStateData) {
        if (CommonUtil.hasType(iArr, 1)) {
            a(bluetoothDevice, deviceStateData.getLoginState() == 1);
        }
    }
}
