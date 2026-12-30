package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b2.i;
import j4.d;
import j4.e;

/* JADX INFO: loaded from: classes.dex */
public class CircularRevealCoordinatorLayout extends CoordinatorLayout implements e {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final i f4230y;

    public CircularRevealCoordinatorLayout(Context context) {
        this(context, null);
    }

    @Override // j4.e
    public final void d() {
        this.f4230y.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        i iVar = this.f4230y;
        if (iVar != null) {
            iVar.b(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // j4.e
    public final void e(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // j4.e
    public final void f() {
        this.f4230y.getClass();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.f4230y.f;
    }

    @Override // j4.e
    public int getCircularRevealScrimColor() {
        return ((Paint) this.f4230y.f2610d).getColor();
    }

    @Override // j4.e
    public d getRevealInfo() {
        return this.f4230y.c();
    }

    @Override // j4.e
    public final boolean h() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        i iVar = this.f4230y;
        return iVar != null ? iVar.d() : super.isOpaque();
    }

    @Override // j4.e
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f4230y.g(drawable);
    }

    @Override // j4.e
    public void setCircularRevealScrimColor(int i3) {
        this.f4230y.h(i3);
    }

    @Override // j4.e
    public void setRevealInfo(d dVar) {
        this.f4230y.i(dVar);
    }

    public CircularRevealCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4230y = new i((e) this);
    }
}
