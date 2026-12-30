package com.jieli.bluetooth.tool;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.app.l0;
import androidx.emoji2.text.l;
import com.bluetrum.devicemanager.g;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.history.HistoryBluetoothDevice;
import com.jieli.bluetooth.interfaces.OnReconnectHistoryRecordListener;
import com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class DeviceReConnectManager {
    public static final String m = "DeviceReConnectManager";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile DeviceReConnectManager f5815n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f5816o = 18000;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final long f5817p = 36000;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final long f5818q = 16000;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f5819r = 21281;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBluetoothOperation f5820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DeviceAddrManager f5821b;
    public Timer f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ReConnectTask f5825g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final BluetoothCallbackImpl f5830l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<HistoryBluetoothDevice> f5822c = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<HistoryBluetoothDevice> f5823d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, OnReconnectHistoryRecordListener> f5824e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f5826h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f5827i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f5828j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Handler f5829k = new Handler(Looper.getMainLooper(), new g(4, this));

    public class ReConnectTask extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5832a;

        public ReConnectTask() {
            this.f5832a = ReConnectTask.class.getSimpleName();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            DeviceReConnectManager.this.d();
            HistoryBluetoothDevice historyBluetoothDeviceC = DeviceReConnectManager.this.c();
            if (historyBluetoothDeviceC == null) {
                JL_Log.i(DeviceReConnectManager.m, this.f5832a, "There are no reconnect device. stop reconnect task. ");
                DeviceReConnectManager.this.stopReconnectTask();
                return;
            }
            if (DeviceReConnectManager.this.f5820a.isConnecting()) {
                JL_Log.i(DeviceReConnectManager.m, this.f5832a, "device is connecting. skip reconnect task.");
                return;
            }
            JL_Log.d(DeviceReConnectManager.m, this.f5832a, historyBluetoothDeviceC.toString());
            if (historyBluetoothDeviceC.getType() == 1) {
                BluetoothDevice remoteDevice = BluetoothUtil.getRemoteDevice(historyBluetoothDeviceC.getAddress());
                if (remoteDevice != null) {
                    int iIsConnectedByProfile = DeviceReConnectManager.this.f5820a.isConnectedByProfile(remoteDevice);
                    String str = DeviceReConnectManager.m;
                    String str2 = this.f5832a;
                    StringBuilder sbP = n.p(iIsConnectedByProfile, "spp : isEdrConnected : ", ", edrDevice : ");
                    sbP.append(BluetoothUtil.printBtDeviceInfo(remoteDevice));
                    JL_Log.d(str, str2, sbP.toString());
                    if (iIsConnectedByProfile == 2) {
                        JL_Log.d(DeviceReConnectManager.m, this.f5832a, "spp : br/edr is connected. start connect spp.");
                        if (DeviceReConnectManager.this.f5820a.connectSPPDevice(remoteDevice) == 0) {
                            return;
                        }
                    } else {
                        JL_Log.d(DeviceReConnectManager.m, this.f5832a, "spp : br/edr is not connected. start scan edr.");
                        if (DeviceReConnectManager.this.f5820a.startDeviceScan(DeviceReConnectManager.f5818q) == 0) {
                            return;
                        }
                    }
                }
            } else {
                BluetoothDevice remoteDevice2 = BluetoothUtil.getRemoteDevice(historyBluetoothDeviceC.getAddress());
                boolean zIsConnectedGattDevice = DeviceReConnectManager.this.f5820a.isConnectedGattDevice(remoteDevice2);
                JL_Log.d(DeviceReConnectManager.m, this.f5832a, "ble : isBleConnected : " + zIsConnectedGattDevice + ", bleDevice : " + BluetoothUtil.printBtDeviceInfo(remoteDevice2));
                if (zIsConnectedGattDevice) {
                    JL_Log.d(DeviceReConnectManager.m, this.f5832a, "ble : system reconnect ble. start connect ble.");
                    if (DeviceReConnectManager.this.f5820a.connectBLEDevice(remoteDevice2) == 0) {
                        return;
                    }
                } else {
                    String deviceAddr = DeviceReConnectManager.this.f5821b.getDeviceAddr(historyBluetoothDeviceC.getAddress());
                    BluetoothDevice remoteDevice3 = BluetoothUtil.getRemoteDevice(deviceAddr);
                    if (deviceAddr != null) {
                        int iIsConnectedByProfile2 = DeviceReConnectManager.this.f5820a.isConnectedByProfile(remoteDevice3);
                        String str3 = DeviceReConnectManager.m;
                        String str4 = this.f5832a;
                        StringBuilder sbP2 = n.p(iIsConnectedByProfile2, "ble : isEdrConnected : ", ", edrDevice : ");
                        sbP2.append(BluetoothUtil.printBtDeviceInfo(remoteDevice3));
                        JL_Log.d(str3, str4, sbP2.toString());
                        if (iIsConnectedByProfile2 == 2) {
                            JL_Log.d(DeviceReConnectManager.m, this.f5832a, "ble : br/edr is connected. start connect ble.");
                            if (DeviceReConnectManager.this.f5820a.connectBLEDevice(remoteDevice2) == 0) {
                                return;
                            }
                        } else {
                            JL_Log.d(DeviceReConnectManager.m, this.f5832a, "ble : br/edr is not connected. start scan ble.");
                            if (DeviceReConnectManager.this.f5820a.startBLEScan(DeviceReConnectManager.f5818q) == 0) {
                                return;
                            }
                        }
                    } else {
                        JL_Log.d(DeviceReConnectManager.m, this.f5832a, "ble : br/edr is null. start scan ble.");
                        if (DeviceReConnectManager.this.f5820a.startBLEScan(DeviceReConnectManager.f5818q) == 0) {
                            return;
                        }
                    }
                }
            }
            DeviceReConnectManager.this.stopReconnectTask();
            DeviceReConnectManager.this.b();
        }
    }

    public DeviceReConnectManager(IBluetoothOperation iBluetoothOperation) {
        BluetoothCallbackImpl bluetoothCallbackImpl = new BluetoothCallbackImpl() { // from class: com.jieli.bluetooth.tool.DeviceReConnectManager.1
            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onAdapterStatus(boolean z4, boolean z6) {
                if (z4) {
                    return;
                }
                DeviceReConnectManager.this.stopReconnectTask();
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
                JL_Log.d(DeviceReConnectManager.m, "onConnection", "device : " + BluetoothUtil.printBtDeviceInfo(bluetoothDevice) + ", status : " + BluetoothUtil.printConnectionState(i3));
                boolean z4 = true;
                if (i3 == 1 || i3 == 4) {
                    boolean zB = DeviceReConnectManager.this.b(bluetoothDevice);
                    DeviceReConnectManager.this.stopReconnectTask();
                    if (zB) {
                        return;
                    }
                    DeviceReConnectManager.this.b();
                    return;
                }
                if (i3 == 2 || i3 == 0) {
                    boolean zCheckIsReconnectDevice = DeviceReConnectManager.this.checkIsReconnectDevice(bluetoothDevice);
                    if (!DeviceReConnectManager.this.isDeviceReconnecting() && !DeviceReConnectManager.this.a(bluetoothDevice)) {
                        z4 = false;
                    }
                    JL_Log.d(DeviceReConnectManager.m, "onConnection", "isDeviceReconnecting : " + z4 + ", isReConnectDevice : " + zCheckIsReconnectDevice);
                    if (zCheckIsReconnectDevice && z4) {
                        DeviceReConnectManager.this.f();
                    }
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                if (bluetoothDevice == null) {
                    return;
                }
                boolean z4 = DeviceReConnectManager.this.isDeviceReconnecting() || DeviceReConnectManager.this.a(bluetoothDevice);
                boolean zCheckIsReconnectDevice = DeviceReConnectManager.this.checkIsReconnectDevice(bluetoothDevice);
                JL_Log.d(DeviceReConnectManager.m, "onDiscovery", CommonUtil.formatString("isDeviceReconnecting : %s, isReConnectDevice : %s, device : %s", Boolean.valueOf(z4), Boolean.valueOf(zCheckIsReconnectDevice), BluetoothUtil.printBtDeviceInfo(bluetoothDevice)));
                if (z4 && zCheckIsReconnectDevice) {
                    DeviceReConnectManager.this.e();
                    int iConnectBtDevice = DeviceReConnectManager.this.f5820a.connectBtDevice(bluetoothDevice);
                    JL_Log.d(DeviceReConnectManager.m, "onDiscovery", "connectBtDevice : " + iConnectBtDevice);
                    if (iConnectBtDevice != 0) {
                        DeviceReConnectManager.this.f();
                    }
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.BluetoothCallbackImpl, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDiscoveryStatus(boolean z4, boolean z6) {
            }
        };
        this.f5830l = bluetoothCallbackImpl;
        IBluetoothOperation iBluetoothOperation2 = (IBluetoothOperation) CommonUtil.checkNotNull(iBluetoothOperation);
        this.f5820a = iBluetoothOperation2;
        iBluetoothOperation2.registerBluetoothCallback(bluetoothCallbackImpl);
        this.f5821b = DeviceAddrManager.getInstance();
    }

    public static DeviceReConnectManager getInstance(IBluetoothOperation iBluetoothOperation) {
        if (f5815n == null) {
            synchronized (DeviceReConnectManager.class) {
                try {
                    if (f5815n == null) {
                        f5815n = new DeviceReConnectManager(iBluetoothOperation);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5815n;
    }

    public boolean checkIsReconnectDevice(BluetoothDevice bluetoothDevice) {
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice = this.f5821b.findHistoryBluetoothDevice(bluetoothDevice);
        JL_Log.d(m, "checkIsReconnectDevice", CommonUtil.formatString("device : %s \n, %s", BluetoothUtil.printBtDeviceInfo(bluetoothDevice), historyBluetoothDeviceFindHistoryBluetoothDevice));
        if (historyBluetoothDeviceFindHistoryBluetoothDevice == null) {
            return false;
        }
        HistoryBluetoothDevice historyBluetoothDeviceC = c();
        boolean zIsMatchDevice = historyBluetoothDeviceC != null ? this.f5821b.isMatchDevice(historyBluetoothDeviceFindHistoryBluetoothDevice.getAddress(), historyBluetoothDeviceC.getAddress()) : false;
        if (!zIsMatchDevice) {
            zIsMatchDevice = a(bluetoothDevice);
        }
        if (zIsMatchDevice) {
            return zIsMatchDevice;
        }
        BluetoothDevice remoteDevice = BluetoothUtil.getRemoteDevice(historyBluetoothDeviceFindHistoryBluetoothDevice.getAddress());
        return (remoteDevice == null || this.f5820a.isConnectedDevice(remoteDevice)) ? false : true;
    }

    public void finalize() throws Throwable {
        JL_Log.w(m, "finalize", "");
        release();
        super.finalize();
    }

    public final void h() {
        if (this.f5820a.isScanning()) {
            JL_Log.d(m, "stopScan", "");
            this.f5820a.stopBLEScan();
            this.f5820a.stopDeviceScan();
        }
    }

    public final void i() {
        JL_Log.d(m, "stopTimer", "");
        h();
        ReConnectTask reConnectTask = this.f5825g;
        if (reConnectTask != null) {
            reConnectTask.cancel();
            this.f5825g = null;
        }
        Timer timer = this.f;
        if (timer != null) {
            timer.cancel();
            this.f = null;
        }
    }

    public boolean isDeviceReconnecting() {
        return this.f5829k.hasMessages(f5819r);
    }

    public void reconnectHistoryRecord(HistoryBluetoothDevice historyBluetoothDevice, long j2, OnReconnectHistoryRecordListener onReconnectHistoryRecordListener) {
        if (historyBluetoothDevice != null && onReconnectHistoryRecordListener != null) {
            this.f5824e.put(historyBluetoothDevice.getAddress(), onReconnectHistoryRecordListener);
        }
        a(historyBluetoothDevice);
        if (j2 > 0) {
            startReconnectTask(historyBluetoothDevice, j2);
        }
    }

    public void release() {
        this.f5820a.unregisterBluetoothCallback(this.f5830l);
        stopReconnectTask();
        this.f5823d.clear();
        this.f5824e.clear();
        this.f5829k.removeCallbacksAndMessages(null);
        f5815n = null;
    }

    public void startReconnectTask() {
        startReconnectTask(null, f5817p);
    }

    public void stopReconnectTask() {
        JL_Log.i(m, "stopReconnectTask", "");
        i();
        HistoryBluetoothDevice historyBluetoothDeviceC = c();
        if (historyBluetoothDeviceC != null) {
            this.f5823d.remove(historyBluetoothDeviceC);
        }
        d((HistoryBluetoothDevice) null);
        this.f5829k.removeMessages(f5819r);
        this.f5826h = 0L;
        this.f5827i = 0L;
        this.f5828j = 0L;
    }

    public final HistoryBluetoothDevice c() {
        HistoryBluetoothDevice historyBluetoothDevice = this.f5822c.get();
        return historyBluetoothDevice != null ? historyBluetoothDevice.cloneObject() : historyBluetoothDevice;
    }

    public final void d(HistoryBluetoothDevice historyBluetoothDevice) {
        boolean z4;
        HistoryBluetoothDevice historyBluetoothDevice2 = this.f5822c.get();
        if (historyBluetoothDevice2 != historyBluetoothDevice) {
            AtomicReference<HistoryBluetoothDevice> atomicReference = this.f5822c;
            while (!atomicReference.compareAndSet(historyBluetoothDevice2, historyBluetoothDevice)) {
                if (atomicReference.get() != historyBluetoothDevice2) {
                    z4 = false;
                    n.v("", z4, m, "setReconnectDevice");
                }
            }
            z4 = true;
            n.v("", z4, m, "setReconnectDevice");
        }
    }

    public final void e() {
        i();
        if (this.f5827i > 0) {
            long currentTime = CommonUtil.getCurrentTime();
            this.f5828j = this.f5826h - (currentTime - this.f5827i);
            this.f5827i = currentTime;
        }
        JL_Log.d(m, "pauseReconnectTask", "leftTimeoutTime : " + this.f5828j);
    }

    public final void f() {
        JL_Log.d(m, "resumeReconnectTask", "leftTimeoutTime : " + this.f5828j);
        long j2 = this.f5828j;
        if (j2 > 0) {
            startReconnectTask(null, j2);
        } else {
            stopReconnectTask();
        }
    }

    public final void g() {
        i();
        JL_Log.d(m, "startTimer", "");
        if (this.f == null) {
            this.f = new Timer();
            ReConnectTask reConnectTask = new ReConnectTask();
            this.f5825g = reConnectTask;
            this.f.schedule(reConnectTask, 0L, 18000L);
        }
    }

    public void startReconnectTask(HistoryBluetoothDevice historyBluetoothDevice, long j2) {
        JL_Log.i(m, "startReconnectTask", "start reconnect task.");
        this.f5826h = j2;
        this.f5827i = CommonUtil.getCurrentTime();
        this.f5828j = 0L;
        g();
        this.f5829k.removeMessages(f5819r);
        if (historyBluetoothDevice == null) {
            this.f5829k.sendEmptyMessageDelayed(f5819r, this.f5826h);
        } else {
            Handler handler = this.f5829k;
            handler.sendMessageDelayed(handler.obtainMessage(f5819r, historyBluetoothDevice), this.f5826h);
        }
    }

    public final void b() {
        if (!this.f5820a.getBluetoothOption().isUseMultiDevice() && this.f5820a.getConnectedDevice() != null) {
            d((HistoryBluetoothDevice) null);
            return;
        }
        d();
        if (c() != null) {
            startReconnectTask();
        }
    }

    public final /* synthetic */ boolean a(Message message) {
        if (message.what != 21281) {
            return false;
        }
        JL_Log.w(m, "MSG_RECONNECT_HISTORY_DEVICE_TIMEOUT", "timeout.");
        Object obj = message.obj;
        if (obj instanceof HistoryBluetoothDevice) {
            HistoryBluetoothDevice historyBluetoothDevice = (HistoryBluetoothDevice) obj;
            b(historyBluetoothDevice, new BaseError(4132, "reconnect device timeout."));
            this.f5823d.remove(historyBluetoothDevice);
        }
        stopReconnectTask();
        return false;
    }

    public final void c(HistoryBluetoothDevice historyBluetoothDevice) {
        if (historyBluetoothDevice != null) {
            this.f5829k.post(new l0(3, this, historyBluetoothDevice));
        }
    }

    public final boolean b(BluetoothDevice bluetoothDevice) {
        HistoryBluetoothDevice next;
        if (bluetoothDevice == null) {
            return false;
        }
        Iterator<HistoryBluetoothDevice> it = this.f5823d.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!this.f5821b.isMatchDevice(next.getAddress(), bluetoothDevice.getAddress()));
        if (next == null) {
            return false;
        }
        if (this.f5820a.isConnectedDevice(bluetoothDevice)) {
            c(next);
        } else {
            b(next, new BaseError(2, 8198));
        }
        return this.f5823d.remove(next);
    }

    public final boolean a(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        Iterator<HistoryBluetoothDevice> it = this.f5823d.iterator();
        while (it.hasNext()) {
            if (this.f5821b.isMatchDevice(it.next().getAddress(), bluetoothDevice.getAddress())) {
                return true;
            }
        }
        return false;
    }

    public final void d() {
        List<HistoryBluetoothDevice> historyBtDeviceList;
        BluetoothDevice remoteDevice;
        BluetoothDevice remoteDevice2;
        if (c() == null) {
            if (!this.f5820a.getBluetoothOption().isUseMultiDevice() && this.f5820a.getConnectedDevice() != null) {
                d((HistoryBluetoothDevice) null);
                return;
            }
            Iterator<BluetoothDevice> it = BluetoothUtil.getSystemConnectedBtDeviceList().iterator();
            while (it.hasNext()) {
                HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice = this.f5821b.findHistoryBluetoothDevice(it.next());
                if (historyBluetoothDeviceFindHistoryBluetoothDevice != null && (remoteDevice2 = BluetoothUtil.getRemoteDevice(historyBluetoothDeviceFindHistoryBluetoothDevice.getAddress())) != null && !this.f5820a.isConnectedDevice(remoteDevice2)) {
                    d(historyBluetoothDeviceFindHistoryBluetoothDevice);
                    break;
                }
            }
            if (c() != null || (historyBtDeviceList = this.f5821b.getHistoryBtDeviceList()) == null) {
                return;
            }
            for (HistoryBluetoothDevice historyBluetoothDevice : historyBtDeviceList) {
                if (historyBluetoothDevice != null && (remoteDevice = BluetoothUtil.getRemoteDevice(historyBluetoothDevice.getAddress())) != null && !this.f5820a.isConnectedDevice(remoteDevice) && this.f5820a.getConnectedDeviceList() != null && this.f5820a.getConnectedDeviceList().isEmpty()) {
                    d(historyBluetoothDevice);
                    return;
                }
            }
        }
    }

    public final void a(HistoryBluetoothDevice historyBluetoothDevice) {
        BluetoothDevice remoteDevice;
        if (historyBluetoothDevice == null || (remoteDevice = BluetoothUtil.getRemoteDevice(historyBluetoothDevice.getAddress())) == null || this.f5820a.isConnectedDevice(remoteDevice)) {
            return;
        }
        d(historyBluetoothDevice);
        this.f5823d.add(historyBluetoothDevice);
    }

    public final /* synthetic */ void b(HistoryBluetoothDevice historyBluetoothDevice) {
        OnReconnectHistoryRecordListener onReconnectHistoryRecordListenerRemove = this.f5824e.remove(historyBluetoothDevice.getAddress());
        if (onReconnectHistoryRecordListenerRemove != null) {
            onReconnectHistoryRecordListenerRemove.onSuccess(historyBluetoothDevice);
            this.f5823d.remove(historyBluetoothDevice);
        }
    }

    public final /* synthetic */ void a(HistoryBluetoothDevice historyBluetoothDevice, BaseError baseError) {
        OnReconnectHistoryRecordListener onReconnectHistoryRecordListenerRemove = this.f5824e.remove(historyBluetoothDevice.getAddress());
        if (onReconnectHistoryRecordListenerRemove != null) {
            onReconnectHistoryRecordListenerRemove.onFailed(historyBluetoothDevice, baseError);
            this.f5823d.remove(historyBluetoothDevice);
        }
    }

    public final void b(HistoryBluetoothDevice historyBluetoothDevice, BaseError baseError) {
        if (historyBluetoothDevice != null) {
            this.f5829k.post(new l(this, historyBluetoothDevice, baseError, 4));
        }
    }
}
