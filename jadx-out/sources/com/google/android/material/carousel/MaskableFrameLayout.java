package com.google.android.material.carousel;

import a4.a;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.app.x;
import h4.g;
import h4.h;
import h4.j;
import h4.l;
import h4.o;
import y4.a0;
import y4.p;
import y4.q;

/* JADX INFO: loaded from: classes.dex */
public class MaskableFrameLayout extends FrameLayout implements g, a0 {
    public static final /* synthetic */ int f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f4175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f4176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f4177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f4178e;

    public MaskableFrameLayout(Context context) {
        this(context, null);
    }

    public final void a() {
        p pVar;
        if (getWidth() == 0) {
            return;
        }
        float fB = a.b(0.0f, getWidth() / 2.0f, 0.0f, 1.0f, this.f4174a);
        float width = getWidth() - fB;
        float height = getHeight();
        RectF rectF = this.f4175b;
        rectF.set(fB, 0.0f, width, height);
        h hVar = this.f4177d;
        hVar.f8570c = rectF;
        if (!rectF.isEmpty() && (pVar = hVar.f8569b) != null) {
            q.f10979a.a(pVar, 1.0f, hVar.f8570c, null, hVar.f8571d);
        }
        hVar.a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        h hVar = this.f4177d;
        Path path = hVar.f8571d;
        if (!hVar.b() || path.isEmpty()) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public RectF getMaskRectF() {
        return this.f4175b;
    }

    public float getMaskXPercentage() {
        return this.f4174a;
    }

    public p getShapeAppearanceModel() {
        return this.f4176c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.f4178e;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            h hVar = this.f4177d;
            if (zBooleanValue != hVar.f8568a) {
                hVar.f8568a = zBooleanValue;
                hVar.a(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        h hVar = this.f4177d;
        this.f4178e = Boolean.valueOf(hVar.f8568a);
        if (true != hVar.f8568a) {
            hVar.f8568a = true;
            hVar.a(this);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i6, int i7, int i8) {
        super.onSizeChanged(i3, i6, i7, i8);
        a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF = this.f4175b;
        if (rectF.isEmpty() || motionEvent.getAction() != 0 || rectF.contains(motionEvent.getX(), motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setForceCompatClipping(boolean z4) {
        h hVar = this.f4177d;
        if (z4 != hVar.f8568a) {
            hVar.f8568a = z4;
            hVar.a(this);
        }
    }

    @Override // h4.g
    public void setMaskXPercentage(float f3) {
        float fC = m2.a.c(f3, 0.0f, 1.0f);
        if (this.f4174a != fC) {
            this.f4174a = fC;
            a();
        }
    }

    @Override // y4.a0
    public void setShapeAppearanceModel(p pVar) {
        p pVar2;
        p pVarH = pVar.h(new x(19));
        this.f4176c = pVarH;
        h hVar = this.f4177d;
        hVar.f8569b = pVarH;
        if (!hVar.f8570c.isEmpty() && (pVar2 = hVar.f8569b) != null) {
            q.f10979a.a(pVar2, 1.0f, hVar.f8570c, null, hVar.f8571d);
        }
        hVar.a(this);
    }

    public MaskableFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaskableFrameLayout(Context context, AttributeSet attributeSet, int i3) {
        h jVar;
        super(context, attributeSet, i3);
        this.f4174a = 0.0f;
        this.f4175b = new RectF();
        if (Build.VERSION.SDK_INT >= 33) {
            jVar = new l(this);
        } else {
            jVar = new j(this);
        }
        this.f4177d = jVar;
        this.f4178e = null;
        setShapeAppearanceModel(p.d(context, attributeSet, i3, 0).a());
    }

    public void setOnMaskChangedListener(o oVar) {
    }
}
