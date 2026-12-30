package androidx.appcompat.app;

import android.view.ViewGroup;
import com.bluetrum.fota.OtaConstants;
import java.util.WeakHashMap;
import n0.a1;
import n0.h1;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f402b;

    public /* synthetic */ r(g0 g0Var, int i3) {
        this.f401a = i3;
        this.f402b = g0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i3 = this.f401a;
        g0 g0Var = this.f402b;
        switch (i3) {
            case 0:
                if ((g0Var.f315a0 & 1) != 0) {
                    g0Var.x(0);
                }
                if ((g0Var.f315a0 & OtaConstants.DEFAULT_BLOCK_SIZE) != 0) {
                    g0Var.x(108);
                }
                g0Var.Z = false;
                g0Var.f315a0 = 0;
                break;
            default:
                g0Var.f335w.showAtLocation(g0Var.f334v, 55, 0, 0);
                h1 h1Var = g0Var.f337y;
                if (h1Var != null) {
                    h1Var.b();
                }
                if (g0Var.f338z && (viewGroup = g0Var.A) != null) {
                    WeakHashMap weakHashMap = a1.f9068a;
                    if (n0.l0.c(viewGroup)) {
                        g0Var.f334v.setAlpha(0.0f);
                        h1 h1VarA = a1.a(g0Var.f334v);
                        h1VarA.a(1.0f);
                        g0Var.f337y = h1VarA;
                        h1VarA.d(new u(0, this));
                    }
                }
                g0Var.f334v.setAlpha(1.0f);
                g0Var.f334v.setVisibility(0);
                break;
        }
    }
}
