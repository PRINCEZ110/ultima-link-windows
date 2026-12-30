package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends m1.n {
    @Override // m1.n
    public final void d(m1.u uVar) {
        View view = uVar.f9030b;
        if (view instanceof TextView) {
            uVar.f9029a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // m1.n
    public final void g(m1.u uVar) {
        View view = uVar.f9030b;
        if (view instanceof TextView) {
            uVar.f9029a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // m1.n
    public final Animator k(ViewGroup viewGroup, m1.u uVar, m1.u uVar2) {
        if (uVar == null || uVar2 == null || !(uVar.f9030b instanceof TextView)) {
            return null;
        }
        View view = uVar2.f9030b;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        HashMap map = uVar.f9029a;
        HashMap map2 = uVar2.f9029a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new b4.e(3, textView));
        return valueAnimatorOfFloat;
    }
}
