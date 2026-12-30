package n0;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class z1 extends e2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f9159h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f9160i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Class f9161j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Field f9162k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f9163l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f9164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e0.c[] f9165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e0.c f9166e;
    public g2 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e0.c f9167g;

    public z1(g2 g2Var, WindowInsets windowInsets) {
        super(g2Var);
        this.f9166e = null;
        this.f9164c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private e0.c r(int i3, boolean z4) {
        e0.c cVarA = e0.c.f8372e;
        for (int i6 = 1; i6 <= 256; i6 <<= 1) {
            if ((i3 & i6) != 0) {
                cVarA = e0.c.a(cVarA, s(i6, z4));
            }
        }
        return cVarA;
    }

    private e0.c t() {
        g2 g2Var = this.f;
        return g2Var != null ? g2Var.f9096a.h() : e0.c.f8372e;
    }

    private e0.c u(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f9159h) {
            v();
        }
        Method method = f9160i;
        if (method != null && f9161j != null && f9162k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f9162k.get(f9163l.get(objInvoke));
                if (rect != null) {
                    return e0.c.b(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e7) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e7.getMessage(), e7);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void v() {
        try {
            f9160i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f9161j = cls;
            f9162k = cls.getDeclaredField("mVisibleInsets");
            f9163l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f9162k.setAccessible(true);
            f9163l.setAccessible(true);
        } catch (ReflectiveOperationException e7) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e7.getMessage(), e7);
        }
        f9159h = true;
    }

    @Override // n0.e2
    public void d(View view) {
        e0.c cVarU = u(view);
        if (cVarU == null) {
            cVarU = e0.c.f8372e;
        }
        w(cVarU);
    }

    @Override // n0.e2
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f9167g, ((z1) obj).f9167g);
        }
        return false;
    }

    @Override // n0.e2
    public e0.c f(int i3) {
        return r(i3, false);
    }

    @Override // n0.e2
    public final e0.c j() {
        if (this.f9166e == null) {
            WindowInsets windowInsets = this.f9164c;
            this.f9166e = e0.c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f9166e;
    }

    @Override // n0.e2
    public g2 l(int i3, int i6, int i7, int i8) {
        y1 w1Var;
        g2 g2VarH = g2.h(null, this.f9164c);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 30) {
            w1Var = new x1(g2VarH);
        } else {
            w1Var = i9 >= 29 ? new w1(g2VarH) : new u1(g2VarH);
        }
        w1Var.g(g2.e(j(), i3, i6, i7, i8));
        w1Var.e(g2.e(h(), i3, i6, i7, i8));
        return w1Var.b();
    }

    @Override // n0.e2
    public boolean n() {
        return this.f9164c.isRound();
    }

    @Override // n0.e2
    public void o(e0.c[] cVarArr) {
        this.f9165d = cVarArr;
    }

    @Override // n0.e2
    public void p(g2 g2Var) {
        this.f = g2Var;
    }

    public e0.c s(int i3, boolean z4) {
        e0.c cVarH;
        int i6;
        if (i3 == 1) {
            return z4 ? e0.c.b(0, Math.max(t().f8374b, j().f8374b), 0, 0) : e0.c.b(0, j().f8374b, 0, 0);
        }
        if (i3 == 2) {
            if (z4) {
                e0.c cVarT = t();
                e0.c cVarH2 = h();
                return e0.c.b(Math.max(cVarT.f8373a, cVarH2.f8373a), 0, Math.max(cVarT.f8375c, cVarH2.f8375c), Math.max(cVarT.f8376d, cVarH2.f8376d));
            }
            e0.c cVarJ = j();
            g2 g2Var = this.f;
            cVarH = g2Var != null ? g2Var.f9096a.h() : null;
            int iMin = cVarJ.f8376d;
            if (cVarH != null) {
                iMin = Math.min(iMin, cVarH.f8376d);
            }
            return e0.c.b(cVarJ.f8373a, 0, cVarJ.f8375c, iMin);
        }
        e0.c cVar = e0.c.f8372e;
        if (i3 == 8) {
            e0.c[] cVarArr = this.f9165d;
            cVarH = cVarArr != null ? cVarArr[m2.a.A(8)] : null;
            if (cVarH != null) {
                return cVarH;
            }
            e0.c cVarJ2 = j();
            e0.c cVarT2 = t();
            int i7 = cVarJ2.f8376d;
            if (i7 > cVarT2.f8376d) {
                return e0.c.b(0, 0, 0, i7);
            }
            e0.c cVar2 = this.f9167g;
            return (cVar2 == null || cVar2.equals(cVar) || (i6 = this.f9167g.f8376d) <= cVarT2.f8376d) ? cVar : e0.c.b(0, 0, 0, i6);
        }
        if (i3 == 16) {
            return i();
        }
        if (i3 == 32) {
            return g();
        }
        if (i3 == 64) {
            return k();
        }
        if (i3 != 128) {
            return cVar;
        }
        g2 g2Var2 = this.f;
        l lVarE = g2Var2 != null ? g2Var2.f9096a.e() : e();
        if (lVarE == null) {
            return cVar;
        }
        int i8 = Build.VERSION.SDK_INT;
        return e0.c.b(i8 >= 28 ? k.d(lVarE.f9109a) : 0, i8 >= 28 ? k.f(lVarE.f9109a) : 0, i8 >= 28 ? k.e(lVarE.f9109a) : 0, i8 >= 28 ? k.c(lVarE.f9109a) : 0);
    }

    public void w(e0.c cVar) {
        this.f9167g = cVar;
    }
}
