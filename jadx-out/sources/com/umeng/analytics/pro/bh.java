package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7154a = "resolve.umeng.com";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7155b = 15000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static bl f7156c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile int f7157d = -1;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final bh f7158a = new bh();

        private a() {
        }
    }

    public static bh a() {
        return a.f7158a;
    }

    private String c() {
        if (f7156c == null) {
            f7156c = bl.b();
        }
        bj bjVar = new bj("https://resolve.umeng.com/resolve", bj.a.GET, null, f7156c);
        UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 发送domain下发请求。");
        return bjVar.a(f7155b, "");
    }

    public synchronized boolean b() {
        try {
            if (f7157d < 0) {
                String strImprintProperty = UMEnvelopeBuild.imprintProperty(UMGlobalContext.getAppContext(), "cj_domain", "0");
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> cj_domain读取值：" + strImprintProperty);
                if (SdkVersion.MINI_VERSION.equalsIgnoreCase(strImprintProperty)) {
                    f7157d = 1;
                } else {
                    f7157d = 0;
                }
            }
            return f7157d <= 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    private bh() {
    }

    public synchronized String a(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        c();
        String strC = bl.b().c();
        if (!TextUtils.isEmpty(strC)) {
            str2 = "https://" + strC + "/" + str;
        }
        return str2;
    }

    private static String c(String str) {
        try {
            return new URL(str).getHost();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return "https://" + str + "/" + str2;
        }
        return "";
    }

    public static String b(String str) {
        try {
            String strC = c(str);
            return str.substring(str.indexOf(strC) + strC.length() + 1);
        } catch (Throwable unused) {
            return "";
        }
    }
}
