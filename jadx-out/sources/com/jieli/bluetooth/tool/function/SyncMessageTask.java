package com.jieli.bluetooth.tool.function;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.command.health.PushMessageCmd;
import com.jieli.bluetooth.bean.command.health.message.MessageData;
import com.jieli.bluetooth.bean.command.health.message.RemoveMsg;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.file.small.SmallFileInfo;
import com.jieli.bluetooth.bean.message.MessageInfo;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.impl.rcsp.file.small_file.SmallFileOpImpl;
import com.jieli.bluetooth.impl.rcsp.task.small_file.CreateSmallFileTask;
import com.jieli.bluetooth.interfaces.OnThreadStateListener;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SyncMessageTask extends Thread {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f5947k = "SyncMessageTask";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RcspOpImpl f5948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SmallFileOpImpl f5949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList<SyncTask> f5950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnThreadStateListener f5951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f5952e;
    public volatile boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map<String, Integer> f5955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final OnRcspCallback f5956j;

    public static class SyncTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f5971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BluetoothDevice f5972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final MessageInfo f5973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final OnRcspActionCallback<Boolean> f5974d;

        public SyncTask(boolean z4, BluetoothDevice bluetoothDevice, MessageInfo messageInfo, OnRcspActionCallback<Boolean> onRcspActionCallback) {
            this.f5971a = z4;
            this.f5972b = bluetoothDevice;
            this.f5973c = messageInfo;
            this.f5974d = onRcspActionCallback;
        }

        public OnRcspActionCallback<Boolean> getCallback() {
            return this.f5974d;
        }

        public BluetoothDevice getDevice() {
            return this.f5972b;
        }

        public MessageInfo getMessage() {
            return this.f5973c;
        }

        public boolean isPushMsg() {
            return this.f5971a;
        }

        public String toString() {
            return "SyncTask{isPushMsg=" + this.f5971a + ", device=" + this.f5972b + ", message=" + this.f5973c + ", callback=" + this.f5974d + '}';
        }
    }

    public SyncMessageTask(RcspOpImpl rcspOpImpl, OnThreadStateListener onThreadStateListener) {
        super(f5947k);
        this.f5950c = new CopyOnWriteArrayList<>();
        this.f5955i = new HashMap();
        this.f5956j = new OnRcspCallback() { // from class: com.jieli.bluetooth.tool.function.SyncMessageTask.6
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
                if (!SyncMessageTask.this.isRunning() || bluetoothDevice == null || i3 == 1) {
                    return;
                }
                SyncMessageTask.this.a(bluetoothDevice);
                if (SyncMessageTask.this.f5948a.isRcspInit()) {
                    return;
                }
                JL_Log.w(SyncMessageTask.f5947k, "onConnectStateChange", "Because all devices have been disconnected, stop the thread.");
                SyncMessageTask.this.exit();
            }
        };
        this.f5948a = rcspOpImpl;
        this.f5951d = onThreadStateListener;
        this.f5949b = SmallFileOpImpl.getInstance(rcspOpImpl);
    }

    public final void c(BluetoothDevice bluetoothDevice, MessageInfo messageInfo, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (bluetoothDevice == null || messageInfo == null) {
            return;
        }
        if (this.f5948a.getDeviceInfo(bluetoothDevice) == null) {
            a(bluetoothDevice);
            return;
        }
        this.f5954h = true;
        this.f5948a.sendRcspCommand(bluetoothDevice, new PushMessageCmd(new PushMessageCmd.Param(new RemoveMsg(messageInfo.getAppPackageName(), messageInfo.getTimestamp()))), new BooleanRcspActionCallback("removeMessage", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.tool.function.SyncMessageTask.3
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                JL_Log.w(SyncMessageTask.f5947k, "removeMessage", "onFailed ---> " + baseError);
                SyncMessageTask.this.f5954h = false;
                SyncMessageTask.this.c();
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onError(bluetoothDevice2, baseError);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, Boolean bool) {
                JL_Log.e(SyncMessageTask.f5947k, "removeMessage", "onSuccess ---> " + bool);
                SyncMessageTask.this.f5954h = false;
                SyncMessageTask.this.c();
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, bool);
                }
            }
        }));
        if (this.f5954h) {
            b();
        }
    }

    public final void d(BluetoothDevice bluetoothDevice, MessageInfo messageInfo, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (bluetoothDevice == null || messageInfo == null) {
            return;
        }
        if (this.f5948a.getDeviceInfo(bluetoothDevice) == null) {
            a(bluetoothDevice);
            return;
        }
        final String strA = a(messageInfo.getAppPackageName(), messageInfo.getTimestamp());
        Integer numA = a(strA);
        JL_Log.d(f5947k, "removeMessageBySFT", "key : " + strA + ", id : " + numA);
        if (numA == null) {
            return;
        }
        this.f5954h = true;
        this.f5949b.deleteSmallFile(bluetoothDevice, 6, numA.intValue(), new OnRcspActionCallback<Integer>() { // from class: com.jieli.bluetooth.tool.function.SyncMessageTask.5
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                SyncMessageTask.this.f5954h = false;
                SyncMessageTask.this.c();
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onError(bluetoothDevice2, baseError);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, Integer num) {
                SyncMessageTask.this.b(strA);
                SyncMessageTask.this.f5954h = false;
                SyncMessageTask.this.c();
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, Boolean.valueOf(num.intValue() == 0));
                }
            }
        });
        if (this.f5954h) {
            b();
        }
    }

    public void exit() {
        this.f5952e = false;
        this.f5950c.clear();
        c();
    }

    public boolean isRunning() {
        return this.f5952e;
    }

    public void putNotification(SyncTask syncTask) {
        if (this.f5948a.isRcspInit() && this.f5950c.add(syncTask) && this.f) {
            this.f = false;
            c();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        DeviceInfo deviceInfo;
        this.f5952e = true;
        OnThreadStateListener onThreadStateListener = this.f5951d;
        if (onThreadStateListener != null) {
            onThreadStateListener.onStart(getId(), f5947k);
        }
        synchronized (this.f5950c) {
            while (this.f5952e) {
                try {
                    this.f = this.f5950c.isEmpty();
                    if (this.f) {
                        b();
                    } else {
                        if (!this.f5948a.isRcspInit()) {
                            this.f5950c.clear();
                            this.f5952e = false;
                            return;
                        }
                        SyncTask syncTaskRemove = this.f5950c.remove(0);
                        if (syncTaskRemove != null && (deviceInfo = this.f5948a.getDeviceInfo(syncTaskRemove.getDevice())) != null) {
                            boolean zIsSupportSmallFileTransfer = deviceInfo.getFileOpConfiguration().isSupportSmallFileTransfer();
                            if (syncTaskRemove.isPushMsg()) {
                                if (zIsSupportSmallFileTransfer) {
                                    b(syncTaskRemove.getDevice(), syncTaskRemove.getMessage(), syncTaskRemove.getCallback());
                                } else {
                                    a(syncTaskRemove.getDevice(), syncTaskRemove.getMessage(), syncTaskRemove.getCallback());
                                }
                            } else if (zIsSupportSmallFileTransfer) {
                                d(syncTaskRemove.getDevice(), syncTaskRemove.getMessage(), syncTaskRemove.getCallback());
                            } else {
                                c(syncTaskRemove.getDevice(), syncTaskRemove.getMessage(), syncTaskRemove.getCallback());
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f5950c.clear();
            this.f5955i.clear();
            this.f5952e = false;
            this.f = false;
            this.f5954h = false;
            this.f5948a.unregisterOnRcspCallback(this.f5956j);
            OnThreadStateListener onThreadStateListener2 = this.f5951d;
            if (onThreadStateListener2 != null) {
                onThreadStateListener2.onEnd(getId(), f5947k);
            }
            String str = f5947k;
            JL_Log.w(str, str, "thread end");
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        super.start();
        this.f5948a.registerOnRcspCallback(this.f5956j);
    }

    public final void b(BluetoothDevice bluetoothDevice, final MessageInfo messageInfo, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (bluetoothDevice == null || messageInfo == null) {
            return;
        }
        if (this.f5948a.getDeviceInfo(bluetoothDevice) == null) {
            a(bluetoothDevice);
            return;
        }
        this.f5954h = true;
        this.f5949b.createSmallFile(bluetoothDevice, new CreateSmallFileTask.Param(6, messageInfo.toData()), new OnFlowStateCallback<SmallFileInfo>() { // from class: com.jieli.bluetooth.tool.function.SyncMessageTask.4
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback
            public void onError(BluetoothDevice bluetoothDevice2, int i3, String str) {
                SyncMessageTask.this.f5954h = false;
                SyncMessageTask.this.c();
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onError(bluetoothDevice2, new BaseError(i3, str));
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback
            public void onProgress(BluetoothDevice bluetoothDevice2, int i3) {
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback
            public void onStart(BluetoothDevice bluetoothDevice2) {
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback
            public void onStop(BluetoothDevice bluetoothDevice2, SmallFileInfo smallFileInfo) {
                SyncMessageTask syncMessageTask = SyncMessageTask.this;
                syncMessageTask.a(syncMessageTask.a(messageInfo.getAppPackageName(), messageInfo.getTimestamp()), smallFileInfo.getId());
                SyncMessageTask.this.f5954h = false;
                SyncMessageTask.this.c();
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, Boolean.TRUE);
                }
            }
        });
        if (this.f5954h) {
            b();
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, MessageInfo messageInfo, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        byte[] bArr;
        if (bluetoothDevice == null || messageInfo == null) {
            return;
        }
        if (this.f5948a.getDeviceInfo(bluetoothDevice) == null) {
            a(bluetoothDevice);
            return;
        }
        JL_Log.i(f5947k, "pushMessageInfo", "" + messageInfo);
        byte[] data = messageInfo.toData();
        if (data.length > 240) {
            int length = data.length / 240;
            if (data.length % 240 != 0) {
                length++;
            }
            int length2 = 0;
            for (final int i3 = length - 1; i3 >= 0; i3--) {
                int length3 = data.length - length2;
                if (length3 <= 0) {
                    return;
                }
                if (length3 > 240) {
                    bArr = new byte[240];
                } else {
                    bArr = new byte[length3];
                }
                System.arraycopy(data, length2, bArr, 0, bArr.length);
                length2 += bArr.length;
                a(bluetoothDevice, i3, bArr, new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.tool.function.SyncMessageTask.1
                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                        OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                        if (onRcspActionCallback2 != null) {
                            onRcspActionCallback2.onError(bluetoothDevice2, baseError);
                        }
                    }

                    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                    public void onSuccess(BluetoothDevice bluetoothDevice2, Boolean bool) {
                        OnRcspActionCallback onRcspActionCallback2;
                        if (i3 != 0 || (onRcspActionCallback2 = onRcspActionCallback) == null) {
                            return;
                        }
                        onRcspActionCallback2.onSuccess(bluetoothDevice2, bool);
                    }
                });
            }
            return;
        }
        a(bluetoothDevice, 0, data, onRcspActionCallback);
    }

    public final void c() {
        synchronized (this.f5950c) {
            try {
                if (this.f5953g) {
                    this.f5950c.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f5950c) {
            try {
                if (!this.f5953g) {
                    this.f5953g = true;
                    this.f5950c.wait();
                }
            } catch (InterruptedException e7) {
                e7.printStackTrace();
            }
            this.f5953g = false;
        }
    }

    public final void b(String str) {
        if (str == null) {
            return;
        }
        this.f5955i.remove(str);
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, byte[] bArr, final OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.f5954h = true;
        this.f5948a.sendRcspCommand(bluetoothDevice, new PushMessageCmd(new PushMessageCmd.Param(new MessageData(i3, bArr))), new BooleanRcspActionCallback("sendMessageCmd", new OnRcspActionCallback<Boolean>() { // from class: com.jieli.bluetooth.tool.function.SyncMessageTask.2
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                JL_Log.e(SyncMessageTask.f5947k, "sendMessageCmd", "onError ---> " + baseError);
                SyncMessageTask.this.f5954h = false;
                SyncMessageTask.this.c();
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onError(bluetoothDevice2, baseError);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, Boolean bool) {
                JL_Log.d(SyncMessageTask.f5947k, "sendMessageCmd", "onSuccess ---> " + bool);
                SyncMessageTask.this.f5954h = false;
                SyncMessageTask.this.c();
                OnRcspActionCallback onRcspActionCallback2 = onRcspActionCallback;
                if (onRcspActionCallback2 != null) {
                    onRcspActionCallback2.onSuccess(bluetoothDevice2, Boolean.TRUE);
                }
            }
        }));
        if (this.f5954h) {
            b();
        }
    }

    public final String a(String str, long j2) {
        return str + "_" + j2;
    }

    public final void a(String str, int i3) {
        if (str != null) {
            this.f5955i.put(str, Integer.valueOf(i3));
        }
    }

    public final Integer a(String str) {
        if (str == null) {
            return null;
        }
        return this.f5955i.get(str);
    }

    public final void a(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (SyncTask syncTask : this.f5950c) {
            if (BluetoothUtil.deviceEquals(syncTask.getDevice(), bluetoothDevice)) {
                arrayList.add(syncTask);
            }
        }
        this.f5950c.removeAll(arrayList);
    }
}
