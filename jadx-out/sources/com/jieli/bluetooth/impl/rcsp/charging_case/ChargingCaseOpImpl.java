package com.jieli.bluetooth.impl.rcsp.charging_case;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Message;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.charging_case.ChargingCaseInfo;
import com.jieli.bluetooth.bean.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.bluetooth.bean.command.health.PushMessageCmd;
import com.jieli.bluetooth.bean.command.health.message.Weather;
import com.jieli.bluetooth.bean.command.setting.PublicSettingsCmd;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.file.BrowseResult;
import com.jieli.bluetooth.bean.file.op.DeleteFileByClusterParam;
import com.jieli.bluetooth.bean.message.MessageInfo;
import com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam;
import com.jieli.bluetooth.bean.parameter.flash.action.NotifyDialBgParam;
import com.jieli.bluetooth.bean.response.flash.GetFlashFileInfoResponse;
import com.jieli.bluetooth.bean.settings.SettingData;
import com.jieli.bluetooth.bean.settings.v0.BoundDeviceState;
import com.jieli.bluetooth.bean.settings.v0.BrightnessSetting;
import com.jieli.bluetooth.bean.settings.v0.FlashlightSetting;
import com.jieli.bluetooth.bean.settings.v0.FunctionResource;
import com.jieli.bluetooth.bean.settings.v0.ResourceInfo;
import com.jieli.bluetooth.bean.settings.v0.SDKMessage;
import com.jieli.bluetooth.bean.settings.v0.ScreenInfo;
import com.jieli.bluetooth.bean.settings.v0.SettingFunction;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.rcsp.BaseFunction;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.impl.rcsp.file.FileOpImpl;
import com.jieli.bluetooth.impl.rcsp.setting.SettingFunctionImpl;
import com.jieli.bluetooth.interfaces.OnThreadStateListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanFlashOpCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp;
import com.jieli.bluetooth.interfaces.rcsp.charging_case.OnChargingCaseListener;
import com.jieli.bluetooth.interfaces.rcsp.setting.OnSettingFunctionListener;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.bluetooth.tool.function.SyncMessageTask;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.filebrowse.bean.File;
import com.jieli.filebrowse.bean.FileStruct;
import com.jieli.filebrowse.bean.Folder;
import com.jieli.filebrowse.bean.RegFile;
import com.jieli.filebrowse.bean.SDCardBean;
import com.jieli.filebrowse.interfaces.DeleteCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ChargingCaseOpImpl extends BaseFunction implements IChargingCaseOp {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile ChargingCaseOpImpl f5418i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f5419j = 20;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f5420k = 22136;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SettingFunctionImpl f5421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FileOpImpl f5422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ChargingCaseCmdHelper f5423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CallbackManager f5424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, ChargingCaseInfo> f5425e;
    public SyncMessageTask f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OnRcspCallback f5426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final OnSettingFunctionListener f5427h;

    /* JADX INFO: renamed from: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl$7, reason: invalid class name */
    public class AnonymousClass7 implements OnRcspActionCallback<ResourceInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ OnRcspActionCallback f5483a;

        public AnonymousClass7(OnRcspActionCallback onRcspActionCallback) {
            this.f5483a = onRcspActionCallback;
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
        public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
            CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "getCurrentScreenSaver#getUsingDial", this.f5483a, bluetoothDevice, baseError);
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
        public void onSuccess(BluetoothDevice bluetoothDevice, ResourceInfo resourceInfo) {
            if (resourceInfo == null) {
                onError(bluetoothDevice, new BaseError(24578));
            } else {
                ChargingCaseOpImpl.this.f5423c.getDialBgInfo(bluetoothDevice, resourceInfo, new OnRcspActionCallback<ResourceInfo>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.7.1
                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                        CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "getCurrentScreenSaver#getDialBgInfo", AnonymousClass7.this.f5483a, bluetoothDevice2, baseError);
                    }

                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onSuccess(BluetoothDevice bluetoothDevice2, final ResourceInfo resourceInfo2) {
                        if (resourceInfo2 == null) {
                            onError(bluetoothDevice2, new BaseError(24578));
                        } else if (resourceInfo2.getCrc() == 0) {
                            ChargingCaseOpImpl.this.f5423c.getFileInfo(bluetoothDevice2, resourceInfo2.getFilePath(), new OnRcspActionCallback<GetFlashFileInfoResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.7.1.1
                                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                                public void onError(BluetoothDevice bluetoothDevice3, BaseError baseError) {
                                    AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                                    ChargingCaseOpImpl.this.a(bluetoothDevice3, resourceInfo2, (OnRcspActionCallback<ResourceInfo>) anonymousClass7.f5483a);
                                }

                                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                                public void onSuccess(BluetoothDevice bluetoothDevice3, GetFlashFileInfoResponse getFlashFileInfoResponse) {
                                    if (getFlashFileInfoResponse != null) {
                                        resourceInfo2.setCrc(getFlashFileInfoResponse.getCrc());
                                    }
                                    AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                                    ChargingCaseOpImpl.this.a(bluetoothDevice3, resourceInfo2, (OnRcspActionCallback<ResourceInfo>) anonymousClass7.f5483a);
                                }
                            });
                        } else {
                            AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                            ChargingCaseOpImpl.this.a(bluetoothDevice2, resourceInfo2, (OnRcspActionCallback<ResourceInfo>) anonymousClass7.f5483a);
                        }
                    }
                });
            }
        }
    }

    public static class CallbackManager extends CbBasicHelper<OnChargingCaseListener> implements OnChargingCaseListener {
        public CallbackManager(Handler handler) {
            super(handler);
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.OnChargingCaseListener
        public void onChargingCaseEvent(final BluetoothDevice bluetoothDevice, final SettingFunction settingFunction) {
            postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.a
                @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
                public final void onCallback(Object obj) {
                    ((OnChargingCaseListener) obj).onChargingCaseEvent(bluetoothDevice, settingFunction);
                }
            });
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.OnChargingCaseListener
        public void onChargingCaseInfoChange(final BluetoothDevice bluetoothDevice, final int i3, final ChargingCaseInfo chargingCaseInfo) {
            postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.b
                @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
                public final void onCallback(Object obj) {
                    ((OnChargingCaseListener) obj).onChargingCaseInfoChange(bluetoothDevice, i3, chargingCaseInfo);
                }
            });
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.OnChargingCaseListener
        public void onInit(final BluetoothDevice bluetoothDevice, final int i3) {
            postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.c
                @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
                public final void onCallback(Object obj) {
                    ((OnChargingCaseListener) obj).onInit(bluetoothDevice, i3);
                }
            });
        }
    }

    public ChargingCaseOpImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.23
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (bluetoothDevice == null || commandBase == null || !(commandBase instanceof ExternalFlashIOCtrlCmd)) {
                    return;
                }
                ExternalFlashIOCtrlParam param = ((ExternalFlashIOCtrlCmd) commandBase).getParam();
                if (param instanceof NotifyDialBgParam) {
                    NotifyDialBgParam notifyDialBgParam = (NotifyDialBgParam) param;
                    ChargingCaseInfo chargingCaseInfo = ChargingCaseOpImpl.this.getChargingCaseInfo(bluetoothDevice);
                    if (chargingCaseInfo == null || chargingCaseInfo.isJL701N()) {
                        return;
                    }
                    chargingCaseInfo.setCurrentScreenSaver(ChargingCaseOpImpl.this.f5423c.findResourceByPath(bluetoothDevice, notifyDialBgParam.getFilePath()));
                    ChargingCaseOpImpl.this.a(bluetoothDevice, 3, chargingCaseInfo);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspInit(BluetoothDevice bluetoothDevice, int i3) {
                if (i3 == 0) {
                    ChargingCaseOpImpl.this.addTimeoutTask(ChargingCaseOpImpl.f5420k, bluetoothDevice, 0L);
                } else {
                    ChargingCaseOpImpl.this.a(bluetoothDevice, new BaseError(i3));
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
                ChargingCaseOpImpl.this.c(bluetoothDevice);
            }
        };
        this.f5426g = onRcspCallback;
        OnSettingFunctionListener onSettingFunctionListener = new OnSettingFunctionListener() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.24
            @Override // com.jieli.bluetooth.interfaces.rcsp.setting.OnSettingFunctionListener
            public void onSettingData(BluetoothDevice bluetoothDevice, SettingData settingData) {
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.setting.OnSettingFunctionListener
            public void onSettingFunction(BluetoothDevice bluetoothDevice, SettingFunction settingFunction) {
                if (settingFunction == null) {
                    return;
                }
                int function = settingFunction.getFunction();
                if (function == 1 || function == 2 || function == 3 || function == 4) {
                    ChargingCaseOpImpl.this.f5424d.onChargingCaseEvent(bluetoothDevice, settingFunction);
                    ChargingCaseOpImpl.this.a(bluetoothDevice, settingFunction);
                }
            }
        };
        this.f5427h = onSettingFunctionListener;
        HashMap map = new HashMap();
        this.f5425e = map;
        SettingFunctionImpl settingFunctionImpl = new SettingFunctionImpl(rcspOpImpl);
        this.f5421a = settingFunctionImpl;
        FileOpImpl fileOpImplInstance = FileOpImpl.instance(rcspOpImpl);
        this.f5422b = fileOpImplInstance;
        this.f5423c = new ChargingCaseCmdHelper(rcspOpImpl, fileOpImplInstance, map);
        this.f5424d = new CallbackManager(this.uiHandler);
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
        settingFunctionImpl.addOnSettingFunctionListener(onSettingFunctionListener);
        c(rcspOpImpl.getConnectedDevice());
    }

    public static ChargingCaseOpImpl instance(RcspOpImpl rcspOpImpl) {
        if (f5418i == null) {
            synchronized (ChargingCaseOpImpl.class) {
                try {
                    if (f5418i == null) {
                        f5418i = new ChargingCaseOpImpl(rcspOpImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5418i;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void addOnChargingCaseListener(OnChargingCaseListener onChargingCaseListener) {
        this.f5424d.addCallback(onChargingCaseListener);
        BluetoothDevice connectedDevice = this.rcspOp.getConnectedDevice();
        ChargingCaseInfo chargingCaseInfo = getChargingCaseInfo(connectedDevice);
        if (onChargingCaseListener == null || chargingCaseInfo == null) {
            return;
        }
        onChargingCaseListener.onInit(connectedDevice, 0);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void browseScreenSavers(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<List<RegFile>> onRcspActionCallback) {
        SDCardBean next;
        if (a(bluetoothDevice, "browseScreenSavers", onRcspActionCallback)) {
            return;
        }
        List<SDCardBean> onlineStorages = getOnlineStorages(bluetoothDevice);
        if (onlineStorages == null || onlineStorages.isEmpty()) {
            n.s(12306, this.tag, "browseScreenSavers", onRcspActionCallback, bluetoothDevice);
            return;
        }
        Iterator<SDCardBean> it = onlineStorages.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.getDevHandler() != i3);
        if (next == null) {
            CommonUtil.callbackErrorEvent(this.tag, "browseScreenSavers", onRcspActionCallback, bluetoothDevice, new BaseError(4097, "devHandle is not a valid value."));
        } else {
            a(bluetoothDevice, File.createRootFolder(next.getIndex()), 1, 20, 7, ResourceInfo.SCREEN_NAME_PREFIX, new ArrayList(), getChargingCaseInfo(bluetoothDevice), onRcspActionCallback);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void browseWallPapers(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<List<RegFile>> onRcspActionCallback) {
        SDCardBean next;
        if (a(bluetoothDevice, "browseWallPapers", onRcspActionCallback)) {
            return;
        }
        List<SDCardBean> onlineStorages = getOnlineStorages(bluetoothDevice);
        if (onlineStorages == null || onlineStorages.isEmpty()) {
            n.s(12306, this.tag, "browseWallPapers", onRcspActionCallback, bluetoothDevice);
            return;
        }
        Iterator<SDCardBean> it = onlineStorages.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.getDevHandler() != i3);
        if (next == null) {
            CommonUtil.callbackErrorEvent(this.tag, "browseWallPapers", onRcspActionCallback, bluetoothDevice, new BaseError(4097, "devHandle is not a valid value."));
        } else {
            a(bluetoothDevice, File.createRootFolder(next.getIndex()), 1, 20, 5, ResourceInfo.WALLPAPER_NAME_PREFIX, new ArrayList(), getChargingCaseInfo(bluetoothDevice), onRcspActionCallback);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void deleteResources(BluetoothDevice bluetoothDevice, List<ResourceInfo> list, DeleteCallback deleteCallback) {
        if (!isInit(bluetoothDevice)) {
            JL_Log.w(this.tag, "deleteResources", "Function not initialized.");
            if (deleteCallback != null) {
                deleteCallback.onError(ErrorCode.SUB_ERR_FUNC_NOT_INIT, new FileStruct());
                deleteCallback.onFinish();
                return;
            }
            return;
        }
        if (list.isEmpty()) {
            JL_Log.w(this.tag, "deleteResources", "Resource list is empty.");
            if (deleteCallback != null) {
                deleteCallback.onError(4097, new FileStruct());
                deleteCallback.onFinish();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            ResourceInfo resourceInfo = list.get(i3);
            SDCardBean sDCardBeanA = a(bluetoothDevice, resourceInfo.getDevHandle());
            arrayList.add(new FileStruct(true, false, resourceInfo.getCluster(), i3, resourceInfo.getFilename(), (byte) (sDCardBeanA == null ? 0 : sDCardBeanA.getIndex())));
        }
        a(bluetoothDevice, arrayList, deleteCallback);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BaseFunction, com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice, com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void destroy() {
        super.destroy();
        b();
        this.f5425e.clear();
        this.rcspOp.unregisterOnRcspCallback(this.f5426g);
        this.f5421a.removeOnSettingFunctionListener(this.f5427h);
        this.f5424d.release();
        this.f5422b.destroy();
        f5418i = null;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void getBoundDeviceState(BluetoothDevice bluetoothDevice, final OnRcspActionCallback<BoundDeviceState> onRcspActionCallback) {
        this.f5421a.settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new BoundDeviceState(0, null)), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.5
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "getBoundDeviceState", onRcspActionCallback, bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                if (response.getResult() != 0) {
                    onError(bluetoothDevice2, BaseError.buildResponseBadResult(response.getResult(), 51));
                    return;
                }
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, (BoundDeviceState) response.getSettingData());
                }
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void getBrightness(BluetoothDevice bluetoothDevice, final OnRcspActionCallback<Integer> onRcspActionCallback) {
        if (a(bluetoothDevice, "getBrightness", onRcspActionCallback)) {
            return;
        }
        this.f5421a.settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new BrightnessSetting(0, null)), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "getBrightness", onRcspActionCallback, bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                if (response.getResult() != 0 || !(response.getSettingData() instanceof BrightnessSetting)) {
                    onError(bluetoothDevice2, BaseError.buildResponseBadResult(response.getResult(), 51));
                    return;
                }
                int value = ((BrightnessSetting) response.getSettingData()).getValue();
                ChargingCaseInfo chargingCaseInfo = ChargingCaseOpImpl.this.getChargingCaseInfo(bluetoothDevice2);
                if (chargingCaseInfo != null) {
                    chargingCaseInfo.setBrightness(value);
                }
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, Integer.valueOf(value));
                }
                ChargingCaseOpImpl.this.a(bluetoothDevice2, 1, chargingCaseInfo);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public ChargingCaseInfo getChargingCaseInfo(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.f5425e.get(bluetoothDevice.getAddress());
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void getCurrentBootAnim(BluetoothDevice bluetoothDevice, final OnRcspActionCallback<ResourceInfo> onRcspActionCallback) {
        if (a(bluetoothDevice, "getCurrentBootAnim", onRcspActionCallback)) {
            return;
        }
        a(bluetoothDevice, new FunctionResource(0, 2, null), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.9
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "getCurrentBootAnim", onRcspActionCallback, bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                if (response.getResult() != 0) {
                    onError(bluetoothDevice2, BaseError.buildResponseBadResult(response.getResult(), 51));
                    return;
                }
                ResourceInfo resourceInfo = ((FunctionResource) response.getSettingData()).getResourceInfo();
                ChargingCaseInfo chargingCaseInfo = ChargingCaseOpImpl.this.getChargingCaseInfo(bluetoothDevice2);
                if (chargingCaseInfo != null) {
                    chargingCaseInfo.setCurrentBootAnim(resourceInfo);
                }
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, resourceInfo);
                }
                ChargingCaseOpImpl.this.a(bluetoothDevice2, 4, chargingCaseInfo);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void getCurrentScreenSaver(BluetoothDevice bluetoothDevice, final OnRcspActionCallback<ResourceInfo> onRcspActionCallback) {
        if (a(bluetoothDevice, "getCurrentScreenSaver", onRcspActionCallback)) {
            return;
        }
        if (b(bluetoothDevice)) {
            a(bluetoothDevice, new FunctionResource(0, 1, null), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.6
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "getCurrentScreenSaver", onRcspActionCallback, bluetoothDevice2, baseError);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                    if (response.getResult() != 0) {
                        onError(bluetoothDevice2, BaseError.buildResponseBadResult(response.getResult(), 51));
                        return;
                    }
                    ResourceInfo resourceInfo = ((FunctionResource) response.getSettingData()).getResourceInfo();
                    ChargingCaseInfo chargingCaseInfo = ChargingCaseOpImpl.this.getChargingCaseInfo(bluetoothDevice2);
                    if (chargingCaseInfo != null) {
                        chargingCaseInfo.setCurrentScreenSaver(resourceInfo);
                    }
                    OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                    if (onRcspActionCallback2 != null) {
                        onRcspActionCallback2.onSuccess(bluetoothDevice2, resourceInfo);
                    }
                    ChargingCaseOpImpl.this.a(bluetoothDevice2, 3, chargingCaseInfo);
                }
            });
        } else {
            this.f5423c.getUsingDial(bluetoothDevice, new AnonymousClass7(onRcspActionCallback));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void getCurrentWallPaper(BluetoothDevice bluetoothDevice, final OnRcspActionCallback<ResourceInfo> onRcspActionCallback) {
        if (a(bluetoothDevice, "getCurrentWallPaper", onRcspActionCallback)) {
            return;
        }
        a(bluetoothDevice, new FunctionResource(0, 3, null), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.14
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "getCurrentWallPaper", onRcspActionCallback, bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                if (response.getResult() != 0) {
                    onError(bluetoothDevice2, BaseError.buildResponseBadResult(response.getResult(), 51));
                    return;
                }
                ResourceInfo resourceInfo = ((FunctionResource) response.getSettingData()).getResourceInfo();
                ChargingCaseInfo chargingCaseInfo = ChargingCaseOpImpl.this.getChargingCaseInfo(bluetoothDevice2);
                if (chargingCaseInfo != null) {
                    chargingCaseInfo.setCurrentWallpaper(resourceInfo);
                }
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, resourceInfo);
                }
                ChargingCaseOpImpl.this.a(bluetoothDevice2, 6, chargingCaseInfo);
            }
        });
    }

    public FileOpImpl getFileOp() {
        return this.f5422b;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void getFlashlightState(BluetoothDevice bluetoothDevice, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (a(bluetoothDevice, "getFlashlightState", onRcspActionCallback)) {
            return;
        }
        this.f5421a.settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new FlashlightSetting(0, null)), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.3
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "getFlashlightState", onRcspActionCallback, bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                if (response.getResult() != 0 || !(response.getSettingData() instanceof FlashlightSetting)) {
                    onError(bluetoothDevice2, BaseError.buildResponseBadResult(response.getResult(), 51));
                    return;
                }
                boolean z4 = ((FlashlightSetting) response.getSettingData()).getValue() == 1;
                ChargingCaseInfo chargingCaseInfo = ChargingCaseOpImpl.this.getChargingCaseInfo(bluetoothDevice2);
                if (chargingCaseInfo != null) {
                    chargingCaseInfo.setFlashlightOn(z4);
                }
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, Boolean.valueOf(z4));
                }
                ChargingCaseOpImpl.this.a(bluetoothDevice2, 2, chargingCaseInfo);
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public List<SDCardBean> getOnlineStorages(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice == null ? new ArrayList() : this.f5422b.getOnlineStorage();
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BaseFunction
    public boolean handleUIMessage(Message message) {
        if (22136 == message.what) {
            Object obj = message.obj;
            if (!(obj instanceof BluetoothDevice)) {
                return false;
            }
            a((BluetoothDevice) obj);
        }
        return super.handleUIMessage(message);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public boolean isInit(BluetoothDevice bluetoothDevice) {
        return getChargingCaseInfo(bluetoothDevice) != null;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void pushMessageInfo(BluetoothDevice bluetoothDevice, MessageInfo messageInfo, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (messageInfo == null) {
            CommonUtil.callbackErrorEvent(this.tag, "pushMessageInfo", onRcspActionCallback, bluetoothDevice, new BaseError(1, 4097, "Weather is null."));
        } else {
            if (this.rcspOp.getDeviceInfo(bluetoothDevice) == null) {
                n.s(8198, this.tag, "pushMessageInfo", onRcspActionCallback, bluetoothDevice);
                return;
            }
            a();
            this.f.putNotification(new SyncMessageTask.SyncTask(true, bluetoothDevice, messageInfo, onRcspActionCallback));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void readSDKMessage(BluetoothDevice bluetoothDevice, final OnRcspActionCallback<SDKMessage> onRcspActionCallback) {
        this.f5421a.settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new SDKMessage()), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.13
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "readSDKMessage", onRcspActionCallback, bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                if (!(response.getSettingData() instanceof SDKMessage)) {
                    onError(bluetoothDevice2, new BaseError(3, 12293));
                    return;
                }
                SDKMessage sDKMessage = (SDKMessage) response.getSettingData();
                ChargingCaseInfo chargingCaseInfo = ChargingCaseOpImpl.this.getChargingCaseInfo(bluetoothDevice2);
                if (chargingCaseInfo != null) {
                    chargingCaseInfo.setSdkMessage(sDKMessage);
                }
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, sDKMessage);
                }
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void readScreenInfo(BluetoothDevice bluetoothDevice, final OnRcspActionCallback<ScreenInfo> onRcspActionCallback) {
        this.f5421a.settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new ScreenInfo()), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.11
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "readScreenInfo", onRcspActionCallback, bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                if (!(response.getSettingData() instanceof ScreenInfo)) {
                    onError(bluetoothDevice2, new BaseError(3, 12293));
                    return;
                }
                ScreenInfo screenInfo = (ScreenInfo) response.getSettingData();
                ChargingCaseInfo chargingCaseInfo = ChargingCaseOpImpl.this.getChargingCaseInfo(bluetoothDevice2);
                if (chargingCaseInfo != null) {
                    chargingCaseInfo.setScreenInfo(screenInfo);
                }
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, screenInfo);
                }
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void removeMessageInfo(BluetoothDevice bluetoothDevice, MessageInfo messageInfo, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (messageInfo == null) {
            CommonUtil.callbackErrorEvent(this.tag, "removeMessageInfo", onRcspActionCallback, bluetoothDevice, new BaseError(1, 4097, "Weather is null."));
        } else {
            if (this.rcspOp.getDeviceInfo(bluetoothDevice) == null) {
                n.s(8198, this.tag, "pushMessageInfo", onRcspActionCallback, bluetoothDevice);
                return;
            }
            a();
            this.f.putNotification(new SyncMessageTask.SyncTask(false, bluetoothDevice, messageInfo, onRcspActionCallback));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void removeOnChargingCaseListener(OnChargingCaseListener onChargingCaseListener) {
        this.f5424d.removeCallback(onChargingCaseListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void setBrightness(BluetoothDevice bluetoothDevice, int i3, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (a(bluetoothDevice, "setBrightness", onRcspActionCallback)) {
            return;
        }
        this.f5421a.settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new BrightnessSetting(1, Integer.valueOf(i3))), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.2
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "setBrightness", onRcspActionCallback, bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                if (response.getResult() != 0) {
                    onError(bluetoothDevice2, BaseError.buildResponseBadResult(response.getResult(), 51));
                    return;
                }
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, Boolean.TRUE);
                }
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void setCurrentBootAnim(BluetoothDevice bluetoothDevice, int i3, String str, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (a(bluetoothDevice, "setCurrentBootAnim", onRcspActionCallback)) {
            return;
        }
        a(bluetoothDevice, new FunctionResource(1, 2, new ResourceInfo(i3, str)), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.10
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "setCurrentBootAnim", onRcspActionCallback, bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                if (response.getResult() != 0) {
                    onError(bluetoothDevice2, BaseError.buildResponseBadResult(response.getResult(), 51));
                    return;
                }
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, Boolean.TRUE);
                }
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void setCurrentScreenSaver(BluetoothDevice bluetoothDevice, int i3, String str, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (a(bluetoothDevice, "setCurrentScreenSaver", onRcspActionCallback)) {
            return;
        }
        if (b(bluetoothDevice)) {
            a(bluetoothDevice, new FunctionResource(1, 1, new ResourceInfo(i3, str)), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.8
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "setCurrentScreenSaver", onRcspActionCallback, bluetoothDevice2, baseError);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                    if (response.getResult() != 0) {
                        onError(bluetoothDevice2, BaseError.buildResponseBadResult(response.getResult(), 51));
                        return;
                    }
                    OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                    if (onRcspActionCallback2 != null) {
                        onRcspActionCallback2.onSuccess(bluetoothDevice2, Boolean.TRUE);
                    }
                }
            });
        } else {
            this.rcspOp.sendRcspCommand(bluetoothDevice, ExternalFlashIOCtrlCmd.buildEnableCustomDialBgCmd(str), new BooleanFlashOpCallback(this.tag, "setCurrentScreenSaver", onRcspActionCallback));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void setCurrentWallPaper(BluetoothDevice bluetoothDevice, int i3, String str, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (a(bluetoothDevice, "setCurrentWallPaper", onRcspActionCallback)) {
            return;
        }
        a(bluetoothDevice, new FunctionResource(1, 3, new ResourceInfo(i3, str)), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.15
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "setCurrentWallPaper", onRcspActionCallback, bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                if (response.getResult() != 0) {
                    onError(bluetoothDevice2, BaseError.buildResponseBadResult(response.getResult(), 51));
                    return;
                }
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, Boolean.TRUE);
                }
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void setFlashlightState(BluetoothDevice bluetoothDevice, boolean z4, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (a(bluetoothDevice, "setFlashlightState", onRcspActionCallback)) {
            return;
        }
        this.f5421a.settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(new FlashlightSetting(1, Integer.valueOf(z4 ? 1 : 0))), new OnRcspActionCallback<PublicSettingsCmd.Response>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.4
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "setFlashlightState", onRcspActionCallback, bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, PublicSettingsCmd.Response response) {
                if (response.getResult() != 0) {
                    onError(bluetoothDevice2, BaseError.buildResponseBadResult(response.getResult(), 51));
                    return;
                }
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, Boolean.TRUE);
                }
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.charging_case.IChargingCaseOp
    public void syncWeatherInfo(BluetoothDevice bluetoothDevice, Weather weather, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (weather == null) {
            CommonUtil.callbackErrorEvent(this.tag, "syncWeatherInfo", onRcspActionCallback, bluetoothDevice, new BaseError(1, 4097, "Weather is null."));
        } else {
            this.rcspOp.sendRcspCommand(bluetoothDevice, new PushMessageCmd(new PushMessageCmd.Param(weather)), new CustomRcspActionCallback("syncWeatherInfo", onRcspActionCallback, new IResponseParser<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.12
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    return 0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public Boolean obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    if (commandBase == null || commandBase.getStatus() != 0) {
                        return Boolean.FALSE;
                    }
                    PushMessageCmd.Response response = (PushMessageCmd.Response) commandBase.getResponse();
                    return Boolean.valueOf(response != null && response.getReason() == 0);
                }
            }));
        }
    }

    public final boolean b(BluetoothDevice bluetoothDevice) {
        ChargingCaseInfo chargingCaseInfo = getChargingCaseInfo(bluetoothDevice);
        return chargingCaseInfo != null && chargingCaseInfo.isJL701N();
    }

    public final void c(BluetoothDevice bluetoothDevice) {
        if (!this.rcspOp.isDeviceConnected(bluetoothDevice) || this.rcspOp.getDeviceInfo(bluetoothDevice) == null) {
            return;
        }
        addTimeoutTask(f5420k, bluetoothDevice, 50L);
    }

    public final void b(BluetoothDevice bluetoothDevice, final ChargingCaseInfo chargingCaseInfo) {
        if (chargingCaseInfo.isJL701N()) {
            a(bluetoothDevice, chargingCaseInfo);
            return;
        }
        SDCardBean onlineFlash = this.f5423c.getOnlineFlash(bluetoothDevice);
        if (onlineFlash == null) {
            a(bluetoothDevice, new BaseError(12306));
        } else {
            final int index = onlineFlash.getIndex();
            a(bluetoothDevice, File.createRootFolder(index), 1, 20, 7, ResourceInfo.SCREEN_NAME_PREFIX, new ArrayList(), chargingCaseInfo, new OnRcspActionCallback<List<RegFile>>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.18
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    JL_Log.w(((BaseFunction) ChargingCaseOpImpl.this).tag, "tryToReadResources", "browseScreenSavers#onError ---> " + baseError);
                    ChargingCaseOpImpl.this.a(bluetoothDevice2, baseError);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice2, List<RegFile> list) {
                    JL_Log.d(((BaseFunction) ChargingCaseOpImpl.this).tag, "tryToReadResources", "onSuccess FUNC_SCREEN_SAVERS ---> " + list.size());
                    ChargingCaseOpImpl.this.a(bluetoothDevice2, File.createRootFolder(index), 1, 20, 5, ResourceInfo.WALLPAPER_NAME_PREFIX, new ArrayList(), chargingCaseInfo, new OnRcspActionCallback<List<RegFile>>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.18.1
                        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                        public void onError(BluetoothDevice bluetoothDevice3, BaseError baseError) {
                            JL_Log.w(((BaseFunction) ChargingCaseOpImpl.this).tag, "tryToReadResources", "browseWallPapers#onError ---> " + baseError);
                            AnonymousClass18 anonymousClass18 = AnonymousClass18.this;
                            ChargingCaseOpImpl.this.a(bluetoothDevice3, chargingCaseInfo);
                        }

                        @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                        public void onSuccess(BluetoothDevice bluetoothDevice3, List<RegFile> list2) {
                            JL_Log.d(((BaseFunction) ChargingCaseOpImpl.this).tag, "tryToReadResources", "onSuccess FUNC_WALLPAPERS ---> " + list2.size());
                            onError(bluetoothDevice3, new BaseError(0));
                        }
                    });
                }
            });
        }
    }

    public final void c(BluetoothDevice bluetoothDevice, final ChargingCaseInfo chargingCaseInfo) {
        readSDKMessage(bluetoothDevice, new OnRcspActionCallback<SDKMessage>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.17
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                JL_Log.w(((BaseFunction) ChargingCaseOpImpl.this).tag, "tryToReadSDKMessage", "onError ---> " + baseError);
                ChargingCaseOpImpl.this.b(bluetoothDevice2, chargingCaseInfo);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, SDKMessage sDKMessage) {
                JL_Log.d(((BaseFunction) ChargingCaseOpImpl.this).tag, "tryToReadSDKMessage", "onSuccess ---> " + sDKMessage);
                chargingCaseInfo.setSdkMessage(sDKMessage);
                onError(bluetoothDevice2, new BaseError(0));
            }
        });
    }

    public final SDCardBean b(BluetoothDevice bluetoothDevice, int i3) {
        List<SDCardBean> onlineStorages = getOnlineStorages(bluetoothDevice);
        if (onlineStorages != null && !onlineStorages.isEmpty()) {
            for (SDCardBean sDCardBean : onlineStorages) {
                if (sDCardBean.getIndex() == i3) {
                    return sDCardBean;
                }
            }
        }
        return null;
    }

    public final <T> boolean a(BluetoothDevice bluetoothDevice, String str, OnRcspActionCallback<T> onRcspActionCallback) {
        if (isInit(bluetoothDevice)) {
            return false;
        }
        CommonUtil.callbackErrorEvent(this.tag, n.y(str, "#isNotInit"), onRcspActionCallback, bluetoothDevice, new BaseError(1, ErrorCode.SUB_ERR_FUNC_NOT_INIT));
        return true;
    }

    public final void b() {
        SyncMessageTask syncMessageTask = this.f;
        if (syncMessageTask == null) {
            return;
        }
        syncMessageTask.exit();
    }

    public final void a(BluetoothDevice bluetoothDevice, ChargingCaseInfo chargingCaseInfo) {
        if (bluetoothDevice == null || chargingCaseInfo == null) {
            return;
        }
        JL_Log.i(this.tag, "onInitSuccess", "device : " + bluetoothDevice + ", " + chargingCaseInfo);
        this.f5425e.put(bluetoothDevice.getAddress(), chargingCaseInfo);
        this.f5424d.onInit(bluetoothDevice, 0);
    }

    public final void a(BluetoothDevice bluetoothDevice, BaseError baseError) {
        if (bluetoothDevice == null || baseError == null) {
            return;
        }
        JL_Log.w(this.tag, "onInitFail", "device : " + bluetoothDevice + ", " + baseError);
        this.f5425e.remove(bluetoothDevice.getAddress());
        this.f5424d.onInit(bluetoothDevice, baseError.getSubCode());
    }

    public final void a(BluetoothDevice bluetoothDevice) {
        if (isInit(bluetoothDevice)) {
            return;
        }
        DeviceInfo deviceInfo = this.rcspOp.getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            a(bluetoothDevice, new BaseError(8198));
            return;
        }
        if (deviceInfo.getSdkType() != 12) {
            a(bluetoothDevice, new BaseError(4118));
            return;
        }
        String edrAddr = deviceInfo.getEdrAddr();
        if (edrAddr == null) {
            edrAddr = bluetoothDevice.getAddress();
        }
        final ChargingCaseInfo chargingCaseInfo = new ChargingCaseInfo(edrAddr);
        readScreenInfo(bluetoothDevice, new OnRcspActionCallback<ScreenInfo>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.16
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                JL_Log.w(((BaseFunction) ChargingCaseOpImpl.this).tag, "readScreenInfo", "onError ---> " + baseError);
                ChargingCaseOpImpl.this.a(bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, ScreenInfo screenInfo) {
                JL_Log.d(((BaseFunction) ChargingCaseOpImpl.this).tag, "readScreenInfo", "onSuccess ---> " + screenInfo);
                chargingCaseInfo.setScreenInfo(screenInfo);
                ChargingCaseOpImpl.this.c(bluetoothDevice2, chargingCaseInfo);
            }
        });
    }

    public final SDCardBean a(BluetoothDevice bluetoothDevice, int i3) {
        List<SDCardBean> onlineStorages = getOnlineStorages(bluetoothDevice);
        if (onlineStorages != null && !onlineStorages.isEmpty()) {
            for (SDCardBean sDCardBean : onlineStorages) {
                if (sDCardBean.getDevHandler() == i3) {
                    return sDCardBean;
                }
            }
        }
        return null;
    }

    public final void a(BluetoothDevice bluetoothDevice, FunctionResource functionResource, OnRcspActionCallback<PublicSettingsCmd.Response> onRcspActionCallback) {
        this.f5421a.settingFunction(bluetoothDevice, new PublicSettingsCmd.Param(functionResource), onRcspActionCallback);
    }

    public final void a(BluetoothDevice bluetoothDevice, final Folder folder, final int i3, final int i6, final int i7, final String str, final List<RegFile> list, final ChargingCaseInfo chargingCaseInfo, final OnRcspActionCallback<List<RegFile>> onRcspActionCallback) {
        JL_Log.d(this.tag, "loadFiles", CommonUtil.formatString("device : %s, folder : %s, offset : %d, num : %d, func : %d, prefix : %s, resource size : %d, callback : %s.", bluetoothDevice, folder, Integer.valueOf(i3), Integer.valueOf(i6), Integer.valueOf(i7), str, Integer.valueOf(list.size()), onRcspActionCallback));
        this.f5422b.listFiles(bluetoothDevice, folder, i3, i6, new OnFlowStateCallback<BrowseResult>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.19
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback
            public void onError(BluetoothDevice bluetoothDevice2, int i8, String str2) {
                CommonUtil.callbackErrorEvent(((BaseFunction) ChargingCaseOpImpl.this).tag, "loadFiles", onRcspActionCallback, bluetoothDevice2, new BaseError(i8, str2));
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback
            public void onProgress(BluetoothDevice bluetoothDevice2, int i8) {
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback
            public void onStart(BluetoothDevice bluetoothDevice2) {
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback
            public void onStop(BluetoothDevice bluetoothDevice2, BrowseResult browseResult) {
                if (browseResult == null) {
                    return;
                }
                List<FileStruct> files = browseResult.getFiles();
                for (FileStruct fileStruct : files) {
                    String name = fileStruct.getName();
                    if (name.startsWith(str.toLowerCase()) || name.startsWith(str.toUpperCase()) || name.equalsIgnoreCase(str)) {
                        list.add(new RegFile(browseResult.getParent(), fileStruct));
                    }
                }
                if (!browseResult.isEnd() && files.size() >= i6) {
                    ChargingCaseOpImpl.this.a(bluetoothDevice2, folder, files.size() + i3, i6, i7, str, list, chargingCaseInfo, onRcspActionCallback);
                    return;
                }
                JL_Log.i(((BaseFunction) ChargingCaseOpImpl.this).tag, "loadFiles", "onStop ---> file size : " + list.size() + ", func : " + ChargingCaseInfo.printResourceType(i7));
                ChargingCaseOpImpl.this.a(bluetoothDevice2, folder, (List<RegFile>) list, i7, chargingCaseInfo, (OnRcspActionCallback<List<RegFile>>) onRcspActionCallback);
            }
        });
    }

    public final boolean a(int i3, String str) {
        if (str == null) {
            return false;
        }
        if (i3 == 5) {
            return str.equalsIgnoreCase(ResourceInfo.CUSTOM_WALLPAPER_NAME) || str.toLowerCase().startsWith(ResourceInfo.CUSTOM_WALLPAPER_NAME);
        }
        if (i3 != 7) {
            return false;
        }
        return str.equalsIgnoreCase(ResourceInfo.CUSTOM_SCREEN_NAME) || str.toUpperCase().startsWith(ResourceInfo.CUSTOM_SCREEN_NAME);
    }

    public final void a(BluetoothDevice bluetoothDevice, Folder folder, final List<RegFile> list, final int i3, final ChargingCaseInfo chargingCaseInfo, final OnRcspActionCallback<List<RegFile>> onRcspActionCallback) {
        final ArrayList arrayList = new ArrayList();
        if (chargingCaseInfo != null) {
            SDCardBean sDCardBeanB = b(bluetoothDevice, folder.getDevIndex());
            int devHandler = sDCardBeanB == null ? 0 : sDCardBeanB.getDevHandler();
            final ResourceInfo resourceInfo = null;
            for (RegFile regFile : list) {
                ResourceInfo resourceInfo2 = new ResourceInfo(devHandler, regFile.getCluster(), (short) 0, regFile.getRelativePath());
                if (a(i3, regFile.getName())) {
                    resourceInfo = resourceInfo2;
                }
                arrayList.add(resourceInfo2);
            }
            if (resourceInfo != null && resourceInfo.getCrc() == 0) {
                this.f5423c.getFileInfo(bluetoothDevice, resourceInfo.getFilePath(), new OnRcspActionCallback<GetFlashFileInfoResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.20
                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                        ChargingCaseOpImpl.this.a(bluetoothDevice2, i3, (List<RegFile>) list, (List<ResourceInfo>) arrayList, chargingCaseInfo, (OnRcspActionCallback<List<RegFile>>) onRcspActionCallback);
                    }

                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onSuccess(BluetoothDevice bluetoothDevice2, GetFlashFileInfoResponse getFlashFileInfoResponse) {
                        if (getFlashFileInfoResponse != null) {
                            resourceInfo.setCrc(getFlashFileInfoResponse.getCrc());
                            JL_Log.d(((BaseFunction) ChargingCaseOpImpl.this).tag, "callbackLoadFileStop", "customRes : " + resourceInfo);
                            int iIndexOf = arrayList.indexOf(resourceInfo);
                            if (iIndexOf != -1) {
                                arrayList.remove(iIndexOf);
                                arrayList.add(iIndexOf, resourceInfo);
                            } else {
                                arrayList.add(resourceInfo);
                            }
                        }
                        ChargingCaseOpImpl.this.a(bluetoothDevice2, i3, (List<RegFile>) list, (List<ResourceInfo>) arrayList, chargingCaseInfo, (OnRcspActionCallback<List<RegFile>>) onRcspActionCallback);
                    }
                });
                return;
            }
        }
        a(bluetoothDevice, i3, list, arrayList, chargingCaseInfo, onRcspActionCallback);
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, List<RegFile> list, List<ResourceInfo> list2, ChargingCaseInfo chargingCaseInfo, OnRcspActionCallback<List<RegFile>> onRcspActionCallback) {
        if (chargingCaseInfo != null) {
            if (i3 == 5) {
                chargingCaseInfo.setWallpapers(list2);
            } else if (i3 == 7) {
                chargingCaseInfo.setScreenSavers(list2);
            }
        }
        if (onRcspActionCallback != null) {
            onRcspActionCallback.onSuccess(bluetoothDevice, list);
        }
        a(bluetoothDevice, i3, chargingCaseInfo);
    }

    public final void a(BluetoothDevice bluetoothDevice, ResourceInfo resourceInfo, OnRcspActionCallback<ResourceInfo> onRcspActionCallback) {
        ChargingCaseInfo chargingCaseInfo = getChargingCaseInfo(bluetoothDevice);
        if (chargingCaseInfo != null) {
            chargingCaseInfo.setCurrentScreenSaver(resourceInfo);
        }
        if (onRcspActionCallback != null) {
            onRcspActionCallback.onSuccess(bluetoothDevice, resourceInfo);
        }
        a(bluetoothDevice, 3, chargingCaseInfo);
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, ChargingCaseInfo chargingCaseInfo) {
        if (chargingCaseInfo == null) {
            return;
        }
        this.f5424d.onChargingCaseInfoChange(bluetoothDevice, i3, chargingCaseInfo);
    }

    public final void a(BluetoothDevice bluetoothDevice, SettingFunction settingFunction) {
        FunctionResource functionResource;
        ResourceInfo resourceInfo;
        ChargingCaseInfo chargingCaseInfo = getChargingCaseInfo(bluetoothDevice);
        if (settingFunction == null || chargingCaseInfo == null) {
            return;
        }
        int function = settingFunction.getFunction();
        if (function == 1) {
            chargingCaseInfo.setBrightness(((BrightnessSetting) settingFunction).getValue());
            a(bluetoothDevice, 1, chargingCaseInfo);
            return;
        }
        if (function == 2) {
            chargingCaseInfo.setFlashlightOn(((FlashlightSetting) settingFunction).getValue() == 1);
            a(bluetoothDevice, 2, chargingCaseInfo);
            return;
        }
        if (function == 4 && (resourceInfo = (functionResource = (FunctionResource) settingFunction).getResourceInfo()) != null) {
            int subFunction = functionResource.getSubFunction();
            if (subFunction == 1) {
                chargingCaseInfo.setCurrentScreenSaver(resourceInfo);
                a(bluetoothDevice, 3, chargingCaseInfo);
            } else if (subFunction == 2) {
                chargingCaseInfo.setCurrentBootAnim(resourceInfo);
                a(bluetoothDevice, 4, chargingCaseInfo);
            } else {
                if (subFunction != 3) {
                    return;
                }
                chargingCaseInfo.setCurrentWallpaper(resourceInfo);
                a(bluetoothDevice, 6, chargingCaseInfo);
            }
        }
    }

    public final void a() {
        if (this.f != null) {
            return;
        }
        SyncMessageTask syncMessageTask = new SyncMessageTask(this.rcspOp, new OnThreadStateListener() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.21
            @Override // com.jieli.bluetooth.interfaces.OnThreadStateListener
            public void onEnd(long j2, String str) {
                if (ChargingCaseOpImpl.this.f == null || ChargingCaseOpImpl.this.f.getId() != j2) {
                    return;
                }
                ChargingCaseOpImpl.this.f = null;
            }

            @Override // com.jieli.bluetooth.interfaces.OnThreadStateListener
            public void onStart(long j2, String str) {
            }
        });
        this.f = syncMessageTask;
        syncMessageTask.start();
    }

    public final void a(BluetoothDevice bluetoothDevice, final List<FileStruct> list, final DeleteCallback deleteCallback) {
        if (list.isEmpty()) {
            if (deleteCallback != null) {
                deleteCallback.onFinish();
            }
        } else {
            final FileStruct fileStructRemove = list.remove(0);
            this.f5423c.startDeleteFile(bluetoothDevice, "/" + fileStructRemove.getName(), new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.22

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public boolean f5466a = false;

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    DeleteCallback deleteCallback2 = deleteCallback;
                    if (deleteCallback2 != null) {
                        deleteCallback2.onError(baseError.getSubCode(), fileStructRemove);
                        deleteCallback.onFinish();
                    }
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(final BluetoothDevice bluetoothDevice2, Boolean bool) {
                    ChargingCaseOpImpl.this.f5422b.deleteFile(new DeleteFileByClusterParam(bluetoothDevice2, fileStructRemove), new DeleteCallback() { // from class: com.jieli.bluetooth.impl.rcsp.charging_case.ChargingCaseOpImpl.22.1
                        @Override // com.jieli.filebrowse.interfaces.DeleteCallback
                        public void onError(int i3, FileStruct fileStruct) {
                            AnonymousClass22.this.f5466a = true;
                            DeleteCallback deleteCallback2 = deleteCallback;
                            if (deleteCallback2 != null) {
                                deleteCallback2.onError(i3, fileStruct);
                            }
                        }

                        @Override // com.jieli.filebrowse.interfaces.DeleteCallback
                        public void onFinish() {
                            if (AnonymousClass22.this.f5466a) {
                                AnonymousClass22.this.f5466a = false;
                                list.clear();
                            }
                            AnonymousClass22 anonymousClass22 = AnonymousClass22.this;
                            ChargingCaseOpImpl.this.a(bluetoothDevice2, (List<FileStruct>) list, deleteCallback);
                        }

                        @Override // com.jieli.filebrowse.interfaces.DeleteCallback
                        public void onSuccess(FileStruct fileStruct) {
                            AnonymousClass22.this.f5466a = false;
                            DeleteCallback deleteCallback2 = deleteCallback;
                            if (deleteCallback2 != null) {
                                deleteCallback2.onSuccess(fileStruct);
                            }
                        }
                    });
                }
            });
        }
    }
}
