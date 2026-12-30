package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.jieli.bluetooth.impl.rcsp.translation.TranslationImpl;
import com.jieli.bluetooth.tool.DeviceReconnectManagerModify;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_bt_ota.constant.JL_Constant;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.interfaces.BtEventCallback;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.ReConnectDevMsg;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import com.jieli.jl_bt_ota.util.ParseDataUtil;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DeviceReConnectManager {
    public static long RECONNECT_TIMEOUT = 65000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f6232h = "DeviceReConnectManager";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f6233i = 3000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f6234j = 20000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f6235k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f6236l = 30000;
    private static final int m = 2000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f6237n = 37973;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f6238o = 37974;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f6239p = 37975;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BluetoothOTAManager f6241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile ReConnectDevMsg f6242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6243d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, BleScanMessage> f6244e = new HashMap();
    private final Handler f = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_bt_ota.tool.DeviceReConnectManager.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case DeviceReConnectManager.f6237n /* 37973 */:
                    DeviceReConnectManager.this.b();
                    break;
                case DeviceReConnectManager.f6238o /* 37974 */:
                    JL_Log.w(DeviceReConnectManager.f6232h, "MSG_RECONNECT_DEVICE_TIMEOUT", "" + DeviceReConnectManager.this.f6242c);
                    if (DeviceReConnectManager.this.f6242c != null) {
                        DeviceReConnectManager.this.f6242c.setState(0);
                        DeviceReConnectManager deviceReConnectManager = DeviceReConnectManager.this;
                        deviceReConnectManager.a(OTAError.buildError(ErrorCode.SUB_ERR_RECONNECT_TIMEOUT, deviceReConnectManager.f6242c.toString()));
                    }
                    break;
                case DeviceReConnectManager.f6239p /* 37975 */:
                    JL_Log.w(DeviceReConnectManager.f6232h, "MSG_CONNECT_DEVICE_TIMEOUT", "" + DeviceReConnectManager.this.f6242c);
                    if (DeviceReConnectManager.this.f6242c != null) {
                        DeviceReConnectManager.this.f6242c.setState(0);
                        DeviceReConnectManager deviceReConnectManager2 = DeviceReConnectManager.this;
                        deviceReConnectManager2.a(deviceReConnectManager2.f6242c.getAddress());
                    }
                    break;
            }
            return true;
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BtEventCallback f6245g;

    public DeviceReConnectManager(Context context, BluetoothOTAManager bluetoothOTAManager) {
        BtEventCallback btEventCallback = new BtEventCallback() { // from class: com.jieli.jl_bt_ota.tool.DeviceReConnectManager.2
            @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.IBluetoothCallback
            public void onAdapterStatus(boolean z4, boolean z6) {
                if (z4 || !DeviceReConnectManager.this.isDeviceReconnecting()) {
                    return;
                }
                JL_Log.d(DeviceReConnectManager.f6232h, "onAdapterStatus", "bluetooth is off.");
            }

            @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.IBluetoothCallback
            public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
                byte[] rawData;
                if (bluetoothDevice == null || !DeviceReConnectManager.this.isDeviceReconnecting() || i3 == 3) {
                    return;
                }
                boolean z4 = DeviceReConnectManager.this.f.hasMessages(DeviceReConnectManager.f6239p) || DeviceReConnectManager.this.f();
                JL_Log.d(DeviceReConnectManager.f6232h, "onConnection", "isConnecting: " + z4 + ", status = " + i3);
                if (z4) {
                    BleScanMessage bleScanMessage = (BleScanMessage) DeviceReConnectManager.this.f6244e.get(bluetoothDevice.getAddress());
                    if (bleScanMessage != null) {
                        JL_Log.d(DeviceReConnectManager.f6232h, "onConnection", "bleScanMessage: " + bleScanMessage);
                        rawData = bleScanMessage.getRawData();
                    } else {
                        rawData = null;
                    }
                    boolean zA = DeviceReConnectManager.this.a(bluetoothDevice, rawData);
                    JL_Log.w(DeviceReConnectManager.f6232h, "onConnection", CommonUtil.formatString("device : %s, status : %d, isReConnectDevice : %s", DeviceReConnectManager.this.b(bluetoothDevice), Integer.valueOf(i3), Boolean.valueOf(zA)));
                    if (zA) {
                        if (DeviceReConnectManager.this.f6242c != null) {
                            DeviceReConnectManager.this.f6242c.setState(0);
                        }
                        DeviceReConnectManager.this.f.removeMessages(DeviceReConnectManager.f6239p);
                        if (i3 == 1 || i3 == 4) {
                            JL_Log.d(DeviceReConnectManager.f6232h, "onConnection", "reconnect device success.");
                            DeviceReConnectManager.this.stopReconnectTask();
                        } else if (i3 == 2 || i3 == 0) {
                            JL_Log.i(DeviceReConnectManager.f6232h, "onConnection", "connect device failed.");
                            DeviceReConnectManager.this.a(bluetoothDevice.getAddress());
                        }
                    }
                }
            }

            @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.IBluetoothCallback
            public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                byte[] rawData;
                if (bluetoothDevice == null || !DeviceReConnectManager.this.isDeviceReconnecting()) {
                    return;
                }
                if (bleScanMessage != null) {
                    DeviceReConnectManager.this.f6244e.put(bluetoothDevice.getAddress(), bleScanMessage);
                    rawData = bleScanMessage.getRawData();
                } else {
                    rawData = null;
                }
                boolean zA = DeviceReConnectManager.this.a(bluetoothDevice, rawData);
                JL_Log.d(DeviceReConnectManager.f6232h, "onDiscovery", CommonUtil.formatString("isReConnectDevice : %s, device : %s", Boolean.valueOf(zA), DeviceReConnectManager.this.b(bluetoothDevice)));
                if (zA) {
                    DeviceReConnectManager.this.a(bluetoothDevice);
                    DeviceReConnectManager.this.g();
                }
            }

            @Override // com.jieli.jl_bt_ota.interfaces.BtEventCallback, com.jieli.jl_bt_ota.interfaces.IBluetoothCallback
            public void onDiscoveryStatus(boolean z4, boolean z6) {
                JL_Log.d(DeviceReConnectManager.f6232h, "onDiscoveryStatus", "bStart : " + z6);
                if (!DeviceReConnectManager.this.isDeviceReconnecting() || DeviceReConnectManager.this.f()) {
                    return;
                }
                if (!z6) {
                    JL_Log.d(DeviceReConnectManager.f6232h, "onDiscoveryStatus", "ready start scan");
                    DeviceReConnectManager.this.f.removeMessages(DeviceReConnectManager.f6237n);
                    DeviceReConnectManager.this.f.sendEmptyMessageDelayed(DeviceReConnectManager.f6237n, 1000L);
                } else {
                    if (DeviceReConnectManager.this.f6242c == null || DeviceReConnectManager.this.f6242c.getState() != 0) {
                        return;
                    }
                    DeviceReConnectManager.this.f6242c.setState(1);
                }
            }
        };
        this.f6245g = btEventCallback;
        this.f6240a = context;
        this.f6241b = bluetoothOTAManager;
        bluetoothOTAManager.registerBluetoothCallback(btEventCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        JL_Log.d(f6232h, "stopScan", "---->");
        this.f6241b.stopBLEScan();
        this.f6241b.stopDeviceScan();
    }

    public String getReconnectAddress() {
        ReConnectDevMsg reConnectDevMsgE = e();
        if (reConnectDevMsgE == null) {
            return null;
        }
        return reConnectDevMsgE.getAddress();
    }

    public boolean isDeviceReconnecting() {
        return this.f.hasMessages(f6238o);
    }

    public boolean isWaitingForUpdate() {
        return e() != null;
    }

    public void release() {
        setReConnectDevMsg(null);
        stopReconnectTask();
        this.f6241b.unregisterBluetoothCallback(this.f6245g);
        this.f.removeCallbacksAndMessages(null);
    }

    public void setReConnectDevMsg(ReConnectDevMsg reConnectDevMsg) {
        if (this.f6242c != reConnectDevMsg) {
            this.f6242c = reConnectDevMsg;
            this.f6244e.clear();
            JL_Log.d(f6232h, "setReConnectDevMsg", "" + reConnectDevMsg);
        }
    }

    public void setReconnectAddress(String str) {
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            setReConnectDevMsg(null);
            return;
        }
        if (this.f6242c == null) {
            setReConnectDevMsg(new ReConnectDevMsg(this.f6241b.getBluetoothOption().getPriority(), str));
            return;
        }
        this.f6242c.setAddress(str);
        JL_Log.d(f6232h, "setReconnectAddress", "" + this.f6242c);
    }

    public void setReconnectUseADV(boolean z4) {
        if (this.f6242c != null) {
            this.f6242c.setUseADV(z4);
        }
    }

    public void startReconnectTask() {
        if (isDeviceReconnecting()) {
            return;
        }
        String str = f6232h;
        JL_Log.i(str, "startReconnectTask", "start....");
        a(c());
        JL_Log.i(str, "startReconnectTask", "timeout = " + RECONNECT_TIMEOUT);
        this.f.sendEmptyMessageDelayed(f6238o, RECONNECT_TIMEOUT);
        this.f.sendEmptyMessage(f6237n);
    }

    public void stopReconnectTask() {
        boolean zIsDeviceReconnecting = isDeviceReconnecting();
        boolean zIsWaitingForUpdate = isWaitingForUpdate();
        JL_Log.i(f6232h, "stopReconnectTask", "isReconnecting : " + zIsDeviceReconnecting + ", isWaitingForUpdate : " + zIsWaitingForUpdate);
        a(0L);
        setReConnectDevMsg(null);
        g();
        this.f.removeCallbacksAndMessages(null);
    }

    private long c() {
        return Calendar.getInstance().getTimeInMillis();
    }

    private long d() {
        long jC = RECONNECT_TIMEOUT - (c() - this.f6243d);
        if (jC < 0) {
            return 0L;
        }
        return jC;
    }

    private ReConnectDevMsg e() {
        if (this.f6242c == null) {
            return null;
        }
        return this.f6242c.cloneObject();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        return e() != null && e().getState() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        int iStartBLEScan;
        ReConnectDevMsg reConnectDevMsgE = e();
        if (reConnectDevMsgE == null) {
            JL_Log.w(f6232h, "doReconnectTask", "reConnectDevMsg is null.");
            stopReconnectTask();
            return;
        }
        if (!BluetoothUtil.isBluetoothEnable()) {
            JL_Log.w(f6232h, "doReconnectTask", "Bluetooth is close.");
            this.f.removeMessages(f6237n);
            this.f.sendEmptyMessageDelayed(f6237n, 3000L);
            return;
        }
        if (reConnectDevMsgE.getState() == 2) {
            JL_Log.w(f6232h, "doReconnectTask", "Task is connecting. " + reConnectDevMsgE);
            if (this.f.hasMessages(f6239p)) {
                return;
            }
            this.f.sendEmptyMessageDelayed(f6239p, 30000L);
            return;
        }
        boolean zIsConnectedDevice = this.f6241b.isConnectedDevice();
        String str = f6232h;
        JL_Log.i(str, "doReconnectTask", reConnectDevMsgE + ", isDevConnected : " + zIsConnectedDevice);
        if (zIsConnectedDevice) {
            JL_Log.i(str, "doReconnectTask", "device is connected. " + reConnectDevMsgE + ", device = " + this.f6241b.getConnectedDevice());
            return;
        }
        BluetoothDevice bluetoothDeviceB = b(reConnectDevMsgE.getAddress());
        JL_Log.w(str, "doReconnectTask", "connectedDevice : " + b(bluetoothDeviceB));
        if (bluetoothDeviceB != null) {
            a(bluetoothDeviceB);
            return;
        }
        if (reConnectDevMsgE.isUseADV() && reConnectDevMsgE.getWay() != 0) {
            reConnectDevMsgE.setWay(0);
        }
        if (this.f6241b.isScanning()) {
            int scanType = this.f6241b.getScanType();
            boolean z4 = scanType == 2;
            if (!z4) {
                z4 = (reConnectDevMsgE.getWay() == 1 && scanType == 1) || (reConnectDevMsgE.getWay() == 0 && scanType == 0);
            }
            JL_Log.i(str, "doReconnectTask", "isScanOk : " + z4 + ", scanType = " + scanType);
            if (z4) {
                return;
            }
            g();
            SystemClock.sleep(100L);
        }
        long jD = d();
        JL_Log.d(str, "doReconnectTask", "leftTime ： " + jD + ", beginTaskTime : " + this.f6243d);
        if (jD < RECONNECT_TIMEOUT - 40000 && !reConnectDevMsgE.isUseADV()) {
            int i3 = reConnectDevMsgE.getWay() == 1 ? 0 : 2;
            long j2 = jD - 3000;
            if (j2 > 0) {
                jD = j2;
            }
            iStartBLEScan = this.f6241b.startDeviceScan(jD, i3);
            JL_Log.i(str, "doReconnectTask", "startDeviceScan : " + iStartBLEScan + ", way = " + i3 + ", timeout = " + jD);
        } else {
            long jMin = Math.min(jD, TranslationImpl.f5667k);
            if (reConnectDevMsgE.getWay() == 1) {
                iStartBLEScan = this.f6241b.startDeviceScan(jMin, 1);
                JL_Log.i(str, "doReconnectTask", "startDeviceScan : " + iStartBLEScan + ", scanTime = " + jMin);
            } else {
                iStartBLEScan = this.f6241b.startBLEScan(jMin);
                JL_Log.i(str, "doReconnectTask", "startBLEScan : " + iStartBLEScan + ", scanTime = " + jMin);
            }
        }
        if (iStartBLEScan != 0) {
            this.f.removeMessages(f6237n);
            this.f.sendEmptyMessageDelayed(f6237n, 3000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        ReConnectDevMsg reConnectDevMsgE;
        if (bluetoothDevice == null || (reConnectDevMsgE = e()) == null) {
            return false;
        }
        String address = reConnectDevMsgE.getAddress();
        if (!BluetoothAdapter.checkBluetoothAddress(address)) {
            return false;
        }
        String str = f6232h;
        JL_Log.d(str, "checkIsReconnectDevice", "device : " + b(bluetoothDevice));
        if (!reConnectDevMsgE.isUseADV()) {
            return address.equals(bluetoothDevice.getAddress());
        }
        JL_Log.d(str, "checkIsReconnectDevice", "advertiseRawData : " + CHexConver.byte2HexStr(bArr));
        BleScanMessage oTAFlagFilterWithBroad = ParseDataUtil.parseOTAFlagFilterWithBroad(bArr, JL_Constant.OTA_IDENTIFY);
        if (oTAFlagFilterWithBroad == null) {
            return false;
        }
        JL_Log.d(str, "checkIsReconnectDevice", "" + oTAFlagFilterWithBroad);
        return address.equalsIgnoreCase(oTAFlagFilterWithBroad.getOldBleAddress());
    }

    private void a(long j2) {
        this.f6243d = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BluetoothDevice bluetoothDevice) {
        String str = f6232h;
        JL_Log.d(str, "connectBtDevice", this.f6242c + ", device : " + bluetoothDevice);
        if (this.f6242c == null || this.f6242c.getState() == 2) {
            return;
        }
        this.f6242c.setState(2);
        long jD = d();
        JL_Log.i(str, "connectBtDevice", "left time = " + jD);
        if (jD <= DeviceReconnectManagerModify.f5836l) {
            this.f.removeMessages(f6238o);
            this.f.sendEmptyMessageDelayed(f6238o, 31000L);
            JL_Log.i(str, "connectBtDevice", "reset time >>> ");
        }
        this.f.removeMessages(f6239p);
        this.f.sendEmptyMessageDelayed(f6239p, 30000L);
        this.f6241b.connectBluetoothDevice(bluetoothDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BaseError baseError) {
        if (baseError == null) {
            return;
        }
        if (this.f6241b.isOTA()) {
            this.f6241b.errorEventCallback(baseError);
        }
        stopReconnectTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        long jD = d();
        String str2 = f6232h;
        JL_Log.d(str2, "dealWithConnectFailed", "address : " + str + ", Left Time = " + jD);
        if (jD <= DeviceReconnectManagerModify.f5836l) {
            JL_Log.i(str2, "dealWithConnectFailed", "time not enough.");
            a(OTAError.buildError(ErrorCode.SUB_ERR_RECONNECT_FAILED, str));
        } else {
            JL_Log.i(str2, "dealWithConnectFailed", "resume reconnect task.");
            this.f.removeMessages(f6237n);
            this.f.sendEmptyMessage(f6237n);
        }
    }

    private BluetoothDevice b(String str) {
        List<BluetoothDevice> systemConnectedBtDeviceList;
        if (BluetoothAdapter.checkBluetoothAddress(str) && (systemConnectedBtDeviceList = BluetoothUtil.getSystemConnectedBtDeviceList(this.f6240a)) != null && !systemConnectedBtDeviceList.isEmpty()) {
            for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
                if (str.equals(bluetoothDevice.getAddress())) {
                    return bluetoothDevice;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String b(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.printBtDeviceInfo(this.f6240a, bluetoothDevice);
    }
}
