package androidx.appcompat.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class y3 extends u3.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f999n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1000o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1001p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f1002q;

    public y3(z3 z3Var, int i3) {
        this.f999n = 0;
        this.f1002q = z3Var;
        this.f1001p = i3;
        this.f1000o = false;
    }

    @Override // n0.i1
    public final void a() {
        switch (this.f999n) {
            case 0:
                if (!this.f1000o) {
                    ((z3) this.f1002q).f1022a.setVisibility(this.f1001p);
                }
                break;
            default:
                int i3 = this.f1001p + 1;
                this.f1001p = i3;
                i.k kVar = (i.k) this.f1002q;
                if (i3 == kVar.f8631a.size()) {
                    n0.i1 i1Var = kVar.f8634d;
                    if (i1Var != null) {
                        i1Var.a();
                    }
                    this.f1001p = 0;
                    this.f1000o = false;
                    kVar.f8635e = false;
                }
                break;
        }
    }

    @Override // u3.f, n0.i1
    public void b(View view) {
        switch (this.f999n) {
            case 0:
                this.f1000o = true;
                break;
        }
    }

    @Override // u3.f, n0.i1
    public final void c() {
        switch (this.f999n) {
            case 0:
                ((z3) this.f1002q).f1022a.setVisibility(0);
                break;
            default:
                if (!this.f1000o) {
                    this.f1000o = true;
                    n0.i1 i1Var = ((i.k) this.f1002q).f8634d;
                    if (i1Var != null) {
                        i1Var.c();
                    }
                    break;
                }
                break;
        }
    }

    public y3(i.k kVar) {
        this.f999n = 1;
        this.f1002q = kVar;
        this.f1000o = false;
        this.f1001p = 0;
    }
}
