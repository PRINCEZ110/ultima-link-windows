package com.jieli.bluetooth.tool.spp;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import com.bluetrum.fota.OtaConstants;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class ReceiveSppDataThread extends Thread {
    public static final int EXIT_REASON_IO_EXCEPTION = 2;
    public static final int EXIT_REASON_PARAM_ERROR = 1;
    public static final int EXIT_REASON_SUCCESS = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f6000g = "ReceiveSppDataThread";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f6001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final UUID f6002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BluetoothSocket f6003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OnRecvSppDataListener f6005e;
    public volatile boolean f;

    public interface OnRecvSppDataListener {
        void onRecvSppData(long j2, BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr);

        void onThreadStart(long j2, UUID uuid);

        void onThreadStop(long j2, int i3, BluetoothDevice bluetoothDevice, UUID uuid);
    }

    public ReceiveSppDataThread(BluetoothDevice bluetoothDevice, UUID uuid, BluetoothSocket bluetoothSocket, OnRecvSppDataListener onRecvSppDataListener) {
        this(bluetoothDevice, uuid, bluetoothSocket, OtaConstants.DEFAULT_BLOCK_SIZE, onRecvSppDataListener);
    }

    public BluetoothSocket getSocket() {
        return this.f6003c;
    }

    public UUID getUuid() {
        return this.f6002b;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        String str = f6000g;
        JL_Log.d(str, str, "start.");
        this.f = true;
        OnRecvSppDataListener onRecvSppDataListener = this.f6005e;
        if (onRecvSppDataListener != null) {
            onRecvSppDataListener.onThreadStart(getId(), this.f6002b);
        }
        byte[] bArr = new byte[this.f6004d];
        int i3 = 2;
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = this.f6003c.getInputStream();
                    while (this.f && inputStream != null) {
                        try {
                            int i6 = inputStream.read(bArr);
                            if (i6 <= 0) {
                                Thread.sleep(30L);
                            } else {
                                byte[] bArr2 = new byte[i6];
                                System.arraycopy(bArr, 0, bArr2, 0, i6);
                                OnRecvSppDataListener onRecvSppDataListener2 = this.f6005e;
                                if (onRecvSppDataListener2 != null) {
                                    onRecvSppDataListener2.onRecvSppData(getId(), this.f6001a, this.f6002b, bArr2);
                                }
                            }
                        } catch (Exception e7) {
                            String str2 = f6000g;
                            JL_Log.w(str2, str2, "Exception : " + e7);
                            e7.printStackTrace();
                            this.f = false;
                        }
                    }
                    i3 = 0;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            } catch (IOException e9) {
                e9.printStackTrace();
                if (inputStream != null) {
                    inputStream.close();
                }
            }
            int i7 = i3;
            this.f = false;
            OnRecvSppDataListener onRecvSppDataListener3 = this.f6005e;
            if (onRecvSppDataListener3 != null) {
                onRecvSppDataListener3.onThreadStop(getId(), i7, this.f6001a, this.f6002b);
            }
            String str3 = f6000g;
            JL_Log.i(str3, str3, "exit");
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            try {
                inputStream.close();
                throw th;
            } catch (IOException e10) {
                e10.printStackTrace();
                throw th;
            }
        }
    }

    public synchronized void stopThread() {
        this.f = false;
    }

    public ReceiveSppDataThread(BluetoothDevice bluetoothDevice, UUID uuid, BluetoothSocket bluetoothSocket, int i3, OnRecvSppDataListener onRecvSppDataListener) {
        super(CommonUtil.formatString("%s-%s-%s", f6000g, bluetoothDevice, uuid));
        this.f6001a = bluetoothDevice;
        this.f6002b = uuid;
        this.f6003c = bluetoothSocket;
        this.f6004d = i3;
        this.f6005e = onRecvSppDataListener;
    }
}
