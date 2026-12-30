package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.proguard.m;
import com.tencent.bugly.proguard.n;
import com.tencent.bugly.proguard.o;
import com.tencent.bugly.proguard.t;
import com.tencent.bugly.proguard.w;
import com.tencent.bugly.proguard.x;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f6350a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f6351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static List<a> f6352c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static o f6353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static m f6354e;
    private static boolean f;

    private static boolean a(com.tencent.bugly.crashreport.common.info.a aVar) {
        List<String> list = aVar.m;
        return list != null && list.contains("bugly");
    }

    public static synchronized void a(Context context) {
        a(context, null);
    }

    public static synchronized void a(Context context, BuglyStrategy buglyStrategy) {
        if (f) {
            w.d("[init] initial Multi-times, ignore this.", new Object[0]);
            return;
        }
        if (context == null) {
            Log.w(w.f6843a, "[init] context of init() is null, check it.");
            return;
        }
        com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(context);
        if (a(aVarA)) {
            f6350a = false;
            return;
        }
        String strE = aVarA.e();
        if (strE == null) {
            Log.e(w.f6843a, "[init] meta data of BUGLY_APPID in AndroidManifest.xml should be set.");
        } else {
            a(context, strE, aVarA.f6419t, buglyStrategy);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01d2 A[Catch: all -> 0x01de, TRY_LEAVE, TryCatch #1 {all -> 0x01de, blocks: (B:76:0x01c0, B:78:0x01d2), top: B:91:0x01c0, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01e8 A[SYNTHETIC] */
    public static synchronized void a(Context context, String str, boolean z4, BuglyStrategy buglyStrategy) {
        int i3;
        byte[] bArr;
        if (f) {
            w.d("[init] initial Multi-times, ignore this.", new Object[0]);
            return;
        }
        if (context == null) {
            Log.w(w.f6843a, "[init] context of init() is null, check it.");
            return;
        }
        if (str == null) {
            Log.e(w.f6843a, "init arg 'crashReportAppID' should not be null!");
            return;
        }
        f = true;
        if (z4) {
            f6351b = true;
            w.f6844b = true;
            w.d("Bugly debug模式开启，请在发布时把isDebug关闭。 -- Running in debug model for 'isDebug' is enabled. Please disable it when you release.", new Object[0]);
            w.e("--------------------------------------------------------------------------------------------", new Object[0]);
            w.d("Bugly debug模式将有以下行为特性 -- The following list shows the behaviour of debug model: ", new Object[0]);
            w.d("[1] 输出详细的Bugly SDK的Log -- More detailed log of Bugly SDK will be output to logcat;", new Object[0]);
            w.d("[2] 每一条Crash都会被立即上报 -- Every crash caught by Bugly will be uploaded immediately.", new Object[0]);
            w.d("[3] 自定义日志将会在Logcat中输出 -- Custom log will be output to logcat.", new Object[0]);
            w.e("--------------------------------------------------------------------------------------------", new Object[0]);
            w.b("[init] bugly in debug mode.", new Object[0]);
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        x.a(context);
        com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(context);
        f6353d = o.a(context, f6352c);
        t.a(context);
        com.tencent.bugly.crashreport.common.strategy.a.a(context, f6352c);
        f6354e = m.a(context);
        if (a(aVarA)) {
            f6350a = false;
            return;
        }
        aVarA.getClass();
        w.a(" crash report start init!", new Object[0]);
        w.b("[init] bugly start init...", new Object[0]);
        aVarA.a(str);
        w.a("[param] setted APPID:%s", str);
        if (buglyStrategy != null) {
            String appVersion = buglyStrategy.getAppVersion();
            if (!TextUtils.isEmpty(appVersion)) {
                if (appVersion.length() > 100) {
                    String strSubstring = appVersion.substring(0, 100);
                    w.d("appVersion %s length is over limit %d substring to %s", appVersion, 100, strSubstring);
                    appVersion = strSubstring;
                }
                aVarA.f6409i = appVersion;
                w.a("setted APPVERSION:%s", buglyStrategy.getAppVersion());
            }
            try {
                if (buglyStrategy.isReplaceOldChannel()) {
                    String appChannel = buglyStrategy.getAppChannel();
                    if (!TextUtils.isEmpty(appChannel)) {
                        if (appChannel.length() > 100) {
                            String strSubstring2 = appChannel.substring(0, 100);
                            w.d("appChannel %s length is over limit %d substring to %s", appChannel, 100, strSubstring2);
                            appChannel = strSubstring2;
                        }
                        f6353d.a(556, "app_channel", appChannel.getBytes(), (n) null, false);
                        aVarA.f6410j = appChannel;
                    }
                } else {
                    Map<String, byte[]> mapA = f6353d.a(556, (n) null, true);
                    if (mapA != null && (bArr = mapA.get("app_channel")) != null) {
                        aVarA.f6410j = new String(bArr);
                    }
                }
                w.a("setted APPCHANNEL:%s", aVarA.f6410j);
            } catch (Exception e7) {
                if (f6351b) {
                    e7.printStackTrace();
                }
            }
            String appPackageName = buglyStrategy.getAppPackageName();
            if (!TextUtils.isEmpty(appPackageName)) {
                if (appPackageName.length() > 100) {
                    String strSubstring3 = appPackageName.substring(0, 100);
                    w.d("appPackageName %s length is over limit %d substring to %s", appPackageName, 100, strSubstring3);
                    appPackageName = strSubstring3;
                }
                aVarA.f6404c = appPackageName;
                w.a("setted PACKAGENAME:%s", buglyStrategy.getAppPackageName());
            }
            String deviceID = buglyStrategy.getDeviceID();
            if (deviceID != null) {
                if (deviceID.length() > 100) {
                    String strSubstring4 = deviceID.substring(0, 100);
                    w.d("deviceId %s length is over limit %d substring to %s", deviceID, 100, strSubstring4);
                    deviceID = strSubstring4;
                }
                aVarA.c(deviceID);
                w.a("setted deviceId :%s", deviceID);
            }
            x.f6846a = buglyStrategy.isBuglyLogUpload();
            com.tencent.bugly.crashreport.biz.b.a(context, buglyStrategy);
            f6354e.b();
            for (i3 = 0; i3 < f6352c.size(); i3++) {
                try {
                    if (f6354e.a(f6352c.get(i3).id)) {
                        f6352c.get(i3).init(context, z4, buglyStrategy);
                    }
                } catch (Throwable th) {
                    if (!w.a(th)) {
                        th.printStackTrace();
                    }
                }
            }
            w.a("crash report inited!", new Object[0]);
            w.b("[init] bugly init finished.", new Object[0]);
            return;
        }
        com.tencent.bugly.crashreport.biz.b.a(context, buglyStrategy);
        f6354e.b();
        while (i3 < f6352c.size()) {
            if (f6354e.a(f6352c.get(i3).id)) {
                f6352c.get(i3).init(context, z4, buglyStrategy);
            }
        }
        w.a("crash report inited!", new Object[0]);
        w.b("[init] bugly init finished.", new Object[0]);
        return;
        throw th;
    }

    public static void a(a aVar) {
        if (f6352c.contains(aVar)) {
            return;
        }
        f6352c.add(aVar);
    }
}
