package com.jieli.bluetooth.impl.rcsp.task;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bluetrum.devicemanager.g;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnTaskStateListener;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class TaskBase {
    public static final int ERR_BUSY = 8200;
    public static final int ERR_DEVICE_IN_CALL = 8199;
    public static final int ERR_DEVICE_NOT_CONNECT = 8198;
    public static final int ERR_FUNC_NOT_SUPPORT = 4118;
    public static final int ERR_IN_PROGRESS = 12305;
    public static final int ERR_IO_EXCEPTION = 20482;
    public static final int ERR_PARAM = 4097;
    public static final int ERR_SUCCESS = 0;
    public static final int ERR_WAIT_DATA_TIMEOUT = 12304;
    protected static final int MSG_WAITING_FOR_DATA_TIMEOUT = 4386;
    protected static long TIMEOUT = 20000;
    protected volatile boolean isRunning;
    protected final OnTaskStateListener listener;
    protected final RcspOpImpl rcspOp;
    protected final String tag = getClass().getSimpleName();
    protected final Handler uiHandler = new Handler(Looper.getMainLooper(), new g(3, this));

    public TaskBase(RcspOpImpl rcspOpImpl, OnTaskStateListener onTaskStateListener) {
        this.rcspOp = rcspOpImpl;
        this.listener = onTaskStateListener;
    }

    public final /* synthetic */ void a() {
        JL_Log.d(this.tag, "callbackStart", "start");
        OnTaskStateListener onTaskStateListener = this.listener;
        if (onTaskStateListener != null) {
            onTaskStateListener.onStart();
        }
    }

    public final /* synthetic */ void b(int i3) {
        OnTaskStateListener onTaskStateListener = this.listener;
        if (onTaskStateListener != null) {
            onTaskStateListener.onProgress(i3);
        }
    }

    public void callbackCancel(int i3) {
        this.isRunning = false;
        runInMainThread(new b(this, i3, 1));
    }

    public void callbackError(int i3, String str) {
        this.isRunning = false;
        runInMainThread(new d(this, i3, str, 0));
    }

    public void callbackProgress(int i3) {
        runInMainThread(new b(this, i3, 0));
    }

    public void callbackStart() {
        this.isRunning = true;
        runInMainThread(new c(this, 1));
    }

    public void callbackStop() {
        this.isRunning = false;
        runInMainThread(new c(this, 0));
    }

    public abstract int cancel(int i3);

    public int checkDeviceIsReady() {
        if (this.isRunning) {
            JL_Log.i(this.tag, "start", "Transferring.");
            return 12305;
        }
        if (isFileOperating()) {
            JL_Log.i(this.tag, "start", "Other file transfer tasks are in progress.");
            return 8200;
        }
        if (!isDeviceInCalling()) {
            return 0;
        }
        JL_Log.i(this.tag, "start", "The device is in talk mode.");
        return 8199;
    }

    public BluetoothDevice getDevice() {
        return this.rcspOp.getConnectedDevice();
    }

    public DeviceInfo getDeviceInfo() {
        return this.rcspOp.getDeviceInfo();
    }

    public boolean handleTaskMessage(Message message) {
        return true;
    }

    public boolean isDeviceInCalling() {
        DeviceInfo deviceInfo = getDeviceInfo();
        return deviceInfo != null && deviceInfo.getPhoneStatus() == 1;
    }

    public boolean isFileOperating() {
        return CHexConver.readBitValue(this.rcspOp.getStatusManager().getWorkState(getDevice()), 1);
    }

    public boolean isRun() {
        return this.isRunning;
    }

    public void removeTimeoutTask(int i3) {
        this.uiHandler.removeMessages(i3);
    }

    public void runInMainThread(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.uiHandler.post(runnable);
        }
    }

    public void setFileWorkState(BluetoothDevice bluetoothDevice, boolean z4) {
        this.rcspOp.getStatusManager().updateWorkState(bluetoothDevice, CHexConver.writeBitValue(this.rcspOp.getStatusManager().getWorkState(getDevice()), 1, z4));
    }

    public abstract int start();

    public void startTimeoutTask(int i3, long j2) {
        removeTimeoutTask(i3);
        this.uiHandler.sendEmptyMessageDelayed(i3, j2);
    }

    public final /* synthetic */ void b() {
        JL_Log.d(this.tag, "callbackStop", "Success");
        this.uiHandler.removeCallbacksAndMessages(null);
        OnTaskStateListener onTaskStateListener = this.listener;
        if (onTaskStateListener != null) {
            onTaskStateListener.onStop();
        }
    }

    public final /* synthetic */ void a(int i3) {
        JL_Log.w(this.tag, "callbackCancel", "reason : " + i3);
        this.uiHandler.removeCallbacksAndMessages(null);
        OnTaskStateListener onTaskStateListener = this.listener;
        if (onTaskStateListener != null) {
            onTaskStateListener.onCancel(i3);
        }
    }

    public final /* synthetic */ void a(int i3, String str) {
        JL_Log.w(this.tag, "callbackError", "code : " + CommonUtil.formatInt(i3) + ", " + str);
        this.uiHandler.removeCallbacksAndMessages(null);
        OnTaskStateListener onTaskStateListener = this.listener;
        if (onTaskStateListener != null) {
            onTaskStateListener.onError(i3, str);
        }
    }
}
