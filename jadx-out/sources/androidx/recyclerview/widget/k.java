package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2207a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s1 f2208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f2209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f2210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f2211e;

    public k(p pVar, s1 s1Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f2211e = pVar;
        this.f2208b = s1Var;
        this.f2210d = viewPropertyAnimator;
        this.f2209c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f2207a) {
            case 1:
                this.f2209c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2207a) {
            case 0:
                this.f2210d.setListener(null);
                this.f2209c.setAlpha(1.0f);
                p pVar = this.f2211e;
                s1 s1Var = this.f2208b;
                pVar.c(s1Var);
                pVar.f2254q.remove(s1Var);
                pVar.i();
                break;
            default:
                this.f2210d.setListener(null);
                p pVar2 = this.f2211e;
                s1 s1Var2 = this.f2208b;
                pVar2.c(s1Var2);
                pVar2.f2252o.remove(s1Var2);
                pVar2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f2207a) {
            case 0:
                this.f2211e.getClass();
                break;
            default:
                this.f2211e.getClass();
                break;
        }
    }

    public k(p pVar, s1 s1Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f2211e = pVar;
        this.f2208b = s1Var;
        this.f2209c = view;
        this.f2210d = viewPropertyAnimator;
    }
}
