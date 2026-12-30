package com.tencent.bugly.proguard;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class ac {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f6626b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AtomicBoolean f6625a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f6627c = new Runnable() { // from class: com.tencent.bugly.proguard.ac.1
        @Override // java.lang.Runnable
        public final void run() {
            ac.this.c();
            if (ac.this.f6625a.get()) {
                ab.a().postDelayed(ac.this.f6627c, ac.this.f6626b);
            }
        }
    };

    public ac(long j2) {
        this.f6626b = 0 == j2 ? 50L : j2;
    }

    public final void b() {
        if (this.f6625a.get()) {
            this.f6625a.set(false);
            ab.a().removeCallbacks(this.f6627c);
        }
    }

    public abstract void c();

    public final void a() {
        if (this.f6625a.get()) {
            return;
        }
        this.f6625a.set(true);
        ab.a().removeCallbacks(this.f6627c);
        ab.a().postDelayed(this.f6627c, this.f6626b);
    }
}
