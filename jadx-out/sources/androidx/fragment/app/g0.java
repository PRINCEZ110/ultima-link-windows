package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f1754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f1755b;

    public g0(h0 h0Var, x0 x0Var) {
        this.f1755b = h0Var;
        this.f1754a = x0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        x0 x0Var = this.f1754a;
        Fragment fragment = x0Var.f1876c;
        x0Var.j();
        k.i((ViewGroup) fragment.mView.getParent(), this.f1755b.f1760a).g();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
