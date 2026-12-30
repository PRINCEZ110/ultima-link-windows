package n0;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {
    public static g2 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        g2 g2VarH = g2.h(null, rootWindowInsets);
        e2 e2Var = g2VarH.f9096a;
        e2Var.p(g2VarH);
        e2Var.d(view.getRootView());
        return g2VarH;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i3) {
        view.setScrollIndicators(i3);
    }

    public static void d(View view, int i3, int i6) {
        view.setScrollIndicators(i3, i6);
    }
}
