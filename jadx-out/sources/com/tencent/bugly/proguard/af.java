package com.tencent.bugly.proguard;

import android.content.Context;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;

/* JADX INFO: loaded from: classes.dex */
public final class af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f6637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.tencent.bugly.crashreport.crash.b f6638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.tencent.bugly.crashreport.common.strategy.a f6639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tencent.bugly.crashreport.common.info.a f6640d;

    public af(Context context, com.tencent.bugly.crashreport.crash.b bVar, com.tencent.bugly.crashreport.common.strategy.a aVar, com.tencent.bugly.crashreport.common.info.a aVar2, BuglyStrategy.a aVar3) {
        this.f6637a = context;
        this.f6638b = bVar;
        this.f6639c = aVar;
        this.f6640d = aVar2;
    }

    public final void a(Thread thread, String str, String str2, String str3) {
        String[] strArrSplit;
        w.e("U3D Crash Happen", new Object[0]);
        try {
            this.f6639c.c();
            if (!this.f6639c.b()) {
                w.e("waiting for remote sync", new Object[0]);
                int i3 = 0;
                while (!this.f6639c.b()) {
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
            if (!this.f6639c.b()) {
                w.d("no remote but still store!", new Object[0]);
            }
            if (!this.f6639c.c().f6434d && this.f6639c.b()) {
                w.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
                com.tencent.bugly.crashreport.crash.b.a("U3D", a.b(), this.f6640d.f6405d, thread, str + "\n" + str2 + "\n" + str3, null);
                w.e("handle end", new Object[0]);
                return;
            }
            CrashDetailBean crashDetailBean = new CrashDetailBean();
            crashDetailBean.B = com.tencent.bugly.crashreport.common.info.b.h();
            crashDetailBean.C = com.tencent.bugly.crashreport.common.info.b.f();
            crashDetailBean.D = com.tencent.bugly.crashreport.common.info.b.j();
            crashDetailBean.E = this.f6640d.o();
            crashDetailBean.F = this.f6640d.n();
            crashDetailBean.G = this.f6640d.p();
            crashDetailBean.f6482w = a.a(this.f6637a, com.tencent.bugly.crashreport.crash.c.f6526d, (String) null);
            crashDetailBean.f6483x = x.a(false);
            crashDetailBean.f6463b = 4;
            crashDetailBean.f6466e = this.f6640d.g();
            com.tencent.bugly.crashreport.common.info.a aVar = this.f6640d;
            crashDetailBean.f = aVar.f6409i;
            crashDetailBean.f6467g = aVar.v();
            crashDetailBean.m = this.f6640d.f();
            crashDetailBean.f6473n = str;
            crashDetailBean.f6474o = str2;
            String str4 = "";
            if (str3 != null && (strArrSplit = str3.split("\n")) != null && strArrSplit.length > 0) {
                str4 = strArrSplit[0];
            }
            crashDetailBean.f6475p = str4;
            crashDetailBean.f6476q = str3;
            crashDetailBean.f6477r = System.currentTimeMillis();
            crashDetailBean.f6480u = a.c(crashDetailBean.f6476q.getBytes());
            crashDetailBean.f6484y = a.a(com.tencent.bugly.crashreport.crash.c.f6527e, false);
            crashDetailBean.f6485z = this.f6640d.f6405d;
            crashDetailBean.A = thread.getName() + "(" + thread.getId() + ")";
            crashDetailBean.H = this.f6640d.x();
            crashDetailBean.f6468h = this.f6640d.u();
            crashDetailBean.f6469i = this.f6640d.G();
            com.tencent.bugly.crashreport.common.info.a aVar2 = this.f6640d;
            crashDetailBean.L = aVar2.f6402a;
            crashDetailBean.M = aVar2.f6413n;
            crashDetailBean.O = aVar2.D();
            crashDetailBean.P = this.f6640d.E();
            crashDetailBean.Q = this.f6640d.y();
            crashDetailBean.R = this.f6640d.C();
            this.f6638b.b(crashDetailBean);
            com.tencent.bugly.crashreport.crash.b.a("U3D", a.b(), this.f6640d.f6405d, thread, str + "\n" + str2 + "\n" + str3, crashDetailBean);
            if (!this.f6638b.a(crashDetailBean)) {
                this.f6638b.a(crashDetailBean, 3000L, true);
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
