package com.google.android.material.circularreveal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import b2.i;
import j4.d;
import j4.e;

/* JADX INFO: loaded from: classes.dex */
public class CircularRevealFrameLayout extends FrameLayout implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f4225a;

    public CircularRevealFrameLayout(Context context) {
        this(context, null);
    }

    @Override // j4.e
    public final void d() {
        this.f4225a.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        i iVar = this.f4225a;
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
        this.f4225a.getClass();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.f4225a.f;
    }

    @Override // j4.e
    public int getCircularRevealScrimColor() {
        return ((Paint) this.f4225a.f2610d).getColor();
    }

    @Override // j4.e
    public d getRevealInfo() {
        return this.f4225a.c();
    }

    @Override // j4.e
    public final boolean h() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        i iVar = this.f4225a;
        return iVar != null ? iVar.d() : super.isOpaque();
    }

    @Override // j4.e
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f4225a.g(drawable);
    }

    @Override // j4.e
    public void setCircularRevealScrimColor(int i3) {
        this.f4225a.h(i3);
    }

    @Override // j4.e
    public void setRevealInfo(d dVar) {
        this.f4225a.i(dVar);
    }

    public CircularRevealFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4225a = new i((e) this);
    }
}
