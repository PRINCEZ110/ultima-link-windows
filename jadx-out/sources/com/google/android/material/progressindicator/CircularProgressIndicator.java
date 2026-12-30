package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import u3.f;
import u4.d;
import u4.e;
import u4.g;
import u4.h;
import u4.j;
import u4.n;
import z3.a;

/* JADX INFO: loaded from: classes.dex */
public final class CircularProgressIndicator extends BaseProgressIndicator<h> {
    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final d a(Context context, AttributeSet attributeSet) {
        h hVar = new h(context, attributeSet, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_inset_medium);
        d0.b(context, attributeSet, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        int[] iArr = a.f11177k;
        d0.c(context, attributeSet, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        hVar.f10559g = Math.max(f.s(context, typedArrayObtainStyledAttributes, 2, dimensionPixelSize), hVar.f10538a * 2);
        hVar.f10560h = f.s(context, typedArrayObtainStyledAttributes, 1, dimensionPixelSize2);
        hVar.f10561i = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return hVar;
    }

    public int getIndicatorDirection() {
        return ((h) this.f4655a).f10561i;
    }

    public int getIndicatorInset() {
        return ((h) this.f4655a).f10560h;
    }

    public int getIndicatorSize() {
        return ((h) this.f4655a).f10559g;
    }

    public void setIndicatorDirection(int i3) {
        ((h) this.f4655a).f10561i = i3;
        invalidate();
    }

    public void setIndicatorInset(int i3) {
        d dVar = this.f4655a;
        if (((h) dVar).f10560h != i3) {
            ((h) dVar).f10560h = i3;
            invalidate();
        }
    }

    public void setIndicatorSize(int i3) {
        int iMax = Math.max(i3, getTrackThickness() * 2);
        d dVar = this.f4655a;
        if (((h) dVar).f10559g != iMax) {
            ((h) dVar).f10559g = iMax;
            ((h) dVar).getClass();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i3) {
        super.setTrackThickness(i3);
        ((h) this.f4655a).getClass();
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        Context context2 = getContext();
        h hVar = (h) this.f4655a;
        setIndeterminateDrawable(new n(context2, hVar, new e(hVar), new g(hVar)));
        setProgressDrawable(new j(getContext(), hVar, new e(hVar)));
    }
}
