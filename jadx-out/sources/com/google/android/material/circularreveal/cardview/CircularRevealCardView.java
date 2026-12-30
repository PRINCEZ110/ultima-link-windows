package com.google.android.material.circularreveal.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import b2.i;
import com.google.android.material.card.MaterialCardView;
import j4.d;
import j4.e;

/* JADX INFO: loaded from: classes.dex */
public class CircularRevealCardView extends MaterialCardView implements e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i f4229o;

    public CircularRevealCardView(Context context) {
        this(context, null);
    }

    @Override // j4.e
    public final void d() {
        this.f4229o.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        i iVar = this.f4229o;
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
        this.f4229o.getClass();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return (Drawable) this.f4229o.f;
    }

    @Override // j4.e
    public int getCircularRevealScrimColor() {
        return ((Paint) this.f4229o.f2610d).getColor();
    }

    @Override // j4.e
    public d getRevealInfo() {
        return this.f4229o.c();
    }

    @Override // j4.e
    public final boolean h() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        i iVar = this.f4229o;
        return iVar != null ? iVar.d() : super.isOpaque();
    }

    @Override // j4.e
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f4229o.g(drawable);
    }

    @Override // j4.e
    public void setCircularRevealScrimColor(int i3) {
        this.f4229o.h(i3);
    }

    @Override // j4.e
    public void setRevealInfo(d dVar) {
        this.f4229o.i(dVar);
    }

    public CircularRevealCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4229o = new i((e) this);
    }
}
