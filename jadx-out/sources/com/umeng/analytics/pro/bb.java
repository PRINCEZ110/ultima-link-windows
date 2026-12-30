package com.umeng.analytics.pro;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7071a = "OpenId";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f7072b = false;

    public static void a(boolean z4) {
        Log.d(f7071a, "setDebug:" + z4);
        f7072b = z4;
    }

    public static void b(String str, Object... objArr) {
        if (f7072b) {
            Log.i(f7071a, e(str, objArr));
        }
    }

    public static void c(String str, Object... objArr) {
        if (f7072b) {
            Log.w(f7071a, e(str, objArr));
        }
    }

    public static void d(String str, Object... objArr) {
        if (f7072b) {
            Log.e(f7071a, e(str, objArr));
        }
    }

    private static String e(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "-";
        }
        sb.append("[" + str + "] ");
        if (objArr != null) {
            int length = objArr.length;
            int i3 = 0;
            while (true) {
                int i6 = i3 + 1;
                if (i6 >= objArr.length) {
                    break;
                }
                sb.append(a(objArr[i3], objArr[i6]));
                if (i6 < length - 1) {
                    sb.append(",");
                }
                i3 += 2;
            }
            if (i3 == objArr.length - 1) {
                sb.append(objArr[i3]);
            }
        }
        return sb.toString();
    }

    public static void a(String str, Object... objArr) {
        if (f7072b) {
            Log.d(f7071a, e(str, objArr));
        }
    }

    private static String a(Object obj, Object obj2) {
        if (obj == null) {
            obj = "";
        }
        if (obj2 == null) {
            obj2 = "";
        }
        return String.format("%s:%s", obj, obj2);
    }
}
