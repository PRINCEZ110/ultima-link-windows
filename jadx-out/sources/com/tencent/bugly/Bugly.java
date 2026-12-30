package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.proguard.n;
import com.tencent.bugly.proguard.o;
import com.tencent.bugly.proguard.w;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Bugly {
    public static final String SDK_IS_DEV = "false";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f6328a = false;
    public static Context applicationContext = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String[] f6329b = {"BuglyCrashModule", "BuglyRqdModule", "BuglyBetaModule"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String[] f6330c = {"BuglyRqdModule", "BuglyCrashModule", "BuglyBetaModule"};
    public static boolean enable = true;
    public static Boolean isDev;

    public static synchronized String getAppChannel() {
        byte[] bArr;
        com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a();
        if (aVarA == null) {
            return null;
        }
        if (TextUtils.isEmpty(aVarA.f6410j)) {
            o oVarA = o.a();
            if (oVarA == null) {
                return aVarA.f6410j;
            }
            Map<String, byte[]> mapA = oVarA.a(556, (n) null, true);
            if (mapA != null && (bArr = mapA.get("app_channel")) != null) {
                return new String(bArr);
            }
        }
        return aVarA.f6410j;
    }

    public static void init(Context context, String str, boolean z4) {
        init(context, str, z4, null);
    }

    public static boolean isDev() {
        if (isDev == null) {
            isDev = Boolean.valueOf(Boolean.parseBoolean(SDK_IS_DEV.replace("@", "")));
        }
        return isDev.booleanValue();
    }

    public static synchronized void init(Context context, String str, boolean z4, BuglyStrategy buglyStrategy) {
        Context applicationContext2;
        if (f6328a) {
            return;
        }
        f6328a = true;
        if (context != null && (applicationContext2 = context.getApplicationContext()) != null) {
            context = applicationContext2;
        }
        applicationContext = context;
        if (context == null) {
            Log.e(w.f6843a, "init arg 'context' should not be null!");
            return;
        }
        if (isDev()) {
            f6329b = f6330c;
        }
        for (String str2 : f6329b) {
            try {
                if (str2.equals("BuglyCrashModule")) {
                    b.a(CrashModule.getInstance());
                } else if (!str2.equals("BuglyBetaModule") && !str2.equals("BuglyRqdModule")) {
                    str2.equals("BuglyFeedbackModule");
                }
            } catch (Throwable th) {
                w.b(th);
            }
        }
        b.f6350a = enable;
        b.a(applicationContext, str, z4, buglyStrategy);
    }
}
