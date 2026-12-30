package androidx.appcompat.app;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;
import n0.a1;

/* JADX INFO: loaded from: classes.dex */
public final class u extends u3.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f418n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f419o;

    public /* synthetic */ u(int i3, Object obj) {
        this.f418n = i3;
        this.f419o = obj;
    }

    @Override // n0.i1
    public final void a() {
        int i3 = this.f418n;
        Object obj = this.f419o;
        switch (i3) {
            case 0:
                g0 g0Var = ((r) obj).f402b;
                g0Var.f334v.setAlpha(1.0f);
                g0Var.f337y.d(null);
                g0Var.f337y = null;
                break;
            case 1:
                g0 g0Var2 = (g0) obj;
                g0Var2.f334v.setAlpha(1.0f);
                g0Var2.f337y.d(null);
                g0Var2.f337y = null;
                break;
            default:
                g0 g0Var3 = (g0) ((a0.u) obj).f39c;
                g0Var3.f334v.setVisibility(8);
                PopupWindow popupWindow = g0Var3.f335w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (g0Var3.f334v.getParent() instanceof View) {
                    View view = (View) g0Var3.f334v.getParent();
                    WeakHashMap weakHashMap = a1.f9068a;
                    n0.m0.c(view);
                }
                g0Var3.f334v.e();
                g0Var3.f337y.d(null);
                g0Var3.f337y = null;
                ViewGroup viewGroup = g0Var3.A;
                WeakHashMap weakHashMap2 = a1.f9068a;
                n0.m0.c(viewGroup);
                break;
        }
    }

    @Override // u3.f, n0.i1
    public void c() {
        int i3 = this.f418n;
        Object obj = this.f419o;
        switch (i3) {
            case 0:
                ((r) obj).f402b.f334v.setVisibility(0);
                break;
            case 1:
                g0 g0Var = (g0) obj;
                g0Var.f334v.setVisibility(0);
                if (g0Var.f334v.getParent() instanceof View) {
                    View view = (View) g0Var.f334v.getParent();
                    WeakHashMap weakHashMap = a1.f9068a;
                    n0.m0.c(view);
                }
                break;
        }
    }
}
