package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.ay;
import com.umeng.analytics.pro.l;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AnalyticsConfig {
    public static boolean CATCH_EXCEPTION = false;
    public static boolean CHANGE_CATCH_EXCEPTION_NOTALLOW = true;
    public static boolean CLEAR_EKV_BL = false;
    public static boolean CLEAR_EKV_WL = false;
    public static final String DEBUG_KEY = "debugkey";
    public static final String DEBUG_MODE_PERIOD = "sendaging";
    public static String GPU_RENDERER = "";
    public static String GPU_VENDER = "";
    public static final String RTD_PERIOD = "period";
    public static final String RTD_START_TIME = "startTime";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static double[] f6881a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f6882b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f6883c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f6884d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f6885e = 0;
    public static boolean enable = true;
    public static long kContinueSessionMillis = 30000;
    public static String mWrapperType;
    public static String mWrapperVersion;
    public static final String RTD_SP_FILE = ay.b().b(ay.A);
    private static Object f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f6886g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f6887h = "";

    public static void a(String str) {
        f6883c = str;
    }

    public static String getAppkey(Context context) {
        return UMUtils.getAppkey(context);
    }

    public static String getChannel(Context context) {
        return UMUtils.getChannel(context);
    }

    public static String getGameSdkVersion(Context context) {
        try {
            Class<?> cls = Class.forName("com.umeng.analytics.game.GameSdkVersion");
            return (String) cls.getDeclaredField("SDK_VERSION").get(cls);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static double[] getLocation() {
        return f6881a;
    }

    public static String getRealTimeDebugKey() {
        String str;
        synchronized (f) {
            str = f6887h;
        }
        return str;
    }

    public static String getSecretKey(Context context) {
        if (TextUtils.isEmpty(f6884d)) {
            f6884d = com.umeng.common.b.a(context).c();
        }
        return f6884d;
    }

    public static int getVerticalType(Context context) {
        if (f6885e == 0) {
            f6885e = com.umeng.common.b.a(context).d();
        }
        return f6885e;
    }

    public static boolean isRealTimeDebugMode() {
        boolean z4;
        synchronized (f) {
            z4 = f6886g;
        }
        return z4;
    }

    public static void turnOffRealTimeDebug() {
        synchronized (f) {
            f6886g = false;
            f6887h = "";
        }
    }

    public static void turnOnRealTimeDebug(Map<String, String> map) {
        synchronized (f) {
            try {
                f6886g = true;
                if (map != null && map.containsKey(DEBUG_KEY)) {
                    f6887h = map.get(DEBUG_KEY);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            UMLog.aq(l.A, 0, "\\|");
        } else {
            f6884d = str;
            com.umeng.common.b.a(context).a(f6884d);
        }
    }

    public static void a(Context context, int i3) {
        f6885e = i3;
        com.umeng.common.b.a(context).a(f6885e);
    }
}
