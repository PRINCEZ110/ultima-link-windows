package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import c0.d;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import d5.a;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;
import u3.f;
import y4.j;

/* JADX INFO: loaded from: classes.dex */
public class MaterialDivider extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f4367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4371e;

    public MaterialDivider(Context context) {
        this(context, null);
    }

    public int getDividerColor() {
        return this.f4369c;
    }

    public int getDividerInsetEnd() {
        return this.f4371e;
    }

    public int getDividerInsetStart() {
        return this.f4370d;
    }

    public int getDividerThickness() {
        return this.f4368b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        int i3;
        super.onDraw(canvas);
        WeakHashMap weakHashMap = a1.f9068a;
        boolean z4 = j0.d(this) == 1;
        int i6 = z4 ? this.f4371e : this.f4370d;
        if (z4) {
            width = getWidth();
            i3 = this.f4370d;
        } else {
            width = getWidth();
            i3 = this.f4371e;
        }
        int i7 = width - i3;
        int bottom = getBottom() - getTop();
        j jVar = this.f4367a;
        jVar.setBounds(i6, 0, i7, bottom);
        jVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        super.onMeasure(i3, i6);
        int mode = View.MeasureSpec.getMode(i6);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i7 = this.f4368b;
            if (i7 > 0 && measuredHeight != i7) {
                measuredHeight = i7;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i3) {
        if (this.f4369c != i3) {
            this.f4369c = i3;
            this.f4367a.m(ColorStateList.valueOf(i3));
            invalidate();
        }
    }

    public void setDividerColorResource(int i3) {
        setDividerColor(d.a(getContext(), i3));
    }

    public void setDividerInsetEnd(int i3) {
        this.f4371e = i3;
    }

    public void setDividerInsetEndResource(int i3) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i3));
    }

    public void setDividerInsetStart(int i3) {
        this.f4370d = i3;
    }

    public void setDividerInsetStartResource(int i3) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i3));
    }

    public void setDividerThickness(int i3) {
        if (this.f4368b != i3) {
            this.f4368b = i3;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i3) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i3));
    }

    public MaterialDivider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialDividerStyle);
    }

    public MaterialDivider(Context context, AttributeSet attributeSet, int i3) {
        super(a.a(context, attributeSet, i3, R.style.Widget_MaterialComponents_MaterialDivider), attributeSet, i3);
        Context context2 = getContext();
        this.f4367a = new j();
        TypedArray typedArrayM = d0.m(context2, attributeSet, z3.a.E, i3, R.style.Widget_MaterialComponents_MaterialDivider, new int[0]);
        this.f4368b = typedArrayM.getDimensionPixelSize(3, getResources().getDimensionPixelSize(R.dimen.material_divider_thickness));
        this.f4370d = typedArrayM.getDimensionPixelOffset(2, 0);
        this.f4371e = typedArrayM.getDimensionPixelOffset(1, 0);
        setDividerColor(f.q(context2, typedArrayM, 0).getDefaultColor());
        typedArrayM.recycle();
    }
}
