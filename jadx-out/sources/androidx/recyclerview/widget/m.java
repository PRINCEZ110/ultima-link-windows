package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class m extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f2221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f2222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f2223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f2224e;

    public /* synthetic */ m(p pVar, n nVar, ViewPropertyAnimator viewPropertyAnimator, View view, int i3) {
        this.f2220a = i3;
        this.f2224e = pVar;
        this.f2221b = nVar;
        this.f2222c = viewPropertyAnimator;
        this.f2223d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2220a) {
            case 0:
                this.f2222c.setListener(null);
                View view = this.f2223d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                n nVar = this.f2221b;
                s1 s1Var = nVar.f2225a;
                p pVar = this.f2224e;
                pVar.c(s1Var);
                pVar.f2255r.remove(nVar.f2225a);
                pVar.i();
                break;
            default:
                this.f2222c.setListener(null);
                View view2 = this.f2223d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                n nVar2 = this.f2221b;
                s1 s1Var2 = nVar2.f2226b;
                p pVar2 = this.f2224e;
                pVar2.c(s1Var2);
                pVar2.f2255r.remove(nVar2.f2226b);
                pVar2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f2220a) {
            case 0:
                s1 s1Var = this.f2221b.f2225a;
                this.f2224e.getClass();
                break;
            default:
                s1 s1Var2 = this.f2221b.f2226b;
                this.f2224e.getClass();
                break;
        }
    }
}
