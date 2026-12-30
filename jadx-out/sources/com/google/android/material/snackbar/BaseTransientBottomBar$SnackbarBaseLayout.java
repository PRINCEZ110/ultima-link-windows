package com.google.android.material.snackbar;

import a5.b;
import a5.c;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import d5.a;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.m0;
import n0.o0;
import u3.f;
import y4.j;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public class BaseTransientBottomBar$SnackbarBaseLayout extends FrameLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f4810i = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f4811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4815e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f4816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f4817h;

    public BaseTransientBottomBar$SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        super(a.a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, z3.a.Z);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = a1.f9068a;
            o0.s(this, dimensionPixelSize);
        }
        this.f4812b = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f4811a = p.d(context2, attributeSet, 0, 0).a();
        }
        this.f4813c = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(f.q(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(d0.o(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f4814d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.f4815e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f4810i);
        setFocusable(true);
        if (getBackground() == null) {
            int iH = f.H(f.p(this, R.attr.colorSurface), getBackgroundOverlayColorAlpha(), f.p(this, R.attr.colorOnSurface));
            p pVar = this.f4811a;
            if (pVar != null) {
                int i3 = c.f190a;
                j jVar = new j(pVar);
                jVar.m(ColorStateList.valueOf(iH));
                drawable = jVar;
            } else {
                Resources resources = getResources();
                int i6 = c.f190a;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(iH);
                drawable = gradientDrawable;
            }
            ColorStateList colorStateList = this.f4816g;
            if (colorStateList != null) {
                f0.b.h(drawable, colorStateList);
            }
            WeakHashMap weakHashMap2 = a1.f9068a;
            i0.q(this, drawable);
        }
    }

    public float getActionTextColorAlpha() {
        return this.f4814d;
    }

    public int getAnimationMode() {
        return this.f4812b;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f4813c;
    }

    public int getMaxInlineActionWidth() {
        return this.f;
    }

    public int getMaxWidth() {
        return this.f4815e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap weakHashMap = a1.f9068a;
        m0.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i6) {
        super.onMeasure(i3, i6);
        int i7 = this.f4815e;
        if (i7 <= 0 || getMeasuredWidth() <= i7) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), i6);
    }

    public void setAnimationMode(int i3) {
        this.f4812b = i3;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f4816g != null) {
            drawable = drawable.mutate();
            f0.b.h(drawable, this.f4816g);
            f0.b.i(drawable, this.f4817h);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f4816g = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            f0.b.h(drawableMutate, colorStateList);
            f0.b.i(drawableMutate, this.f4817h);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f4817h = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            f0.b.i(drawableMutate, mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f4810i);
        super.setOnClickListener(onClickListener);
    }

    private void setBaseTransientBottomBar(c cVar) {
    }
}
