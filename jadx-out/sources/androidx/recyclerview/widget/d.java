package androidx.recyclerview.widget;

import android.view.View;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ExecutorService f2110b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f2109a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f2111c = new q(0);

    public static int a(p1 p1Var, androidx.emoji2.text.g gVar, View view, View view2, d1 d1Var, boolean z4) {
        if (d1Var.v() == 0 || p1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z4) {
            return Math.abs(d1.E(view) - d1.E(view2)) + 1;
        }
        return Math.min(gVar.l(), gVar.b(view2) - gVar.e(view));
    }

    public static int b(p1 p1Var, androidx.emoji2.text.g gVar, View view, View view2, d1 d1Var, boolean z4, boolean z6) {
        if (d1Var.v() == 0 || p1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z6 ? Math.max(0, (p1Var.b() - Math.max(d1.E(view), d1.E(view2))) - 1) : Math.max(0, Math.min(d1.E(view), d1.E(view2)));
        if (z4) {
            return Math.round((iMax * (Math.abs(gVar.b(view2) - gVar.e(view)) / (Math.abs(d1.E(view) - d1.E(view2)) + 1))) + (gVar.k() - gVar.e(view)));
        }
        return iMax;
    }

    public static int c(p1 p1Var, androidx.emoji2.text.g gVar, View view, View view2, d1 d1Var, boolean z4) {
        if (d1Var.v() == 0 || p1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z4) {
            return p1Var.b();
        }
        return (int) (((gVar.b(view2) - gVar.e(view)) / (Math.abs(d1.E(view) - d1.E(view2)) + 1)) * p1Var.b());
    }
}
