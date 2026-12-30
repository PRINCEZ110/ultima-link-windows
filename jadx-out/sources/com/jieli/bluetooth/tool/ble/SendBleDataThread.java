package com.jieli.bluetooth.tool.ble;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bluetrum.devicemanager.g;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.impl.BluetoothBle;
import com.jieli.bluetooth.interfaces.OnThreadStateListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnWriteDataCallback;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.filebrowse.a;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class SendBleDataThread extends Thread {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f5899j = "SendBleDataThread";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f5900k = 30;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f5901l = 26433;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothBle f5902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OnThreadStateListener f5903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedBlockingQueue<BleSendTask> f5904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f5905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f5906e;
    public volatile boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f5907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile BleSendTask f5908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f5909i;

    public static class BleSendTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BluetoothDevice f5910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public UUID f5911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public UUID f5912c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f5913d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public OnWriteDataCallback f5914e;
        public final int f = 3;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f5915g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f5916h;

        public BleSendTask(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
            setDevice(bluetoothDevice).setServiceUUID(uuid).setCharacteristicUUID(uuid2).setData(bArr).setCallback(onWriteDataCallback);
        }

        public boolean equals(Object obj) {
            if (obj instanceof BleSendTask) {
                BleSendTask bleSendTask = (BleSendTask) obj;
                BluetoothDevice bluetoothDevice = this.f5910a;
                if (bluetoothDevice != null && this.f5911b != null && this.f5912c != null && bluetoothDevice.equals(bleSendTask.getDevice()) && this.f5911b.equals(bleSendTask.getServiceUUID()) && this.f5912c.equals(bleSendTask.getCharacteristicUUID())) {
                    return true;
                }
            }
            return false;
        }

        public OnWriteDataCallback getCallback() {
            return this.f5914e;
        }

        public UUID getCharacteristicUUID() {
            return this.f5912c;
        }

        public byte[] getData() {
            return this.f5913d;
        }

        public BluetoothDevice getDevice() {
            return this.f5910a;
        }

        public UUID getServiceUUID() {
            return this.f5911b;
        }

        public int getStatus() {
            return this.f5915g;
        }

        public int hashCode() {
            BluetoothDevice bluetoothDevice = this.f5910a;
            if (bluetoothDevice == null || this.f5911b == null || this.f5912c == null) {
                return super.hashCode();
            }
            return this.f5912c.hashCode() + this.f5911b.hashCode() + bluetoothDevice.hashCode();
        }

        public boolean isSendFailedOverLimit() {
            int i3 = this.f5916h + 1;
            this.f5916h = i3;
            if (i3 >= 3) {
                return true;
            }
            this.f5915g = -1;
            return false;
        }

        public BleSendTask setCallback(OnWriteDataCallback onWriteDataCallback) {
            this.f5914e = onWriteDataCallback;
            return this;
        }

        public BleSendTask setCharacteristicUUID(UUID uuid) {
            this.f5912c = uuid;
            return this;
        }

        public BleSendTask setData(byte[] bArr) {
            this.f5913d = bArr;
            return this;
        }

        public BleSendTask setDevice(BluetoothDevice bluetoothDevice) {
            this.f5910a = bluetoothDevice;
            return this;
        }

        public BleSendTask setServiceUUID(UUID uuid) {
            this.f5911b = uuid;
            return this;
        }

        public BleSendTask setStatus(int i3) {
            this.f5915g = i3;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("BleSendTask{mDevice=");
            sb.append(this.f5910a);
            sb.append(", serviceUUID=");
            sb.append(this.f5911b);
            sb.append(", characteristicUUID=");
            sb.append(this.f5912c);
            sb.append(",\n data=");
            sb.append(CHexConver.byte2HexStr(this.f5913d));
            sb.append(",\n status=");
            sb.append(this.f5915g);
            sb.append(", mCallback=");
            sb.append(this.f5914e);
            sb.append(", retryLimit=3, retryCount=");
            return n.k(sb, this.f5916h, '}');
        }
    }

    public SendBleDataThread(BluetoothBle bluetoothBle, OnThreadStateListener onThreadStateListener) {
        super(f5899j);
        this.f5904c = new LinkedBlockingQueue<>();
        this.f5905d = false;
        this.f5906e = false;
        this.f = true;
        this.f5907g = false;
        this.f5909i = new Handler(Looper.getMainLooper(), new g(8, this));
        this.f5902a = bluetoothBle;
        this.f5903b = onThreadStateListener;
    }

    public final /* synthetic */ boolean a(Message message) {
        if (26433 != message.what || !this.f5906e || this.f5904c.isEmpty()) {
            return true;
        }
        JL_Log.d(f5899j, "MSG_CHECK_QUEUE", "size ---> " + this.f5904c.size());
        a();
        return true;
    }

    public boolean addSendTask(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        int bleMtu;
        if (!this.f5905d || bluetoothDevice == null || uuid == null || uuid2 == null || bArr == null || bArr.length == 0 || (bleMtu = this.f5902a.getBleMtu(bluetoothDevice)) <= 0) {
            return false;
        }
        int length = bArr.length;
        int i3 = 0;
        while (i3 < length) {
            int iMin = Math.min(length - i3, bleMtu);
            byte[] bArr2 = new byte[iMin];
            System.arraycopy(bArr, i3, bArr2, 0, iMin);
            if (!a(bluetoothDevice, uuid, uuid2, bArr2, onWriteDataCallback)) {
                JL_Log.i(f5899j, "addSendTask", CommonUtil.formatString("loss data, data = [ %s ]", CHexConver.byte2HexStr(bArr2)));
                return false;
            }
            i3 += iMin;
        }
        return true;
    }

    public final boolean b() {
        synchronized (this.f5904c) {
            try {
                if (BluetoothConstant.ENABLE_BLE_IO_LOG) {
                    JL_Log.d(f5899j, "unlock", "isLocked : " + this.f5906e);
                }
                if (!this.f5906e) {
                    return false;
                }
                try {
                    if (BluetoothConstant.ENABLE_BLE_IO_LOG) {
                        JL_Log.d(f5899j, "unlock", "try to unlock");
                    }
                    this.f5904c.notifyAll();
                    this.f5909i.removeMessages(f5901l);
                    return true;
                } catch (Exception e7) {
                    JL_Log.w(f5899j, "unlock", "occurred exception : " + e7.getMessage());
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        JL_Log.d(f5899j, "run", "start.");
        OnThreadStateListener onThreadStateListener = this.f5903b;
        if (onThreadStateListener != null) {
            onThreadStateListener.onStart(getId(), getName());
        }
        synchronized (this.f5904c) {
            while (this.f5905d) {
                this.f5908h = null;
                this.f5907g = false;
                this.f = this.f5904c.isEmpty();
                if (this.f) {
                    JL_Log.d(f5899j, "run", "queue is empty, so waiting for data");
                    a(0L);
                } else {
                    try {
                        if (a(this.f5904c.peek())) {
                            this.f5904c.poll();
                        }
                    } catch (InterruptedException e7) {
                        JL_Log.w(f5899j, "run", "exception : " + e7.getMessage());
                    }
                }
            }
        }
        this.f5905d = false;
        this.f5906e = false;
        this.f5907g = false;
        this.f5904c.clear();
        this.f = true;
        this.f5909i.removeCallbacksAndMessages(null);
        OnThreadStateListener onThreadStateListener2 = this.f5903b;
        if (onThreadStateListener2 != null) {
            onThreadStateListener2.onEnd(getId(), getName());
        }
        JL_Log.d(f5899j, "run", "exit.");
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.f5905d = true;
        super.start();
    }

    public synchronized void stopThread() {
        JL_Log.d(f5899j, "stopThread", "");
        this.f5905d = false;
        a();
    }

    public void wakeupSendThread(BleSendTask bleSendTask) {
        BleSendTask bleSendTask2;
        if (!this.f5905d || bleSendTask == null || (bleSendTask2 = this.f5908h) == null || !bleSendTask2.equals(bleSendTask)) {
            return;
        }
        bleSendTask2.setStatus(bleSendTask.getStatus());
        bleSendTask.setCallback(bleSendTask2.getCallback());
        this.f5908h = bleSendTask;
        if (BluetoothConstant.ENABLE_BLE_IO_LOG) {
            JL_Log.d(f5899j, "wakeupSendThread", "status = " + this.f5908h.getStatus());
        }
        a();
    }

    public final boolean a(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        boolean z4;
        if (!this.f5905d) {
            return false;
        }
        synchronized (this.f5904c) {
            BleSendTask bleSendTask = new BleSendTask(bluetoothDevice, uuid, uuid2, bArr, onWriteDataCallback);
            try {
                this.f5904c.put(bleSendTask);
                z4 = true;
            } catch (InterruptedException e7) {
                e7.printStackTrace();
                z4 = false;
            }
            int size = this.f5904c.size();
            if (BluetoothConstant.ENABLE_BLE_IO_LOG) {
                JL_Log.d(f5899j, "addTask", "result : " + z4 + ", " + bleSendTask + "\n size : " + size + ", isQueueEmpty : " + this.f + ", isWaitingForResult : " + this.f5907g);
            }
            if (z4 && this.f && !this.f5907g) {
                this.f = false;
                a();
            }
        }
        return z4;
    }

    public final void a(long j2) {
        synchronized (this.f5904c) {
            try {
                if (BluetoothConstant.ENABLE_BLE_IO_LOG) {
                    JL_Log.d(f5899j, "lock", "isLocked : " + this.f5906e);
                }
                if (this.f5906e) {
                    return;
                }
                try {
                    if (BluetoothConstant.ENABLE_BLE_IO_LOG) {
                        JL_Log.d(f5899j, "lock", "try to lock, timeout = " + j2);
                    }
                    if (j2 > 0) {
                        this.f5906e = true;
                        this.f5904c.wait(j2);
                    } else if (!this.f5904c.isEmpty()) {
                        JL_Log.d(f5899j, "lock", "Continue working because the task queue is not empty");
                        return;
                    } else {
                        this.f5906e = true;
                        this.f5904c.wait();
                    }
                } catch (InterruptedException e7) {
                    JL_Log.w(f5899j, "lock", "occurred exception : " + e7.getMessage());
                }
                this.f5906e = false;
                if (BluetoothConstant.ENABLE_BLE_IO_LOG) {
                    JL_Log.d(f5899j, "lock", "release lock.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        if (BluetoothConstant.ENABLE_BLE_IO_LOG) {
            JL_Log.d(f5899j, "tryToUnlock", "start");
        }
        boolean zB = b();
        if (BluetoothConstant.ENABLE_BLE_IO_LOG) {
            n.v("unlock : ", zB, f5899j, "tryToUnlock");
        }
        if (zB) {
            return;
        }
        this.f5909i.removeMessages(f5901l);
        this.f5909i.sendEmptyMessageDelayed(f5901l, 30L);
    }

    public final void a(BleSendTask bleSendTask, boolean z4) {
        OnWriteDataCallback callback;
        if (bleSendTask == null || bleSendTask.getCallback() == null || (callback = bleSendTask.getCallback()) == null) {
            return;
        }
        this.f5909i.post(new a(1, callback, bleSendTask, z4));
    }

    public final boolean a(BleSendTask bleSendTask) throws InterruptedException {
        if (bleSendTask == null) {
            return true;
        }
        this.f5908h = bleSendTask;
        if (BluetoothConstant.ENABLE_BLE_IO_LOG) {
            JL_Log.d(f5899j, "handleTask", "" + bleSendTask);
        }
        this.f5908h.setStatus(257);
        this.f5907g = this.f5902a.writeDataByBleSync(this.f5908h.f5910a, this.f5908h.getServiceUUID(), this.f5908h.getCharacteristicUUID(), this.f5908h.getData());
        if (BluetoothConstant.ENABLE_BLE_IO_LOG) {
            JL_Log.d(f5899j, "handleTask", "writeDataByBleSync : " + this.f5907g);
        }
        if (this.f5907g) {
            a(8000L);
        }
        int status = this.f5908h.getStatus();
        if (BluetoothConstant.ENABLE_BLE_IO_LOG) {
            String str = f5899j;
            StringBuilder sbP = n.p(status, "send data status : ", ", ");
            sbP.append(status == 0 ? "success" : "fail");
            JL_Log.d(str, "handleTask", sbP.toString());
        }
        if (status != 0) {
            if (this.f5908h.isSendFailedOverLimit()) {
                a(this.f5908h, false);
            } else {
                Thread.sleep(10L);
                return false;
            }
        } else {
            a(this.f5908h, true);
        }
        return true;
    }
}
