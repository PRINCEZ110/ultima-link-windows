package androidx.appcompat.app;

import android.view.Window;
import androidx.appcompat.widget.j1;

/* JADX INFO: loaded from: classes.dex */
public final class t implements j1, j.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f415a;

    public /* synthetic */ t(g0 g0Var) {
        this.f415a = g0Var;
    }

    @Override // j.w
    public void a(j.k kVar, boolean z4) {
        f0 f0Var;
        j.k kVarK = kVar.k();
        int i3 = 0;
        boolean z6 = kVarK != kVar;
        if (z6) {
            kVar = kVarK;
        }
        g0 g0Var = this.f415a;
        f0[] f0VarArr = g0Var.L;
        int length = f0VarArr != null ? f0VarArr.length : 0;
        while (true) {
            if (i3 < length) {
                f0Var = f0VarArr[i3];
                if (f0Var != null && f0Var.f304h == kVar) {
                    break;
                } else {
                    i3++;
                }
            } else {
                f0Var = null;
                break;
            }
        }
        if (f0Var != null) {
            if (!z6) {
                g0Var.u(f0Var, z4);
            } else {
                g0Var.s(f0Var.f298a, f0Var, kVarK);
                g0Var.u(f0Var, true);
            }
        }
    }

    @Override // j.w
    public boolean e(j.k kVar) {
        Window.Callback callback;
        if (kVar != kVar.k()) {
            return true;
        }
        g0 g0Var = this.f415a;
        if (!g0Var.F || (callback = g0Var.f325l.getCallback()) == null || g0Var.Q) {
            return true;
        }
        callback.onMenuOpened(108, kVar);
        return true;
    }
}
