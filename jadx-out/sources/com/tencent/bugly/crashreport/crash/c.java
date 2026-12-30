package com.tencent.bugly.crashreport.crash;

import android.content.Context;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.CrashModule;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import com.tencent.bugly.proguard.n;
import com.tencent.bugly.proguard.o;
import com.tencent.bugly.proguard.q;
import com.tencent.bugly.proguard.t;
import com.tencent.bugly.proguard.v;
import com.tencent.bugly.proguard.w;
import com.tencent.bugly.proguard.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f6523a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f6524b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f6525c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f6526d = 20000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f6527e = 20000;
    public static long f = 604800000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f6528g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f6529h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f6530i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f6531j = 5000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static c f6532n;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f6533k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public BuglyStrategy.a f6534l;
    private final Context m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final e f6535o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final NativeCrashHandler f6536p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.tencent.bugly.crashreport.common.strategy.a f6537q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private v f6538r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.tencent.bugly.crashreport.crash.anr.b f6539s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final z f6540t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Boolean f6541u;

    private c(int i3, Context context, v vVar, boolean z4, BuglyStrategy.a aVar, n nVar, String str) {
        Context applicationContext;
        f6523a = i3;
        Context context2 = (context == null || (applicationContext = context.getApplicationContext()) == null) ? context : applicationContext;
        this.m = context2;
        this.f6537q = com.tencent.bugly.crashreport.common.strategy.a.a();
        t tVarA = t.a();
        o oVarA = o.a();
        com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(context2);
        this.f6538r = vVar;
        this.f6534l = aVar;
        Context context3 = context2;
        b bVar = new b(i3, context3, tVarA, oVarA, this.f6537q, aVar, nVar);
        this.f6533k = bVar;
        this.f6535o = new e(context3, bVar, this.f6537q, aVarA);
        this.f6536p = NativeCrashHandler.getInstance(context3, aVarA, bVar, this.f6537q, vVar, z4, str);
        this.f6539s = new com.tencent.bugly.crashreport.crash.anr.b(context3, this.f6537q, aVarA, vVar, bVar);
        this.f6540t = new z(context3, bVar, this.f6537q, aVarA, vVar, aVar);
        BuglyBroadcastRecevier buglyBroadcastRecevier = BuglyBroadcastRecevier.getInstance();
        buglyBroadcastRecevier.addFilter("android.net.conn.CONNECTIVITY_CHANGE");
        buglyBroadcastRecevier.regist(context3, bVar);
    }

    public final synchronized void c() {
        this.f6535o.a();
        this.f6536p.setUserOpened(true);
        this.f6539s.a(true);
        this.f6540t.a(true, -1L);
    }

    public final synchronized void d() {
        this.f6535o.b();
        this.f6536p.setUserOpened(false);
        this.f6539s.a(false);
        this.f6540t.a(false, -1L);
    }

    public final void e() {
        this.f6535o.a();
    }

    public final void f() {
        this.f6536p.setUserOpened(false);
    }

    public final void g() {
        this.f6536p.setUserOpened(true);
    }

    public final void h() {
        this.f6539s.a(true);
    }

    public final void i() {
        this.f6539s.a(false);
    }

    public final void j() {
        this.f6540t.a(false, -1L);
    }

    public final synchronized void k() {
        this.f6536p.testNativeCrash();
    }

    public final synchronized void l() {
        int i3 = 0;
        while (true) {
            int i6 = i3 + 1;
            if (i3 < 30) {
                try {
                    w.a("try main sleep for make a test anr! try:%d/30 , kill it if you don't want to wait!", Integer.valueOf(i6));
                    try {
                        Thread.sleep(5000L);
                    } catch (InterruptedException e7) {
                        e7.printStackTrace();
                    }
                    i3 = i6;
                } catch (Throwable th) {
                    if (w.a(th)) {
                        return;
                    }
                    th.printStackTrace();
                    return;
                }
            }
        }
    }

    public final synchronized void m() {
        z.a();
    }

    public final boolean n() {
        return this.f6539s.a();
    }

    public static synchronized void a(int i3, Context context, boolean z4, BuglyStrategy.a aVar, n nVar, String str) {
        if (f6532n == null) {
            f6532n = new c(CrashModule.MODULE_ID, context, v.a(), z4, aVar, null, null);
        }
    }

    public final boolean b() {
        Boolean bool = this.f6541u;
        if (bool != null) {
            return bool.booleanValue();
        }
        String str = com.tencent.bugly.crashreport.common.info.a.a().f6405d;
        List<q> listA = o.a().a(1);
        ArrayList arrayList = new ArrayList();
        if (listA == null || listA.size() <= 0) {
            this.f6541u = Boolean.FALSE;
            return false;
        }
        for (q qVar : listA) {
            if (str.equals(qVar.f6797c)) {
                this.f6541u = Boolean.TRUE;
                arrayList.add(qVar);
            }
        }
        if (arrayList.size() > 0) {
            o.a();
            o.a(arrayList);
        }
        return true;
    }

    public static c a() {
        return f6532n;
    }

    public final void a(StrategyBean strategyBean) {
        this.f6535o.a(strategyBean);
        this.f6536p.onStrategyChanged(strategyBean);
        this.f6539s.a(strategyBean);
        this.f6540t.a(strategyBean);
    }

    public final void a(long j2) {
        this.f6540t.a(true, j2);
    }

    public final void a(final Thread thread, final Throwable th, boolean z4, String str, byte[] bArr) {
        final String str2 = null;
        final byte[] bArr2 = null;
        final boolean z6 = false;
        this.f6538r.b(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.c.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    w.c("post a throwable %b", Boolean.valueOf(z6));
                    c.this.f6535o.a(thread, th, false, str2, bArr2);
                } catch (Throwable th2) {
                    if (!w.b(th2)) {
                        th2.printStackTrace();
                    }
                    w.e("java catch error: %s", th.toString());
                }
            }
        });
    }

    public final void a(CrashDetailBean crashDetailBean) {
        this.f6533k.c(crashDetailBean);
    }

    public final void b(long j2) {
        v.a().a(new Thread() { // from class: com.tencent.bugly.crashreport.crash.c.2
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                List<CrashDetailBean> list;
                if (com.tencent.bugly.proguard.a.a(c.this.m, "local_crash_lock", JL_BluetoothManager.f5191i)) {
                    List<CrashDetailBean> listA = c.this.f6533k.a();
                    if (listA != null && listA.size() > 0) {
                        int size = listA.size();
                        if (size > 100) {
                            ArrayList arrayList = new ArrayList();
                            Collections.sort(listA);
                            for (int i3 = 0; i3 < 100; i3++) {
                                arrayList.add(listA.get((size - 1) - i3));
                            }
                            list = arrayList;
                        } else {
                            list = listA;
                        }
                        c.this.f6533k.a(list, 0L, false, false);
                    }
                    com.tencent.bugly.proguard.a.b(c.this.m, "local_crash_lock");
                }
            }
        }, j2);
    }
}
