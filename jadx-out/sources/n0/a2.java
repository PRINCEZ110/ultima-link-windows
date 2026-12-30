package n0;

import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public class a2 extends z1 {
    public e0.c m;

    public a2(g2 g2Var, WindowInsets windowInsets) {
        super(g2Var, windowInsets);
        this.m = null;
    }

    @Override // n0.e2
    public g2 b() {
        return g2.h(null, this.f9164c.consumeStableInsets());
    }

    @Override // n0.e2
    public g2 c() {
        return g2.h(null, this.f9164c.consumeSystemWindowInsets());
    }

    @Override // n0.e2
    public final e0.c h() {
        if (this.m == null) {
            WindowInsets windowInsets = this.f9164c;
            this.m = e0.c.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.m;
    }

    @Override // n0.e2
    public boolean m() {
        return this.f9164c.isConsumed();
    }

    @Override // n0.e2
    public void q(e0.c cVar) {
        this.m = cVar;
    }
}
