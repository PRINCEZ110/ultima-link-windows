package com.google.android.material.progressindicator;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import com.yscoco.lib.util.LicenseUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import n0.a1;
import n0.l0;
import u3.f;
import u4.a;
import u4.b;
import u4.c;
import u4.d;
import u4.j;
import u4.l;
import u4.m;
import u4.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseProgressIndicator<S extends d> extends ProgressBar {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f4654l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f4655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f4659e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f4661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f4662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f4663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f4664k;

    public BaseProgressIndicator(Context context, AttributeSet attributeSet, int i3, int i6) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_MaterialComponents_ProgressIndicator), attributeSet, i3);
        this.f = false;
        this.f4660g = 4;
        this.f4661h = new b(this, 0);
        this.f4662i = new b(this, 1);
        this.f4663j = new c(this, 0);
        this.f4664k = new c(this, 1);
        Context context2 = getContext();
        this.f4655a = a(context2, attributeSet);
        d0.b(context2, attributeSet, i3, i6);
        int[] iArr = z3.a.f11166d;
        d0.c(context2, attributeSet, iArr, i3, i6, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i3, i6);
        typedArrayObtainStyledAttributes.getInt(5, -1);
        this.f4658d = Math.min(typedArrayObtainStyledAttributes.getInt(3, -1), LicenseUtil.VALIDATE_LINE);
        typedArrayObtainStyledAttributes.recycle();
        this.f4659e = new a();
        this.f4657c = true;
    }

    private m getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().f10581l;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().f10563l;
    }

    public abstract d a(Context context, AttributeSet attributeSet);

    public void b(int i3) {
        if (!isIndeterminate()) {
            super.setProgress(i3);
            if (getProgressDrawable() != null) {
                getProgressDrawable().jumpToCurrentState();
                return;
            }
            return;
        }
        if (getProgressDrawable() != null) {
            this.f4656b = i3;
            this.f = true;
            if (getIndeterminateDrawable().isVisible()) {
                a aVar = this.f4659e;
                ContentResolver contentResolver = getContext().getContentResolver();
                aVar.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    getIndeterminateDrawable().m.n();
                    return;
                }
            }
            this.f4663j.a(getIndeterminateDrawable());
        }
    }

    public final boolean c() {
        WeakHashMap weakHashMap = a1.f9068a;
        if (!l0.b(this) || getWindowVisibility() != 0) {
            return false;
        }
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f4655a.f;
    }

    public int[] getIndicatorColor() {
        return this.f4655a.f10540c;
    }

    public int getShowAnimationBehavior() {
        return this.f4655a.f10542e;
    }

    public int getTrackColor() {
        return this.f4655a.f10541d;
    }

    public int getTrackCornerRadius() {
        return this.f4655a.f10539b;
    }

    public int getTrackThickness() {
        return this.f4655a.f10538a;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m.m(this.f4663j);
        }
        j progressDrawable = getProgressDrawable();
        c cVar = this.f4664k;
        if (progressDrawable != null) {
            j progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.f == null) {
                progressDrawable2.f = new ArrayList();
            }
            if (!progressDrawable2.f.contains(cVar)) {
                progressDrawable2.f.add(cVar);
            }
        }
        if (getIndeterminateDrawable() != null) {
            n indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.f == null) {
                indeterminateDrawable.f = new ArrayList();
            }
            if (!indeterminateDrawable.f.contains(cVar)) {
                indeterminateDrawable.f.add(cVar);
            }
        }
        if (c()) {
            if (this.f4658d > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f4662i);
        removeCallbacks(this.f4661h);
        ((l) getCurrentDrawable()).e(false, false, false);
        n indeterminateDrawable = getIndeterminateDrawable();
        c cVar = this.f4664k;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().g(cVar);
            getIndeterminateDrawable().m.r();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().g(cVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i3, int i6) {
        try {
            m currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.e() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i3) : currentDrawingDelegate.e() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.d() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i6) : currentDrawingDelegate.d() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        boolean z4 = i3 == 0;
        if (this.f4657c) {
            ((l) getCurrentDrawable()).e(c(), false, z4);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        if (this.f4657c) {
            ((l) getCurrentDrawable()).e(c(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(a aVar) {
        this.f4659e = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f10572c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f10572c = aVar;
        }
    }

    public void setHideAnimationBehavior(int i3) {
        this.f4655a.f = i3;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z4) {
        try {
            if (z4 == isIndeterminate()) {
                return;
            }
            l lVar = (l) getCurrentDrawable();
            if (lVar != null) {
                lVar.e(false, false, false);
            }
            super.setIndeterminate(z4);
            l lVar2 = (l) getCurrentDrawable();
            if (lVar2 != null) {
                lVar2.e(c(), false, false);
            }
            if ((lVar2 instanceof n) && c()) {
                ((n) lVar2).m.p();
            }
            this.f = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof n)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((l) drawable).e(false, false, false);
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{f.o(getContext(), R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f4655a.f10540c = iArr;
        getIndeterminateDrawable().m.l();
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i3) {
        if (isIndeterminate()) {
            return;
        }
        b(i3);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof j)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            j jVar = (j) drawable;
            jVar.e(false, false, false);
            super.setProgressDrawable(jVar);
            jVar.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        }
    }

    public void setShowAnimationBehavior(int i3) {
        this.f4655a.f10542e = i3;
        invalidate();
    }

    public void setTrackColor(int i3) {
        d dVar = this.f4655a;
        if (dVar.f10541d != i3) {
            dVar.f10541d = i3;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i3) {
        d dVar = this.f4655a;
        if (dVar.f10539b != i3) {
            dVar.f10539b = Math.min(i3, dVar.f10538a / 2);
        }
    }

    public void setTrackThickness(int i3) {
        d dVar = this.f4655a;
        if (dVar.f10538a != i3) {
            dVar.f10538a = i3;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i3) {
        if (i3 != 0 && i3 != 4 && i3 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f4660g = i3;
    }

    @Override // android.widget.ProgressBar
    public n getIndeterminateDrawable() {
        return (n) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public j getProgressDrawable() {
        return (j) super.getProgressDrawable();
    }
}
