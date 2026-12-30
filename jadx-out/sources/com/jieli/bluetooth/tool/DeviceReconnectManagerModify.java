package com.jieli.bluetooth.tool;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bluetrum.devicemanager.g;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.history.HistoryBluetoothDevice;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.interfaces.OnReconnectHistoryRecordListener;
import com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class DeviceReconnectManagerModify {
    public static boolean ENABLE_RETRY_ON_FAILURE = true;
    public static long RECONNECT_TIMEOUT = 35000;
    public static long SCAN_LIMIT = 30000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f5834j = "DeviceReconnectManagerModify";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f5835k = 65000;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f5836l = 2000;
    public static int m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f5837n = 39270;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f5838o = 39271;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f5839p = 39272;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBluetoothOperation f5841b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5844e;
    public long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BluetoothDevice f5845g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<ReconnectTask> f5843d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f5846h = new Handler(Looper.getMainLooper(), new g(5, this));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BluetoothCallbackImpl f5847i = new BluetoothCallbackImpl() { // from class: com.jieli.bluetooth.tool.DeviceReconnectManagerModify.1
        @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
        public void onAdapterStatus(boolean z4, boolean z6) {
            if (DeviceReconnectManagerModify.this.isReconnecting() && !z4) {
                DeviceReconnectManagerModify.this.a(4099);
            }
        }

        @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
        public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
            if ((BluetoothUtil.deviceEquals(DeviceReconnectManagerModify.this.f5845g, bluetoothDevice) || DeviceReconnectManagerModify.this.isReconnectDev(bluetoothDevice)) && i3 != 3) {
                JL_Log.d(DeviceReconnectManagerModify.f5834j, "onConnection", "device ： " + BluetoothUtil.printBtDeviceInfo(DeviceReconnectManagerModify.this.f5840a, bluetoothDevice) + ", status : " + BluetoothUtil.printConnectionState(i3));
                if (i3 == 1 || i3 == 4) {
                    DeviceReconnectManagerModify.this.a(bluetoothDevice.getAddress(), 0);
                    return;
                }
                if (i3 == 2 || i3 == 0) {
                    if (DeviceReconnectManagerModify.ENABLE_RETRY_ON_FAILURE) {
                        DeviceReconnectManagerModify.this.c(bluetoothDevice.getAddress());
                    } else {
                        DeviceReconnectManagerModify.this.a(bluetoothDevice.getAddress(), 8193);
                    }
                }
            }
        }

        @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
        public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
            ReconnectTask reconnectTaskA;
            if (!DeviceReconnectManagerModify.this.isReconnecting() || DeviceReconnectManagerModify.this.f5841b.isConnecting() || bleScanMessage == null) {
                return;
            }
            JL_Log.d(DeviceReconnectManagerModify.f5834j, "onDiscovery", "device ： " + bluetoothDevice + ", " + bleScanMessage);
            String address = bluetoothDevice.getAddress();
            if (bleScanMessage.isOTA()) {
                reconnectTaskA = DeviceReconnectManagerModify.this.a(bleScanMessage.getOtaBleAddress());
            } else {
                reconnectTaskA = bleScanMessage.isSupportLeAudio() ? DeviceReconnectManagerModify.this.a(bleScanMessage.getEdrAddr()) : null;
            }
            if (reconnectTaskA == null) {
                reconnectTaskA = DeviceReconnectManagerModify.this.a(address);
            }
            if (reconnectTaskA == null) {
                return;
            }
            int connectWay = bleScanMessage.getConnectWay();
            if (bleScanMessage.isOTA()) {
                DeviceReconnectManagerModify.this.f5842c.updateHistoryOtaAddress(reconnectTaskA.f5853b, address);
            }
            if (bleScanMessage.isLeAudioConnected() && bleScanMessage.isReuseLeAudioAddress()) {
                bluetoothDevice = BluetoothUtil.getRemoteDevice(bleScanMessage.getEdrAddr());
                connectWay = 0;
            } else if (connectWay != 0) {
                BluetoothDevice remoteDevice = BluetoothUtil.getRemoteDevice(bleScanMessage.getEdrAddr());
                bluetoothDevice = remoteDevice == null ? DeviceReconnectManagerModify.this.f5841b.getCacheEdrDevice(bluetoothDevice) : remoteDevice;
            }
            if (bluetoothDevice == null) {
                return;
            }
            DeviceReconnectManagerModify.this.f5845g = bluetoothDevice;
            reconnectTaskA.f5858h = bluetoothDevice.getAddress();
            DeviceReconnectManagerModify.this.c(reconnectTaskA);
            if (DeviceReconnectManagerModify.this.f5841b.connectBtDevice(bluetoothDevice, connectWay) != 0) {
                DeviceReconnectManagerModify.this.c(reconnectTaskA.f5858h);
            }
        }

        @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
        public void onDiscoveryStatus(boolean z4, boolean z6) {
            if (DeviceReconnectManagerModify.this.isReconnecting()) {
                n.v("bStart ： ", z6, DeviceReconnectManagerModify.f5834j, "onDiscoveryStatus");
                if (z6) {
                    return;
                }
                DeviceReconnectManagerModify.this.f5846h.removeMessages(DeviceReconnectManagerModify.f5838o);
                DeviceReconnectManagerModify.this.f5846h.removeMessages(DeviceReconnectManagerModify.f5839p);
                DeviceReconnectManagerModify.this.f5846h.sendMessageDelayed(DeviceReconnectManagerModify.this.f5846h.obtainMessage(DeviceReconnectManagerModify.f5839p, 0, 0), DeviceReconnectManagerModify.f5836l);
            }
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DeviceAddrManager f5842c = DeviceAddrManager.getInstance();

    public static class ReconnectTask {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f5849j = 3;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f5850k = 1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f5851l = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f5853b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5854c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5855d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f5856e;
        public boolean f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public OnReconnectHistoryRecordListener f5857g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f5858h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f5859i = 0;

        public ReconnectTask(String str) {
            this.f5853b = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f5852a == ((ReconnectTask) obj).f5852a;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f5852a));
        }

        public boolean isRetryOverLimit() {
            int i3 = this.f5859i + 1;
            this.f5859i = i3;
            return i3 >= 3;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ReconnectTask{taskId=");
            sb.append(this.f5852a);
            sb.append(", address='");
            sb.append(this.f5853b);
            sb.append("', connectWay=");
            sb.append(this.f5854c);
            sb.append(", taskType=");
            sb.append(this.f5855d);
            sb.append(", taskTimeout=");
            sb.append(this.f5856e);
            sb.append(", isSupportLeAudio=");
            sb.append(this.f);
            sb.append(", listener=");
            sb.append(this.f5857g);
            sb.append(", retryCount=");
            sb.append(this.f5859i);
            sb.append(", targetAddress='");
            return n.m(sb, this.f5858h, "'}");
        }
    }

    public DeviceReconnectManagerModify(Context context, IBluetoothOperation iBluetoothOperation) {
        this.f5840a = (Context) CommonUtil.checkNotNull(context);
        this.f5841b = (IBluetoothOperation) CommonUtil.checkNotNull(iBluetoothOperation);
    }

    public void destroy() {
        stopReconnect();
    }

    public boolean isReconnectDev(BluetoothDevice bluetoothDevice) {
        return (bluetoothDevice == null || a(bluetoothDevice.getAddress()) == null) ? false : true;
    }

    public boolean isReconnecting() {
        return this.f5846h.hasMessages(f5837n);
    }

    public void reconnectDevice(String str, int i3, long j2, OnReconnectHistoryRecordListener onReconnectHistoryRecordListener) {
        reconnectDevice(str, i3, false, j2, onReconnectHistoryRecordListener);
    }

    public void reconnectHistory(HistoryBluetoothDevice historyBluetoothDevice) {
        String deviceAddr = (historyBluetoothDevice.getType() == 1 && historyBluetoothDevice.getChipType() == 5) ? this.f5842c.getDeviceAddr(historyBluetoothDevice.getAddress()) : historyBluetoothDevice.getAddress();
        int type = historyBluetoothDevice.getChipType() == 5 ? 0 : historyBluetoothDevice.getType();
        JL_Log.d(f5834j, "reconnectHistory", " history : " + historyBluetoothDevice + ", address = " + deviceAddr + ", connectWay = " + type);
        ReconnectTask reconnectTask = new ReconnectTask(deviceAddr);
        reconnectTask.f5854c = type;
        reconnectTask.f5855d = 2;
        reconnectTask.f = historyBluetoothDevice.isSupportLeAudio();
        a(reconnectTask);
    }

    public void stopReconnect() {
        a(0);
    }

    public final long c() {
        return Calendar.getInstance().getTimeInMillis();
    }

    public final void d() {
        this.f = RECONNECT_TIMEOUT - (c() - this.f5844e);
    }

    public final boolean e() {
        boolean z4 = false;
        boolean z6 = !this.f5841b.isDeviceScanning() || this.f5841b.stopDeviceScan() == 0;
        if (!this.f5841b.isBleScanning()) {
            z4 = z6;
        } else if (this.f5841b.stopBLEScan() == 0) {
            z4 = true;
        }
        n.v("---> ", z4, f5834j, "stopScan");
        return z4;
    }

    public void reconnectDevice(String str, int i3, boolean z4, long j2, OnReconnectHistoryRecordListener onReconnectHistoryRecordListener) {
        ReconnectTask reconnectTask = new ReconnectTask(str);
        reconnectTask.f5855d = 1;
        reconnectTask.f5854c = i3;
        reconnectTask.f = z4;
        reconnectTask.f5856e = (int) j2;
        reconnectTask.f5857g = onReconnectHistoryRecordListener;
        a(reconnectTask);
    }

    public static int b() {
        int i3 = m;
        int i6 = i3 + 1;
        m = i6;
        if (i6 >= 256) {
            m = 1;
        }
        return i3;
    }

    public final void c(ReconnectTask reconnectTask) {
        d();
        JL_Log.d(f5834j, "pauseTask", "leftTime ： " + this.f + ", startTime : " + this.f5844e);
        this.f5846h.removeMessages(reconnectTask.f5852a);
        this.f5846h.removeMessages(f5837n);
        e();
    }

    public final void b(long j2) {
        if (isReconnecting()) {
            return;
        }
        JL_Log.d(f5834j, "startReconnectTask", "start.");
        this.f5841b.registerBluetoothCallback(this.f5847i);
        this.f5846h.removeMessages(f5837n);
        this.f5846h.sendEmptyMessageDelayed(f5837n, j2);
        this.f5846h.removeMessages(f5838o);
        this.f5846h.removeMessages(f5839p);
        Handler handler = this.f5846h;
        handler.sendMessage(handler.obtainMessage(f5839p, 1, 0));
    }

    public final /* synthetic */ boolean a(Message message) {
        switch (message.what) {
            case f5837n /* 39270 */:
                a(12289);
                return true;
            case f5838o /* 39271 */:
                Object obj = message.obj;
                if (obj instanceof ReconnectTask) {
                    b((ReconnectTask) obj);
                }
                return true;
            case f5839p /* 39272 */:
                a(message.arg1 == 1);
                return true;
            default:
                Object obj2 = message.obj;
                if (obj2 instanceof String) {
                    a((String) obj2, 12289);
                }
                return true;
        }
    }

    public final void c(String str) {
        ReconnectTask reconnectTaskA;
        JL_Log.d(f5834j, "resumeTask", "LeftTime ： " + this.f);
        BluetoothDevice bluetoothDevice = this.f5845g;
        if (bluetoothDevice != null && bluetoothDevice.getAddress().equals(str)) {
            this.f5845g = null;
        }
        if (this.f <= 0 || (reconnectTaskA = a(str)) == null) {
            return;
        }
        Handler handler = this.f5846h;
        handler.sendMessageDelayed(handler.obtainMessage(reconnectTaskA.f5852a, reconnectTaskA.f5853b), this.f);
        b(this.f);
    }

    public final BluetoothDevice b(String str) {
        for (BluetoothDevice bluetoothDevice : BluetoothUtil.getSystemConnectedBtDeviceList(this.f5840a)) {
            if (bluetoothDevice.getAddress().equals(str)) {
                return bluetoothDevice;
            }
        }
        return null;
    }

    public final void a(long j2) {
        this.f5844e = j2;
    }

    public final void a(ReconnectTask reconnectTask) {
        boolean zAdd = false;
        int i3 = 0;
        int i6 = 0;
        zAdd = false;
        if (reconnectTask != null && !this.f5843d.contains(reconnectTask)) {
            if (reconnectTask.f5855d == 1) {
                if (!this.f5843d.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f5843d);
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        if (1 == ((ReconnectTask) obj).f5855d) {
                            i7++;
                        }
                    }
                    i6 = i7;
                }
                this.f5843d.add(i6, reconnectTask);
                zAdd = true;
            } else {
                zAdd = this.f5843d.add(reconnectTask);
            }
        }
        if (zAdd) {
            int iB = b();
            reconnectTask.f5852a = iB;
            if (reconnectTask.f5856e <= 0) {
                reconnectTask.f5856e = f5835k;
            }
            Handler handler = this.f5846h;
            handler.sendMessageDelayed(handler.obtainMessage(iB, reconnectTask.f5853b), reconnectTask.f5856e);
            b(RECONNECT_TIMEOUT);
        }
    }

    public final void b(ReconnectTask reconnectTask) {
        if (isReconnecting()) {
            if (!BluetoothUtil.isBluetoothEnable()) {
                a(4099);
                return;
            }
            if (this.f5841b.isConnecting()) {
                a(ErrorCode.SUB_ERR_DEVICE_CONNECTING);
                return;
            }
            if (reconnectTask.f5855d == 2 && this.f5841b.getConnectedDevice() != null && !this.f5841b.getBluetoothOption().isUseMultiDevice()) {
                stopReconnect();
                return;
            }
            BluetoothDevice bluetoothDeviceB = b(reconnectTask.f5853b);
            String str = f5834j;
            JL_Log.d(str, "doReconnectEvent", "device ： " + BluetoothUtil.printBtDeviceInfo(bluetoothDeviceB) + ", reconnectTask = " + reconnectTask);
            boolean z4 = true;
            if (bluetoothDeviceB != null && !reconnectTask.f) {
                int iConnectBtDevice = this.f5841b.connectBtDevice(bluetoothDeviceB, reconnectTask.f5854c);
                if (iConnectBtDevice != 0 && iConnectBtDevice != 8203) {
                    z4 = false;
                }
            } else {
                if (this.f5841b.isScanning() && e()) {
                    SystemClock.sleep(100L);
                }
                d();
                JL_Log.d(str, "doReconnectEvent", "leftTime ： " + this.f + ", startTime : " + this.f5844e);
                int i3 = reconnectTask.f5854c;
                if (i3 != 0 && i3 != 2 && !reconnectTask.f) {
                    z4 = this.f5841b.startDeviceScan(SCAN_LIMIT) == 0;
                    n.v("startDeviceScan : ", z4, str, "doReconnectEvent");
                } else {
                    z4 = this.f5841b.startBLEScan(SCAN_LIMIT) == 0;
                    n.v("startBLEScan : ", z4, str, "doReconnectEvent");
                }
            }
            if (z4) {
                return;
            }
            if (reconnectTask.isRetryOverLimit()) {
                a(reconnectTask, 4113);
                return;
            }
            JL_Log.d(str, "doReconnectEvent", "retry to execute reconnect task.");
            this.f5846h.removeMessages(f5839p);
            this.f5846h.removeMessages(f5838o);
            Handler handler = this.f5846h;
            handler.sendMessageDelayed(handler.obtainMessage(f5838o, reconnectTask), f5836l);
        }
    }

    public final void a(boolean z4) {
        if (this.f5843d.isEmpty()) {
            return;
        }
        ReconnectTask reconnectTask = this.f5843d.get(0);
        if (z4) {
            a(c());
        }
        d();
        n.v("isResetTime = ", z4, f5834j, "reconnectTask");
        this.f5846h.removeMessages(f5839p);
        this.f5846h.removeMessages(f5838o);
        Handler handler = this.f5846h;
        handler.sendMessage(handler.obtainMessage(f5838o, reconnectTask));
    }

    public final void a(String str, int i3) {
        ReconnectTask reconnectTaskA = a(str);
        BluetoothDevice bluetoothDevice = this.f5845g;
        if (bluetoothDevice != null && (bluetoothDevice.getAddress().equals(str) || (reconnectTaskA != null && this.f5845g.getAddress().equals(reconnectTaskA.f5858h)))) {
            this.f5845g = null;
        }
        a(reconnectTaskA, i3);
    }

    public final void a(ReconnectTask reconnectTask, int i3) {
        if (reconnectTask != null && this.f5843d.remove(reconnectTask)) {
            this.f5846h.removeMessages(reconnectTask.f5852a);
            if (reconnectTask.f5857g != null) {
                HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice = this.f5842c.findHistoryBluetoothDevice(reconnectTask.f5853b);
                if (i3 == 0) {
                    reconnectTask.f5857g.onSuccess(historyBluetoothDeviceFindHistoryBluetoothDevice);
                } else {
                    reconnectTask.f5857g.onFailed(historyBluetoothDeviceFindHistoryBluetoothDevice, new BaseError(i3, ErrorCode.code2Msg(i3)));
                }
            }
            JL_Log.d(f5834j, "removeTask", "task size : " + this.f5843d.size());
            if (!this.f5843d.isEmpty()) {
                this.f5846h.removeMessages(f5838o);
                this.f5846h.removeMessages(f5839p);
                Handler handler = this.f5846h;
                handler.sendMessage(handler.obtainMessage(f5839p, 0, 0));
                return;
            }
            stopReconnect();
        }
    }

    public final ReconnectTask a(String str) {
        if (CHexConver.checkBluetoothAddress(str) && !this.f5843d.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.f5843d);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ReconnectTask reconnectTask = (ReconnectTask) obj;
                if (this.f5842c.isMatchDevice(str, reconnectTask.f5853b) || str.equals(reconnectTask.f5858h)) {
                    return reconnectTask;
                }
            }
        }
        return null;
    }

    public final void a(int i3) {
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice;
        String str = f5834j;
        StringBuilder sbP = n.p(i3, "code = ", ", ");
        sbP.append(ErrorCode.code2Msg(i3));
        JL_Log.d(str, "stopReconnect", sbP.toString());
        if (!this.f5843d.isEmpty()) {
            for (ReconnectTask reconnectTask : this.f5843d) {
                this.f5846h.removeMessages(reconnectTask.f5852a);
                OnReconnectHistoryRecordListener onReconnectHistoryRecordListener = reconnectTask.f5857g;
                if (onReconnectHistoryRecordListener != null && (historyBluetoothDeviceFindHistoryBluetoothDevice = this.f5842c.findHistoryBluetoothDevice(reconnectTask.f5853b)) != null) {
                    onReconnectHistoryRecordListener.onFailed(historyBluetoothDeviceFindHistoryBluetoothDevice, new BaseError(i3, ErrorCode.code2Msg(i3)));
                }
            }
            this.f5843d.clear();
        }
        this.f5841b.unregisterBluetoothCallback(this.f5847i);
        this.f5846h.removeMessages(f5837n);
        this.f5846h.removeCallbacksAndMessages(null);
    }
}
