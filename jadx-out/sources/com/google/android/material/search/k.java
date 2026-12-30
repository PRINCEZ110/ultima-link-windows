package com.google.android.material.search;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4728b;

    public /* synthetic */ k(int i3, Object obj) {
        this.f4727a = i3;
        this.f4728b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f4727a) {
            case 0:
                g.a aVar = (g.a) this.f4728b;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                if (aVar.f8455i != animatedFraction) {
                    aVar.f8455i = animatedFraction;
                    aVar.invalidateSelf();
                }
                break;
            case 1:
                ((com.google.android.material.internal.e) this.f4728b).a(valueAnimator.getAnimatedFraction());
                break;
            case 2:
                com.google.android.material.textfield.j jVar = (com.google.android.material.textfield.j) this.f4728b;
                jVar.getClass();
                jVar.f4987d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                g4.c cVar = (g4.c) this.f4728b;
                cVar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cVar.f8493j.setAlpha((int) (255.0f * fFloatValue));
                cVar.f8506x = fFloatValue;
                break;
        }
    }
}
