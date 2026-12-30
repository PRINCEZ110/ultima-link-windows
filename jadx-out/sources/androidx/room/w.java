package androidx.room;

import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class w extends androidx.lifecycle.x {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p f2428l;
    public final a0.u m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Callable f2429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final v f2430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f2431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f2432q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final AtomicBoolean f2433r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final u f2434s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final u f2435t;

    public w(p pVar, a0.u uVar, Callable callable, String[] strArr) {
        s5.d.e(uVar, "container");
        this.f2428l = pVar;
        this.m = uVar;
        this.f2429n = callable;
        this.f2430o = new v(strArr, this);
        this.f2431p = new AtomicBoolean(true);
        this.f2432q = new AtomicBoolean(false);
        this.f2433r = new AtomicBoolean(false);
        this.f2434s = new u(this, 0);
        this.f2435t = new u(this, 1);
    }

    @Override // androidx.lifecycle.x
    public final void g() {
        a0.u uVar = this.m;
        uVar.getClass();
        ((Set) uVar.f39c).add(this);
        this.f2428l.getQueryExecutor().execute(this.f2434s);
    }

    @Override // androidx.lifecycle.x
    public final void h() {
        a0.u uVar = this.m;
        uVar.getClass();
        ((Set) uVar.f39c).remove(this);
    }
}
