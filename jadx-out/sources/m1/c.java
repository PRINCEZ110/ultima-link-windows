package m1;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class c extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8966a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f8967b;

    public c(ViewGroup viewGroup) {
        this.f8967b = viewGroup;
    }

    @Override // m1.o, m1.m
    public final void b() {
        j0.f.c(this.f8967b, false);
    }

    @Override // m1.o, m1.m
    public final void c() {
        j0.f.c(this.f8967b, true);
    }

    @Override // m1.o, m1.m
    public final void d() {
        j0.f.c(this.f8967b, false);
        this.f8966a = true;
    }

    @Override // m1.m
    public final void e(n nVar) {
        if (!this.f8966a) {
            j0.f.c(this.f8967b, false);
        }
        nVar.v(this);
    }
}
