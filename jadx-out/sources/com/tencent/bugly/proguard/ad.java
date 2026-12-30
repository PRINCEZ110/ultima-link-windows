package com.tencent.bugly.proguard;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ad extends ac {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, String> f6629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private z f6631e;
    private long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f6632g;

    public ad(long j2, z zVar) {
        super(50L);
        this.f6629c = null;
        this.f6630d = false;
        this.f = -1L;
        this.f6632g = -1L;
        this.f6631e = zVar;
    }

    @Override // com.tencent.bugly.proguard.ac
    public final void c() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = aa.f6620a;
            if (j2 == 0) {
                return;
            }
            if (this.f != j2) {
                this.f6630d = false;
                this.f = j2;
            }
            if (jCurrentTimeMillis - j2 < z.f6870a || this.f6630d) {
                return;
            }
            this.f6630d = true;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (this.f6632g == -1) {
                this.f6632g = jCurrentTimeMillis2;
            }
            long j5 = this.f6632g;
            if (jCurrentTimeMillis2 - j5 == 0 || jCurrentTimeMillis2 - j5 >= 3000) {
                this.f6632g = System.currentTimeMillis();
                Map<String, String> mapA = a.a(com.tencent.bugly.crashreport.crash.c.f6527e, false);
                this.f6629c = mapA;
                this.f6631e.a(this.f6632g, mapA);
            }
        } catch (Throwable th) {
            w.a(th);
            w.e("get all thread stack fail!", new Object[0]);
        }
    }
}
