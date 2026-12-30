package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class p0 extends f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f2256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v1 f2257b = new v1(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n0 f2258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n0 f2259d;

    public static int c(View view, androidx.emoji2.text.g gVar) {
        return ((gVar.c(view) / 2) + gVar.e(view)) - ((gVar.l() / 2) + gVar.k());
    }

    public static View d(d1 d1Var, androidx.emoji2.text.g gVar) {
        int iV = d1Var.v();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iL = (gVar.l() / 2) + gVar.k();
        int i3 = Integer.MAX_VALUE;
        for (int i6 = 0; i6 < iV; i6++) {
            View viewU = d1Var.u(i6);
            int iAbs = Math.abs(((gVar.c(viewU) / 2) + gVar.e(viewU)) - iL);
            if (iAbs < i3) {
                view = viewU;
                i3 = iAbs;
            }
        }
        return view;
    }

    public final void a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f2256a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        v1 v1Var = this.f2257b;
        if (recyclerView2 != null) {
            ArrayList arrayList = recyclerView2.i0;
            if (arrayList != null) {
                arrayList.remove(v1Var);
            }
            this.f2256a.setOnFlingListener(null);
        }
        this.f2256a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.f2256a.h(v1Var);
            this.f2256a.setOnFlingListener(this);
            new Scroller(this.f2256a.getContext(), new DecelerateInterpolator());
            h();
        }
    }

    public final int[] b(d1 d1Var, View view) {
        int[] iArr = new int[2];
        if (d1Var.d()) {
            iArr[0] = c(view, f(d1Var));
        } else {
            iArr[0] = 0;
        }
        if (d1Var.e()) {
            iArr[1] = c(view, g(d1Var));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public View e(d1 d1Var) {
        if (d1Var.e()) {
            return d(d1Var, g(d1Var));
        }
        if (d1Var.d()) {
            return d(d1Var, f(d1Var));
        }
        return null;
    }

    public final androidx.emoji2.text.g f(d1 d1Var) {
        n0 n0Var = this.f2259d;
        if (n0Var == null || ((d1) n0Var.f1586b) != d1Var) {
            this.f2259d = new n0(d1Var, 0);
        }
        return this.f2259d;
    }

    public final androidx.emoji2.text.g g(d1 d1Var) {
        n0 n0Var = this.f2258c;
        if (n0Var == null || ((d1) n0Var.f1586b) != d1Var) {
            this.f2258c = new n0(d1Var, 1);
        }
        return this.f2258c;
    }

    public final void h() {
        d1 layoutManager;
        View viewE;
        RecyclerView recyclerView = this.f2256a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewE = e(layoutManager)) == null) {
            return;
        }
        int[] iArrB = b(layoutManager, viewE);
        int i3 = iArrB[0];
        if (i3 == 0 && iArrB[1] == 0) {
            return;
        }
        this.f2256a.c0(i3, iArrB[1], false);
    }
}
