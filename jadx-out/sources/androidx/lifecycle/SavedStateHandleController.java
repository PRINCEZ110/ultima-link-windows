package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleController implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f1900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1901c;

    public SavedStateHandleController(String str, h0 h0Var) {
        this.f1899a = str;
        this.f1900b = h0Var;
    }

    @Override // androidx.lifecycle.p
    public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            this.f1901c = false;
            rVar.getLifecycle().b(this);
        }
    }

    public final void c(m mVar, h1.d dVar) {
        s5.d.e(dVar, "registry");
        s5.d.e(mVar, "lifecycle");
        if (this.f1901c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f1901c = true;
        mVar.a(this);
        dVar.c(this.f1899a, this.f1900b.f1925e);
    }
}
