package n0;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class w1 extends y1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f9151c;

    public w1() {
        this.f9151c = v1.a();
    }

    @Override // n0.y1
    public g2 b() {
        a();
        g2 g2VarH = g2.h(null, this.f9151c.build());
        g2VarH.f9096a.o(this.f9154b);
        return g2VarH;
    }

    @Override // n0.y1
    public void d(e0.c cVar) {
        this.f9151c.setMandatorySystemGestureInsets(cVar.d());
    }

    @Override // n0.y1
    public void e(e0.c cVar) {
        this.f9151c.setStableInsets(cVar.d());
    }

    @Override // n0.y1
    public void f(e0.c cVar) {
        this.f9151c.setSystemGestureInsets(cVar.d());
    }

    @Override // n0.y1
    public void g(e0.c cVar) {
        this.f9151c.setSystemWindowInsets(cVar.d());
    }

    @Override // n0.y1
    public void h(e0.c cVar) {
        this.f9151c.setTappableElementInsets(cVar.d());
    }

    public w1(g2 g2Var) {
        WindowInsets.Builder builderA;
        super(g2Var);
        WindowInsets windowInsetsG = g2Var.g();
        if (windowInsetsG != null) {
            builderA = v1.b(windowInsetsG);
        } else {
            builderA = v1.a();
        }
        this.f9151c = builderA;
    }
}
