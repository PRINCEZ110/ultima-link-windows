package n0;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class e2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g2 f9086b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g2 f9087a;

    static {
        y1 w1Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            w1Var = new x1();
        } else {
            w1Var = i3 >= 29 ? new w1() : new u1();
        }
        f9086b = w1Var.b().f9096a.a().f9096a.b().f9096a.c();
    }

    public e2(g2 g2Var) {
        this.f9087a = g2Var;
    }

    public g2 a() {
        return this.f9087a;
    }

    public g2 b() {
        return this.f9087a;
    }

    public g2 c() {
        return this.f9087a;
    }

    public l e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return n() == e2Var.n() && m() == e2Var.m() && m0.b.a(j(), e2Var.j()) && m0.b.a(h(), e2Var.h()) && m0.b.a(e(), e2Var.e());
    }

    public e0.c f(int i3) {
        return e0.c.f8372e;
    }

    public e0.c g() {
        return j();
    }

    public e0.c h() {
        return e0.c.f8372e;
    }

    public int hashCode() {
        return m0.b.b(Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e());
    }

    public e0.c i() {
        return j();
    }

    public e0.c j() {
        return e0.c.f8372e;
    }

    public e0.c k() {
        return j();
    }

    public g2 l(int i3, int i6, int i7, int i8) {
        return f9086b;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public void d(View view) {
    }

    public void o(e0.c[] cVarArr) {
    }

    public void p(g2 g2Var) {
    }

    public void q(e0.c cVar) {
    }
}
