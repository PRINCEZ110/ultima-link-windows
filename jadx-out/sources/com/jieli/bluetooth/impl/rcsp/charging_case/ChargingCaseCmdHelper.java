package com.jieli.bluetooth.impl.rcsp.charging_case;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.charging_case.ChargingCaseInfo;
import com.jieli.bluetooth.bean.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.bluetooth.bean.response.flash.ExternalFlashIOCtrlResponse;
import com.jieli.bluetooth.bean.response.flash.FlashFileResponse;
import com.jieli.bluetooth.bean.response.flash.GetFlashFileInfoResponse;
import com.jieli.bluetooth.bean.settings.v0.ResourceInfo;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.impl.rcsp.file.FileOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanFlashOpCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomFlashOpCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.filebrowse.bean.File;
import com.jieli.filebrowse.bean.Folder;
import com.jieli.filebrowse.bean.SDCardBean;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class ChargingCaseCmdHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5411a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RcspOpImpl f5412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FileOpImpl f5413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, ChargingCaseInfo> f5414d;

    public ChargingCaseCmdHelper(RcspOpImpl rcspOpImpl, FileOpImpl fileOpImpl, Map<String, ChargingCaseInfo> map) {
        this.f5412b = rcspOpImpl;
        this.f5413c = fileOpImpl;
        this.f5414d = map;
    }

    public ResourceInfo findResourceByPath(BluetoothDevice bluetoothDevice, String str) {
        Folder currentFolder;
        File childFile;
        SDCardBean onlineFlash = getOnlineFlash(bluetoothDevice);
        if (onlineFlash == null || (currentFolder = this.f5413c.getCurrentFolder(onlineFlash)) == null || (childFile = currentFolder.getChildFile(str)) == null) {
            return null;
        }
        return new ResourceInfo(onlineFlash.getDevHandler(), childFile.getCluster(), a(bluetoothDevice, childFile), childFile.getRelativePath());
    }

    public void getDialBgInfo(BluetoothDevice bluetoothDevice, ResourceInfo resourceInfo, OnRcspActionCallback<ResourceInfo> onRcspActionCallback) {
        this.f5412b.sendRcspCommand(bluetoothDevice, ExternalFlashIOCtrlCmd.buildGetDialBgInfoCmd(resourceInfo.getFilePath()), new CustomFlashOpCallback(this.f5411a, "getDialBgInfo", onRcspActionCallback, new IResponseParser<ResourceInfo>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseCmdHelper.2
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public ResourceInfo obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (!(commandBase instanceof ExternalFlashIOCtrlCmd)) {
                    return null;
                }
                ExternalFlashIOCtrlResponse response = ((ExternalFlashIOCtrlCmd) commandBase).getResponse();
                if (!(response instanceof FlashFileResponse)) {
                    return null;
                }
                String filePath = ((FlashFileResponse) response).getFilePath();
                JL_Log.d(ChargingCaseCmdHelper.this.f5411a, "getDialBgInfo", "onSuccess --> " + filePath);
                return ChargingCaseCmdHelper.this.findResourceByPath(bluetoothDevice2, filePath);
            }
        }));
    }

    public void getFileInfo(BluetoothDevice bluetoothDevice, String str, OnRcspActionCallback<GetFlashFileInfoResponse> onRcspActionCallback) {
        this.f5412b.sendRcspCommand(bluetoothDevice, ExternalFlashIOCtrlCmd.buildGetFileInfoCmd(str), new CustomFlashOpCallback(this.f5411a, "getFileInfo", onRcspActionCallback, new IResponseParser<GetFlashFileInfoResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseCmdHelper.3
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public GetFlashFileInfoResponse obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (!(commandBase instanceof ExternalFlashIOCtrlCmd)) {
                    return null;
                }
                ExternalFlashIOCtrlResponse response = ((ExternalFlashIOCtrlCmd) commandBase).getResponse();
                if (!(response instanceof GetFlashFileInfoResponse)) {
                    return null;
                }
                GetFlashFileInfoResponse getFlashFileInfoResponse = (GetFlashFileInfoResponse) response;
                JL_Log.d(ChargingCaseCmdHelper.this.f5411a, "getFileInfo", "onSuccess --> " + getFlashFileInfoResponse);
                return getFlashFileInfoResponse;
            }
        }));
    }

    public SDCardBean getOnlineFlash(BluetoothDevice bluetoothDevice) {
        List<SDCardBean> onlineStorage;
        if (bluetoothDevice != null && (onlineStorage = this.f5413c.getOnlineStorage()) != null) {
            for (SDCardBean sDCardBean : onlineStorage) {
                if (sDCardBean.isFlash() && sDCardBean.isOnline()) {
                    return sDCardBean;
                }
            }
        }
        return null;
    }

    public void getUsingDial(BluetoothDevice bluetoothDevice, OnRcspActionCallback<ResourceInfo> onRcspActionCallback) {
        this.f5412b.sendRcspCommand(bluetoothDevice, ExternalFlashIOCtrlCmd.buildGetUsingDialInfoCmd(), new CustomFlashOpCallback(this.f5411a, "getUsingDial", onRcspActionCallback, new IResponseParser<ResourceInfo>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseCmdHelper.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public ResourceInfo obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (!(commandBase instanceof ExternalFlashIOCtrlCmd)) {
                    return null;
                }
                ExternalFlashIOCtrlResponse response = ((ExternalFlashIOCtrlCmd) commandBase).getResponse();
                if (!(response instanceof FlashFileResponse)) {
                    return null;
                }
                String filePath = ((FlashFileResponse) response).getFilePath();
                JL_Log.d(ChargingCaseCmdHelper.this.f5411a, "getUsingDial", "onSuccess --> " + filePath);
                return ChargingCaseCmdHelper.this.findResourceByPath(bluetoothDevice2, filePath);
            }
        }));
    }

    public void startDeleteFile(BluetoothDevice bluetoothDevice, String str, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.f5412b.sendRcspCommand(bluetoothDevice, ExternalFlashIOCtrlCmd.buildDeleteFileStartCmd(str), new BooleanFlashOpCallback(this.f5411a, "startDeleteFile", onRcspActionCallback));
    }

    public void stopDeleteFile(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.f5412b.sendRcspCommand(bluetoothDevice, ExternalFlashIOCtrlCmd.buildDeleteFileStopCmd(), new BooleanRcspActionCallback(this.f5411a, "stopDeleteFile", onRcspActionCallback));
    }

    public final String a(String str) {
        int i3;
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf("/");
        return (iLastIndexOf == -1 || (i3 = iLastIndexOf + 1) == str.length()) ? str : str.substring(i3);
    }

    public final ChargingCaseInfo a(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.f5414d.get(bluetoothDevice.getAddress());
    }

    public final short a(BluetoothDevice bluetoothDevice, File file) {
        ChargingCaseInfo chargingCaseInfoA = a(bluetoothDevice);
        if (chargingCaseInfoA != null && file != null) {
            ArrayList arrayList = new ArrayList(chargingCaseInfoA.getScreenSavers());
            arrayList.addAll(chargingCaseInfoA.getWallpapers());
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ResourceInfo resourceInfo = (ResourceInfo) obj;
                if (file.getRelativePath().equalsIgnoreCase(resourceInfo.getFilePath())) {
                    return resourceInfo.getCrc();
                }
            }
        }
        return (short) 0;
    }
}
