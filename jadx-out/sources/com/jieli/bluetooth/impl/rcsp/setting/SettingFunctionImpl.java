package com.jieli.bluetooth.impl.rcsp.setting;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.setting.PublicSettingsCmd;
import com.jieli.bluetooth.bean.settings.SettingData;
import com.jieli.bluetooth.bean.settings.v0.SettingFunction;
import com.jieli.bluetooth.impl.rcsp.BaseFunction;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.setting.ISettingFunction;
import com.jieli.bluetooth.interfaces.rcsp.setting.OnSettingFunctionListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.bluetooth.utils.JL_Log;

/* JADX INFO: loaded from: classes.dex */
public class SettingFunctionImpl extends BaseFunction implements ISettingFunction {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile SettingFunctionImpl f5566c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CallbackManager f5567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OnRcspCallback f5568b;

    public static class CallbackManager extends CbBasicHelper<OnSettingFunctionListener> implements OnSettingFunctionListener {
        public CallbackManager(Handler handler) {
            super(handler);
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.setting.OnSettingFunctionListener
        public void onSettingData(BluetoothDevice bluetoothDevice, SettingData settingData) {
            postCbEvent(new a(bluetoothDevice, settingData, 0));
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.setting.OnSettingFunctionListener
        public void onSettingFunction(BluetoothDevice bluetoothDevice, SettingFunction settingFunction) {
            postCbEvent(new a(bluetoothDevice, settingFunction, 1));
        }
    }

    public SettingFunctionImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.bluetooth.impl.rcsp.setting.SettingFunctionImpl.2
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                PublicSettingsCmd publicSettingsCmd;
                PublicSettingsCmd.Param param;
                if (bluetoothDevice == null || commandBase == null || commandBase.getId() != 51 || (param = (publicSettingsCmd = (PublicSettingsCmd) commandBase).getParam()) == null) {
                    return;
                }
                SettingData settingData = param.getSettingData();
                SettingFunctionImpl.this.f5567a.onSettingData(bluetoothDevice, settingData);
                JL_Log.d(((BaseFunction) SettingFunctionImpl.this).tag, "onDeviceCommand", "settingData : " + settingData);
                if (settingData instanceof SettingFunction) {
                    SettingFunction settingFunction = (SettingFunction) settingData;
                    JL_Log.d(((BaseFunction) SettingFunctionImpl.this).tag, "onDeviceCommand", "settingFunction : " + settingFunction);
                    SettingFunctionImpl.this.f5567a.onSettingFunction(bluetoothDevice, settingFunction);
                }
                if (publicSettingsCmd.getType() == 2) {
                    publicSettingsCmd.setParam(new PublicSettingsCmd.ResultParam(0));
                    publicSettingsCmd.setStatus(0);
                    ((BaseFunction) SettingFunctionImpl.this).rcspOp.sendCommandResponse(bluetoothDevice, publicSettingsCmd, null);
                }
            }
        };
        this.f5568b = onRcspCallback;
        this.f5567a = new CallbackManager(this.uiHandler);
        this.rcspOp.registerOnRcspCallback(onRcspCallback);
    }

    public static SettingFunctionImpl instance(RcspOpImpl rcspOpImpl) {
        if (f5566c == null) {
            synchronized (SettingFunctionImpl.class) {
                try {
                    if (f5566c == null) {
                        f5566c = new SettingFunctionImpl(rcspOpImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5566c;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.setting.ISettingFunction
    public void addOnSettingFunctionListener(OnSettingFunctionListener onSettingFunctionListener) {
        this.f5567a.addCallback(onSettingFunctionListener);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BaseFunction, com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice, com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void destroy() {
        super.destroy();
        this.rcspOp.unregisterOnRcspCallback(this.f5568b);
        this.f5567a.release();
        f5566c = null;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.setting.ISettingFunction
    public void removeOnSettingFunctionListener(OnSettingFunctionListener onSettingFunctionListener) {
        this.f5567a.removeCallback(onSettingFunctionListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.setting.ISettingFunction
    public void settingFunction(BluetoothDevice bluetoothDevice, PublicSettingsCmd.Param param, OnRcspActionCallback<PublicSettingsCmd.Response> onRcspActionCallback) {
        this.rcspOp.sendRcspCommand(bluetoothDevice, new PublicSettingsCmd(param), new CustomRcspActionCallback("settingFunction", onRcspActionCallback, new IResponseParser<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.setting.SettingFunctionImpl.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public PublicSettingsCmd.Response obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (commandBase == null || commandBase.getStatus() != 0) {
                    return null;
                }
                return ((PublicSettingsCmd) commandBase).getResponse();
            }
        }));
    }
}
