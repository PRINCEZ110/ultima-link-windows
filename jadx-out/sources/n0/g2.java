package n0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g2 f9095b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e2 f9096a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f9095b = d2.f9084q;
        } else {
            f9095b = e2.f9086b;
        }
    }

    public g2(WindowInsets windowInsets) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            this.f9096a = new d2(this, windowInsets);
            return;
        }
        if (i3 >= 29) {
            this.f9096a = new c2(this, windowInsets);
        } else if (i3 >= 28) {
            this.f9096a = new b2(this, windowInsets);
        } else {
            this.f9096a = new a2(this, windowInsets);
        }
    }

    public static e0.c e(e0.c cVar, int i3, int i6, int i7, int i8) {
        int iMax = Math.max(0, cVar.f8373a - i3);
        int iMax2 = Math.max(0, cVar.f8374b - i6);
        int iMax3 = Math.max(0, cVar.f8375c - i7);
        int iMax4 = Math.max(0, cVar.f8376d - i8);
        return (iMax == i3 && iMax2 == i6 && iMax3 == i7 && iMax4 == i8) ? cVar : e0.c.b(iMax, iMax2, iMax3, iMax4);
    }

    public static g2 h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        g2 g2Var = new g2(windowInsets);
        if (view != null) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (l0.b(view)) {
                g2 g2VarA = p0.a(view);
                e2 e2Var = g2Var.f9096a;
                e2Var.p(g2VarA);
                e2Var.d(view.getRootView());
            }
        }
        return g2Var;
    }

    public final int a() {
        return this.f9096a.j().f8376d;
    }

    public final int b() {
        return this.f9096a.j().f8373a;
    }

    public final int c() {
        return this.f9096a.j().f8375c;
    }

    public final int d() {
        return this.f9096a.j().f8374b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g2) {
            return m0.b.a(this.f9096a, ((g2) obj).f9096a);
        }
        return false;
    }

    public final g2 f(int i3, int i6, int i7, int i8) {
        y1 w1Var;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 30) {
            w1Var = new x1(this);
        } else {
            w1Var = i9 >= 29 ? new w1(this) : new u1(this);
        }
        w1Var.g(e0.c.b(i3, i6, i7, i8));
        return w1Var.b();
    }

    public final WindowInsets g() {
        e2 e2Var = this.f9096a;
        if (e2Var instanceof z1) {
            return ((z1) e2Var).f9164c;
        }
        return null;
    }

    public final int hashCode() {
        e2 e2Var = this.f9096a;
        if (e2Var == null) {
            return 0;
        }
        return e2Var.hashCode();
    }

    public g2() {
        this.f9096a = new e2(this);
    }
}
