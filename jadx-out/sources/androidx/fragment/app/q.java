package androidx.fragment.app;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class q extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f1810a;

    public q(Fragment fragment) {
        this.f1810a = fragment;
    }

    @Override // androidx.fragment.app.d0
    public final View b(int i3) {
        Fragment fragment = this.f1810a;
        View view = fragment.mView;
        if (view != null) {
            return view.findViewById(i3);
        }
        throw new IllegalStateException("Fragment " + fragment + " does not have a view");
    }

    @Override // androidx.fragment.app.d0
    public final boolean c() {
        return this.f1810a.mView != null;
    }
}
