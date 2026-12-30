package androidx.fragment.app;

import android.transition.Transition;

/* JADX INFO: loaded from: classes.dex */
public final class j extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1771e;

    public j(n1 n1Var, j0.d dVar, boolean z4, boolean z6) {
        super(n1Var, dVar);
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State = n1Var.f1800a;
        Fragment fragment = n1Var.f1802c;
        if (specialEffectsController$Operation$State == SpecialEffectsController$Operation$State.f1685b) {
            this.f1769c = z4 ? fragment.getReenterTransition() : fragment.getEnterTransition();
            this.f1770d = z4 ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap();
        } else {
            this.f1769c = z4 ? fragment.getReturnTransition() : fragment.getExitTransition();
            this.f1770d = true;
        }
        if (!z6) {
            this.f1771e = null;
        } else if (z4) {
            this.f1771e = fragment.getSharedElementReturnTransition();
        } else {
            this.f1771e = fragment.getSharedElementEnterTransition();
        }
    }

    public final j1 c(Object obj) {
        if (obj == null) {
            return null;
        }
        h1 h1Var = c1.f1723a;
        if (obj instanceof Transition) {
            return h1Var;
        }
        j1 j1Var = c1.f1724b;
        if (j1Var != null && j1Var.e(obj)) {
            return j1Var;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f1761a.f1802c + " is not a valid framework Transition or AndroidX Transition");
    }
}
