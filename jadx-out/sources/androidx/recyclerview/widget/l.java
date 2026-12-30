package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class l extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f2213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f2215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f2217e;
    public final /* synthetic */ p f;

    public l(p pVar, s1 s1Var, int i3, View view, int i6, ViewPropertyAnimator viewPropertyAnimator) {
        this.f = pVar;
        this.f2213a = s1Var;
        this.f2214b = i3;
        this.f2215c = view;
        this.f2216d = i6;
        this.f2217e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i3 = this.f2214b;
        View view = this.f2215c;
        if (i3 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f2216d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f2217e.setListener(null);
        p pVar = this.f;
        s1 s1Var = this.f2213a;
        pVar.c(s1Var);
        pVar.f2253p.remove(s1Var);
        pVar.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f.getClass();
    }
}
