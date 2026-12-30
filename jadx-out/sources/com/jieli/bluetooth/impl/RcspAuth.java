package com.jieli.bluetooth.impl;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Keep;
import androidx.appcompat.app.x;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.interfaces.JieLiLibLoader;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class RcspAuth {
    public static int AUTH_RETRY_COUNT = 2;
    private static final long DEFAULT_AUTH_TIMEOUT = 3000;
    private static long DELAY_AUTH_WAITING_TIME = 3000;
    public static final int ERR_AUTH_DATA_CHECK = 40980;
    public static final int ERR_AUTH_DATA_SEND = 40979;
    public static final int ERR_AUTH_DEVICE_TIMEOUT = 40977;
    public static final int ERR_AUTH_USER_STOP = 40978;
    public static final int ERR_NONE = 0;
    private static final long MIN_AUTH_INTERVAL = 500;
    private static final int MSG_AUTH_DEVICE_TIMEOUT = 18;
    private static final int MSG_SEND_AUTH_DATA_TIMEOUT = 17;
    private static final long OP_DELAY = 50;
    private static final String TAG = "RcspAuth";
    private static volatile boolean mIsLibLoaded = false;
    public static final JieLiLibLoader sLocalLibLoader = new x(17);
    private boolean isLibInit;
    private final Map<String, AuthTask> mAuthTaskMap = Collections.synchronizedMap(new HashMap());
    private final Handler mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth.impl.RcspAuth.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 17) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) message.obj;
                AuthTask authTask = (AuthTask) RcspAuth.this.mAuthTaskMap.get(bluetoothDevice.getAddress());
                if (authTask == null) {
                    return false;
                }
                if (authTask.getRetryNum() < RcspAuth.AUTH_RETRY_COUNT) {
                    authTask.setRetryNum(authTask.getRetryNum() + 1);
                    RcspAuth.this.mRcspAuthOp.sendAuthDataToDevice(authTask.getDevice(), authTask.getRandomData());
                    RcspAuth.this.mHandler.removeMessages(18);
                    RcspAuth.this.mHandler.sendMessageDelayed(RcspAuth.this.mHandler.obtainMessage(17, bluetoothDevice), RcspAuth.DELAY_AUTH_WAITING_TIME);
                } else {
                    RcspAuth.this.onAuthFailed(bluetoothDevice, 40977);
                }
            } else if (i3 == 18) {
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) message.obj;
                AuthTask authTask2 = (AuthTask) RcspAuth.this.mAuthTaskMap.get(bluetoothDevice2.getAddress());
                if (authTask2 != null && !authTask2.isAuthDevice()) {
                    RcspAuth.this.onAuthFailed(bluetoothDevice2, 40977);
                }
            }
            return true;
        }
    });
    private final OnRcspAuthListener mListener;
    private final IRcspAuthOp mRcspAuthOp;

    public static class AuthTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BluetoothDevice f5212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5214c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f5215d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5216e;

        public AuthTask() {
        }

        public BluetoothDevice getDevice() {
            return this.f5212a;
        }

        public byte[] getRandomData() {
            return this.f5215d;
        }

        public int getRetryNum() {
            return this.f5216e;
        }

        public boolean isAuthDevice() {
            return this.f5214c;
        }

        public boolean isAuthProgressResult() {
            return this.f5213b;
        }

        public void setAuthDevice(boolean z4) {
            this.f5214c = z4;
        }

        public void setAuthProgressResult(boolean z4) {
            this.f5213b = z4;
        }

        public AuthTask setDevice(BluetoothDevice bluetoothDevice) {
            this.f5212a = bluetoothDevice;
            return this;
        }

        public AuthTask setRandomData(byte[] bArr) {
            this.f5215d = bArr;
            return this;
        }

        public void setRetryNum(int i3) {
            this.f5216e = i3;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("AuthTask{device=");
            sb.append(this.f5212a);
            sb.append(", isAuthProgressResult=");
            sb.append(this.f5213b);
            sb.append(", isAuthDevice=");
            sb.append(this.f5214c);
            sb.append(", randomData=");
            sb.append(CHexConver.byte2HexStr(this.f5215d));
            sb.append(", retryNum=");
            return n.k(sb, this.f5216e, '}');
        }
    }

    public interface IRcspAuthOp {
        boolean sendAuthDataToDevice(BluetoothDevice bluetoothDevice, byte[] bArr);
    }

    public interface OnRcspAuthListener {
        void onAuthFailed(BluetoothDevice bluetoothDevice, int i3, String str);

        void onAuthSuccess(BluetoothDevice bluetoothDevice);

        void onInitResult(boolean z4);
    }

    public RcspAuth(IRcspAuthOp iRcspAuthOp, OnRcspAuthListener onRcspAuthListener) {
        if (iRcspAuthOp == null) {
            throw new IllegalArgumentException("IRcspAuthOp can not be null.");
        }
        this.mRcspAuthOp = iRcspAuthOp;
        this.mListener = onRcspAuthListener;
        loadLibrariesOnce(null);
        boolean zNativeInit = nativeInit();
        this.isLibInit = zNativeInit;
        onInitResult(zNativeInit);
    }

    private String getErrorMsg(int i3) {
        switch (i3) {
            case 40977:
                return "Auth device timeout.";
            case 40978:
                return "User stop auth device.";
            case 40979:
                return "Failed to send data.";
            case 40980:
                return "Check auth data error.";
            default:
                return "";
        }
    }

    private byte[] getResetAuthFlagCmdData() {
        return CHexConver.hexStr2Bytes("FEDCBAC00600020001EF");
    }

    private boolean isValidAuthData(byte[] bArr) {
        byte b3;
        return (bArr == null || bArr.length == 0 || ((bArr.length != 5 || bArr[0] != 2) && (bArr.length != 17 || ((b3 = bArr[0]) != 0 && b3 != 1)))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInitResult$0(boolean z4) {
        this.mListener.onInitResult(z4);
    }

    public static void loadLibrariesOnce(JieLiLibLoader jieLiLibLoader) {
        synchronized (RcspAuth.class) {
            try {
                if (!mIsLibLoaded) {
                    if (jieLiLibLoader == null) {
                        jieLiLibLoader = sLocalLibLoader;
                    }
                    jieLiLibLoader.loadLibrary(BluetoothConstant.JL_BLUETOOTH);
                    mIsLibLoaded = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAuthFailed(BluetoothDevice bluetoothDevice, int i3) {
        onAuthFailed(bluetoothDevice, i3, getErrorMsg(i3));
    }

    private void onAuthSuccess(BluetoothDevice bluetoothDevice) {
        JL_Log.d(TAG, "onAuthSuccess", CommonUtil.formatString("device : %s, auth ok.", bluetoothDevice));
        if (bluetoothDevice != null) {
            this.mAuthTaskMap.remove(bluetoothDevice.getAddress());
        }
        OnRcspAuthListener onRcspAuthListener = this.mListener;
        if (onRcspAuthListener != null) {
            onRcspAuthListener.onAuthSuccess(bluetoothDevice);
        }
    }

    private void onInitResult(boolean z4) {
        if (this.mListener != null) {
            this.mHandler.postDelayed(new com.bluetrum.fota.c(this, 1, z4), OP_DELAY);
        }
    }

    public static boolean setAuthTimeout(long j2) {
        if (j2 < 500) {
            JL_Log.d(TAG, "setAuthTimeout", CommonUtil.formatString("The set time[%d] cannot be less than the minimum time[%d].", Long.valueOf(j2), 500L));
            return false;
        }
        DELAY_AUTH_WAITING_TIME = j2;
        return true;
    }

    public void destroy() {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mAuthTaskMap.clear();
        this.isLibInit = false;
        mIsLibLoaded = false;
    }

    public byte[] getAuthData(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return getEncryptedAuthData(bArr);
    }

    public byte[] getAuthOkData() {
        return new byte[]{2, 112, 97, 115, 115};
    }

    public native byte[] getEncryptedAuthData(byte[] bArr);

    public native byte[] getRandomAuthData();

    public byte[] getRandomData() {
        return getRandomAuthData();
    }

    public void handleAuthData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        AuthTask authTask;
        if (bluetoothDevice == null || !this.isLibInit || !isValidAuthData(bArr) || (authTask = this.mAuthTaskMap.get(bluetoothDevice.getAddress())) == null || authTask.isAuthDevice()) {
            return;
        }
        String str = TAG;
        JL_Log.d(str, "handleAuthData", CommonUtil.formatString("device : %s, data : %s", bluetoothDevice, CHexConver.byte2HexStr(bArr)));
        int i3 = 40979;
        if (authTask.isAuthProgressResult()) {
            if (bArr.length == 17 && bArr[0] == 0) {
                byte[] authData = getAuthData(bArr);
                i3 = this.mRcspAuthOp.sendAuthDataToDevice(bluetoothDevice, authData) ? 0 : 40979;
                StringBuilder sbP = n.p(i3, "send ret : ", ", devAuthData : ");
                sbP.append(CHexConver.byte2HexStr(authData));
                JL_Log.i(str, "handleAuthData", sbP.toString());
            } else {
                byte[] authOkData = getAuthOkData();
                if (bArr.length < authOkData.length) {
                    return;
                }
                int length = authOkData.length;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, 0, bArr2, 0, length);
                if (!Arrays.equals(bArr2, authOkData)) {
                    return;
                }
                authTask.setAuthDevice(true);
                onAuthSuccess(bluetoothDevice);
                i3 = 0;
            }
        } else {
            if (bArr.length != 17 || bArr[0] != 1) {
                return;
            }
            byte[] authData2 = getAuthData(authTask.getRandomData());
            if (authData2 == null || !Arrays.equals(authData2, bArr)) {
                JL_Log.w(str, "handleAuthData", "Data not match. authData : " + CHexConver.byte2HexStr(authData2));
                i3 = 40980;
            } else if (this.mRcspAuthOp.sendAuthDataToDevice(bluetoothDevice, getAuthOkData())) {
                i3 = 0;
            }
        }
        authTask.setAuthProgressResult(i3 == 0);
        if (i3 != 0) {
            authTask.setAuthDevice(false);
            onAuthFailed(bluetoothDevice, i3);
            return;
        }
        this.mHandler.removeMessages(17);
        this.mHandler.removeMessages(18);
        if (authTask.isAuthDevice()) {
            return;
        }
        Handler handler = this.mHandler;
        handler.sendMessageDelayed(handler.obtainMessage(18, bluetoothDevice), DELAY_AUTH_WAITING_TIME);
    }

    public native boolean nativeInit();

    public int setDeviceConnectionLinkKey(byte[] bArr) {
        return setLinkKey(bArr);
    }

    public native int setLinkKey(byte[] bArr);

    public synchronized boolean startAuth(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null) {
            try {
                if (this.isLibInit) {
                    if (this.mAuthTaskMap.containsKey(bluetoothDevice.getAddress())) {
                        AuthTask authTask = this.mAuthTaskMap.get(bluetoothDevice.getAddress());
                        if (authTask == null || (!authTask.isAuthDevice() && !this.mHandler.hasMessages(18))) {
                            this.mAuthTaskMap.remove(bluetoothDevice.getAddress());
                        }
                        JL_Log.i(TAG, "startAuth", "The device has been certified or certification of device is in progress.");
                        return true;
                    }
                    JL_Log.d(TAG, "startAuth", "device : " + bluetoothDevice);
                    AuthTask randomData = new AuthTask().setDevice(bluetoothDevice).setRandomData(getRandomData());
                    this.mAuthTaskMap.put(bluetoothDevice.getAddress(), randomData);
                    boolean zSendAuthDataToDevice = this.mRcspAuthOp.sendAuthDataToDevice(bluetoothDevice, getResetAuthFlagCmdData());
                    if (zSendAuthDataToDevice) {
                        this.mHandler.removeMessages(17);
                        Handler handler = this.mHandler;
                        handler.sendMessageDelayed(handler.obtainMessage(17, bluetoothDevice), DELAY_AUTH_WAITING_TIME);
                        SystemClock.sleep(OP_DELAY);
                        zSendAuthDataToDevice = this.mRcspAuthOp.sendAuthDataToDevice(bluetoothDevice, randomData.getRandomData());
                    }
                    if (zSendAuthDataToDevice) {
                        return zSendAuthDataToDevice;
                    }
                    onAuthFailed(bluetoothDevice, 40979, "Failed to send data.");
                    return zSendAuthDataToDevice;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }

    public void stopAuth(BluetoothDevice bluetoothDevice) {
        stopAuth(bluetoothDevice, true);
    }

    private void onAuthFailed(BluetoothDevice bluetoothDevice, int i3, String str) {
        JL_Log.w(TAG, "onAuthFailed", CommonUtil.formatString("device : %s, code = %d, message = %s.", bluetoothDevice, Integer.valueOf(i3), str));
        this.mHandler.removeMessages(17);
        this.mHandler.removeMessages(18);
        if (bluetoothDevice != null) {
            this.mAuthTaskMap.remove(bluetoothDevice.getAddress());
        }
        OnRcspAuthListener onRcspAuthListener = this.mListener;
        if (onRcspAuthListener != null) {
            onRcspAuthListener.onAuthFailed(bluetoothDevice, i3, str);
        }
    }

    public void stopAuth(BluetoothDevice bluetoothDevice, boolean z4) {
        if (bluetoothDevice == null || !this.isLibInit) {
            return;
        }
        AuthTask authTaskRemove = this.mAuthTaskMap.remove(bluetoothDevice.getAddress());
        if (z4) {
            if (authTaskRemove != null) {
                onAuthFailed(bluetoothDevice, 40978);
            }
            this.mHandler.removeMessages(17);
            this.mHandler.removeMessages(18);
        }
    }
}
