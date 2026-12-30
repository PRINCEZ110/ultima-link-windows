package com.google.android.material.internal;

import android.animation.FloatEvaluator;
import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class v implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4549a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4550b;

    public /* synthetic */ v() {
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        switch (this.f4549a) {
            case 0:
                Rect rect = (Rect) obj;
                Rect rect2 = (Rect) obj2;
                int i3 = rect.left;
                int i6 = i3 + ((int) ((rect2.left - i3) * f));
                int i7 = rect.top;
                int i8 = i7 + ((int) ((rect2.top - i7) * f));
                int i9 = rect.right;
                int i10 = i9 + ((int) ((rect2.right - i9) * f));
                int i11 = rect.bottom;
                int i12 = i11 + ((int) ((rect2.bottom - i11) * f));
                Rect rect3 = (Rect) this.f4550b;
                rect3.set(i6, i8, i10, i12);
                return rect3;
            default:
                float fFloatValue = ((FloatEvaluator) this.f4550b).evaluate(f, (Number) obj, (Number) obj2).floatValue();
                if (fFloatValue < 0.1f) {
                    fFloatValue = 0.0f;
                }
                return Float.valueOf(fFloatValue);
        }
    }

    public v(Rect rect) {
        this.f4550b = rect;
    }
}
