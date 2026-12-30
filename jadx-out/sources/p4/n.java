package p4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f9851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f9853d;

    public n(q qVar) {
        this.f9853d = qVar;
    }

    public abstract float a();

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f = (int) this.f9852c;
        y4.j jVar = this.f9853d.f9855b;
        if (jVar != null) {
            jVar.l(f);
        }
        this.f9850a = false;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z4 = this.f9850a;
        q qVar = this.f9853d;
        if (!z4) {
            y4.j jVar = qVar.f9855b;
            this.f9851b = jVar == null ? 0.0f : jVar.f10934a.m;
            this.f9852c = a();
            this.f9850a = true;
        }
        float f = this.f9851b;
        float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.f9852c - f)) + f);
        y4.j jVar2 = qVar.f9855b;
        if (jVar2 != null) {
            jVar2.l(animatedFraction);
        }
    }
}
