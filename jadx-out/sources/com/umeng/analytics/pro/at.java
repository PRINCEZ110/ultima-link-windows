package com.umeng.analytics.pro;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f7017a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f7018b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f7019c = "hw_sc.build.platform.version";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f7020d = "ro.build.version.emui";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f7021e = "ro.build.version.magic";
    private static final String f = "ro.miui.ui.version.name";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f7022g = "ro.build.version.opporom";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f7023h = "ro.vivo.os.name";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f7024i = "ro.vivo.os.version";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f7025j = "ro.build.version.oplusrom";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f7026k = "ro.rom.version";

    private static boolean a() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return !TextUtils.isEmpty((String) cls.getMethod("getOsBrand", null).invoke(cls, null));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(f7017a)) {
            e(str);
        }
        return f7018b;
    }

    public static String c(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll(" ", "").toUpperCase();
    }

    private static String d(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (r5.equals("XIAOMI") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c4, code lost:
    
        if (r5.equals("REALME") != false) goto L46;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void e(java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.analytics.pro.at.e(java.lang.String):void");
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(f7017a)) {
            e(str);
        }
        return f7017a;
    }
}
