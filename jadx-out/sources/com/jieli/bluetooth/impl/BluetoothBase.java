package com.jieli.bluetooth.impl;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.tool.DeviceAddrManager;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;

/* JADX INFO: loaded from: classes.dex */
class BluetoothBase {
    protected static final int OPERATION_TIMEOUT = 6000;
    protected final String TAG;
    protected BluetoothOption mBluetoothOption;
    protected final Context mContext;
    protected final Handler mHandler;

    public BluetoothBase(Context context) {
        this(context, null);
    }

    public boolean checkBtEnvIsInvalid(String str, BluetoothDevice bluetoothDevice) {
        return checkBtEnvIsInvalid(str, true, bluetoothDevice);
    }

    public void destroy() {
        this.mHandler.removeCallbacksAndMessages(null);
        JL_Log.i(this.TAG, "destroy", "clazz : " + this);
    }

    public BluetoothOption getBluetoothOption() {
        return this.mBluetoothOption;
    }

    public Context getContext() {
        return this.mContext;
    }

    public BluetoothDevice getRemoteDevice(String str) {
        return BluetoothUtil.getRemoteDevice(str);
    }

    public boolean handleTaskMessage(Message message) {
        return true;
    }

    public boolean isBtConnectPermissionDenied() {
        return !CommonUtil.checkHasConnectPermission(getContext());
    }

    public boolean isBtScanPermissionDenied() {
        return !CommonUtil.checkHasScanPermission(getContext());
    }

    public String printDeviceInfo(BluetoothDevice bluetoothDevice, boolean z4) {
        return BluetoothUtil.printBtDeviceInfo(getContext(), bluetoothDevice, z4);
    }

    public void removeTimeTask(int i3) {
        this.mHandler.removeMessages(i3);
    }

    public boolean runInMainThread(Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return this.mHandler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public void setBluetoothOption(BluetoothOption bluetoothOption) {
        if (bluetoothOption == null) {
            bluetoothOption = BluetoothOption.createDefaultOption();
        }
        JL_Log.d(this.TAG, "setBluetoothOption", bluetoothOption.toString());
        this.mBluetoothOption = bluetoothOption;
    }

    public void startTimeoutTask(int i3, BluetoothDevice bluetoothDevice, long j2) {
        removeTimeTask(i3);
        if (bluetoothDevice == null) {
            this.mHandler.sendEmptyMessageDelayed(i3, j2);
        } else {
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(i3, bluetoothDevice), j2);
        }
    }

    public BluetoothBase(Context context, BluetoothOption bluetoothOption) {
        String simpleName = getClass().getSimpleName();
        this.TAG = simpleName;
        this.mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.bluetooth.impl.a
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f5217a.handleTaskMessage(message);
            }
        });
        this.mContext = (Context) CommonUtil.checkNotNull(context);
        if (CommonUtil.getMainContext() == null) {
            CommonUtil.setMainContext(context);
        }
        if (!DeviceAddrManager.isInit()) {
            DeviceAddrManager.init(context);
        }
        bluetoothOption = bluetoothOption == null ? BluetoothOption.createDefaultOption() : bluetoothOption;
        this.mBluetoothOption = bluetoothOption;
        JL_Log.d(simpleName, "init", "clazz : " + this + " " + bluetoothOption);
    }

    public boolean checkBtEnvIsInvalid(String str, boolean z4, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null) {
            return checkBtEnvIsInvalid(str, z4);
        }
        JL_Log.d(this.TAG, str, "Invalid device.");
        return true;
    }

    public String printDeviceInfo(BluetoothDevice bluetoothDevice) {
        return printDeviceInfo(bluetoothDevice, true);
    }

    public boolean checkBtEnvIsInvalid(String str) {
        return checkBtEnvIsInvalid(str, true);
    }

    public boolean checkBtEnvIsInvalid(String str, boolean z4) {
        if (isBtConnectPermissionDenied()) {
            JL_Log.w(this.TAG, str, "Missing Bluetooth Connect Permission.");
            return true;
        }
        if (!z4 || BluetoothUtil.isBluetoothEnable()) {
            return false;
        }
        JL_Log.w(this.TAG, str, "Bluetooth is off.");
        return true;
    }
}
