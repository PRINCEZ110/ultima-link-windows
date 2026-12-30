package com.tencent.bugly.crashreport.biz;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.biz.a.RunnableC0001a;
import com.tencent.bugly.crashreport.biz.a.c;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.t;
import com.tencent.bugly.proguard.v;
import com.tencent.bugly.proguard.w;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f6385a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f6386b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f6387c = 10;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f6388d = 300000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f6389e = 30000;
    private static long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f6390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f6391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static long f6392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static long f6393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Application.ActivityLifecycleCallbacks f6394k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Class<?> f6395l;

    public static void a(final Context context, final BuglyStrategy buglyStrategy) {
        long appReportDelay;
        if (f6386b) {
            return;
        }
        f6389e = com.tencent.bugly.crashreport.common.strategy.a.a().c().f6442n;
        f6387c = com.tencent.bugly.crashreport.common.strategy.a.a().c().f6448t;
        f6385a = new a(context);
        f6386b = true;
        if (buglyStrategy != null) {
            f6395l = buglyStrategy.getUserInfoActivity();
            appReportDelay = buglyStrategy.getAppReportDelay();
        } else {
            appReportDelay = 0;
        }
        if (appReportDelay <= 0) {
            c(context, buglyStrategy);
        } else {
            v.a().a(new Runnable() { // from class: com.tencent.bugly.crashreport.biz.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    b.c(context, buglyStrategy);
                }
            }, appReportDelay);
        }
    }

    public static /* synthetic */ int g() {
        int i3 = f6390g;
        f6390g = i3 + 1;
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, BuglyStrategy buglyStrategy) {
        boolean zIsEnableUserInfo;
        boolean zRecordUserInfoOnceADay;
        if (buglyStrategy != null) {
            zRecordUserInfoOnceADay = buglyStrategy.recordUserInfoOnceADay();
            zIsEnableUserInfo = buglyStrategy.isEnableUserInfo();
        } else {
            zIsEnableUserInfo = true;
            zRecordUserInfoOnceADay = false;
        }
        if (zRecordUserInfoOnceADay) {
            com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(context);
            List<UserInfoBean> listA = f6385a.a(aVarA.f6405d);
            if (listA != null) {
                for (int i3 = 0; i3 < listA.size(); i3++) {
                    UserInfoBean userInfoBean = listA.get(i3);
                    if (userInfoBean.f6368n.equals(aVarA.f6409i) && userInfoBean.f6358b == 1) {
                        long jC = com.tencent.bugly.proguard.a.c();
                        if (jC <= 0) {
                            break;
                        }
                        if (userInfoBean.f6361e >= jC) {
                            if (userInfoBean.f <= 0) {
                                f6385a.b();
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            zIsEnableUserInfo = false;
        }
        com.tencent.bugly.crashreport.common.info.a aVarA2 = com.tencent.bugly.crashreport.common.info.a.a();
        if (aVarA2 != null) {
            boolean z4 = false;
            String className = null;
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                if (stackTraceElement.getMethodName().equals("onCreate")) {
                    className = stackTraceElement.getClassName();
                }
                if (stackTraceElement.getClassName().equals("android.app.Activity")) {
                    z4 = true;
                }
            }
            if (className == null) {
                className = "unknown";
            } else if (z4) {
                aVarA2.f6413n = true;
            } else {
                className = "background";
            }
            aVarA2.f6414o = className;
        }
        if (zIsEnableUserInfo) {
            Application application = context.getApplicationContext() instanceof Application ? (Application) context.getApplicationContext() : null;
            if (application != null) {
                try {
                    if (f6394k == null) {
                        f6394k = new Application.ActivityLifecycleCallbacks() { // from class: com.tencent.bugly.crashreport.biz.b.2
                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityCreated(Activity activity, Bundle bundle) {
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityDestroyed(Activity activity) {
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityPaused(Activity activity) {
                                String name = activity != null ? activity.getClass().getName() : "unknown";
                                if (b.f6395l == null || b.f6395l.getName().equals(name)) {
                                    w.c(">>> %s onPaused <<<", name);
                                    com.tencent.bugly.crashreport.common.info.a aVarA3 = com.tencent.bugly.crashreport.common.info.a.a();
                                    if (aVarA3 == null) {
                                        return;
                                    }
                                    aVarA3.f6413n = false;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    aVarA3.f6416q = jCurrentTimeMillis;
                                    aVarA3.f6417r = jCurrentTimeMillis - aVarA3.f6415p;
                                    long unused = b.f6391h = jCurrentTimeMillis;
                                    if (aVarA3.f6417r < 0) {
                                        aVarA3.f6417r = 0L;
                                    }
                                    if (activity != null) {
                                        aVarA3.f6414o = "background";
                                    } else {
                                        aVarA3.f6414o = "unknown";
                                    }
                                }
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityResumed(Activity activity) {
                                String name = activity != null ? activity.getClass().getName() : "unknown";
                                if (b.f6395l == null || b.f6395l.getName().equals(name)) {
                                    w.c(">>> %s onResumed <<<", name);
                                    com.tencent.bugly.crashreport.common.info.a aVarA3 = com.tencent.bugly.crashreport.common.info.a.a();
                                    if (aVarA3 == null) {
                                        return;
                                    }
                                    aVarA3.f6413n = true;
                                    aVarA3.f6414o = name;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    aVarA3.f6415p = jCurrentTimeMillis;
                                    aVarA3.f6418s = jCurrentTimeMillis - b.f6392i;
                                    long j2 = aVarA3.f6415p - b.f6391h;
                                    if (j2 > (b.f > 0 ? b.f : b.f6389e)) {
                                        aVarA3.c();
                                        b.g();
                                        w.a("[session] launch app one times (app in background %d seconds and over %d seconds)", Long.valueOf(j2 / 1000), Long.valueOf(b.f6389e / 1000));
                                        if (b.f6390g % b.f6387c == 0) {
                                            b.f6385a.a(4, true, 0L);
                                            return;
                                        }
                                        b.f6385a.a(4, false, 0L);
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        if (jCurrentTimeMillis2 - b.f6393j > b.f6388d) {
                                            long unused = b.f6393j = jCurrentTimeMillis2;
                                            w.a("add a timer to upload hot start user info", new Object[0]);
                                            v.a().a(b.f6385a.new RunnableC0001a(null, true), b.f6388d);
                                        }
                                    }
                                }
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityStarted(Activity activity) {
                            }

                            @Override // android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityStopped(Activity activity) {
                            }
                        };
                    }
                    application.registerActivityLifecycleCallbacks(f6394k);
                } catch (Exception unused) {
                }
            }
        }
        f6392i = System.currentTimeMillis();
        f6385a.a(1, true, 0L);
        t.a().a(1001, System.currentTimeMillis());
        w.a("[session] launch app, new start", new Object[0]);
        f6385a.a();
        v.a().a(f6385a.new c(21600000L), 21600000L);
    }

    public static void a(long j2) {
        if (j2 < 0) {
            j2 = com.tencent.bugly.crashreport.common.strategy.a.a().c().f6442n;
        }
        f = j2;
    }

    public static void a(StrategyBean strategyBean) {
        if (strategyBean == null) {
            return;
        }
        long j2 = strategyBean.f6442n;
        if (j2 > 0) {
            f6389e = j2;
        }
        int i3 = strategyBean.f6448t;
        if (i3 > 0) {
            f6387c = i3;
        }
        long j5 = strategyBean.f6449u;
        if (j5 > 0) {
            f6388d = j5;
        }
    }

    public static void a() {
        a aVar = f6385a;
        if (aVar != null) {
            aVar.a(2, false, 0L);
        }
    }

    public static void a(Context context) {
        if (!f6386b || context == null) {
            return;
        }
        Application application = context.getApplicationContext() instanceof Application ? (Application) context.getApplicationContext() : null;
        if (application != null) {
            try {
                Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = f6394k;
                if (activityLifecycleCallbacks != null) {
                    application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
                }
            } catch (Exception unused) {
            }
        }
        f6386b = false;
    }
}
