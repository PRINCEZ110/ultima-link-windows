package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class y implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f2316a;

    public y(z zVar) {
        this.f2316a = zVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        z zVar = this.f2316a;
        zVar.f2321c.setAlpha(iFloatValue);
        zVar.f2322d.setAlpha(iFloatValue);
        zVar.f2335s.invalidate();
    }
}
