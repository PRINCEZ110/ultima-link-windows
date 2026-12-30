package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;
import u4.d;
import u4.j;
import u4.n;
import u4.o;
import u4.p;
import u4.r;
import u4.s;
import z3.a;

/* JADX INFO: loaded from: classes.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<s> {
    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final d a(Context context, AttributeSet attributeSet) {
        s sVar = new s(context, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        d0.b(context, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        int[] iArr = a.f11188w;
        d0.c(context, attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        sVar.f10602g = typedArrayObtainStyledAttributes.getInt(0, 1);
        sVar.f10603h = typedArrayObtainStyledAttributes.getInt(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        sVar.a();
        sVar.f10604i = sVar.f10603h == 1;
        return sVar;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public final void b(int i3) {
        d dVar = this.f4655a;
        if (dVar != null && ((s) dVar).f10602g == 0 && isIndeterminate()) {
            return;
        }
        super.b(i3);
    }

    public int getIndeterminateAnimationType() {
        return ((s) this.f4655a).f10602g;
    }

    public int getIndicatorDirection() {
        return ((s) this.f4655a).f10603h;
    }

    @Override // android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        d dVar = this.f4655a;
        s sVar = (s) dVar;
        boolean z6 = true;
        if (((s) dVar).f10603h != 1) {
            WeakHashMap weakHashMap = a1.f9068a;
            if ((j0.d(this) != 1 || ((s) dVar).f10603h != 2) && (j0.d(this) != 0 || ((s) dVar).f10603h != 3)) {
                z6 = false;
            }
        }
        sVar.f10604i = z6;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i3, int i6, int i7, int i8) {
        int paddingRight = i3 - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i6 - (getPaddingBottom() + getPaddingTop());
        n indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        j progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i3) {
        d dVar = this.f4655a;
        if (((s) dVar).f10602g == i3) {
            return;
        }
        if (c() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        ((s) dVar).f10602g = i3;
        ((s) dVar).a();
        if (i3 == 0) {
            n indeterminateDrawable = getIndeterminateDrawable();
            p pVar = new p((s) dVar);
            indeterminateDrawable.m = pVar;
            pVar.f9782a = indeterminateDrawable;
        } else {
            n indeterminateDrawable2 = getIndeterminateDrawable();
            r rVar = new r(getContext(), (s) dVar);
            indeterminateDrawable2.m = rVar;
            rVar.f9782a = indeterminateDrawable2;
        }
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((s) this.f4655a).a();
    }

    public void setIndicatorDirection(int i3) {
        d dVar = this.f4655a;
        ((s) dVar).f10603h = i3;
        s sVar = (s) dVar;
        boolean z4 = true;
        if (i3 != 1) {
            WeakHashMap weakHashMap = a1.f9068a;
            if ((j0.d(this) != 1 || ((s) dVar).f10603h != 2) && (j0.d(this) != 0 || i3 != 3)) {
                z4 = false;
            }
        }
        sVar.f10604i = z4;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i3) {
        super.setTrackCornerRadius(i3);
        ((s) this.f4655a).a();
        invalidate();
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i3) {
        p.j rVar;
        super(context, attributeSet, i3, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        Context context2 = getContext();
        s sVar = (s) this.f4655a;
        o oVar = new o(sVar);
        if (sVar.f10602g == 0) {
            rVar = new p(sVar);
        } else {
            rVar = new r(context2, sVar);
        }
        setIndeterminateDrawable(new n(context2, sVar, oVar, rVar));
        setProgressDrawable(new j(getContext(), sVar, new o(sVar)));
    }
}
