package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.umeng.commonsdk.statistics.UMErrorCode;

/* JADX INFO: loaded from: classes.dex */
public class ForegroundLinearLayout extends LinearLayoutCompat {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f4426p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Rect f4427q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f4428r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4429s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f4430t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4431u;

    public ForegroundLinearLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f4426p;
        if (drawable != null) {
            if (this.f4431u) {
                this.f4431u = false;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                boolean z4 = this.f4430t;
                Rect rect = this.f4427q;
                if (z4) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                int i3 = this.f4429s;
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Rect rect2 = this.f4428r;
                Gravity.apply(i3, intrinsicWidth, intrinsicHeight, rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void drawableHotspotChanged(float f, float f3) {
        super.drawableHotspotChanged(f, f3);
        Drawable drawable = this.f4426p;
        if (drawable != null) {
            drawable.setHotspot(f, f3);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f4426p;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f4426p.setState(getDrawableState());
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f4426p;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f4429s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f4426p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        this.f4431u = z4 | this.f4431u;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i6, int i7, int i8) {
        super.onSizeChanged(i3, i6, i7, i8);
        this.f4431u = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        Drawable drawable2 = this.f4426p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f4426p);
            }
            this.f4426p = drawable;
            this.f4431u = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f4429s == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i3) {
        if (this.f4429s != i3) {
            if ((8388615 & i3) == 0) {
                i3 |= 8388611;
            }
            if ((i3 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) == 0) {
                i3 |= 48;
            }
            this.f4429s = i3;
            if (i3 == 119 && this.f4426p != null) {
                this.f4426p.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f4426p;
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f4427q = new Rect();
        this.f4428r = new Rect();
        this.f4429s = 119;
        this.f4430t = true;
        this.f4431u = false;
        TypedArray typedArrayM = d0.m(context, attributeSet, z3.a.f11186u, i3, 0, new int[0]);
        this.f4429s = typedArrayM.getInt(1, this.f4429s);
        Drawable drawable = typedArrayM.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f4430t = typedArrayM.getBoolean(2, true);
        typedArrayM.recycle();
    }
}
