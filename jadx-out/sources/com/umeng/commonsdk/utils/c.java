package com.umeng.commonsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.ay;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8120b = "lastReqTime";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f8121c = 48;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f8122d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f8123e = 720;
    private static final String f = "iss";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f8124g = "sinr";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f8125h = "clean";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f8126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static int f8127j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f8119a = ay.b().b(ay.f7062z);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Object f8128k = new Object();

    static {
        f8126i = false;
        f8127j = f8123e;
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            String strImprintProperty = UMEnvelopeBuild.imprintProperty(appContext, f, "");
            if (TextUtils.isEmpty(strImprintProperty) || !SdkVersion.MINI_VERSION.equals(strImprintProperty)) {
                return;
            }
            synchronized (f8128k) {
                f8126i = true;
            }
            String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(appContext, f8124g, "");
            if (TextUtils.isEmpty(strImprintProperty)) {
                f8127j = 48;
                return;
            }
            try {
                f8127j = a(Integer.parseInt(strImprintProperty2));
            } catch (Throwable unused) {
                f8127j = 48;
            }
        }
    }

    private static int a(int i3) {
        if (i3 > f8123e) {
            return f8123e;
        }
        if (i3 < 1) {
            return 1;
        }
        return i3;
    }

    public static long b(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f8119a, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getLong(f8120b, 0L);
        }
        return 0L;
    }

    public static void c(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f8119a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean(f8125h, true).commit();
        }
    }

    public static void d(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f8119a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean(f8125h, false).commit();
        }
    }

    public static boolean e(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f8119a, 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(f8125h, false);
        }
        return false;
    }

    public static boolean a() {
        boolean z4;
        synchronized (f8128k) {
            z4 = f8126i;
        }
        return z4;
    }

    public static int a(Context context) {
        int i3;
        synchronized (f8128k) {
            i3 = f8127j;
        }
        return i3;
    }

    public static boolean a(long j2, long j5, int i3) {
        Date date = new Date(j5);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j2));
        calendar.add(10, i3);
        return date.after(calendar.getTime());
    }

    public static void a(Context context, long j2) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(f8119a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong(f8120b, j2).commit();
        }
    }
}
