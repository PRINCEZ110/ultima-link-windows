package com.jieli.bluetooth.impl.rcsp;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.l;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.GetSysInfoCmd;
import com.jieli.bluetooth.bean.command.GetTargetInfoCmd;
import com.jieli.bluetooth.bean.command.SettingsMtuCmd;
import com.jieli.bluetooth.bean.command.UpdateSysInfoCmd;
import com.jieli.bluetooth.bean.command.configuration.GetDevConfigureCmd;
import com.jieli.bluetooth.bean.command.double_connect.QueryPhoneBtInfoCmd;
import com.jieli.bluetooth.bean.configuration.DeviceConfiguration;
import com.jieli.bluetooth.bean.data.ReceivedDataInfo;
import com.jieli.bluetooth.bean.data.SendDataInfo;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.device.RcspDevice;
import com.jieli.bluetooth.bean.device.double_connect.ConnectedBtInfo;
import com.jieli.bluetooth.bean.parameter.GetTargetInfoParam;
import com.jieli.bluetooth.bean.parameter.SettingsMtuParam;
import com.jieli.bluetooth.bean.parameter.UpdateSysInfoParam;
import com.jieli.bluetooth.bean.response.SettingsMtuResponse;
import com.jieli.bluetooth.bean.response.SysInfoResponse;
import com.jieli.bluetooth.bean.response.TargetInfoResponse;
import com.jieli.bluetooth.constant.Command;
import com.jieli.bluetooth.constant.Constants;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.RcspAuth;
import com.jieli.bluetooth.impl.callback.OnRcspCallbackManager;
import com.jieli.bluetooth.interfaces.bluetooth.CmdSnGenerator;
import com.jieli.bluetooth.interfaces.bluetooth.CommandCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothProxy;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.interfaces.rcsp.IRcspOp;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspEventListener;
import com.jieli.bluetooth.tool.CommandHelper;
import com.jieli.bluetooth.tool.DeviceStatusManager;
import com.jieli.bluetooth.tool.ParseHelper;
import com.jieli.bluetooth.tool.RcspEventHandler;
import com.jieli.bluetooth.tool.SnGenerator;
import com.jieli.bluetooth.tool.callback.RcspEventListenerManager;
import com.jieli.bluetooth.tool.handler.IDataHandler;
import com.jieli.bluetooth.tool.handler.OnRcspHandlerListener;
import com.jieli.bluetooth.tool.handler.RcspDataHandler;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommandBuilder;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import p.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class RcspOpImpl implements IBluetoothProxy, IRcspOp {
    protected final String TAG;
    protected Context context;
    protected final DeviceStatusManager deviceStatusManager;
    protected final RcspEventHandler mRcspEventHandler;
    protected BluetoothOption option;
    protected final RcspAuth rcspAuth;
    protected final OnRcspCallbackManager rcspCallbackManager;
    protected final Map<String, RcspDevice> rcspDeviceMap;
    protected final RcspEventListenerManager rcspEventListenerManager;
    protected final Handler uiHandler;
    protected BluetoothDevice usingDevice;

    /* JADX INFO: renamed from: com.jieli.bluetooth.impl.rcsp.RcspOpImpl$2, reason: invalid class name */
    public class AnonymousClass2 implements RcspCommandCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5313a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f5314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RcspCommandCallback f5315c;

        public AnonymousClass2(int i3, RcspCommandCallback rcspCommandCallback) {
            this.f5314b = i3;
            this.f5315c = rcspCommandCallback;
        }

        public final /* synthetic */ void a(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, RcspCommandCallback rcspCommandCallback) {
            RcspOpImpl.this.sendCommandAsync(bluetoothDevice, commandBase, i3, rcspCommandCallback);
        }

        @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
        public void onCommandResponse(final BluetoothDevice bluetoothDevice, final CommandBase commandBase) {
            if (3 == commandBase.getStatus()) {
                int i3 = this.f5313a + 1;
                this.f5313a = i3;
                if (i3 < 3) {
                    Handler handler = RcspOpImpl.this.uiHandler;
                    final int i6 = this.f5314b;
                    handler.postDelayed(new Runnable() { // from class: com.jieli.bluetooth.impl.rcsp.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f5338a.a(bluetoothDevice, commandBase, i6, this);
                        }
                    }, 500L);
                    return;
                }
            }
            this.f5313a = 0;
            RcspCommandCallback rcspCommandCallback = this.f5315c;
            if (rcspCommandCallback != null) {
                rcspCommandCallback.onCommandResponse(bluetoothDevice, commandBase);
            }
        }

        @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
        public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
            this.f5313a = 0;
            RcspCommandCallback rcspCommandCallback = this.f5315c;
            if (rcspCommandCallback != null) {
                rcspCommandCallback.onErrCode(bluetoothDevice, baseError);
            }
        }
    }

    public RcspOpImpl(Context context, BluetoothOption bluetoothOption) {
        String simpleName = getClass().getSimpleName();
        this.TAG = simpleName;
        this.rcspDeviceMap = Collections.synchronizedMap(new b());
        Handler handler = new Handler(Looper.getMainLooper());
        this.uiHandler = handler;
        this.context = context;
        this.option = bluetoothOption;
        if (CommonUtil.getMainContext() == null) {
            CommonUtil.setMainContext(context);
        }
        JL_Log.d(simpleName, "init", CommonUtil.formatString("Lib Version = %s(%d), \n%s\nclazz : %s.", Constants.getLibVersionName(), Integer.valueOf(Constants.getLibVersionCode()), bluetoothOption, this));
        this.deviceStatusManager = DeviceStatusManager.getInstance();
        this.rcspCallbackManager = new OnRcspCallbackManager(handler);
        RcspEventListenerManager rcspEventListenerManager = new RcspEventListenerManager(handler);
        this.rcspEventListenerManager = rcspEventListenerManager;
        this.rcspAuth = new RcspAuth(new com.google.android.material.search.a(2, this), new RcspAuth.OnRcspAuthListener() { // from class: com.jieli.bluetooth.impl.rcsp.RcspOpImpl.1
            @Override // com.jieli.bluetooth.impl.RcspAuth.OnRcspAuthListener
            public void onAuthFailed(BluetoothDevice bluetoothDevice, int i3, String str) {
                RcspOpImpl.this.b(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.impl.RcspAuth.OnRcspAuthListener
            public void onAuthSuccess(BluetoothDevice bluetoothDevice) {
                RcspOpImpl.this.b(bluetoothDevice, 0);
            }

            @Override // com.jieli.bluetooth.impl.RcspAuth.OnRcspAuthListener
            public void onInitResult(boolean z4) {
                n.v("", z4, RcspOpImpl.this.TAG, "onInitResult");
            }
        });
        this.mRcspEventHandler = new RcspEventHandler(rcspEventListenerManager);
    }

    private void c(BluetoothDevice bluetoothDevice, int i3) {
        RcspDevice rcspDeviceB = b(bluetoothDevice);
        if (rcspDeviceB != null && rcspDeviceB.getConnection() == i3) {
            JL_Log.d(this.TAG, "handleDeviceConnection", "Same Connection. Skip.");
            return;
        }
        BluetoothDevice connectedDevice = getConnectedDevice();
        d(bluetoothDevice, i3);
        this.rcspCallbackManager.onConnectStateChange(bluetoothDevice, i3);
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 4) {
                        return;
                    }
                }
            }
            if (connectedDevice == null) {
                e(bluetoothDevice);
            }
            c(bluetoothDevice);
            return;
        }
        this.deviceStatusManager.removeDeviceStatus(bluetoothDevice);
        d(bluetoothDevice);
        a(bluetoothDevice, 8198);
        if (BluetoothUtil.deviceEquals(connectedDevice, bluetoothDevice)) {
            ArrayList arrayList = new ArrayList(this.rcspDeviceMap.keySet());
            BluetoothDevice remoteDevice = null;
            if (arrayList.isEmpty()) {
                e(null);
                return;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                remoteDevice = BluetoothUtil.getRemoteDevice((String) arrayList.get(size));
                if (remoteDevice != null) {
                    break;
                }
            }
            e(remoteDevice);
        }
    }

    public void configure(BluetoothOption bluetoothOption) {
        if (bluetoothOption == null) {
            bluetoothOption = BluetoothOption.createDefaultOption();
        }
        JL_Log.d(this.TAG, "configure", bluetoothOption.toString());
        this.option = bluetoothOption;
    }

    public final void d(BluetoothDevice bluetoothDevice) {
        RcspDevice rcspDeviceRemove;
        if (bluetoothDevice == null || (rcspDeviceRemove = this.rcspDeviceMap.remove(bluetoothDevice.getAddress())) == null) {
            return;
        }
        IDataHandler dataHandler = rcspDeviceRemove.getDataHandler();
        if (dataHandler != null) {
            dataHandler.release();
        }
        rcspDeviceRemove.setConnection(0);
    }

    public final void e(BluetoothDevice bluetoothDevice) {
        BluetoothDevice connectedDevice = getConnectedDevice();
        if (BluetoothUtil.deviceEquals(bluetoothDevice, connectedDevice)) {
            return;
        }
        this.usingDevice = bluetoothDevice;
        if (!isDeviceConnected(bluetoothDevice) || connectedDevice == null) {
            return;
        }
        this.rcspCallbackManager.onSwitchConnectedDevice(bluetoothDevice);
    }

    public final void f(BluetoothDevice bluetoothDevice) {
        JL_Log.d(this.TAG, "syncDeviceInfo", "device : " + bluetoothDevice);
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetDeviceInfoCmdForAll(), new RcspCommandCallback() { // from class: com.jieli.bluetooth.impl.rcsp.RcspOpImpl.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                if (commandBase instanceof GetTargetInfoCmd) {
                    GetTargetInfoCmd getTargetInfoCmd = (GetTargetInfoCmd) commandBase;
                    JL_Log.d(RcspOpImpl.this.TAG, "syncDeviceInfo", getTargetInfoCmd.toString());
                    int status = commandBase.getStatus();
                    if (status != 0) {
                        onErrCode(bluetoothDevice2, BaseError.buildResponseBadStatus(status, commandBase.getId(), commandBase.getOpCodeSn()));
                        return;
                    }
                    TargetInfoResponse targetInfoResponse = (TargetInfoResponse) getTargetInfoCmd.getResponse();
                    if (targetInfoResponse == null) {
                        onErrCode(bluetoothDevice2, new BaseError(3, 12293).setOpCode(commandBase.getId()).setSn(commandBase.getOpCodeSn()));
                    } else {
                        RcspOpImpl.this.deviceStatusManager.updateDeviceTargetInfo(bluetoothDevice2, targetInfoResponse);
                        RcspOpImpl.this.c(bluetoothDevice2);
                    }
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                JL_Log.i(RcspOpImpl.this.TAG, "syncDeviceInfo", "onErrCode : " + baseError);
                RcspOpImpl.this.a(bluetoothDevice2, baseError.getSubCode());
            }
        });
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public BluetoothOption getBluetoothOption() {
        return this.option;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothProxy
    public BluetoothDevice getConnectedDevice() {
        return this.usingDevice;
    }

    public Context getContext() {
        return this.context;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public DeviceConfiguration getDeviceConfiguration(BluetoothDevice bluetoothDevice) {
        return this.deviceStatusManager.getDeviceConfigure(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public DeviceInfo getDeviceInfo() {
        return getDeviceInfo(getConnectedDevice());
    }

    public DeviceStatusManager getStatusManager() {
        return this.deviceStatusManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void handleRcspResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        SettingsMtuResponse settingsMtuResponse;
        if (commandBase.getStatus() != 0) {
            return;
        }
        int id = commandBase.getId();
        if (id == 3) {
            GetTargetInfoCmd getTargetInfoCmd = (GetTargetInfoCmd) commandBase;
            TargetInfoResponse targetInfoResponse = (TargetInfoResponse) getTargetInfoCmd.getResponse();
            if (targetInfoResponse == null || getTargetInfoCmd.getParam() == 0 || ((GetTargetInfoParam) getTargetInfoCmd.getParam()).getMask() != -1) {
                return;
            }
            this.deviceStatusManager.updateDeviceTargetInfo(bluetoothDevice, targetInfoResponse);
            return;
        }
        if (id == 7) {
            SysInfoResponse sysInfoResponse = (SysInfoResponse) ((GetSysInfoCmd) commandBase).getResponse();
            this.mRcspEventHandler.parseAttrMessage(bluetoothDevice, sysInfoResponse.getFunction(), sysInfoResponse.getAttrs());
            return;
        }
        if (id != 49) {
            if (id == 209 && (settingsMtuResponse = (SettingsMtuResponse) ((SettingsMtuCmd) commandBase).getResponse()) != null) {
                this.deviceStatusManager.updateDeviceMaxReceiveMtu(bluetoothDevice, settingsMtuResponse.getRealMtu());
                return;
            }
            return;
        }
        QueryPhoneBtInfoCmd.Response response = ((QueryPhoneBtInfoCmd) commandBase).getResponse();
        if (response == null) {
            return;
        }
        ConnectedBtInfo connectedBtInfo = response.getConnectedBtInfo();
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo != null) {
            deviceInfo.setConnectedBtInfo(connectedBtInfo);
        }
        this.rcspEventListenerManager.onConnectedBtInfo(bluetoothDevice, connectedBtInfo);
    }

    public boolean isDeviceAuthPass(BluetoothDevice bluetoothDevice) {
        return !this.option.isUseDeviceAuth() || this.deviceStatusManager.isAuthBtDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public boolean isRcspInit() {
        return isRcspInit(getConnectedDevice());
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothProxy
    public void notifyBtDeviceConnection(BluetoothDevice bluetoothDevice, int i3) {
        JL_Log.d(this.TAG, "notifyBtDeviceConnection", CommonUtil.formatString("device = %s, status = %s", printBtDeviceInfo(bluetoothDevice), BluetoothUtil.printConnectionState(i3)));
        c(bluetoothDevice, i3);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothProxy
    public void notifyReceiveDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        boolean zIsDeviceAuthPass = isDeviceAuthPass(bluetoothDevice);
        JL_Log.d(this.TAG, "notifyReceiveDeviceData", CommonUtil.formatString("<<< device = %s, isDeviceAuthPass : %s, data : [%s]", bluetoothDevice, Boolean.valueOf(zIsDeviceAuthPass), CHexConver.byte2HexStr(bArr)));
        if (bluetoothDevice == null || bArr == null || bArr.length == 0) {
            a(bluetoothDevice, new BaseError(4097));
            return;
        }
        if (!this.option.isUseMultiDevice() && !BluetoothUtil.deviceEquals(bluetoothDevice, getConnectedDevice())) {
            a(bluetoothDevice, new BaseError(ErrorCode.SUB_ERR_USING_DEVICE_MISMATCH));
            return;
        }
        IDataHandler iDataHandlerA = a(bluetoothDevice);
        if (iDataHandlerA == null) {
            a(bluetoothDevice, new BaseError(8198));
        } else if (zIsDeviceAuthPass) {
            iDataHandlerA.addRecvData(new ReceivedDataInfo(bluetoothDevice, bArr));
        } else {
            this.rcspAuth.handleAuthData(bluetoothDevice, bArr);
        }
    }

    public String printBtDeviceInfo(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.printBtDeviceInfo(this.context, bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void registerOnRcspCallback(OnRcspCallback onRcspCallback) {
        this.rcspCallbackManager.addListener(onRcspCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void registerOnRcspEventListener(OnRcspEventListener onRcspEventListener) {
        this.rcspEventListenerManager.registerRcspEventListener(onRcspEventListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void release() {
        JL_Log.d(this.TAG, "release", "clazz : " + this);
        e(null);
        for (RcspDevice rcspDevice : this.rcspDeviceMap.values()) {
            IDataHandler dataHandler = rcspDevice.getDataHandler();
            if (dataHandler != null) {
                dataHandler.release();
            }
            rcspDevice.setConnection(0);
        }
        this.rcspDeviceMap.clear();
        this.rcspCallbackManager.release();
        this.rcspEventListenerManager.release();
        this.deviceStatusManager.release();
        this.rcspAuth.destroy();
    }

    public void sendCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, int i6, CommandCallback commandCallback, RcspCommandCallback rcspCommandCallback) {
        if (bluetoothDevice == null || commandBase == null) {
            a(bluetoothDevice, rcspCommandCallback, new BaseError(4097));
            return;
        }
        IDataHandler iDataHandlerA = a(bluetoothDevice);
        if (!isDeviceConnected(bluetoothDevice) || iDataHandlerA == null) {
            a(bluetoothDevice, rcspCommandCallback, new BaseError(8198).setOpCode(commandBase.getId()));
            return;
        }
        CmdSnGenerator cmdSnGenerator = this.option.getCmdSnGenerator();
        if (cmdSnGenerator == null) {
            cmdSnGenerator = new SnGenerator();
        }
        if (i3 == 1) {
            commandBase.setOpCodeSn(cmdSnGenerator.getRcspCmdSeq(bluetoothDevice));
        }
        if (ParseHelper.convert2BasePacket(commandBase, i3) == null) {
            a(bluetoothDevice, rcspCommandCallback, new BaseError(12293).setCode(commandBase.getId()));
        } else {
            CommandHelper.getInstance().putCommandBase(bluetoothDevice, commandBase);
            iDataHandlerA.addSendData(new SendDataInfo(bluetoothDevice, i3, commandBase, i6, commandCallback, rcspCommandCallback));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void sendCommandAsync(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, RcspCommandCallback rcspCommandCallback) {
        a(bluetoothDevice, commandBase, i3, new AnonymousClass2(i3, rcspCommandCallback));
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void sendCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase, RcspCommandCallback rcspCommandCallback) {
        sendCommand(bluetoothDevice, commandBase, 0, this.option.getTimeoutMs(), null, rcspCommandCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void sendRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, RcspCommandCallback rcspCommandCallback) {
        sendCommandAsync(bluetoothDevice, commandBase, i3, rcspCommandCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void sendRcspResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        sendCommandResponse(bluetoothDevice, commandBase, null);
    }

    public void switchConnectedDevice(BluetoothDevice bluetoothDevice) {
        if (isDeviceConnected(bluetoothDevice)) {
            e(bluetoothDevice);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void unregisterOnRcspCallback(OnRcspCallback onRcspCallback) {
        this.rcspCallbackManager.removeListener(onRcspCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void unregisterOnRcspEventListener(OnRcspEventListener onRcspEventListener) {
        this.rcspEventListenerManager.unregisterRcspEventListener(onRcspEventListener);
    }

    public final RcspDevice b(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.rcspDeviceMap.get(bluetoothDevice.getAddress());
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public DeviceInfo getDeviceInfo(BluetoothDevice bluetoothDevice) {
        return this.deviceStatusManager.getDeviceInfo(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public boolean isRcspInit(BluetoothDevice bluetoothDevice) {
        return isDeviceConnected(bluetoothDevice) && getDeviceInfo(bluetoothDevice) != null;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.IRcspOp
    public void sendRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase, RcspCommandCallback rcspCommandCallback) {
        sendCommandAsync(bluetoothDevice, commandBase, this.option.getTimeoutMs(), rcspCommandCallback);
    }

    public final void b(BluetoothDevice bluetoothDevice, int i3) {
        JL_Log.i(this.TAG, "handleAuthResult", CommonUtil.formatString("Device(%s) auth result : %s.", bluetoothDevice, CommonUtil.formatInt(i3)));
        boolean z4 = i3 == 0 || i3 == 40977;
        this.deviceStatusManager.updateDeviceIsAuth(bluetoothDevice, z4);
        if (z4) {
            c(bluetoothDevice);
        } else {
            a(bluetoothDevice, 20481);
        }
    }

    public final IDataHandler a(BluetoothDevice bluetoothDevice) {
        RcspDevice rcspDeviceB = b(bluetoothDevice);
        if (rcspDeviceB == null) {
            return null;
        }
        return rcspDeviceB.getDataHandler();
    }

    public final void d(BluetoothDevice bluetoothDevice, int i3) {
        if (bluetoothDevice == null) {
            return;
        }
        RcspDevice rcspDeviceB = b(bluetoothDevice);
        if (rcspDeviceB == null) {
            rcspDeviceB = new RcspDevice(bluetoothDevice.getAddress()).setConnection(0);
            this.rcspDeviceMap.put(bluetoothDevice.getAddress(), rcspDeviceB);
        }
        if (rcspDeviceB.getConnection() != i3) {
            rcspDeviceB.setConnection(i3);
        }
        if ((rcspDeviceB.getConnection() == 1 || rcspDeviceB.getConnection() == 4) && rcspDeviceB.getDataHandler() == null) {
            rcspDeviceB.setDataHandler(new RcspDataHandler(this, new OnRcspHandlerListener() { // from class: com.jieli.bluetooth.impl.rcsp.RcspOpImpl.5
                @Override // com.jieli.bluetooth.tool.handler.OnRcspHandlerListener
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    RcspOpImpl.this.rcspCallbackManager.onRcspError(bluetoothDevice2, baseError);
                }

                @Override // com.jieli.bluetooth.tool.handler.OnRcspHandlerListener
                public void onReceivedCommand(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    if (bluetoothDevice2 == null || commandBase == null) {
                        return;
                    }
                    if (RcspOpImpl.this.option.isUseMultiDevice() || BluetoothUtil.deviceEquals(bluetoothDevice2, RcspOpImpl.this.getConnectedDevice()) || (commandBase.getType() == 1 && (commandBase.getId() == 194 || commandBase.getId() == 161))) {
                        RcspOpImpl.this.b(bluetoothDevice2, commandBase);
                    } else {
                        JL_Log.w(RcspOpImpl.this.TAG, "onReceivedCommand", "The device is not currently in use.");
                    }
                }
            }));
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, CommandBase commandBase, int i3, RcspCommandCallback rcspCommandCallback) {
        sendCommand(bluetoothDevice, commandBase, 1, i3, null, rcspCommandCallback);
    }

    private void a(BluetoothDevice bluetoothDevice, OnRcspActionCallback<DeviceConfiguration> onRcspActionCallback) {
        DeviceConfiguration deviceConfigure = this.deviceStatusManager.getDeviceConfigure(bluetoothDevice);
        if (deviceConfigure != null) {
            if (onRcspActionCallback != null) {
                onRcspActionCallback.onSuccess(bluetoothDevice, deviceConfigure);
                return;
            }
            return;
        }
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            n.s(8198, this.TAG, "readDeviceConfiguration", onRcspActionCallback, bluetoothDevice);
        } else if (!deviceInfo.getSysExpandFunc().isSupportDevConfigure()) {
            n.s(4118, this.TAG, "readDeviceConfiguration", onRcspActionCallback, bluetoothDevice);
        } else {
            sendRcspCommand(bluetoothDevice, new GetDevConfigureCmd(), new CustomRcspActionCallback("readDeviceConfiguration", onRcspActionCallback, new IResponseParser<DeviceConfiguration>() { // from class: com.jieli.bluetooth.impl.rcsp.RcspOpImpl.4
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
                    RcspOpImpl.this.deviceStatusManager.updateDeviceConfigure(bluetoothDevice2, deviceConfiguration);
                    return deviceConfiguration;
                }
            }));
        }
    }

    public final void b(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (1 == commandBase.getId()) {
            this.rcspCallbackManager.onRcspDataCmd(bluetoothDevice, commandBase);
        } else if (commandBase.isResponseCmd()) {
            handleRcspResponse(bluetoothDevice, commandBase);
        } else {
            a(bluetoothDevice, commandBase);
        }
    }

    public final void c(BluetoothDevice bluetoothDevice) {
        boolean zIsDeviceAuthPass = isDeviceAuthPass(bluetoothDevice);
        JL_Log.d(this.TAG, "handleDeviceConnectedEvent", "device : " + bluetoothDevice + ", isDeviceAuthPass = " + zIsDeviceAuthPass);
        if (!zIsDeviceAuthPass) {
            this.rcspAuth.stopAuth(bluetoothDevice, false);
            if (this.rcspAuth.startAuth(bluetoothDevice)) {
                return;
            }
            a(bluetoothDevice, ErrorCode.SUB_ERR_START_AUTH_DEVICE);
            return;
        }
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            f(bluetoothDevice);
        } else if (deviceInfo.isMandatoryUpgrade()) {
            this.deviceStatusManager.updateDeviceMaxReceiveMtu(bluetoothDevice, 530);
            a(bluetoothDevice, 8201);
        } else {
            a(bluetoothDevice, deviceInfo);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, DeviceInfo deviceInfo) {
        if (deviceInfo.getSysExpandFunc().isSupportDevConfigure()) {
            a(bluetoothDevice, new OnRcspActionCallback<DeviceConfiguration>() { // from class: com.jieli.bluetooth.impl.rcsp.RcspOpImpl.6
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    RcspOpImpl.this.a(bluetoothDevice2, 0);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice2, DeviceConfiguration deviceConfiguration) {
                    JL_Log.d(RcspOpImpl.this.TAG, "readDeviceConfiguration", "onSuccess ---> device : " + bluetoothDevice2 + ", " + deviceConfiguration);
                    onError(bluetoothDevice2, new BaseError(0));
                }
            });
        } else {
            a(bluetoothDevice, 0);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3) {
        JL_Log.i(this.TAG, "callbackRcspInit", "device : " + bluetoothDevice + ", code : " + CommonUtil.formatInt(i3));
        this.rcspCallbackManager.onRcspInit(bluetoothDevice, i3);
    }

    public final void a(BluetoothDevice bluetoothDevice, RcspCommandCallback rcspCommandCallback, BaseError baseError) {
        if (baseError == null) {
            return;
        }
        if (rcspCommandCallback != null) {
            this.uiHandler.post(new l(rcspCommandCallback, bluetoothDevice, baseError, 2));
        } else {
            a(bluetoothDevice, baseError);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, BaseError baseError) {
        JL_Log.w(this.TAG, "notifyRcspError", CommonUtil.formatString("Device(%s) found abnormal. %s", bluetoothDevice, baseError));
        this.rcspCallbackManager.onRcspError(bluetoothDevice, baseError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        boolean z4 = commandBase.getType() == 2 || commandBase.getType() == 3;
        int id = commandBase.getId();
        if (!Command.isValidCmd(id)) {
            if (z4) {
                CommandBase commandBase2 = new CommandBase(id, "unknownCommand");
                commandBase2.setOpCodeSn(commandBase.getOpCodeSn());
                commandBase2.setStatus(2);
                sendCommandResponse(bluetoothDevice, commandBase2, null);
                return;
            }
            return;
        }
        if (id == 9) {
            UpdateSysInfoParam updateSysInfoParam = (UpdateSysInfoParam) ((UpdateSysInfoCmd) commandBase).getParam();
            if (updateSysInfoParam != null) {
                this.mRcspEventHandler.parseAttrMessage(bluetoothDevice, updateSysInfoParam.getFunction(), updateSysInfoParam.getAttrBeanList());
            }
        } else if (id == 49) {
            QueryPhoneBtInfoCmd queryPhoneBtInfoCmd = (QueryPhoneBtInfoCmd) commandBase;
            if (queryPhoneBtInfoCmd.getParam() == null) {
                return;
            }
            if (queryPhoneBtInfoCmd.getParam() instanceof QueryPhoneBtInfoCmd.NotifyParam) {
                ConnectedBtInfo connectedBtInfo = ((QueryPhoneBtInfoCmd.NotifyParam) queryPhoneBtInfoCmd.getParam()).getConnectedBtInfo();
                DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
                if (deviceInfo != null) {
                    deviceInfo.setConnectedBtInfo(connectedBtInfo);
                }
                this.rcspEventListenerManager.onConnectedBtInfo(bluetoothDevice, connectedBtInfo);
            }
        } else if (id == 209) {
            SettingsMtuCmd settingsMtuCmd = (SettingsMtuCmd) commandBase;
            SettingsMtuParam settingsMtuParam = (SettingsMtuParam) settingsMtuCmd.getParam();
            if (settingsMtuParam != null) {
                int mtu = settingsMtuParam.getMtu();
                this.deviceStatusManager.updateDeviceMaxReceiveMtu(bluetoothDevice, mtu);
                settingsMtuCmd.setResponse(new SettingsMtuResponse(mtu));
                settingsMtuCmd.setStatus(0);
                sendCommandResponse(bluetoothDevice, settingsMtuCmd, null);
            }
        }
        this.rcspCallbackManager.onRcspCommand(bluetoothDevice, commandBase);
    }
}
