package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class e extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f4501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f4502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f4503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4504d;

    public e(Drawable drawable, Drawable drawable2) {
        this.f4501a = drawable.getConstantState().newDrawable().mutate();
        Drawable drawableMutate = drawable2.getConstantState().newDrawable().mutate();
        this.f4502b = drawableMutate;
        drawableMutate.setAlpha(0);
        this.f4503c = new float[2];
    }

    public final void a(float f) {
        if (this.f4504d != f) {
            this.f4504d = f;
            float[] fArr = this.f4503c;
            d0.a(f, fArr);
            this.f4501a.setAlpha((int) (fArr[0] * 255.0f));
            this.f4502b.setAlpha((int) (fArr[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f4501a.draw(canvas);
        this.f4502b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.f4501a.getIntrinsicHeight(), this.f4502b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.f4501a.getIntrinsicWidth(), this.f4502b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return Math.max(this.f4501a.getMinimumHeight(), this.f4502b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return Math.max(this.f4501a.getMinimumWidth(), this.f4502b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f4501a.isStateful() || this.f4502b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        float f = this.f4504d;
        Drawable drawable = this.f4502b;
        Drawable drawable2 = this.f4501a;
        if (f <= 0.5f) {
            drawable2.setAlpha(i3);
            drawable.setAlpha(0);
        } else {
            drawable2.setAlpha(0);
            drawable.setAlpha(i3);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i3, int i6, int i7, int i8) {
        super.setBounds(i3, i6, i7, i8);
        this.f4501a.setBounds(i3, i6, i7, i8);
        this.f4502b.setBounds(i3, i6, i7, i8);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f4501a.setColorFilter(colorFilter);
        this.f4502b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        return this.f4501a.setState(iArr) || this.f4502b.setState(iArr);
    }
}
