package androidx.fragment.app;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class n extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f1797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f1798b;

    public n(o oVar, d0 d0Var) {
        this.f1798b = oVar;
        this.f1797a = d0Var;
    }

    @Override // androidx.fragment.app.d0
    public final View b(int i3) {
        d0 d0Var = this.f1797a;
        return d0Var.c() ? d0Var.b(i3) : this.f1798b.onFindViewById(i3);
    }

    @Override // androidx.fragment.app.d0
    public final boolean c() {
        return this.f1797a.c() || this.f1798b.onHasView();
    }
}
