package m1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends AnimatorListenerAdapter implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f8956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewGroup f8958c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8960e;
    public boolean f = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8959d = true;

    public a0(View view, int i3) {
        this.f8956a = view;
        this.f8957b = i3;
        this.f8958c = (ViewGroup) view.getParent();
        f(true);
    }

    @Override // m1.m
    public final void b() {
        f(false);
    }

    @Override // m1.m
    public final void c() {
        f(true);
    }

    @Override // m1.m
    public final void e(n nVar) {
        if (!this.f) {
            v.f9032a.U(this.f8956a, this.f8957b);
            ViewGroup viewGroup = this.f8958c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
        nVar.v(this);
    }

    public final void f(boolean z4) {
        ViewGroup viewGroup;
        if (!this.f8959d || this.f8960e == z4 || (viewGroup = this.f8958c) == null) {
            return;
        }
        this.f8960e = z4;
        j0.f.c(viewGroup, z4);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f) {
            v.f9032a.U(this.f8956a, this.f8957b);
            ViewGroup viewGroup = this.f8958c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        if (this.f) {
            return;
        }
        v.f9032a.U(this.f8956a, this.f8957b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        if (this.f) {
            return;
        }
        v.f9032a.U(this.f8956a, 0);
    }

    @Override // m1.m
    public final void a() {
    }

    @Override // m1.m
    public final void d() {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
