package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n1 f1795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f1796c;

    public /* synthetic */ m1(k kVar, n1 n1Var, int i3) {
        this.f1794a = i3;
        this.f1796c = kVar;
        this.f1795b = n1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1794a) {
            case 0:
                ArrayList arrayList = this.f1796c.f1775b;
                n1 n1Var = this.f1795b;
                if (arrayList.contains(n1Var)) {
                    n1Var.f1800a.a(n1Var.f1802c.mView);
                }
                break;
            default:
                k kVar = this.f1796c;
                ArrayList arrayList2 = kVar.f1775b;
                n1 n1Var2 = this.f1795b;
                arrayList2.remove(n1Var2);
                kVar.f1776c.remove(n1Var2);
                break;
        }
    }
}
