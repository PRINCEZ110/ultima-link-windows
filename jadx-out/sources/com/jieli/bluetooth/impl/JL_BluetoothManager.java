package com.jieli.bluetooth.impl;

import a3.n;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.VoiceData;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.GetDevMD5Cmd;
import com.jieli.bluetooth.bean.command.GetLowLatencySettingsCmd;
import com.jieli.bluetooth.bean.command.NotifyCommunicationWayCmd;
import com.jieli.bluetooth.bean.command.data.DataCmd;
import com.jieli.bluetooth.bean.command.external_flash.GetExternalFlashMsgCmd;
import com.jieli.bluetooth.bean.command.tws.GetADVInfoCmd;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.history.HistoryBluetoothDevice;
import com.jieli.bluetooth.bean.parameter.DataParam;
import com.jieli.bluetooth.bean.parameter.GetADVInfoParam;
import com.jieli.bluetooth.bean.parameter.NotifyCommunicationWayParam;
import com.jieli.bluetooth.bean.response.ADVInfoResponse;
import com.jieli.bluetooth.bean.response.ExternalFlashMsgResponse;
import com.jieli.bluetooth.bean.response.GetDevMD5Response;
import com.jieli.bluetooth.bean.response.GetLowLatencySettingsResponse;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.IActionCallback;
import com.jieli.bluetooth.interfaces.OnReconnectHistoryRecordListener;
import com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl;
import com.jieli.bluetooth.interfaces.bluetooth.CommandCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.tool.DeviceAddrManager;
import com.jieli.bluetooth.tool.ParseHelper;
import com.jieli.bluetooth.tool.callback.BtManagerCallbackHelper;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommandBuilder;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.bluetooth.utils.TwsUtil;
import com.jieli.filebrowse.FileBrowseManager;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class JL_BluetoothManager extends RcspOpImpl implements IBluetoothManager {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f5190h = 8210;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f5191i = 10000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile JL_BluetoothManager f5192j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBluetoothOperation f5193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DeviceAddrManager f5194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BtManagerCallbackHelper f5195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile BleChangeSppParam f5196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f5197e;
    public final BluetoothCallbackImpl f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OnRcspCallback f5198g;

    /* JADX INFO: renamed from: com.jieli.bluetooth.impl.JL_BluetoothManager$2, reason: invalid class name */
    public class AnonymousClass2 implements CommandCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5200a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f5201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CommandCallback f5202c;

        public AnonymousClass2(int i3, CommandCallback commandCallback) {
            this.f5201b = i3;
            this.f5202c = commandCallback;
        }

        public final /* synthetic */ void a(CommandBase commandBase, int i3, CommandCallback commandCallback) {
            JL_BluetoothManager.this.sendCommandAsync(commandBase, i3, commandCallback);
        }

        @Override // com.jieli.bluetooth.interfaces.bluetooth.CommandCallback
        public void onCommandResponse(CommandBase commandBase) {
            if (3 == commandBase.getStatus()) {
                int i3 = this.f5200a + 1;
                this.f5200a = i3;
                if (i3 < 3) {
                    JL_BluetoothManager.this.f5197e.postDelayed(new d(this, commandBase, this.f5201b, this), 500L);
                    return;
                }
            }
            this.f5200a = 0;
            CommandCallback commandCallback = this.f5202c;
            if (commandCallback != null) {
                commandCallback.onCommandResponse(commandBase);
            }
        }

        @Override // com.jieli.bluetooth.interfaces.bluetooth.CommandCallback
        public void onErrCode(BaseError baseError) {
            this.f5200a = 0;
            CommandCallback commandCallback = this.f5202c;
            if (commandCallback != null) {
                commandCallback.onErrCode(baseError);
            }
        }
    }

    public static final class BleChangeSppParam {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BluetoothDevice f5209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BluetoothDevice f5210b;

        public BleChangeSppParam(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
            this.f5209a = bluetoothDevice;
            this.f5210b = bluetoothDevice2;
        }

        public BluetoothDevice getBleDevice() {
            return this.f5209a;
        }

        public BluetoothDevice getSppDevice() {
            return this.f5210b;
        }

        public String toString() {
            return "ChangeSppParam{bleDevice : " + this.f5209a + ", sppDevice : " + this.f5210b + '}';
        }
    }

    public JL_BluetoothManager(Context context) {
        this(context, BluetoothOption.createDefaultOption());
    }

    public static JL_BluetoothManager getInstance(Context context) {
        return getInstance(context, null);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public boolean addEventListener(IBluetoothEventListener iBluetoothEventListener) {
        return this.f5195c.addCallback(iBluetoothEventListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void clearHistoryDeviceRecord() {
        JL_Log.d(this.TAG, "clearHistoryDeviceRecord", "");
        this.f5194b.clearHistoryDeviceList();
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RcspOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void configure(BluetoothOption bluetoothOption) {
        super.configure(bluetoothOption);
        this.f5193a.setBluetoothOption(bluetoothOption);
        this.f5193a.syncHistoryBtDeviceRecord();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void connect(BluetoothDevice bluetoothDevice) {
        int iConnectBtDevice = this.f5193a.connectBtDevice(bluetoothDevice);
        JL_Log.d(this.TAG, "connect", "device : " + printBtDeviceInfo(bluetoothDevice) + ", ret : " + iConnectBtDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void destroy() {
        JL_Log.d(this.TAG, "destroy", "");
        unregisterOnRcspCallback(this.f5198g);
        this.f5193a.unregisterBluetoothCallback(this.f);
        this.f5193a.destroy();
        this.f5195c.release();
        this.f5197e.removeCallbacksAndMessages(null);
        f5192j = null;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void disconnect() {
        JL_Log.d(this.TAG, "disconnect", "");
        disconnect(getConnectedDevice());
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public boolean disconnectByProfiles(BluetoothDevice bluetoothDevice) {
        boolean zDisconnectByProfiles = this.f5193a.disconnectByProfiles(bluetoothDevice);
        JL_Log.d(this.TAG, "disconnectByProfiles", "device : " + printBtDeviceInfo(bluetoothDevice) + ", ret : " + zDisconnectByProfiles);
        return zDisconnectByProfiles;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public boolean fastConnect() {
        boolean zFastConnect = this.f5193a.fastConnect();
        n.v("", zFastConnect, this.TAG, "fastConnect");
        return zFastConnect;
    }

    public void finalize() throws Throwable {
        destroy();
        super.finalize();
    }

    public IBluetoothOperation getBluetoothOperation() {
        return this.f5193a;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public List<BluetoothDevice> getConnectedDeviceList() {
        return this.f5193a.getConnectedDeviceList();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public ArrayList<BluetoothDevice> getFoundedBluetoothDevices() {
        return this.f5193a.getDiscoveredBluetoothDevices();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public List<HistoryBluetoothDevice> getHistoryBluetoothDeviceList() {
        HistoryBluetoothDevice next;
        List<HistoryBluetoothDevice> historyBtDeviceList = this.f5194b.getHistoryBtDeviceList();
        if (!historyBtDeviceList.isEmpty()) {
            Collections.reverse(historyBtDeviceList);
            BluetoothDevice connectedDevice = getConnectedDevice();
            if (connectedDevice != null) {
                Iterator<HistoryBluetoothDevice> it = historyBtDeviceList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!isMatchDevice(next.getAddress(), connectedDevice.getAddress()));
                if (next != null) {
                    historyBtDeviceList.remove(next);
                    historyBtDeviceList.add(0, next);
                }
            }
        }
        return historyBtDeviceList;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public String getMappedDeviceAddress(String str) {
        return this.f5194b.getDeviceAddr(str);
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RcspOpImpl
    public void handleRcspResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        super.handleRcspResponse(bluetoothDevice, commandBase);
        this.f5195c.onDeviceResponse(bluetoothDevice, commandBase);
        d(bluetoothDevice, commandBase);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public boolean isBluetoothEnabled() {
        return this.f5193a.isBluetoothEnabled();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public boolean isConnectedBtDevice(BluetoothDevice bluetoothDevice) {
        return this.f5193a.isConnectedDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public boolean isConnectedByProfile(BluetoothDevice bluetoothDevice) {
        return this.f5193a.isConnectedByProfile(bluetoothDevice) == 2;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothProxy
    public boolean isDeviceConnected(BluetoothDevice bluetoothDevice) {
        return this.f5193a.isConnectedDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public boolean isMatchDevice(String str, String str2) {
        return this.f5194b.isMatchDevice(str, str2);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public boolean isReconnecting() {
        return this.f5193a.isReconnecting();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public boolean isUseBtDevice(BluetoothDevice bluetoothDevice) {
        return this.f5193a.isConnectedDevice(bluetoothDevice) && this.f5194b.isMatchDevice(bluetoothDevice, getConnectedDevice());
    }

    public final boolean l(BluetoothDevice bluetoothDevice) {
        return this.f5196d != null && BluetoothUtil.deviceEquals(this.f5196d.f5209a, bluetoothDevice);
    }

    public final void m(BluetoothDevice bluetoothDevice) {
        BluetoothDevice cacheEdrDevice = this.f5193a.getCacheEdrDevice(bluetoothDevice);
        if (cacheEdrDevice == null) {
            cacheEdrDevice = bluetoothDevice;
        }
        this.f5196d = new BleChangeSppParam(bluetoothDevice, cacheEdrDevice);
        JL_Log.d(this.TAG, "notifyDeviceChangeSpp", this.f5196d.toString());
        this.f5197e.removeMessages(8210);
        Handler handler = this.f5197e;
        handler.sendMessageDelayed(handler.obtainMessage(8210, this.f5196d), f5191i);
        sendRcspCommand(bluetoothDevice, new NotifyCommunicationWayCmd(new NotifyCommunicationWayParam(1)), new BooleanRcspActionCallback("notifyDeviceChangeSpp", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.impl.JL_BluetoothManager.3
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                JL_BluetoothManager.this.f5196d = null;
                JL_BluetoothManager.this.f5197e.removeMessages(8210);
                JL_BluetoothManager.this.e(bluetoothDevice2, 1);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, Boolean bool) {
            }
        }));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public boolean openOrCloseBluetooth(boolean z4) {
        return z4 ? this.f5193a.enableBluetooth() : this.f5193a.disableBluetooth();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void reconnectHistoryBluetoothDevice(HistoryBluetoothDevice historyBluetoothDevice, long j2, OnReconnectHistoryRecordListener onReconnectHistoryRecordListener) {
        this.f5193a.reconnectHistoryBluetoothDevice(historyBluetoothDevice, j2, onReconnectHistoryRecordListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public boolean removeEventListener(IBluetoothEventListener iBluetoothEventListener) {
        return this.f5195c.removeCallback(iBluetoothEventListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void removeHistoryDevice(HistoryBluetoothDevice historyBluetoothDevice, IActionCallback<HistoryBluetoothDevice> iActionCallback) {
        JL_Log.d(this.TAG, "removeHistoryDevice", "" + historyBluetoothDevice);
        this.f5193a.removeHistoryDevice(historyBluetoothDevice, iActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public int scan(int i3) {
        return scan(0, i3);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    @Deprecated
    public void sendCommandAsync(CommandBase commandBase, int i3, CommandCallback commandCallback) {
        sendCommand(getConnectedDevice(), commandBase, 1, i3, new AnonymousClass2(i3, commandCallback), null);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    @Deprecated
    public void sendCommandResponse(CommandBase commandBase) {
        sendCommandResponse(getConnectedDevice(), commandBase);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    @Deprecated
    public void sendData(CommandBase commandBase, byte[] bArr) {
        sendData(getConnectedDevice(), commandBase, bArr);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothProxy
    public boolean sendDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (!this.f5193a.isConnectedDevice(bluetoothDevice) || bArr == null) {
            return false;
        }
        return this.f5193a.isConnectedGattDevice(bluetoothDevice) ? this.f5193a.writeDataToBLEDevice(bluetoothDevice, this.option.getBleServiceUUID(), this.option.getBleWriteUUID(), bArr) : this.f5193a.writeDataToSppDevice(bluetoothDevice, this.option.getSppUUID(), bArr);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void startConnectByBreProfiles(BluetoothDevice bluetoothDevice) {
        int iStartConnectByBreProfiles = this.f5193a.startConnectByBreProfiles(bluetoothDevice);
        JL_Log.d(this.TAG, "startConnectByBreProfiles", "device : " + printBtDeviceInfo(bluetoothDevice) + ", ret : " + iStartConnectByBreProfiles);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public boolean stopReconnect() {
        return this.f5193a.stopReconnect();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public int stopScan() {
        int scanType = this.f5193a.getScanType();
        int iStopDeviceScan = scanType == 1 ? this.f5193a.stopDeviceScan() : this.f5193a.stopBLEScan();
        JL_Log.d(this.TAG, "stopScan", "scanType : " + scanType + ", ret = " + iStopDeviceScan);
        return iStopDeviceScan;
    }

    @Override // com.jieli.bluetooth.impl.rcsp.RcspOpImpl, com.jieli.bluetooth.interfaces.rcsp.IRcspOp, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void switchConnectedDevice(BluetoothDevice bluetoothDevice) {
        if (!isConnectedBtDevice(bluetoothDevice) || getDeviceInfo(bluetoothDevice) == null) {
            return;
        }
        this.f5193a.setConnectedDevice(bluetoothDevice);
        super.switchConnectedDevice(bluetoothDevice);
    }

    public void syncTime(BluetoothDevice bluetoothDevice) {
        sendRcspCommand(bluetoothDevice, CommandBuilder.buildSyncTimeCmd(Calendar.getInstance()), new BooleanRcspActionCallback("syncTime", null));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void synchronizationBtDeviceStatus() {
        JL_Log.d(this.TAG, "synchronizationBtDeviceStatus", "");
        this.f5193a.synchronizationBtDeviceStatus();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public int unPair(BluetoothDevice bluetoothDevice) {
        return this.f5193a.tryToUnPair(bluetoothDevice) ? 0 : 4102;
    }

    public JL_BluetoothManager(Context context, BluetoothOption bluetoothOption) {
        super(context, bluetoothOption);
        Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth.impl.JL_BluetoothManager.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == 8210) {
                    Object obj = message.obj;
                    if (!(obj instanceof BleChangeSppParam)) {
                        return false;
                    }
                    BleChangeSppParam bleChangeSppParam = (BleChangeSppParam) obj;
                    JL_Log.i(((RcspOpImpl) JL_BluetoothManager.this).TAG, "MSG_CHANGE_SPP_TIMEOUT", bleChangeSppParam.toString());
                    JL_BluetoothManager.this.f5196d = null;
                    if (JL_BluetoothManager.this.f5193a.isConnectedSppDevice(bleChangeSppParam.f5210b)) {
                        JL_BluetoothManager.this.e(bleChangeSppParam.f5210b, 1);
                        return true;
                    }
                    if (JL_BluetoothManager.this.f5193a.isConnectedGattDevice(bleChangeSppParam.f5209a)) {
                        JL_BluetoothManager.this.e(bleChangeSppParam.f5209a, 1);
                        return true;
                    }
                    JL_BluetoothManager.this.e(bleChangeSppParam.f5209a, 2);
                }
                return true;
            }
        });
        this.f5197e = handler;
        BluetoothCallbackImpl bluetoothCallbackImpl = new BluetoothCallbackImpl() { // from class: com.jieli.bluetooth.impl.JL_BluetoothManager.6
            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3) {
                JL_BluetoothManager.this.f5195c.onA2dpStatus(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onAdapterStatus(boolean z4, boolean z6) {
                JL_Log.i(((RcspOpImpl) JL_BluetoothManager.this).TAG, "onAdapterStatus", "bEnabled : " + z4 + " ,bHasBle : " + z6);
                JL_BluetoothManager.this.f5195c.onAdapterStatus(z4, z6);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
            public void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
                JL_BluetoothManager.this.notifyReceiveDeviceData(bluetoothDevice, bArr);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onBondStatus(BluetoothDevice bluetoothDevice, int i3) {
                JL_BluetoothManager.this.f5195c.onBondStatus(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
                BleChangeSppParam bleChangeSppParam;
                JL_Log.i(((RcspOpImpl) JL_BluetoothManager.this).TAG, "onConnection", "device : " + JL_BluetoothManager.this.printBtDeviceInfo(bluetoothDevice) + ", status : " + BluetoothUtil.printConnectionState(i3));
                JL_BluetoothManager.this.notifyBtDeviceConnection(bluetoothDevice, i3);
                if (i3 == 0 && (bleChangeSppParam = JL_BluetoothManager.this.f5196d) != null && BluetoothUtil.deviceEquals(bleChangeSppParam.f5209a, bluetoothDevice)) {
                    JL_BluetoothManager.this.f5196d = null;
                    JL_BluetoothManager.this.f5197e.removeMessages(8210);
                    JL_Log.d(((RcspOpImpl) JL_BluetoothManager.this).TAG, "onConnection", CommonUtil.formatString("Ble(%s) is disconnected. So Ready to connect spp(%s)", bleChangeSppParam.f5209a, bleChangeSppParam.f5210b));
                    if (JL_BluetoothManager.this.f5193a.connectSPPDevice(bleChangeSppParam.f5210b) != 0) {
                        JL_BluetoothManager.this.e(bluetoothDevice, 2);
                    }
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDeviceCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                JL_BluetoothManager.this.f5195c.onDeviceCommand(bluetoothDevice, commandBase);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
                JL_BluetoothManager.this.f5195c.onDeviceData(bluetoothDevice, bArr);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDeviceVadEnd(BluetoothDevice bluetoothDevice) {
                JL_BluetoothManager.this.f5195c.onDeviceVadEnd(bluetoothDevice);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDeviceVoiceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
                JL_BluetoothManager.this.f5195c.onDeviceVoiceData(bluetoothDevice, bArr);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            @SuppressLint({"MissingPermission"})
            public void onDiscovery(BluetoothDevice bluetoothDevice) {
                if (bluetoothDevice == null) {
                    return;
                }
                JL_BluetoothManager.this.f5195c.onDiscovery(bluetoothDevice);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDiscoveryStatus(boolean z4, boolean z6) {
                JL_BluetoothManager.this.f5195c.onDiscoveryStatus(z4, z6);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onError(BaseError baseError) {
                if (baseError == null) {
                    return;
                }
                JL_BluetoothManager.this.f5195c.onError(baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onHfpStatus(BluetoothDevice bluetoothDevice, int i3) {
                JL_BluetoothManager.this.f5195c.onHfpStatus(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onShowDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                JL_BluetoothManager.this.f5195c.onShowDialog(bluetoothDevice, bleScanMessage);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
            public void onSppDataNotification(BluetoothDevice bluetoothDevice, byte[] bArr) {
                JL_BluetoothManager.this.notifyReceiveDeviceData(bluetoothDevice, bArr);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onSppStatus(BluetoothDevice bluetoothDevice, int i3) {
                JL_BluetoothManager.this.f5195c.onSppStatus(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
                JL_BluetoothManager.this.switchConnectedDevice(bluetoothDevice);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDeviceVoiceData(BluetoothDevice bluetoothDevice, VoiceData voiceData) {
                JL_BluetoothManager.this.f5195c.onDeviceVoiceData(bluetoothDevice, voiceData);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                if (bluetoothDevice == null) {
                    return;
                }
                JL_BluetoothManager.this.f5195c.onDiscovery(bluetoothDevice, bleScanMessage);
            }
        };
        this.f = bluetoothCallbackImpl;
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.bluetooth.impl.JL_BluetoothManager.7
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
                if (i3 == 1 || i3 == 4) {
                    return;
                }
                JL_BluetoothManager.this.c(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                JL_BluetoothManager.this.f5195c.onDeviceCommand(bluetoothDevice, commandBase);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspDataCmd(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                JL_BluetoothManager.this.c(bluetoothDevice, commandBase);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                JL_BluetoothManager.this.f5195c.onError(baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspInit(BluetoothDevice bluetoothDevice, int i3) {
                if (i3 == 0 || i3 == 8201) {
                    JL_BluetoothManager.this.c(bluetoothDevice, 1);
                } else {
                    if (JL_BluetoothManager.this.l(bluetoothDevice)) {
                        return;
                    }
                    JL_BluetoothManager.this.disconnect(bluetoothDevice);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
                JL_BluetoothManager.this.f5195c.onSwitchConnectedDevice(bluetoothDevice);
            }
        };
        this.f5198g = onRcspCallback;
        if (!DeviceAddrManager.isInit()) {
            DeviceAddrManager.init(context);
        }
        this.f5194b = DeviceAddrManager.getInstance();
        BluetoothOperationImpl bluetoothOperationImpl = new BluetoothOperationImpl(context, bluetoothOption);
        this.f5193a = bluetoothOperationImpl;
        bluetoothOperationImpl.registerBluetoothCallback(bluetoothCallbackImpl);
        this.f5195c = new BtManagerCallbackHelper(handler);
        FileBrowseManager.getInstance().initRcsp(this);
        registerOnRcspCallback(onRcspCallback);
    }

    public static JL_BluetoothManager getInstance(Context context, BluetoothOption bluetoothOption) {
        if (f5192j == null) {
            synchronized (JL_BluetoothManager.class) {
                try {
                    if (f5192j == null) {
                        if (bluetoothOption == null) {
                            f5192j = new JL_BluetoothManager(context);
                        } else {
                            f5192j = new JL_BluetoothManager(context, bluetoothOption);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5192j;
    }

    public final void c(BluetoothDevice bluetoothDevice, int i3) {
        if (i3 != 1 && i3 != 4) {
            if (l(bluetoothDevice)) {
                return;
            }
            e(bluetoothDevice, i3);
        } else if (this.deviceStatusManager.isEnterLowPowerMode(bluetoothDevice) && this.deviceStatusManager.getDeviceConnectStatus(bluetoothDevice) == 1) {
            JL_Log.i(this.TAG, "handleDeviceConnection", CommonUtil.formatString("device[%s] in low power mode, no need repeat callback connected status.", printBtDeviceInfo(bluetoothDevice)));
        } else {
            k(bluetoothDevice);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        DeviceInfo deviceInfo;
        String bleAddr;
        if (commandBase == null || commandBase.getStatus() != 0) {
            return;
        }
        int id = commandBase.getId();
        if (id != 11) {
            if (id == 193) {
                GetADVInfoCmd getADVInfoCmd = (GetADVInfoCmd) commandBase;
                ADVInfoResponse aDVInfoResponse = (ADVInfoResponse) getADVInfoCmd.getResponse();
                if (aDVInfoResponse == null || getADVInfoCmd.getParam() == 0 || ((GetADVInfoParam) getADVInfoCmd.getParam()).getMask() != -1) {
                    return;
                }
                this.f5194b.updateHistoryBtDeviceInfo(bluetoothDevice, aDVInfoResponse.getVid(), aDVInfoResponse.getUid(), aDVInfoResponse.getPid());
                this.deviceStatusManager.updateDeviceAdvInfo(bluetoothDevice, aDVInfoResponse);
                return;
            }
            if (id != 214) {
                if (id != 231) {
                    return;
                }
                disconnect();
                return;
            } else {
                ExternalFlashMsgResponse externalFlashMsgResponse = (ExternalFlashMsgResponse) ((GetExternalFlashMsgCmd) commandBase).getResponse();
                if (externalFlashMsgResponse == null) {
                    return;
                }
                this.deviceStatusManager.updateExtFlashMsg(bluetoothDevice, externalFlashMsgResponse);
                return;
            }
        }
        NotifyCommunicationWayParam notifyCommunicationWayParam = (NotifyCommunicationWayParam) ((NotifyCommunicationWayCmd) commandBase).getParam();
        if (notifyCommunicationWayParam == null) {
            return;
        }
        int way = notifyCommunicationWayParam.getWay();
        int deviceProtocol = BluetoothUtil.getDeviceProtocol(this.option, bluetoothDevice);
        JL_Log.d(this.TAG, "switchMode", "changeConnectWay = " + way + ", deviceConnectWay = " + deviceProtocol);
        if (deviceProtocol == way || (deviceInfo = getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        if (way == 0) {
            if (getBluetoothOperation().isConnectedBLEDevice(bluetoothDevice)) {
                bleAddr = bluetoothDevice.getAddress();
            } else {
                bleAddr = BluetoothAdapter.checkBluetoothAddress(deviceInfo.getEdrAddr()) ? deviceInfo.getEdrAddr() : this.f5194b.getDeviceAddr(bluetoothDevice.getAddress());
            }
        } else if (getBluetoothOperation().isConnectedSppDevice(bluetoothDevice)) {
            bleAddr = bluetoothDevice.getAddress();
        } else {
            bleAddr = BluetoothAdapter.checkBluetoothAddress(deviceInfo.getBleAddr()) ? deviceInfo.getBleAddr() : this.f5194b.getDeviceAddr(bluetoothDevice.getAddress());
        }
        JL_Log.i(this.TAG, "switchMode", "changeConnectWay = " + way + ", targetAddr = " + bleAddr + ", device = " + printBtDeviceInfo(bluetoothDevice));
    }

    public final void e(BluetoothDevice bluetoothDevice, int i3) {
        JL_Log.d(this.TAG, "callbackConnection", "device : " + printBtDeviceInfo(bluetoothDevice) + ", " + BluetoothUtil.printConnectionState(i3));
        this.deviceStatusManager.updateDeviceConnectStatus(bluetoothDevice, i3);
        int i6 = 1;
        if (i3 == 1) {
            if (!this.f5193a.isConnectedSppDevice(bluetoothDevice)) {
                i6 = this.f5193a.isConnectedGattOverBrEdrDevice(bluetoothDevice) ? 2 : 0;
            }
            this.f5194b.saveBluetoothDeviceAddr(bluetoothDevice, i6, i6 == 0 ? h(bluetoothDevice) : g(bluetoothDevice));
        }
        this.f5195c.onConnection(bluetoothDevice, i3);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031  */
    public final String g(BluetoothDevice bluetoothDevice) {
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice;
        if (bluetoothDevice == null) {
            return null;
        }
        String address = bluetoothDevice.getAddress();
        if (isDeviceConnected(bluetoothDevice)) {
            DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
            if (deviceInfo != null) {
                String bleAddr = deviceInfo.getBleAddr();
                if (CHexConver.checkBluetoothAddress(bleAddr)) {
                    return bleAddr;
                }
            }
            if (!this.f5193a.isConnectedBLEDevice(bluetoothDevice)) {
                historyBluetoothDeviceFindHistoryBluetoothDevice = this.f5193a.findHistoryBluetoothDevice(address);
                if (historyBluetoothDeviceFindHistoryBluetoothDevice != null) {
                    return historyBluetoothDeviceFindHistoryBluetoothDevice.getBleAddress();
                }
            }
        } else {
            historyBluetoothDeviceFindHistoryBluetoothDevice = this.f5193a.findHistoryBluetoothDevice(address);
            if (historyBluetoothDeviceFindHistoryBluetoothDevice != null) {
                return historyBluetoothDeviceFindHistoryBluetoothDevice.getBleAddress();
            }
        }
        return address;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    public final String h(BluetoothDevice bluetoothDevice) {
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice;
        if (bluetoothDevice == null) {
            return null;
        }
        String address = bluetoothDevice.getAddress();
        if (isDeviceConnected(bluetoothDevice)) {
            DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
            if (deviceInfo != null) {
                String edrAddr = deviceInfo.getEdrAddr();
                if (CHexConver.checkBluetoothAddress(edrAddr)) {
                    return edrAddr;
                }
            }
            if (!this.f5193a.isConnectedSppDevice(bluetoothDevice) && !this.f5193a.isConnectedGattOverBrEdrDevice(bluetoothDevice)) {
                historyBluetoothDeviceFindHistoryBluetoothDevice = this.f5193a.findHistoryBluetoothDevice(address);
                if (historyBluetoothDeviceFindHistoryBluetoothDevice != null) {
                    return historyBluetoothDeviceFindHistoryBluetoothDevice.getClassicAddress();
                }
            }
        } else {
            historyBluetoothDeviceFindHistoryBluetoothDevice = this.f5193a.findHistoryBluetoothDevice(address);
            if (historyBluetoothDeviceFindHistoryBluetoothDevice != null) {
                return historyBluetoothDeviceFindHistoryBluetoothDevice.getClassicAddress();
            }
        }
        return address;
    }

    public final void i(BluetoothDevice bluetoothDevice) {
        sendRcspCommand(bluetoothDevice, new GetDevMD5Cmd(), new CustomRcspActionCallback("getDevMD5", null, new IResponseParser<String>() { // from class: com.jieli.bluetooth.impl.JL_BluetoothManager.5
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public String obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                GetDevMD5Response getDevMD5Response = (GetDevMD5Response) ((GetDevMD5Cmd) commandBase).getResponse();
                String md5 = getDevMD5Response == null ? "" : getDevMD5Response.getMd5();
                JL_Log.i(((RcspOpImpl) JL_BluetoothManager.this).TAG, "getDevMD5", "success, MD5 : " + md5);
                ((RcspOpImpl) JL_BluetoothManager.this).deviceStatusManager.updateDeviceMD5(bluetoothDevice2, md5);
                return md5;
            }
        }));
    }

    public final void j(BluetoothDevice bluetoothDevice) {
        sendRcspCommand(bluetoothDevice, new GetLowLatencySettingsCmd(), new CustomRcspActionCallback("getLatencyModeSettings", null, new IResponseParser<GetLowLatencySettingsResponse>() { // from class: com.jieli.bluetooth.impl.JL_BluetoothManager.4
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                return 0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
            public GetLowLatencySettingsResponse obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                GetLowLatencySettingsResponse getLowLatencySettingsResponse = (GetLowLatencySettingsResponse) ((GetLowLatencySettingsCmd) commandBase).getResponse();
                if (getLowLatencySettingsResponse != null) {
                    ((RcspOpImpl) JL_BluetoothManager.this).deviceStatusManager.updateDeviceLowLatencySettings(bluetoothDevice2, getLowLatencySettingsResponse);
                }
                return getLowLatencySettingsResponse;
            }
        }));
    }

    public final void k(BluetoothDevice bluetoothDevice) {
        DeviceInfo deviceInfo = getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            return;
        }
        boolean zIsConnectedBLEDevice = this.f5193a.isConnectedBLEDevice(bluetoothDevice);
        String strG = g(bluetoothDevice);
        String strH = h(bluetoothDevice);
        if (CHexConver.checkBluetoothAddress(strG) && CHexConver.checkBluetoothAddress(strH)) {
            JL_Log.d(this.TAG, "handleRcspConnected", this.f5194b.putDeviceAddr(strG, strH).toString());
        }
        if (deviceInfo.isMandatoryUpgrade() || deviceInfo.isBleOnly() || !BluetoothAdapter.checkBluetoothAddress(strH) || deviceInfo.getSdkType() == 12) {
            a(bluetoothDevice, false, deviceInfo);
            return;
        }
        if (!this.option.isMandatoryUseBLE()) {
            boolean z4 = (deviceInfo.getEdrProfile() & 128) > 0;
            JL_Log.d(this.TAG, "handleDeviceTargetInfo", "isUseSpp : " + z4 + ", isBleConnected : " + zIsConnectedBLEDevice);
            if (zIsConnectedBLEDevice && z4 && (!deviceInfo.isSupportLeAudio() || !deviceInfo.isLeAudioConnected())) {
                this.f5194b.updateHistoryBtDeviceInfo(bluetoothDevice, 1, strH);
                m(bluetoothDevice);
                return;
            }
        }
        a(bluetoothDevice, !(this.deviceStatusManager.isEnterLowPowerMode(bluetoothDevice) || this.option.isEnterLowPowerMode()), deviceInfo);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public int scan(int i3, int i6) {
        int iStartDeviceScan = i3 == 1 ? this.f5193a.startDeviceScan(i6) : this.f5193a.startBLEScan(i6);
        JL_Log.d(this.TAG, "scan", "type : " + i3 + ", timeout : " + i6 + ", ret : " + iStartDeviceScan);
        return iStartDeviceScan;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void sendCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        sendCommandResponse(bluetoothDevice, commandBase, null);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void sendData(BluetoothDevice bluetoothDevice, CommandBase commandBase, byte[] bArr) {
        DataCmd dataCmdBuildDataCmd = CommandBuilder.buildDataCmd(commandBase, bArr);
        if (dataCmdBuildDataCmd != null) {
            sendRcspCommand(bluetoothDevice, dataCmdBuildDataCmd, null);
        } else {
            JL_Log.i(this.TAG, "sendData", "Data Command is null.");
            this.f5195c.onError(new BaseError(3, 4097));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void connect(BluetoothDevice bluetoothDevice, int i3) {
        int iConnectBtDevice = this.f5193a.connectBtDevice(bluetoothDevice, i3);
        JL_Log.d(this.TAG, "connect", "device : " + printBtDeviceInfo(bluetoothDevice) + ", connectWay : " + BluetoothConstant.printProtocolType(i3) + ", ret : " + iConnectBtDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothManager
    public void disconnect(BluetoothDevice bluetoothDevice) {
        JL_Log.d(this.TAG, "disconnect", "device : " + printBtDeviceInfo(bluetoothDevice));
        this.f5193a.disconnectBtDevice(bluetoothDevice);
    }

    public final void b(BluetoothDevice bluetoothDevice, DeviceInfo deviceInfo) {
        int edrStatus = deviceInfo.getEdrStatus();
        BluetoothDevice remoteDevice = BluetoothUtil.getRemoteDevice(h(bluetoothDevice));
        JL_Log.d(this.TAG, "syncClassicDeviceState", CommonUtil.formatString("edrDevice : %s.", remoteDevice));
        if (remoteDevice == null) {
            return;
        }
        int iIsConnectedByProfile = this.f5193a.isConnectedByProfile(remoteDevice);
        String str = this.TAG;
        StringBuilder sbP = n.p(edrStatus, "edrStatus : ", ", edrState : ");
        sbP.append(BluetoothUtil.printBtConnection(iIsConnectedByProfile));
        JL_Log.d(str, "syncClassicDeviceState", sbP.toString());
        if (edrStatus == 1 && iIsConnectedByProfile == 2) {
            a(bluetoothDevice, remoteDevice);
        } else if (iIsConnectedByProfile == 0) {
            JL_Log.d(this.TAG, "syncClassicDeviceState", CommonUtil.formatString("Ready to connect classic(%s). result = %s.", remoteDevice, Integer.valueOf(this.f5193a.startConnectByBreProfiles(remoteDevice))));
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, boolean z4, DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return;
        }
        boolean zIsConnectedBLEDevice = this.f5193a.isConnectedBLEDevice(bluetoothDevice);
        boolean zIsSupportTws = TwsUtil.isSupportTws(this, bluetoothDevice);
        boolean zIsMandatoryUpgrade = deviceInfo.isMandatoryUpgrade();
        if (zIsConnectedBLEDevice && !zIsMandatoryUpgrade && zIsSupportTws) {
            a(bluetoothDevice, deviceInfo.isGameMode());
        }
        if (deviceInfo.isSupportMD5()) {
            i(bluetoothDevice);
        }
        if (deviceInfo.isRTCEnable()) {
            syncTime(bluetoothDevice);
        }
        e(bluetoothDevice, 1);
        if (z4) {
            b(bluetoothDevice, deviceInfo);
        }
    }

    public final void c(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        DataParam param;
        if (bluetoothDevice == null || commandBase == null || (param = ((DataCmd) commandBase).getParam()) == null) {
            return;
        }
        int xmOpCode = param.getXmOpCode();
        BasePacket basePacketConvert2BasePacket = ParseHelper.convert2BasePacket(commandBase, 1);
        JL_Log.d(this.TAG, "handleRcspData", "responseCmdId : " + xmOpCode);
        if (xmOpCode == 4) {
            VoiceData data = new VoiceData().setDataType(1).setChannel(1).setFormat(2).setSampleRate(16000).setData(ParseHelper.packSendBasePacket(basePacketConvert2BasePacket));
            this.deviceStatusManager.updateDeviceVoiceConfig(bluetoothDevice, data);
            this.f5195c.onDeviceVoiceData(bluetoothDevice, basePacketConvert2BasePacket.getParamData());
            this.f5195c.onDeviceVoiceData(bluetoothDevice, data);
            return;
        }
        this.f5195c.onDeviceData(bluetoothDevice, basePacketConvert2BasePacket.getParamData());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    public final void a(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
        if (!BluetoothConstant.IS_CHANGE_ACTIVITY_DEVICE || bluetoothDevice == null || bluetoothDevice2 == null) {
            return;
        }
        BluetoothDevice connectedDevice = getConnectedDevice();
        BluetoothDevice activityBluetoothDevice = this.f5193a.getActivityBluetoothDevice();
        if (BluetoothUtil.deviceEquals(bluetoothDevice, connectedDevice)) {
            if (BluetoothUtil.deviceEquals(activityBluetoothDevice, bluetoothDevice2)) {
                bluetoothDevice2 = null;
            }
        } else {
            bluetoothDevice2 = this.f5193a.getCacheEdrDevice(connectedDevice);
            if (BluetoothUtil.deviceEquals(activityBluetoothDevice, bluetoothDevice2)) {
                bluetoothDevice2 = null;
            }
        }
        if (bluetoothDevice2 != null) {
            boolean activityBluetoothDevice2 = this.f5193a.setActivityBluetoothDevice(bluetoothDevice2);
            JL_Log.d(this.TAG, "tryToChangeActivityDevice", "setActivityBluetoothDevice : " + activityBluetoothDevice2 + ", device : " + printBtDeviceInfo(bluetoothDevice2));
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, boolean z4) {
        if (this.deviceStatusManager.isEnableLatencyMode(bluetoothDevice) != z4) {
            this.deviceStatusManager.updateDeviceIsEnableLatencyMode(bluetoothDevice, z4);
        }
        if (z4 && this.deviceStatusManager.getLatencySettings(bluetoothDevice) == null) {
            j(bluetoothDevice);
        }
    }
}
