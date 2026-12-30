package m1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p.b f9016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f9017b;

    public p(q qVar, p.b bVar) {
        this.f9017b = qVar;
        this.f9016a = bVar;
    }

    @Override // m1.m
    public final void e(n nVar) {
        ((ArrayList) this.f9016a.getOrDefault(this.f9017b.f9019b, null)).remove(nVar);
        nVar.v(this);
    }
}
