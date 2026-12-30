package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends f0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatSeekBar f804e;
    public Drawable f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f808j;

    public h0(AppCompatSeekBar appCompatSeekBar) {
        super(appCompatSeekBar);
        this.f805g = null;
        this.f806h = null;
        this.f807i = false;
        this.f808j = false;
        this.f804e = appCompatSeekBar;
    }

    @Override // androidx.appcompat.widget.f0
    public final void b(AttributeSet attributeSet, int i3) {
        super.b(attributeSet, i3);
        AppCompatSeekBar appCompatSeekBar = this.f804e;
        Context context = appCompatSeekBar.getContext();
        int[] iArr = e.a.f8353h;
        androidx.appcompat.app.u0 u0VarJ = androidx.appcompat.app.u0.J(context, attributeSet, iArr, i3);
        TypedArray typedArray = (TypedArray) u0VarJ.f423c;
        n0.a1.o(appCompatSeekBar, appCompatSeekBar.getContext(), iArr, attributeSet, (TypedArray) u0VarJ.f423c, i3);
        Drawable drawableZ = u0VarJ.z(0);
        if (drawableZ != null) {
            appCompatSeekBar.setThumb(drawableZ);
        }
        Drawable drawableY = u0VarJ.y(1);
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f = drawableY;
        if (drawableY != null) {
            drawableY.setCallback(appCompatSeekBar);
            f0.c.b(drawableY, n0.j0.d(appCompatSeekBar));
            if (drawableY.isStateful()) {
                drawableY.setState(appCompatSeekBar.getDrawableState());
            }
            f();
        }
        appCompatSeekBar.invalidate();
        if (typedArray.hasValue(3)) {
            this.f806h = o1.c(typedArray.getInt(3, -1), this.f806h);
            this.f808j = true;
        }
        if (typedArray.hasValue(2)) {
            this.f805g = u0VarJ.x(2);
            this.f807i = true;
        }
        u0VarJ.L();
        f();
    }

    public final void f() {
        Drawable drawable = this.f;
        if (drawable != null) {
            if (this.f807i || this.f808j) {
                Drawable drawableMutate = drawable.mutate();
                this.f = drawableMutate;
                if (this.f807i) {
                    f0.b.h(drawableMutate, this.f805g);
                }
                if (this.f808j) {
                    f0.b.i(this.f, this.f806h);
                }
                if (this.f.isStateful()) {
                    this.f.setState(this.f804e.getDrawableState());
                }
            }
        }
    }

    public final void g(Canvas canvas) {
        if (this.f != null) {
            AppCompatSeekBar appCompatSeekBar = this.f804e;
            int max = appCompatSeekBar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f.getIntrinsicWidth();
                int intrinsicHeight = this.f.getIntrinsicHeight();
                int i3 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i6 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f.setBounds(-i3, -i6, i3, i6);
                float width = ((appCompatSeekBar.getWidth() - appCompatSeekBar.getPaddingLeft()) - appCompatSeekBar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(appCompatSeekBar.getPaddingLeft(), appCompatSeekBar.getHeight() / 2);
                for (int i7 = 0; i7 <= max; i7++) {
                    this.f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
