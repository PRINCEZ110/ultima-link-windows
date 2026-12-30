package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.appcompat.app.x f4513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View[] f4514b;

    public h(androidx.appcompat.app.x xVar, View... viewArr) {
        this.f4513a = xVar;
        this.f4514b = viewArr;
    }

    public static h a(View... viewArr) {
        return new h(new androidx.appcompat.app.x(12), viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (View view : this.f4514b) {
            switch (this.f4513a.f431a) {
                case 11:
                    view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                case 12:
                    view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                case 13:
                    Float f = (Float) valueAnimator.getAnimatedValue();
                    view.setScaleX(f.floatValue());
                    view.setScaleY(f.floatValue());
                    break;
                default:
                    view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
            }
        }
    }
}
