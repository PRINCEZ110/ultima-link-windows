package com.jieli.bluetooth.utils;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import c0.e;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class CommonUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f6011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Handler f6012b;

    public static void a() {
        Handler handler = f6012b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            f6012b = null;
        }
        if (f6011a != null) {
            f6011a = null;
            System.gc();
        }
    }

    public static <T> void callbackErrorEvent(String str, String str2, OnRcspActionCallback<T> onRcspActionCallback, BluetoothDevice bluetoothDevice, BaseError baseError) {
        if (bluetoothDevice == null || baseError == null) {
            return;
        }
        JL_Log.e(str, str2, formatString("device(%s) ---> %s.", bluetoothDevice, baseError));
        if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, baseError);
        }
    }

    public static void checkAllNotNull(Object... objArr) {
        for (Object obj : objArr) {
            obj.getClass();
        }
    }

    public static boolean checkHasConnectPermission(Context context) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return checkHasPermission(context, "android.permission.BLUETOOTH_CONNECT");
        }
        return true;
    }

    public static boolean checkHasPermission(Context context, String str) {
        return context != null && e.a(context, str) == 0;
    }

    public static boolean checkHasScanPermission(Context context) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return checkHasPermission(context, "android.permission.BLUETOOTH_SCAN");
        }
        return true;
    }

    public static <T> T checkNotNull(T t6) {
        t6.getClass();
        return t6;
    }

    public static byte[] convertDataModel(IDataOp iDataOp) {
        return iDataOp == null ? new byte[0] : iDataOp.toData();
    }

    public static String formatInt(int i3) {
        return formatString("%d(0x%X)", Integer.valueOf(i3), Integer.valueOf(i3));
    }

    public static String formatString(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    public static long getCurrentTime() {
        return Calendar.getInstance().getTimeInMillis();
    }

    public static Context getMainContext() {
        return f6011a;
    }

    public static Handler getMainHandler() {
        return f6012b;
    }

    public static boolean hasType(int[] iArr, int i3) {
        if (iArr == null) {
            return false;
        }
        for (int i6 : iArr) {
            if (i6 == i3) {
                return true;
            }
        }
        return false;
    }

    public static boolean isHasLocationPermission() {
        return isHasLocationPermission(f6011a);
    }

    public static boolean isHasPermission(Context context, String str) {
        return context != null && e.a(context, str) == 0;
    }

    public static boolean isHasStoragePermission() {
        return isHasStoragePermission(f6011a);
    }

    public static void setMainContext(Context context) {
        f6011a = (Context) checkNotNull(context);
        CrashHandler.getInstance().init(f6011a);
        f6012b = new Handler(f6011a.getMainLooper());
    }

    public void finalize() throws Throwable {
        a();
        super.finalize();
    }

    public static <T> T checkNotNull(T t6, String str) {
        if (t6 != null) {
            return t6;
        }
        throw new NullPointerException(str);
    }

    public static boolean isHasLocationPermission(Context context) {
        return Build.VERSION.SDK_INT >= 31 || isHasPermission(context, "android.permission.ACCESS_COARSE_LOCATION") || isHasPermission(context, "android.permission.ACCESS_FINE_LOCATION");
    }

    public static boolean isHasStoragePermission(Context context) {
        return isHasPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") || isHasPermission(context, "android.permission.READ_EXTERNAL_STORAGE");
    }
}
