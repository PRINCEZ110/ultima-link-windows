package com.jieli.bluetooth.tool.spp;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.interfaces.OnThreadStateListener;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class ConnectionSppThread extends Thread {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f5994g = "ConnectionSppThread";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BluetoothDevice f5996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final UUID f5997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnThreadStateListener f5998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OnSppConnectionListener f5999e;
    public BluetoothSocket f;

    public interface OnSppConnectionListener {
        void onConnection(BluetoothDevice bluetoothDevice, UUID uuid, int i3, BluetoothSocket bluetoothSocket);
    }

    public ConnectionSppThread(Context context, BluetoothDevice bluetoothDevice, UUID uuid, OnThreadStateListener onThreadStateListener, OnSppConnectionListener onSppConnectionListener) {
        super(f5994g);
        this.f5995a = context;
        this.f5996b = bluetoothDevice;
        this.f5997c = uuid;
        this.f5998d = onThreadStateListener;
        this.f5999e = onSppConnectionListener;
    }

    public final void a() {
        OnThreadStateListener onThreadStateListener = this.f5998d;
        if (onThreadStateListener != null) {
            onThreadStateListener.onStart(getId(), f5994g);
        }
        OnSppConnectionListener onSppConnectionListener = this.f5999e;
        if (onSppConnectionListener != null) {
            onSppConnectionListener.onConnection(this.f5996b, this.f5997c, 3, null);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    @SuppressLint({"MissingPermission"})
    public synchronized void run() {
        String str = f5994g;
        JL_Log.d(str, str, CommonUtil.formatString("start. Ready to connect spp[%s] from device[%s].", this.f5997c, BluetoothUtil.printBtDeviceInfo(this.f5995a, this.f5996b)));
        a();
        if (!CommonUtil.checkHasConnectPermission(this.f5995a)) {
            a(ErrorCode.SUB_ERR_NO_PERMISSION);
            return;
        }
        if (!BluetoothUtil.deviceHasProfile(this.f5995a, this.f5996b, this.f5997c)) {
            JL_Log.i(str, str, CommonUtil.formatString("Device missing SPP UUID[%s].", this.f5997c));
        }
        try {
            BluetoothSocket bluetoothSocketCreateRfcommSocketToServiceRecord = this.f5996b.createRfcommSocketToServiceRecord(this.f5997c);
            this.f = bluetoothSocketCreateRfcommSocketToServiceRecord;
            bluetoothSocketCreateRfcommSocketToServiceRecord.connect();
            if (this.f.isConnected()) {
                a(this.f);
            } else {
                a(8198, CommonUtil.formatString("Failed to connect spp[%s(%s)].", BluetoothUtil.printBtDeviceInfo(this.f5995a, this.f5996b), this.f5997c));
            }
            JL_Log.d(str, str, "end.");
        } catch (IOException e7) {
            e7.printStackTrace();
            a(20482, "IO Exception : " + e7.getMessage());
        }
    }

    public synchronized void stopThread() {
        BluetoothSocket bluetoothSocket = this.f;
        if (bluetoothSocket != null) {
            try {
                bluetoothSocket.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        }
        interrupt();
    }

    public final void a(int i3) {
        a(i3, ErrorCode.code2Msg(i3));
    }

    public final void a(int i3, String str) {
        String str2 = f5994g;
        JL_Log.d(str2, "onError", CommonUtil.formatString("code : %d, %s", Integer.valueOf(i3), str));
        OnThreadStateListener onThreadStateListener = this.f5998d;
        if (onThreadStateListener != null) {
            onThreadStateListener.onEnd(getId(), str2);
        }
        OnSppConnectionListener onSppConnectionListener = this.f5999e;
        if (onSppConnectionListener != null) {
            onSppConnectionListener.onConnection(this.f5996b, this.f5997c, 2, null);
        }
    }

    public final void a(BluetoothSocket bluetoothSocket) {
        String str = f5994g;
        JL_Log.d(str, "onStop", "spp is connected.");
        OnThreadStateListener onThreadStateListener = this.f5998d;
        if (onThreadStateListener != null) {
            onThreadStateListener.onEnd(getId(), str);
        }
        OnSppConnectionListener onSppConnectionListener = this.f5999e;
        if (onSppConnectionListener != null) {
            onSppConnectionListener.onConnection(this.f5996b, this.f5997c, 1, bluetoothSocket);
        }
    }
}
