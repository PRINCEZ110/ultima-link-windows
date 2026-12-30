package n0;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class c2 extends b2 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e0.c f9079n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public e0.c f9080o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e0.c f9081p;

    public c2(g2 g2Var, WindowInsets windowInsets) {
        super(g2Var, windowInsets);
        this.f9079n = null;
        this.f9080o = null;
        this.f9081p = null;
    }

    @Override // n0.e2
    public e0.c g() {
        if (this.f9080o == null) {
            this.f9080o = e0.c.c(this.f9164c.getMandatorySystemGestureInsets());
        }
        return this.f9080o;
    }

    @Override // n0.e2
    public e0.c i() {
        if (this.f9079n == null) {
            this.f9079n = e0.c.c(this.f9164c.getSystemGestureInsets());
        }
        return this.f9079n;
    }

    @Override // n0.e2
    public e0.c k() {
        if (this.f9081p == null) {
            this.f9081p = e0.c.c(this.f9164c.getTappableElementInsets());
        }
        return this.f9081p;
    }

    @Override // n0.z1, n0.e2
    public g2 l(int i3, int i6, int i7, int i8) {
        return g2.h(null, this.f9164c.inset(i3, i6, i7, i8));
    }

    @Override // n0.a2, n0.e2
    public void q(e0.c cVar) {
    }
}
