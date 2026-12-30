package com.jieli.filebrowse.impl;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.AttrBean;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.GetSysInfoCmd;
import com.jieli.bluetooth.bean.command.UpdateSysInfoCmd;
import com.jieli.bluetooth.bean.command.data.DataCmd;
import com.jieli.bluetooth.bean.command.file_op.StopFileBrowseCmd;
import com.jieli.bluetooth.bean.command.file_op.StopLrcGetCmd;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.device.status.DevStorageInfo;
import com.jieli.bluetooth.bean.parameter.DataParam;
import com.jieli.bluetooth.bean.parameter.StopFileBrowseParam;
import com.jieli.bluetooth.bean.parameter.UpdateSysInfoParam;
import com.jieli.bluetooth.bean.response.SysInfoResponse;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.utils.CommandBuilder;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.filebrowse.bean.SDCardBean;
import com.jieli.filebrowse.interfaces.OnFileBrowseCallback;
import com.jieli.filebrowse.interfaces.lrc.OnLrcCallback;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RcspFileBrowseHandler extends OnRcspCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f6095d = "RcspFileBrowseHandler";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcspOpImpl f6096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OnFileBrowseCallback f6097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OnLrcCallback f6098c;

    public RcspFileBrowseHandler(RcspOpImpl rcspOpImpl, OnFileBrowseCallback onFileBrowseCallback, OnLrcCallback onLrcCallback) {
        this.f6096a = rcspOpImpl;
        this.f6097b = onFileBrowseCallback;
        this.f6098c = onLrcCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        OnLrcCallback onLrcCallback;
        if (commandBase == null) {
            return;
        }
        int id = commandBase.getId();
        if (id == 9) {
            UpdateSysInfoParam updateSysInfoParam = (UpdateSysInfoParam) ((UpdateSysInfoCmd) commandBase).getParam();
            if ((updateSysInfoParam.getFunction() & 255) == 255) {
                for (AttrBean attrBean : updateSysInfoParam.getAttrBeanList()) {
                    if ((attrBean.getType() & 255) == 2) {
                        a(bluetoothDevice, attrBean);
                    }
                }
                return;
            }
            return;
        }
        if (id != 13) {
            if (id != 16) {
                return;
            }
            StopLrcGetCmd stopLrcGetCmd = (StopLrcGetCmd) commandBase;
            int status = stopLrcGetCmd.getStatus();
            if (status != 0 && (onLrcCallback = this.f6098c) != null) {
                onLrcCallback.onLrcReadFailed(status);
            }
            stopLrcGetCmd.setStatus(0);
            this.f6096a.sendCommandResponse(bluetoothDevice, stopLrcGetCmd, null);
            return;
        }
        StopFileBrowseCmd stopFileBrowseCmd = (StopFileBrowseCmd) commandBase;
        byte reason = ((StopFileBrowseParam) stopFileBrowseCmd.getParam()).getReason();
        if (reason == 0 || reason == 1) {
            JL_Log.d(f6095d, "handlerFileBrowseCmd", "reason : " + ((int) reason));
            OnFileBrowseCallback onFileBrowseCallback = this.f6097b;
            if (onFileBrowseCallback != null) {
                onFileBrowseCallback.onFileReadStop(reason == 1);
            }
        } else if (reason != 2) {
            OnFileBrowseCallback onFileBrowseCallback2 = this.f6097b;
            if (onFileBrowseCallback2 != null) {
                onFileBrowseCallback2.onFileReadFailed(reason);
            }
        } else {
            OnFileBrowseCallback onFileBrowseCallback3 = this.f6097b;
            if (onFileBrowseCallback3 != null) {
                onFileBrowseCallback3.onPlayCallback(true);
            }
        }
        stopFileBrowseCmd.setStatus(0);
        this.f6096a.sendCommandResponse(bluetoothDevice, stopFileBrowseCmd, null);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
    public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
        OnFileBrowseCallback onFileBrowseCallback = this.f6097b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onBluetoothConnectionChange(bluetoothDevice, i3);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
    public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        b(bluetoothDevice, commandBase);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
    public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        a(bluetoothDevice, commandBase);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
    public void onRcspInit(BluetoothDevice bluetoothDevice, int i3) {
        if (i3 != 0) {
            return;
        }
        a(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
    public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
        OnFileBrowseCallback onFileBrowseCallback = this.f6097b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onSdCardChange(new ArrayList());
        }
        a(bluetoothDevice);
    }

    public final void a(BluetoothDevice bluetoothDevice) {
        this.f6096a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetPublicSysInfoCmd(4), new RcspCommandCallback() { // from class: com.jieli.filebrowse.impl.RcspFileBrowseHandler.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                SysInfoResponse sysInfoResponse;
                GetSysInfoCmd getSysInfoCmd = (GetSysInfoCmd) commandBase;
                if (getSysInfoCmd.getStatus() != 0 || (sysInfoResponse = (SysInfoResponse) getSysInfoCmd.getResponse()) == null || sysInfoResponse.getAttrs() == null) {
                    return;
                }
                for (AttrBean attrBean : sysInfoResponse.getAttrs()) {
                    if ((attrBean.getType() & 255) == 2) {
                        RcspFileBrowseHandler.this.a(bluetoothDevice2, attrBean);
                    }
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                JL_Log.w(RcspFileBrowseHandler.f6095d, "syncDeviceStorageStatus", "onErrCode : " + baseError);
            }
        });
    }

    public final void a(BluetoothDevice bluetoothDevice, AttrBean attrBean) {
        if ((attrBean.getType() & 255) != 2) {
            return;
        }
        DevStorageInfo devStorageInfo = new DevStorageInfo();
        int data = devStorageInfo.parseData(attrBean.getAttrData());
        JL_Log.d(f6095d, "handleDeviceStorageState", "size : " + data);
        List<SDCardBean> storageStates = devStorageInfo.getStorageStates();
        ArrayList arrayList = new ArrayList();
        DeviceInfo deviceInfo = this.f6096a.getDeviceInfo(bluetoothDevice);
        for (SDCardBean sDCardBean : storageStates) {
            if (sDCardBean != null) {
                sDCardBean.setDevice(bluetoothDevice);
                JL_Log.d(f6095d, "handleDeviceStorageState", sDCardBean.toString());
                if (sDCardBean.getIndex() == 0 && deviceInfo != null && deviceInfo.isSupportUsb()) {
                    arrayList.add(sDCardBean);
                } else if (sDCardBean.getIndex() == 1 && deviceInfo != null && deviceInfo.isSupportSd0()) {
                    arrayList.add(sDCardBean);
                } else if (sDCardBean.getIndex() == 2 && deviceInfo != null && deviceInfo.isSupportSd1()) {
                    arrayList.add(sDCardBean);
                } else {
                    arrayList.add(sDCardBean);
                }
            }
        }
        OnFileBrowseCallback onFileBrowseCallback = this.f6097b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onSdCardChange(arrayList);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        OnLrcCallback onLrcCallback;
        if (commandBase == null || commandBase.getId() != 1) {
            return;
        }
        DataParam param = ((DataCmd) commandBase).getParam();
        int xmOpCode = param.getXmOpCode();
        if (xmOpCode != 12) {
            if (xmOpCode == 15 && (onLrcCallback = this.f6098c) != null) {
                onLrcCallback.onLrcDataReceive(param.getData());
                return;
            }
            return;
        }
        OnFileBrowseCallback onFileBrowseCallback = this.f6097b;
        if (onFileBrowseCallback != null) {
            onFileBrowseCallback.onFileDataReceive(param.getData());
        }
    }
}
