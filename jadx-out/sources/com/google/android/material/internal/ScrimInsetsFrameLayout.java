package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;
import n0.g2;
import n0.o0;

/* JADX INFO: loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f4437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f4438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f4439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4441e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4442g;

    public ScrimInsetsFrameLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f4438b == null || this.f4437a == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        boolean z4 = this.f4440d;
        Rect rect = this.f4439c;
        if (z4) {
            rect.set(0, 0, width, this.f4438b.top);
            this.f4437a.setBounds(rect);
            this.f4437a.draw(canvas);
        }
        if (this.f4441e) {
            rect.set(0, height - this.f4438b.bottom, width, height);
            this.f4437a.setBounds(rect);
            this.f4437a.draw(canvas);
        }
        if (this.f) {
            Rect rect2 = this.f4438b;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f4437a.setBounds(rect);
            this.f4437a.draw(canvas);
        }
        if (this.f4442g) {
            Rect rect3 = this.f4438b;
            rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
            this.f4437a.setBounds(rect);
            this.f4437a.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f4437a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f4437a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z4) {
        this.f4441e = z4;
    }

    public void setDrawLeftInsetForeground(boolean z4) {
        this.f = z4;
    }

    public void setDrawRightInsetForeground(boolean z4) {
        this.f4442g = z4;
    }

    public void setDrawTopInsetForeground(boolean z4) {
        this.f4440d = z4;
    }

    public void setScrimInsetForeground(Drawable drawable) {
        this.f4437a = drawable;
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f4439c = new Rect();
        this.f4440d = true;
        this.f4441e = true;
        this.f = true;
        this.f4442g = true;
        TypedArray typedArrayM = d0.m(context, attributeSet, z3.a.R, i3, R.style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f4437a = typedArrayM.getDrawable(0);
        typedArrayM.recycle();
        setWillNotDraw(true);
        a2.c cVar = new a2.c(14, this);
        WeakHashMap weakHashMap = a1.f9068a;
        o0.u(this, cVar);
    }

    public void a(g2 g2Var) {
    }
}
