package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f977a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p3 f980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p3 f981e;
    public p3 f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f979c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f978b = a0.a();

    public x(View view) {
        this.f977a = view;
    }

    public final void a() {
        View view = this.f977a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f980d != null) {
                if (this.f == null) {
                    this.f = new p3();
                }
                p3 p3Var = this.f;
                p3Var.f924a = null;
                p3Var.f927d = false;
                p3Var.f925b = null;
                p3Var.f926c = false;
                WeakHashMap weakHashMap = n0.a1.f9068a;
                ColorStateList colorStateListG = n0.o0.g(view);
                if (colorStateListG != null) {
                    p3Var.f927d = true;
                    p3Var.f924a = colorStateListG;
                }
                PorterDuff.Mode modeH = n0.o0.h(view);
                if (modeH != null) {
                    p3Var.f926c = true;
                    p3Var.f925b = modeH;
                }
                if (p3Var.f927d || p3Var.f926c) {
                    a0.e(background, p3Var, view.getDrawableState());
                    return;
                }
            }
            p3 p3Var2 = this.f981e;
            if (p3Var2 != null) {
                a0.e(background, p3Var2, view.getDrawableState());
                return;
            }
            p3 p3Var3 = this.f980d;
            if (p3Var3 != null) {
                a0.e(background, p3Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList b() {
        p3 p3Var = this.f981e;
        if (p3Var != null) {
            return p3Var.f924a;
        }
        return null;
    }

    public final PorterDuff.Mode c() {
        p3 p3Var = this.f981e;
        if (p3Var != null) {
            return p3Var.f925b;
        }
        return null;
    }

    public final void d(AttributeSet attributeSet, int i3) {
        ColorStateList colorStateListF;
        View view = this.f977a;
        Context context = view.getContext();
        int[] iArr = e.a.C;
        androidx.appcompat.app.u0 u0VarJ = androidx.appcompat.app.u0.J(context, attributeSet, iArr, i3);
        TypedArray typedArray = (TypedArray) u0VarJ.f423c;
        View view2 = this.f977a;
        n0.a1.o(view2, view2.getContext(), iArr, attributeSet, (TypedArray) u0VarJ.f423c, i3);
        try {
            if (typedArray.hasValue(0)) {
                this.f979c = typedArray.getResourceId(0, -1);
                a0 a0Var = this.f978b;
                Context context2 = view.getContext();
                int i6 = this.f979c;
                synchronized (a0Var) {
                    colorStateListF = a0Var.f728a.f(context2, i6);
                }
                if (colorStateListF != null) {
                    g(colorStateListF);
                }
            }
            if (typedArray.hasValue(1)) {
                n0.o0.q(view, u0VarJ.x(1));
            }
            if (typedArray.hasValue(2)) {
                n0.o0.r(view, o1.c(typedArray.getInt(2, -1), null));
            }
            u0VarJ.L();
        } catch (Throwable th) {
            u0VarJ.L();
            throw th;
        }
    }

    public final void e() {
        this.f979c = -1;
        g(null);
        a();
    }

    public final void f(int i3) {
        ColorStateList colorStateListF;
        this.f979c = i3;
        a0 a0Var = this.f978b;
        if (a0Var != null) {
            Context context = this.f977a.getContext();
            synchronized (a0Var) {
                colorStateListF = a0Var.f728a.f(context, i3);
            }
        } else {
            colorStateListF = null;
        }
        g(colorStateListF);
        a();
    }

    public final void g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f980d == null) {
                this.f980d = new p3();
            }
            p3 p3Var = this.f980d;
            p3Var.f924a = colorStateList;
            p3Var.f927d = true;
        } else {
            this.f980d = null;
        }
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f981e == null) {
            this.f981e = new p3();
        }
        p3 p3Var = this.f981e;
        p3Var.f924a = colorStateList;
        p3Var.f927d = true;
        a();
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f981e == null) {
            this.f981e = new p3();
        }
        p3 p3Var = this.f981e;
        p3Var.f925b = mode;
        p3Var.f926c = true;
        a();
    }
}
