package t4;

import a0.u;
import android.view.View;
import android.widget.EditText;
import c3.m;
import com.google.android.material.internal.f0;
import com.google.android.material.internal.g0;
import com.google.android.material.navigationrail.NavigationRailView;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n0.a1;
import n0.e2;
import n0.g2;
import n0.i0;
import n0.j0;
import okhttp3.d0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10355a;

    public synchronized void a(d0 d0Var) {
        ((LinkedHashSet) this.f10355a).remove(d0Var);
    }

    @Override // com.google.android.material.internal.f0
    public g2 t(View view, g2 g2Var, g0 g0Var) {
        boolean zB;
        boolean zB2;
        e2 e2Var = g2Var.f9096a;
        NavigationRailView navigationRailView = (NavigationRailView) this.f10355a;
        Boolean bool = navigationRailView.f4652i;
        if (bool != null) {
            zB = bool.booleanValue();
        } else {
            WeakHashMap weakHashMap = a1.f9068a;
            zB = i0.b(navigationRailView);
        }
        if (zB) {
            g0Var.f4510b += e2Var.f(7).f8374b;
        }
        Boolean bool2 = navigationRailView.f4653j;
        if (bool2 != null) {
            zB2 = bool2.booleanValue();
        } else {
            WeakHashMap weakHashMap2 = a1.f9068a;
            zB2 = i0.b(navigationRailView);
        }
        if (zB2) {
            g0Var.f4512d += e2Var.f(7).f8376d;
        }
        WeakHashMap weakHashMap3 = a1.f9068a;
        boolean z4 = j0.d(view) == 1;
        int iB = g2Var.b();
        int iC = g2Var.c();
        int i3 = g0Var.f4509a;
        if (z4) {
            iB = iC;
        }
        int i6 = i3 + iB;
        g0Var.f4509a = i6;
        j0.k(view, i6, g0Var.f4510b, g0Var.f4511c, g0Var.f4512d);
        return g2Var;
    }

    public b(n3.b bVar) {
        m.d(bVar);
        this.f10355a = bVar;
    }

    public b() {
        this.f10355a = new LinkedHashSet();
    }

    public b(EditText editText) {
        this.f10355a = new u(editText);
    }
}
