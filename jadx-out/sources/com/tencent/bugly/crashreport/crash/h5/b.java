package com.tencent.bugly.crashreport.crash.h5;

import android.content.Context;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.w;
import com.tencent.bugly.proguard.x;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f6589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.tencent.bugly.crashreport.crash.b f6590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.tencent.bugly.crashreport.common.strategy.a f6591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tencent.bugly.crashreport.common.info.a f6592d;

    public b(Context context, com.tencent.bugly.crashreport.crash.b bVar, com.tencent.bugly.crashreport.common.strategy.a aVar, com.tencent.bugly.crashreport.common.info.a aVar2, BuglyStrategy.a aVar3) {
        this.f6589a = context;
        this.f6590b = bVar;
        this.f6591c = aVar;
        this.f6592d = aVar2;
    }

    public final void a(Thread thread, String str, String str2, String str3, Map<String, String> map) {
        w.e("H5 Crash Happen", new Object[0]);
        try {
            if (!this.f6591c.b()) {
                w.e("waiting for remote sync", new Object[0]);
                int i3 = 0;
                while (!this.f6591c.b()) {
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
            if (!this.f6591c.b()) {
                w.d("no remote but still store!", new Object[0]);
            }
            StrategyBean strategyBeanC = this.f6591c.c();
            if (!strategyBeanC.f6434d && this.f6591c.b()) {
                w.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
                com.tencent.bugly.crashreport.crash.b.a("H5", com.tencent.bugly.proguard.a.b(), this.f6592d.f6405d, thread, str + "\n" + str2 + "\n" + str3, null);
                w.e("handle end", new Object[0]);
                return;
            }
            if (!strategyBeanC.f6439j) {
                w.e("cocos report is disabled.", new Object[0]);
                w.e("handle end", new Object[0]);
                return;
            }
            CrashDetailBean crashDetailBean = new CrashDetailBean();
            crashDetailBean.B = com.tencent.bugly.crashreport.common.info.b.h();
            crashDetailBean.C = com.tencent.bugly.crashreport.common.info.b.f();
            crashDetailBean.D = com.tencent.bugly.crashreport.common.info.b.j();
            crashDetailBean.E = this.f6592d.o();
            crashDetailBean.F = this.f6592d.n();
            crashDetailBean.G = this.f6592d.p();
            crashDetailBean.f6482w = com.tencent.bugly.proguard.a.a(this.f6589a, com.tencent.bugly.crashreport.crash.c.f6526d, (String) null);
            crashDetailBean.f6463b = 5;
            crashDetailBean.f6466e = this.f6592d.g();
            com.tencent.bugly.crashreport.common.info.a aVar = this.f6592d;
            crashDetailBean.f = aVar.f6409i;
            crashDetailBean.f6467g = aVar.v();
            crashDetailBean.m = this.f6592d.f();
            crashDetailBean.f6473n = str;
            crashDetailBean.f6474o = str2;
            crashDetailBean.f6475p = "0";
            crashDetailBean.f6476q = str3;
            crashDetailBean.f6477r = System.currentTimeMillis();
            crashDetailBean.f6480u = com.tencent.bugly.proguard.a.c(crashDetailBean.f6476q.getBytes());
            crashDetailBean.f6484y = com.tencent.bugly.proguard.a.a(com.tencent.bugly.crashreport.crash.c.f6527e, false);
            crashDetailBean.f6485z = this.f6592d.f6405d;
            crashDetailBean.A = thread.getName() + "(" + thread.getId() + ")";
            crashDetailBean.H = this.f6592d.x();
            crashDetailBean.f6468h = this.f6592d.u();
            com.tencent.bugly.crashreport.common.info.a aVar2 = this.f6592d;
            crashDetailBean.L = aVar2.f6402a;
            crashDetailBean.M = aVar2.f6413n;
            crashDetailBean.O = aVar2.D();
            crashDetailBean.P = this.f6592d.E();
            crashDetailBean.Q = this.f6592d.y();
            crashDetailBean.R = this.f6592d.C();
            this.f6590b.b(crashDetailBean);
            crashDetailBean.f6483x = x.a(false);
            if (crashDetailBean.N == null) {
                crashDetailBean.N = new LinkedHashMap();
            }
            if (map != null) {
                crashDetailBean.N.putAll(map);
            }
            com.tencent.bugly.crashreport.crash.b.a("H5", com.tencent.bugly.proguard.a.b(), this.f6592d.f6405d, thread, str + "\n" + str2 + "\n" + str3, crashDetailBean);
            if (!this.f6590b.a(crashDetailBean)) {
                this.f6590b.a(crashDetailBean, 3000L, false);
            }
            w.e("handle end", new Object[0]);
        } catch (Throwable th) {
            try {
                if (!w.a(th)) {
                    th.printStackTrace();
                }
                w.e("handle end", new Object[0]);
            } catch (Throwable th2) {
                w.e("handle end", new Object[0]);
                throw th2;
            }
        }
    }
}
