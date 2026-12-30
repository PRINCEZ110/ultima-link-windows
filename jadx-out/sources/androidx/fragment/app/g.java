package androidx.fragment.app;

import androidx.lifecycle.Lifecycle$Event;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1750a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1753d;

    public g(androidx.lifecycle.t tVar, Lifecycle$Event lifecycle$Event) {
        s5.d.e(tVar, "registry");
        s5.d.e(lifecycle$Event, "event");
        this.f1752c = tVar;
        this.f1753d = lifecycle$Event;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1750a) {
            case 0:
                c1.a(((n1) this.f1752c).f1802c, ((n1) this.f1753d).f1802c, this.f1751b);
                break;
            default:
                if (!this.f1751b) {
                    ((androidx.lifecycle.t) this.f1752c).e((Lifecycle$Event) this.f1753d);
                    this.f1751b = true;
                }
                break;
        }
    }

    public g(n1 n1Var, n1 n1Var2, boolean z4, p.b bVar) {
        this.f1752c = n1Var;
        this.f1753d = n1Var2;
        this.f1751b = z4;
    }
}
