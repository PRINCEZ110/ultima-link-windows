package com.tencent.bugly.proguard;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f6843a = "CrashReport";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f6844b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f6845c = "CrashReportInfo";

    private static boolean a(int i3, String str, Object... objArr) {
        if (!f6844b) {
            return false;
        }
        if (str == null) {
            str = "null";
        } else if (objArr != null && objArr.length != 0) {
            str = String.format(Locale.US, str, objArr);
        }
        if (i3 == 0) {
            Log.i(f6843a, str);
            return true;
        }
        if (i3 == 1) {
            Log.d(f6843a, str);
            return true;
        }
        if (i3 == 2) {
            Log.w(f6843a, str);
            return true;
        }
        if (i3 == 3) {
            Log.e(f6843a, str);
            return true;
        }
        if (i3 != 5) {
            return false;
        }
        Log.i(f6845c, str);
        return true;
    }

    public static boolean b(String str, Object... objArr) {
        return a(5, str, objArr);
    }

    public static boolean c(String str, Object... objArr) {
        return a(1, str, objArr);
    }

    public static boolean d(String str, Object... objArr) {
        return a(2, str, objArr);
    }

    public static boolean e(String str, Object... objArr) {
        return a(3, str, objArr);
    }

    public static boolean b(Throwable th) {
        if (f6844b) {
            return a(3, a.a(th), new Object[0]);
        }
        return false;
    }

    public static boolean a(String str, Object... objArr) {
        return a(0, str, objArr);
    }

    public static boolean a(Throwable th) {
        if (f6844b) {
            return a(2, a.a(th), new Object[0]);
        }
        return false;
    }
}
