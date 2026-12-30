package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s0 f2343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f2344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f2346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2347e;
    public long f;

    public static void b(s1 s1Var) {
        int i3 = s1Var.mFlags;
        if (!s1Var.isInvalid() && (i3 & 4) == 0) {
            s1Var.getOldPosition();
            s1Var.getAdapterPosition();
        }
    }

    public abstract boolean a(s1 s1Var, s1 s1Var2, y0 y0Var, y0 y0Var2);

    public final void c(s1 s1Var) {
        s0 s0Var = this.f2343a;
        if (s0Var != null) {
            RecyclerView recyclerView = s0Var.f2287a;
            boolean z4 = true;
            s1Var.setIsRecyclable(true);
            if (s1Var.mShadowedHolder != null && s1Var.mShadowingHolder == null) {
                s1Var.mShadowedHolder = null;
            }
            s1Var.mShadowingHolder = null;
            if (s1Var.shouldBeKeptAsChild()) {
                return;
            }
            View view = s1Var.itemView;
            j1 j1Var = recyclerView.f2002b;
            recyclerView.e0();
            androidx.appcompat.app.u0 u0Var = recyclerView.f2008e;
            i iVar = (i) u0Var.f423c;
            s0 s0Var2 = (s0) u0Var.f422b;
            int iIndexOfChild = s0Var2.f2287a.indexOfChild(view);
            if (iIndexOfChild == -1) {
                u0Var.N(view);
            } else if (iVar.d(iIndexOfChild)) {
                iVar.f(iIndexOfChild);
                u0Var.N(view);
                s0Var2.h(iIndexOfChild);
            } else {
                z4 = false;
            }
            if (z4) {
                s1 s1VarJ = RecyclerView.J(view);
                j1Var.j(s1VarJ);
                j1Var.g(s1VarJ);
            }
            recyclerView.f0(!z4);
            if (z4 || !s1Var.isTmpDetached()) {
                return;
            }
            recyclerView.removeDetachedView(s1Var.itemView, false);
        }
    }

    public abstract void d(s1 s1Var);

    public abstract void e();

    public abstract boolean f();
}
