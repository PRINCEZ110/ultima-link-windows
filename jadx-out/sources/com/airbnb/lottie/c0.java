package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ExecutorService f2970e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f2971a = new LinkedHashSet(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f2972b = new LinkedHashSet(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f2973c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile a0 f2974d = null;

    public c0(Callable callable, boolean z4) {
        if (!z4) {
            f2970e.execute(new b0(this, callable));
            return;
        }
        try {
            c((a0) callable.call());
        } catch (Throwable th) {
            c(new a0(th));
        }
    }

    public final synchronized void a(y yVar) {
        Throwable th;
        try {
            a0 a0Var = this.f2974d;
            if (a0Var != null && (th = a0Var.f2967b) != null) {
                yVar.onResult(th);
            }
            this.f2972b.add(yVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b(y yVar) {
        Object obj;
        try {
            a0 a0Var = this.f2974d;
            if (a0Var != null && (obj = a0Var.f2966a) != null) {
                yVar.onResult(obj);
            }
            this.f2971a.add(yVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(a0 a0Var) {
        if (this.f2974d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f2974d = a0Var;
        this.f2973c.post(new a0.a(6, this));
    }
}
