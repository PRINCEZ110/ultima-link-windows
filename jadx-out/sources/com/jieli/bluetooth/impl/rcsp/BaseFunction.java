package com.jieli.bluetooth.impl.rcsp;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bluetrum.devicemanager.g;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.JL_Log;

/* JADX INFO: loaded from: classes.dex */
public class BaseFunction {
    protected final RcspOpImpl rcspOp;
    protected final String tag;
    protected final Handler uiHandler;

    public BaseFunction(RcspOpImpl rcspOpImpl) {
        String simpleName = getClass().getSimpleName();
        this.tag = simpleName;
        this.rcspOp = rcspOpImpl;
        this.uiHandler = new Handler(Looper.getMainLooper(), new g(1, this));
        JL_Log.i(simpleName, "init", "clazz : " + this);
    }

    public void addTimeoutTask(int i3, BluetoothDevice bluetoothDevice, long j2) {
        if (i3 < 0) {
            i3 = 0;
        }
        removeTimeoutTask(i3);
        if (bluetoothDevice == null) {
            this.uiHandler.sendEmptyMessageDelayed(i3, j2);
        } else {
            Handler handler = this.uiHandler;
            handler.sendMessageDelayed(handler.obtainMessage(i3, bluetoothDevice), j2);
        }
    }

    public void destroy() {
        this.uiHandler.removeCallbacksAndMessages(null);
        JL_Log.i(this.tag, "destroy", "clazz : " + this);
    }

    public int getWorkState(BluetoothDevice bluetoothDevice) {
        return this.rcspOp.getStatusManager().getWorkState(bluetoothDevice);
    }

    public boolean handleUIMessage(Message message) {
        return true;
    }

    public boolean isFlowRunning(BluetoothDevice bluetoothDevice, int i3) {
        return CHexConver.readBitValue(getWorkState(bluetoothDevice), i3);
    }

    public void removeTimeoutTask(int i3) {
        this.uiHandler.removeMessages(i3);
    }

    public void runInMainThread(Runnable runnable) {
        runInMainThread(runnable, 0L);
    }

    public void setWorkState(BluetoothDevice bluetoothDevice, int i3, boolean z4) {
        this.rcspOp.getStatusManager().updateWorkState(bluetoothDevice, CHexConver.writeBitValue(getWorkState(bluetoothDevice), i3, z4));
    }

    public void runInMainThread(Runnable runnable, long j2) {
        if (runnable == null) {
            return;
        }
        if (j2 > 0) {
            this.uiHandler.postDelayed(runnable, j2);
        } else if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            runnable.run();
        } else {
            this.uiHandler.post(runnable);
        }
    }
}
