package n0;

/* JADX INFO: loaded from: classes.dex */
public abstract class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g2 f9153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e0.c[] f9154b;

    public y1() {
        this(new g2());
    }

    public final void a() {
        e0.c[] cVarArr = this.f9154b;
        if (cVarArr != null) {
            e0.c cVarF = cVarArr[0];
            e0.c cVarF2 = cVarArr[1];
            g2 g2Var = this.f9153a;
            if (cVarF2 == null) {
                cVarF2 = g2Var.f9096a.f(2);
            }
            if (cVarF == null) {
                cVarF = g2Var.f9096a.f(1);
            }
            g(e0.c.a(cVarF, cVarF2));
            e0.c cVar = this.f9154b[m2.a.A(16)];
            if (cVar != null) {
                f(cVar);
            }
            e0.c cVar2 = this.f9154b[m2.a.A(32)];
            if (cVar2 != null) {
                d(cVar2);
            }
            e0.c cVar3 = this.f9154b[m2.a.A(64)];
            if (cVar3 != null) {
                h(cVar3);
            }
        }
    }

    public abstract g2 b();

    public void c(int i3, e0.c cVar) {
        if (this.f9154b == null) {
            this.f9154b = new e0.c[9];
        }
        for (int i6 = 1; i6 <= 256; i6 <<= 1) {
            if ((i3 & i6) != 0) {
                this.f9154b[m2.a.A(i6)] = cVar;
            }
        }
    }

    public abstract void e(e0.c cVar);

    public abstract void g(e0.c cVar);

    public y1(g2 g2Var) {
        this.f9153a = g2Var;
    }

    public void d(e0.c cVar) {
    }

    public void f(e0.c cVar) {
    }

    public void h(e0.c cVar) {
    }
}
