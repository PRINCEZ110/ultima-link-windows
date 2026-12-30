package com.jieli.bluetooth.impl.rcsp;

import a3.n;
import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.base.AttrBean;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.configuration.GetDevConfigureCmd;
import com.jieli.bluetooth.bean.configuration.DeviceConfiguration;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.interfaces.rcsp.IBasicOp;
import com.jieli.bluetooth.interfaces.rcsp.IRcspOp;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CommonResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener;
import com.jieli.bluetooth.tool.DeviceAddrManager;
import com.jieli.bluetooth.tool.DeviceStatusManager;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommandBuilder;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class BasicOpImpl implements IRcspOp, IBasicOp {
    protected final DeviceAddrManager deviceAddrManager;
    protected final RcspOpImpl rcspOp;
    protected final DeviceStatusManager statusManager;
    protected final String tag;

    public BasicOpImpl(RcspOpImpl rcspOpImpl) {
        String simpleName = getClass().getSimpleName();
        this.tag = simpleName;
        this.rcspOp = (RcspOpImpl) CommonUtil.checkNotNull(rcspOpImpl, "IRcspOp can not be null.");
        this.statusManager = rcspOpImpl.getStatusManager();
        this.deviceAddrManager = DeviceAddrManager.getInstance();
        JL_Log.d(simpleName, "init", "clazz : " + this);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void configure(BluetoothOption bluetoothOption) {
        this.rcspOp.configure(bluetoothOption);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public void destroy() {
        JL_Log.d(this.tag, "destroy", "");
        release();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public BluetoothOption getBluetoothOption() {
        return this.rcspOp.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public void getCurrentDevModeInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        getDevSysInfo(bluetoothDevice, -1, 64, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public void getDevStorageInfo(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        getDevSysInfo(bluetoothDevice, -1, 4, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public void getDevSysInfo(BluetoothDevice bluetoothDevice, int i3, int i6, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetSysInfoCmd(CHexConver.intToByte(i3), i6), new BooleanRcspActionCallback("getDevSysInfo", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public DeviceConfiguration getDeviceConfiguration(BluetoothDevice bluetoothDevice) {
        return this.rcspOp.getDeviceConfiguration(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public DeviceInfo getDeviceInfo() {
        return this.rcspOp.getDeviceInfo();
    }

    public RcspOpImpl getRcspOp() {
        return this.rcspOp;
    }

    public DeviceStatusManager getStatusManager() {
        return this.statusManager;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public boolean isRcspInit() {
        return this.rcspOp.isRcspInit();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public void readDeviceConfiguration(BluetoothDevice bluetoothDevice, OnRcspActionCallback<DeviceConfiguration> onRcspActionCallback) {
        DeviceConfiguration deviceConfigure = this.statusManager.getDeviceConfigure(bluetoothDevice);
        if (deviceConfigure != null) {
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onSuccess(bluetoothDevice, deviceConfigure);
                return;
            }
            return;
        }
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            n.s(8198, this.tag, "readDeviceConfiguration", onRcspActionCallback, bluetoothDevice);
        } else if (deviceInfo.getSysExpandFunc().isSupportDevConfigure()) {
            sendRcspCommand(bluetoothDevice, new GetDevConfigureCmd(), new CustomRcspActionCallback("readDeviceConfiguration", onRcspActionCallback, new IResponseParser<DeviceConfiguration>() { // from class: com.jieli.bluetooth.impl.rcsp.BasicOpImpl.2
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    return 0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public DeviceConfiguration obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    if (commandBase == null || commandBase.getStatus() != 0 || commandBase.getResponse() == null) {
                        return null;
                    }
                    DeviceConfiguration deviceConfiguration = ((GetDevConfigureCmd.Response) ((GetDevConfigureCmd) commandBase).getResponse()).getDeviceConfiguration();
                    BasicOpImpl.this.statusManager.updateDeviceConfigure(bluetoothDevice2, deviceConfiguration);
                    return deviceConfiguration;
                }
            }));
        } else {
            n.s(4118, this.tag, "readDeviceConfiguration", onRcspActionCallback, bluetoothDevice);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public void rebootDevice(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildRebootCmd(), new BooleanRcspActionCallback("rebootDevice", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void registerOnRcspCallback(OnRcspCallback onRcspCallback) {
        this.rcspOp.registerOnRcspCallback(onRcspCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void registerOnRcspEventListener(OnRcspEventListener onRcspEventListener) {
        this.rcspOp.registerOnRcspEventListener(onRcspEventListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void release() {
        JL_Log.i(this.tag, "release", "clazz : " + this);
        this.rcspOp.release();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public void requestDeviceInfo(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<DeviceInfo> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetDeviceInfoCmd(i3), new CustomRcspActionCallback("requestDeviceInfo", onRcspActionCallback, new CommonResponseParser<DeviceInfo>() { // from class: com.jieli.bluetooth.impl.rcsp.BasicOpImpl.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public DeviceInfo obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                return BasicOpImpl.this.getDeviceInfo(bluetoothDevice2);
            }
        }));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void sendCommandAsync(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, RcspCommandCallback rcspCommandCallback) {
        this.rcspOp.sendCommandAsync(bluetoothDevice, commandBase, i3, rcspCommandCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void sendCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase, RcspCommandCallback rcspCommandCallback) {
        this.rcspOp.sendCommandResponse(bluetoothDevice, commandBase, rcspCommandCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void sendRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, RcspCommandCallback rcspCommandCallback) {
        this.rcspOp.sendRcspCommand(bluetoothDevice, commandBase, i3, rcspCommandCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void sendRcspResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        this.rcspOp.sendRcspResponse(bluetoothDevice, commandBase);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public void setDevSysInfo(BluetoothDevice bluetoothDevice, int i3, List<AttrBean> list, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetSysInfoCmd(CHexConver.intToByte(i3), list), new BooleanRcspActionCallback("setDevSysInfo", onRcspActionCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void switchConnectedDevice(BluetoothDevice bluetoothDevice) {
        this.rcspOp.switchConnectedDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IBasicOp
    public void switchDeviceMode(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        Integer num;
        if (i3 == 0) {
            num = 0;
        } else if (i3 == 1) {
            num = 1;
        } else if (i3 == 2) {
            num = 2;
        } else if (i3 == 3) {
            num = 3;
        } else if (i3 == 4) {
            num = 4;
        } else if (i3 != 8) {
            num = i3 != 9 ? null : 6;
        } else {
            num = 5;
        }
        if (num == null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(4097, "undefined mode"));
        } else {
            sendRcspCommand(bluetoothDevice, CommandBuilder.buildSwitchModeCmd(CHexConver.intToByte(num.intValue())), new BooleanRcspActionCallback("switchDeviceMode", onRcspActionCallback));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void unregisterOnRcspCallback(OnRcspCallback onRcspCallback) {
        this.rcspOp.unregisterOnRcspCallback(onRcspCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void unregisterOnRcspEventListener(OnRcspEventListener onRcspEventListener) {
        this.rcspOp.unregisterOnRcspEventListener(onRcspEventListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public DeviceInfo getDeviceInfo(BluetoothDevice bluetoothDevice) {
        return this.rcspOp.getDeviceInfo(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public boolean isRcspInit(BluetoothDevice bluetoothDevice) {
        return this.rcspOp.isRcspInit(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void sendRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase, RcspCommandCallback rcspCommandCallback) {
        this.rcspOp.sendRcspCommand(bluetoothDevice, commandBase, rcspCommandCallback);
    }
}
