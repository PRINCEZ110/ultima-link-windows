package androidx.appcompat.widget;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g2 f739b;

    public /* synthetic */ c2(g2 g2Var, int i3) {
        this.f738a = i3;
        this.f739b = g2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f738a;
        g2 g2Var = this.f739b;
        switch (i3) {
            case 0:
                u1 u1Var = g2Var.f778c;
                if (u1Var != null) {
                    u1Var.setListSelectionHidden(true);
                    u1Var.requestLayout();
                }
                break;
            default:
                u1 u1Var2 = g2Var.f778c;
                if (u1Var2 != null) {
                    WeakHashMap weakHashMap = n0.a1.f9068a;
                    if (n0.l0.b(u1Var2) && g2Var.f778c.getCount() > g2Var.f778c.getChildCount() && g2Var.f778c.getChildCount() <= g2Var.m) {
                        g2Var.f799z.setInputMethodMode(2);
                        g2Var.d();
                        break;
                    }
                }
                break;
        }
    }
}
