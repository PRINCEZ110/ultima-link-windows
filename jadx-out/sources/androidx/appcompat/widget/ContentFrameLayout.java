package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TypedValue f616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TypedValue f617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TypedValue f619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f620e;
    public TypedValue f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j1 f622h;

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f620e == null) {
            this.f620e = new TypedValue();
        }
        return this.f620e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f == null) {
            this.f = new TypedValue();
        }
        return this.f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f618c == null) {
            this.f618c = new TypedValue();
        }
        return this.f618c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f619d == null) {
            this.f619d = new TypedValue();
        }
        return this.f619d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f616a == null) {
            this.f616a = new TypedValue();
        }
        return this.f616a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f617b == null) {
            this.f617b = new TypedValue();
        }
        return this.f617b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j1 j1Var = this.f622h;
        if (j1Var != null) {
            j1Var.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        m mVar;
        super.onDetachedFromWindow();
        j1 j1Var = this.f622h;
        if (j1Var != null) {
            androidx.appcompat.app.g0 g0Var = ((androidx.appcompat.app.t) j1Var).f415a;
            k1 k1Var = g0Var.f330r;
            if (k1Var != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) k1Var;
                actionBarOverlayLayout.k();
                ActionMenuView actionMenuView = ((z3) actionBarOverlayLayout.f519e).f1022a.f693a;
                if (actionMenuView != null && (mVar = actionMenuView.f544t) != null) {
                    mVar.d();
                    g gVar = mVar.f873u;
                    if (gVar != null && gVar.b()) {
                        gVar.f8828i.dismiss();
                    }
                }
            }
            if (g0Var.f335w != null) {
                g0Var.f325l.getDecorView().removeCallbacks(g0Var.f336x);
                if (g0Var.f335w.isShowing()) {
                    try {
                        g0Var.f335w.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                g0Var.f335w = null;
            }
            n0.h1 h1Var = g0Var.f337y;
            if (h1Var != null) {
                h1Var.b();
            }
            j.k kVar = g0Var.B(0).f304h;
            if (kVar != null) {
                kVar.c(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        int iMakeMeasureSpec;
        boolean z4;
        int iMakeMeasureSpec2;
        int i7;
        int i8;
        float fraction;
        int i9;
        int i10;
        float fraction2;
        int i11;
        int i12;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z6 = true;
        boolean z7 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i6);
        Rect rect = this.f621g;
        if (mode != Integer.MIN_VALUE) {
            iMakeMeasureSpec = i3;
            z4 = false;
        } else {
            TypedValue typedValue = z7 ? this.f619d : this.f618c;
            if (typedValue == null || (i11 = typedValue.type) == 0) {
                iMakeMeasureSpec = i3;
                z4 = false;
            } else {
                if (i11 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i11 == 6) {
                        int i13 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i13, i13);
                    } else {
                        i12 = 0;
                    }
                    if (i12 > 0) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i12 - (rect.left + rect.right), View.MeasureSpec.getSize(i3)), 1073741824);
                        z4 = true;
                    } else {
                        iMakeMeasureSpec = i3;
                        z4 = false;
                    }
                }
                i12 = (int) fraction3;
                if (i12 > 0) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i12 - (rect.left + rect.right), View.MeasureSpec.getSize(i3)), 1073741824);
                    z4 = true;
                } else {
                    iMakeMeasureSpec = i3;
                    z4 = false;
                }
            }
        }
        if (mode2 != Integer.MIN_VALUE) {
            iMakeMeasureSpec2 = i6;
        } else {
            TypedValue typedValue2 = z7 ? this.f620e : this.f;
            if (typedValue2 == null || (i9 = typedValue2.type) == 0) {
                iMakeMeasureSpec2 = i6;
            } else {
                if (i9 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i9 == 6) {
                        int i14 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i14, i14);
                    } else {
                        i10 = 0;
                    }
                    if (i10 > 0) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i10 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i6)), 1073741824);
                    } else {
                        iMakeMeasureSpec2 = i6;
                    }
                }
                i10 = (int) fraction2;
                if (i10 > 0) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min(i10 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i6)), 1073741824);
                } else {
                    iMakeMeasureSpec2 = i6;
                }
            }
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z4 || mode != Integer.MIN_VALUE) {
            z6 = false;
        } else {
            TypedValue typedValue3 = z7 ? this.f617b : this.f616a;
            if (typedValue3 == null || (i7 = typedValue3.type) == 0) {
                z6 = false;
            } else {
                if (i7 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i7 == 6) {
                        int i15 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i15, i15);
                    } else {
                        i8 = 0;
                    }
                    if (i8 > 0) {
                        i8 -= rect.left + rect.right;
                    }
                    if (measuredWidth < i8) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                    } else {
                        z6 = false;
                    }
                }
                i8 = (int) fraction;
                if (i8 > 0) {
                    i8 -= rect.left + rect.right;
                }
                if (measuredWidth < i8) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                } else {
                    z6 = false;
                }
            }
        }
        if (z6) {
            super.onMeasure(iMakeMeasureSpec3, iMakeMeasureSpec2);
        }
    }

    public void setAttachListener(j1 j1Var) {
        this.f622h = j1Var;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f621g = new Rect();
    }
}
