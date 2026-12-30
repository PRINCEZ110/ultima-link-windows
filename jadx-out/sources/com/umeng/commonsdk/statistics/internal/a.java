package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f8002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8004c;

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.internal.a$a, reason: collision with other inner class name */
    public static class C0011a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f8005a = new a();

        private C0011a() {
        }
    }

    public static a a(Context context) {
        if (f8002a == null && context != null) {
            f8002a = context.getApplicationContext();
        }
        return C0011a.f8005a;
    }

    private void f(String str) {
        try {
            this.f8003b = str.replaceAll("&=", " ").replaceAll("&&", " ").replaceAll("==", "/") + "/Android " + HelperUtils.getUmengMD5(UMUtils.getAppkey(f8002a));
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f8002a, th);
        }
    }

    private void g(String str) {
        try {
            String str2 = str.split("&&")[0];
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            String[] strArrSplit = str2.split("&=");
            StringBuilder sb = new StringBuilder();
            sb.append(bc.aW);
            for (String str3 : strArrSplit) {
                if (!TextUtils.isEmpty(str3)) {
                    String strSubstring = str3.substring(0, 2);
                    if (strSubstring.endsWith("=")) {
                        strSubstring = strSubstring.replace("=", "");
                    }
                    sb.append(strSubstring);
                }
            }
            this.f8004c = sb.toString();
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f8002a, th);
        }
    }

    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(bc.aO);
    }

    public boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(bc.aJ);
    }

    public boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(bc.aM);
    }

    public void e(String str) {
        String strSubstring = str.substring(0, str.indexOf(95));
        g(strSubstring);
        f(strSubstring);
    }

    private a() {
        this.f8003b = null;
        this.f8004c = null;
    }

    public String b() {
        return this.f8003b;
    }

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(bc.aB);
    }

    public String a() {
        return this.f8004c;
    }
}
