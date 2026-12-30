package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s0 f1812b;

    public q0(s0 s0Var, int i3) {
        this.f1812b = s0Var;
        this.f1811a = i3;
    }

    @Override // androidx.fragment.app.p0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        s0 s0Var = this.f1812b;
        Fragment fragment = s0Var.f1835q;
        int i3 = this.f1811a;
        if (fragment == null || i3 >= 0 || !fragment.getChildFragmentManager().H()) {
            return s0Var.I(arrayList, arrayList2, i3, 1);
        }
        return false;
    }
}
