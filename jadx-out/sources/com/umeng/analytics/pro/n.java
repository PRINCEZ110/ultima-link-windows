package com.umeng.analytics.pro;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f7462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f7471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f7472c;
    com.umeng.analytics.vshelper.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Application.ActivityLifecycleCallbacks f7473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<String, Long> f7474h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f7475l;
    private int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f7476n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static JSONArray f7465i = new JSONArray();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Object f7466j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Application f7467k = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static String f7463d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static int f7464e = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f7468o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Object f7469p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static bm f7470q = new com.umeng.analytics.vshelper.b();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final n f7478a = new n();

        private a() {
        }
    }

    public static /* synthetic */ int a(n nVar) {
        int i3 = nVar.f7476n;
        nVar.f7476n = i3 - 1;
        return i3;
    }

    public static /* synthetic */ int b(n nVar) {
        int i3 = nVar.m;
        nVar.m = i3 - 1;
        return i3;
    }

    public static /* synthetic */ int e(n nVar) {
        int i3 = nVar.f7476n;
        nVar.f7476n = i3 + 1;
        return i3;
    }

    public static /* synthetic */ int f(n nVar) {
        int i3 = nVar.m;
        nVar.m = i3 + 1;
        return i3;
    }

    private void g() {
        if (this.f7475l) {
            return;
        }
        this.f7475l = true;
        if (f7467k != null) {
            f7467k.registerActivityLifecycleCallbacks(this.f7473g);
        }
    }

    private n() {
        this.f7474h = new HashMap();
        this.f7475l = false;
        this.f7471b = false;
        this.f7472c = false;
        this.m = 0;
        this.f7476n = 0;
        this.f = PageNameMonitor.getInstance();
        this.f7473g = new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.analytics.pro.n.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                n.f7470q.a(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                if (FieldManager.allow(com.umeng.commonsdk.utils.d.F)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger enabled.");
                    synchronized (n.f7469p) {
                        try {
                            if (n.f7468o) {
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger disabled.");
                }
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
                    if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.MANUAL) {
                        com.umeng.analytics.b.a().i();
                    }
                } else {
                    n.this.c(activity);
                    com.umeng.analytics.b.a().i();
                    n.this.f7471b = false;
                    n.f7470q.d(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (FieldManager.allow(com.umeng.commonsdk.utils.d.F)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger enabled.");
                    synchronized (n.f7469p) {
                        try {
                            if (n.f7468o) {
                                boolean unused = n.f7468o = false;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    n.this.a(activity);
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger disabled.");
                    n.this.a(activity);
                }
                n.f7470q.c(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                if (activity != null) {
                    if (n.this.m <= 0) {
                        if (n.f7463d == null) {
                            n.f7463d = UUID.randomUUID().toString();
                        }
                        if (n.f7464e == -1) {
                            n.f7464e = activity.isTaskRoot() ? 1 : 0;
                        }
                        if (n.f7464e == 0 && UMUtils.isMainProgress(activity)) {
                            HashMap map = new HashMap();
                            map.put("activityName", activity.toString());
                            map.put("pid", Integer.valueOf(Process.myPid()));
                            map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            com.umeng.analytics.b bVarA = com.umeng.analytics.b.a();
                            if (bVarA != null) {
                                bVarA.a((Context) activity, "$$_onUMengEnterForegroundInitError", (Map<String, Object>) map);
                            }
                            n.f7464e = -2;
                            if (UMConfigure.isDebugLog()) {
                                UMLog.mutlInfo(2, l.ar);
                            }
                        } else if (n.f7464e == 1 || !UMUtils.isMainProgress(activity)) {
                            HashMap map2 = new HashMap();
                            map2.put("pairUUID", n.f7463d);
                            map2.put("pid", Integer.valueOf(Process.myPid()));
                            map2.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            map2.put("activityName", activity.toString());
                            if (com.umeng.analytics.b.a() != null) {
                                com.umeng.analytics.b.a().a((Context) activity, "$$_onUMengEnterForeground", (Map<String, Object>) map2);
                            }
                        }
                    }
                    if (n.this.f7476n < 0) {
                        n.e(n.this);
                    } else {
                        n.f(n.this);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                UMLog uMLog = UMConfigure.umDebugLog;
                MobclickAgent.PageMode pageMode = MobclickAgent.PageMode.AUTO;
                if (activity != null) {
                    if (activity.isChangingConfigurations()) {
                        n.a(n.this);
                        return;
                    }
                    n.b(n.this);
                    if (n.this.m <= 0) {
                        if (n.f7464e == 0 && UMUtils.isMainProgress(activity)) {
                            return;
                        }
                        int i3 = n.f7464e;
                        if (i3 == 1 || (i3 == 0 && !UMUtils.isMainProgress(activity))) {
                            HashMap map = new HashMap();
                            map.put("pairUUID", n.f7463d);
                            map.put("reason", "Normal");
                            map.put("pid", Integer.valueOf(Process.myPid()));
                            map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            map.put("activityName", activity.toString());
                            com.umeng.analytics.b bVarA = com.umeng.analytics.b.a();
                            if (bVarA != null) {
                                bVarA.a((Context) activity, "$$_onUMengEnterBackground", (Map<String, Object>) map);
                            }
                            if (n.f7463d != null) {
                                n.f7463d = null;
                            }
                        }
                    }
                }
            }
        };
        synchronized (this) {
            try {
                if (f7467k != null) {
                    g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c() {
        c((Activity) null);
        b();
    }

    public void b(Context context) {
        synchronized (f7469p) {
            if (f7468o) {
                f7468o = false;
                Activity globleActivity = DeviceConfig.getGlobleActivity(context);
                if (globleActivity == null) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 无前台Activity，直接退出。");
                    return;
                }
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 补救成功，前台Activity名：" + globleActivity.getLocalClassName());
                a(globleActivity);
                return;
            }
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: firstResumeCall = false，直接返回。");
        }
    }

    public static void c(Context context) {
        String string;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f7466j) {
                    string = f7465i.toString();
                    f7465i = new JSONArray();
                }
                if (string.length() > 0) {
                    jSONObject.put(g.d.a.f7392c, new JSONArray(string));
                    k.a(context).a(w.a().c(), jSONObject, k.a.AUTOPAGE);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public boolean a() {
        return this.f7475l;
    }

    public static synchronized n a(Context context) {
        try {
            if (f7467k == null && context != null) {
                if (context instanceof Activity) {
                    f7467k = ((Activity) context).getApplication();
                } else if (context instanceof Application) {
                    f7467k = (Application) context;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return a.f7478a;
    }

    public static void a(Context context, String str) {
        if (f7464e == 1 && UMUtils.isMainProgress(context)) {
            HashMap map = new HashMap();
            map.put("pairUUID", f7463d);
            map.put("reason", str);
            if (f7463d != null) {
                f7463d = null;
            }
            if (context != null) {
                map.put("pid", Integer.valueOf(Process.myPid()));
                map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(context) ? 1 : 0));
                map.put("Context", context.toString());
                com.umeng.analytics.b.a().a(context, "$$_onUMengEnterBackground", (Map<String, Object>) map);
            }
        }
    }

    public void b() {
        this.f7475l = false;
        if (f7467k != null) {
            f7467k.unregisterActivityLifecycleCallbacks(this.f7473g);
            f7467k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(Activity activity) {
        long jLongValue;
        long jCurrentTimeMillis;
        try {
            synchronized (this.f7474h) {
                try {
                    if (f7462a == null && activity != null) {
                        f7462a = activity.getPackageName() + "." + activity.getLocalClassName();
                    }
                    if (TextUtils.isEmpty(f7462a) || !this.f7474h.containsKey(f7462a)) {
                        jLongValue = 0;
                        jCurrentTimeMillis = 0;
                    } else {
                        jLongValue = this.f7474h.get(f7462a).longValue();
                        jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                        this.f7474h.remove(f7462a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (f7466j) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(f.f7346v, f7462a);
                    jSONObject.put("duration", jCurrentTimeMillis);
                    jSONObject.put(f.f7348x, jLongValue);
                    jSONObject.put(f.f7349y, 0);
                    f7465i.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    private void b(Activity activity) {
        f7462a = activity.getPackageName() + "." + activity.getLocalClassName();
        synchronized (this.f7474h) {
            this.f7474h.put(f7462a, Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Activity activity) {
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.MANUAL) {
                synchronized (f7469p) {
                    com.umeng.analytics.b.a().h();
                }
                return;
            }
            return;
        }
        if (activity != null) {
            String str = activity.getPackageName() + "." + activity.getLocalClassName();
            this.f.activityResume(str);
            if (this.f7471b) {
                this.f7471b = false;
                if (!TextUtils.isEmpty(f7462a)) {
                    if (f7462a.equals(str)) {
                        return;
                    }
                    b(activity);
                    synchronized (f7469p) {
                        com.umeng.analytics.b.a().h();
                    }
                    return;
                }
                f7462a = str;
                return;
            }
            b(activity);
            synchronized (f7469p) {
                com.umeng.analytics.b.a().h();
            }
        }
    }
}
