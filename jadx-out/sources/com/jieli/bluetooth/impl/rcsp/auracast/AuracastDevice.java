package com.jieli.bluetooth.impl.rcsp.auracast;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.auracast.state.DeviceStateData;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.bean.command.auracast.param.NotifyDeviceStateParam;
import com.jieli.bluetooth.bean.command.auracast.response.ReadDeviceStateResponse;
import com.jieli.bluetooth.bean.configuration.DeviceConfiguration;
import com.jieli.bluetooth.bean.configuration.DongleConfiguration;
import com.jieli.bluetooth.bean.configuration.SoundBoxConfiguration;
import com.jieli.bluetooth.bean.configuration.TwsHeadsetConfiguration;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.impl.rcsp.BaseFunction;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice;
import com.jieli.bluetooth.interfaces.rcsp.auracast.basic.OnAuracastDeviceListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;

/* JADX INFO: loaded from: classes.dex */
class AuracastDevice extends BaseFunction implements IAuracastDevice {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f5348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AuracastDeviceListenerHelper f5349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OnRcspCallback f5350c;

    public static final class AuracastDeviceListenerHelper extends CbBasicHelper<OnAuracastDeviceListener> implements OnAuracastDeviceListener {
        public AuracastDeviceListenerHelper() {
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.OnAuracastDeviceListener
        public void onAuracstDeviceStateChange(BluetoothDevice bluetoothDevice, int[] iArr, DeviceStateData deviceStateData) {
            postCbEvent(new a(bluetoothDevice, iArr, deviceStateData, 0));
        }
    }

    public AuracastDevice(RcspOpImpl rcspOpImpl) {
        this(rcspOpImpl, null);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice
    public void addOnAuracastDeviceListener(OnAuracastDeviceListener onAuracastDeviceListener) {
        this.f5349b.addCallback(onAuracastDeviceListener);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BaseFunction, com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice, com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void destroy() {
        super.destroy();
        this.f5349b.release();
        this.rcspOp.unregisterOnRcspCallback(this.f5350c);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice, com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public BluetoothDevice getDevice() {
        return this.f5348a;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice
    public DeviceStateData getDeviceState() {
        DeviceInfo deviceInfo = this.rcspOp.getDeviceInfo(getDevice());
        if (deviceInfo == null) {
            return null;
        }
        return deviceInfo.getDeviceStateData();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice
    public RcspOpImpl getRcspOp() {
        return this.rcspOp;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice
    public boolean isSupportAuracast() {
        DeviceConfiguration deviceConfigure = this.rcspOp.getStatusManager().getDeviceConfigure(getDevice());
        if (deviceConfigure instanceof TwsHeadsetConfiguration) {
            return ((TwsHeadsetConfiguration) deviceConfigure).isSupportAuracast();
        }
        if (deviceConfigure instanceof SoundBoxConfiguration) {
            return ((SoundBoxConfiguration) deviceConfigure).isSupportAuracast();
        }
        if (deviceConfigure instanceof DongleConfiguration) {
            return ((DongleConfiguration) deviceConfigure).isSupportAuracast();
        }
        return false;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice
    public void readDeviceStatus(int[] iArr, OnRcspActionCallback<DeviceStateData> onRcspActionCallback) {
        this.rcspOp.sendRcspCommand(getDevice(), AuracastAssistantCmd.buildReadDeviceStateCmd(iArr), new CustomRcspActionCallback(this.tag, "readDeviceStatus", onRcspActionCallback, new IResponseParser<DeviceStateData>() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastDevice.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public DeviceStateData obtainResult(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase == null || commandBase.getStatus() != 0 || !(commandBase instanceof AuracastAssistantCmd)) {
                    return null;
                }
                AuracastAssistantCmd.Response response = ((AuracastAssistantCmd) commandBase).getResponse();
                if (!(response instanceof ReadDeviceStateResponse)) {
                    return null;
                }
                DeviceStateData deviceStateData = ((ReadDeviceStateResponse) response).getDeviceStateData();
                AuracastDevice.this.a(bluetoothDevice, deviceStateData);
                return deviceStateData;
            }
        }));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice
    public void removeOnAuracastDeviceListener(OnAuracastDeviceListener onAuracastDeviceListener) {
        this.f5349b.removeCallback(onAuracastDeviceListener);
    }

    public AuracastDevice(RcspOpImpl rcspOpImpl, BluetoothDevice bluetoothDevice) {
        super(rcspOpImpl);
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.bluetooth.impl.rcsp.auracast.AuracastDevice.2
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                AuracastAssistantCmd.Param param;
                if ((commandBase instanceof AuracastAssistantCmd) && (param = ((AuracastAssistantCmd) commandBase).getParam()) != null && param.getOp() == 3 && (param instanceof NotifyDeviceStateParam)) {
                    AuracastDevice.this.a(bluetoothDevice2, ((NotifyDeviceStateParam) param).getDeviceStateData());
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspInit(BluetoothDevice bluetoothDevice2, int i3) {
                super.onRcspInit(bluetoothDevice2, i3);
            }
        };
        this.f5350c = onRcspCallback;
        this.f5348a = bluetoothDevice == null ? rcspOpImpl.getConnectedDevice() : bluetoothDevice;
        this.f5349b = new AuracastDeviceListenerHelper();
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
    }

    public final void a(BluetoothDevice bluetoothDevice, DeviceStateData deviceStateData) {
        if (bluetoothDevice == null || deviceStateData == null) {
            return;
        }
        DeviceInfo deviceInfo = this.rcspOp.getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null) {
            deviceInfo.setDeviceStateData(deviceStateData);
        }
        this.f5349b.onAuracstDeviceStateChange(bluetoothDevice, deviceStateData.getTypeArray(), deviceStateData);
    }
}
