package com.tencent.bugly.proguard;

import android.content.Context;
import android.view.Choreographer;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.info.AppInfo;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f6870a = 3000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f6871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.tencent.bugly.crashreport.crash.b f6872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tencent.bugly.crashreport.common.strategy.a f6873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.tencent.bugly.crashreport.common.info.a f6874e;
    private final v f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6875g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6876h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ad f6877i = null;

    public z(Context context, com.tencent.bugly.crashreport.crash.b bVar, com.tencent.bugly.crashreport.common.strategy.a aVar, com.tencent.bugly.crashreport.common.info.a aVar2, v vVar, BuglyStrategy.a aVar3) {
        this.f6871b = context;
        this.f6872c = bVar;
        this.f6873d = aVar;
        this.f6874e = aVar2;
        this.f = vVar;
    }

    private synchronized void a(boolean z4) {
        try {
            if (z4) {
                d();
            } else {
                e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized boolean b() {
        return this.f6876h;
    }

    private synchronized boolean c() {
        return this.f6875g;
    }

    private synchronized void d() {
        try {
            if (!this.f6876h) {
                w.a("block monitor start", new Object[0]);
                this.f6876h = true;
                Choreographer.getInstance().postFrameCallback(new aa());
                w.a("threadstack dump thread is start", new Object[0]);
                if (this.f6877i == null) {
                    this.f6877i = new ad(50L, this);
                }
                this.f6877i.a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void e() {
        if (this.f6876h) {
            w.a("block monitor stop", new Object[0]);
            this.f6876h = false;
            Choreographer.getInstance().removeFrameCallback(new aa());
            w.e("threadstack dump thread is stop", new Object[0]);
            ad adVar = this.f6877i;
            if (adVar == null) {
                w.e("threadStackSampler is null, can't stop", new Object[0]);
            } else {
                adVar.b();
                this.f6877i = null;
            }
        }
    }

    private synchronized void b(boolean z4, long j2) {
        try {
            if (this.f6875g != z4) {
                w.a("user change block %b", Boolean.valueOf(z4));
                this.f6875g = z4;
            }
            if (f6870a != j2 && j2 != -1) {
                w.a("user change block threshold to %d", Long.valueOf(j2));
                f6870a = j2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a(boolean z4, long j2) {
        b(z4, j2);
        boolean z6 = com.tencent.bugly.crashreport.common.strategy.a.a().c().f6437h && c();
        if (z6 != b()) {
            w.a("block changed to %b", Boolean.valueOf(z6));
            a(z6);
        }
    }

    public final synchronized void a(StrategyBean strategyBean) {
        if (strategyBean != null) {
            try {
                if (strategyBean.f6437h != b()) {
                    w.d("server block changed to %b", Boolean.valueOf(strategyBean.f6437h));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean z4 = strategyBean.f6437h && c();
        if (z4 != b()) {
            w.a("block changed to %b", Boolean.valueOf(z4));
            a(z4);
        }
        long j2 = strategyBean.f6450v;
        if (j2 != -1) {
            f6870a = j2;
        }
    }

    public static void a() {
        try {
            w.a("try main sleep for make a test block! sleep 3s", new Object[0]);
            try {
                Thread.sleep(3000L);
            } catch (InterruptedException e7) {
                e7.printStackTrace();
            }
        } catch (Throwable th) {
            if (w.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    public final void a(final long j2, final Map<String, String> map) {
        this.f.b(new Runnable() { // from class: com.tencent.bugly.proguard.z.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    w.a("found visiable block, start to process!", new Object[0]);
                    z zVar = z.this;
                    zVar.a(zVar.f6871b, j2, map);
                } catch (Throwable th) {
                    if (!w.a(th)) {
                        th.printStackTrace();
                    }
                    w.e("handle anr error %s", th.getClass().toString());
                }
            }
        });
    }

    public final boolean a(Context context, long j2, Map<String, String> map) {
        this.f6873d.c();
        if (!this.f6873d.b()) {
            w.e("waiting for remote sync", new Object[0]);
            int i3 = 0;
            while (!this.f6873d.b()) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
                i3 += 500;
                if (i3 >= 3000) {
                    break;
                }
            }
        }
        y yVar = new y();
        yVar.f6866b = j2;
        yVar.f6865a = AppInfo.c(context);
        yVar.f6867c = "your app has occur a block exception. you can check the thread stack to slove your problem.";
        yVar.f6868d = "your app has occur a block exception. you can check the thread stack to slove your problem.";
        yVar.f = map;
        if (map != null) {
            for (String str : map.keySet()) {
                if (str.startsWith("main(")) {
                    yVar.f6869e = map.get(str);
                }
            }
        }
        if (!this.f6873d.b()) {
            w.e("crash report sync remote fail, will not upload to Bugly , print local for helpful!", new Object[0]);
            com.tencent.bugly.crashreport.crash.b.a("Block", a.b(), yVar.f6865a, null, yVar.f6868d, null);
            return false;
        }
        if (!this.f6873d.c().f6437h) {
            w.d("Block Report is closed!", new Object[0]);
            return false;
        }
        w.a("found visible block, start to upload!", new Object[0]);
        CrashDetailBean crashDetailBeanA = a(yVar);
        com.tencent.bugly.crashreport.crash.c.a().a(crashDetailBeanA);
        if (crashDetailBeanA.f6462a >= 0) {
            w.a("backup block record success!", new Object[0]);
        } else {
            w.d("backup block record fail!", new Object[0]);
        }
        com.tencent.bugly.crashreport.crash.b.a("Block", a.b(), yVar.f6865a, null, yVar.f6868d, crashDetailBeanA);
        if (!this.f6872c.a(crashDetailBeanA)) {
            this.f6872c.a(crashDetailBeanA, 3000L, true);
        }
        this.f6872c.b(crashDetailBeanA);
        return true;
    }

    private CrashDetailBean a(y yVar) {
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        try {
            crashDetailBean.B = com.tencent.bugly.crashreport.common.info.b.h();
            crashDetailBean.C = com.tencent.bugly.crashreport.common.info.b.f();
            crashDetailBean.D = com.tencent.bugly.crashreport.common.info.b.j();
            crashDetailBean.E = this.f6874e.o();
            crashDetailBean.F = this.f6874e.n();
            crashDetailBean.G = this.f6874e.p();
            crashDetailBean.f6482w = a.a(this.f6871b, com.tencent.bugly.crashreport.crash.c.f6526d, (String) null);
            crashDetailBean.f6483x = x.a(true);
            crashDetailBean.f6463b = 7;
            crashDetailBean.f6466e = this.f6874e.g();
            com.tencent.bugly.crashreport.common.info.a aVar = this.f6874e;
            crashDetailBean.f = aVar.f6409i;
            crashDetailBean.f6467g = aVar.v();
            crashDetailBean.m = this.f6874e.f();
            crashDetailBean.f6473n = "BLOCK_EXCEPTION";
            crashDetailBean.f6474o = yVar.f6867c;
            crashDetailBean.f6476q = yVar.f6869e;
            HashMap map = new HashMap();
            crashDetailBean.N = map;
            map.put("BUGLY_CR_01", yVar.f6868d);
            int iIndexOf = crashDetailBean.f6476q.indexOf("\n");
            crashDetailBean.f6475p = iIndexOf > 0 ? crashDetailBean.f6476q.substring(0, iIndexOf) : "GET_FAIL";
            crashDetailBean.f6477r = yVar.f6866b;
            crashDetailBean.f6480u = a.c(crashDetailBean.f6476q.getBytes());
            crashDetailBean.f6484y = yVar.f;
            com.tencent.bugly.crashreport.common.info.a aVar2 = this.f6874e;
            crashDetailBean.f6485z = aVar2.f6405d;
            crashDetailBean.A = "main(1)";
            crashDetailBean.H = aVar2.x();
            crashDetailBean.f6468h = this.f6874e.u();
            crashDetailBean.f6469i = this.f6874e.G();
            com.tencent.bugly.crashreport.common.info.a aVar3 = this.f6874e;
            crashDetailBean.K = aVar3.f6412l;
            crashDetailBean.L = aVar3.f6402a;
            crashDetailBean.M = aVar3.f6413n;
            crashDetailBean.O = aVar3.D();
            crashDetailBean.P = this.f6874e.E();
            crashDetailBean.Q = this.f6874e.y();
            crashDetailBean.R = this.f6874e.C();
            return crashDetailBean;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return crashDetailBean;
        }
    }
}
