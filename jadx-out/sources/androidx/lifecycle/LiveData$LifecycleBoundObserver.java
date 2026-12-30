package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
class LiveData$LifecycleBoundObserver extends w implements p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f1895e;
    public final /* synthetic */ x f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveData$LifecycleBoundObserver(x xVar, r rVar, z zVar) {
        super(xVar, zVar);
        this.f = xVar;
        this.f1895e = rVar;
    }

    @Override // androidx.lifecycle.p
    public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
        r rVar2 = this.f1895e;
        Lifecycle$State lifecycle$State = ((t) rVar2.getLifecycle()).f1953c;
        if (lifecycle$State == Lifecycle$State.f1889a) {
            this.f.j(this.f1960a);
            return;
        }
        Lifecycle$State lifecycle$State2 = null;
        while (lifecycle$State2 != lifecycle$State) {
            c(f());
            lifecycle$State2 = lifecycle$State;
            lifecycle$State = ((t) rVar2.getLifecycle()).f1953c;
        }
    }

    @Override // androidx.lifecycle.w
    public final void d() {
        this.f1895e.getLifecycle().b(this);
    }

    @Override // androidx.lifecycle.w
    public final boolean e(r rVar) {
        return this.f1895e == rVar;
    }

    @Override // androidx.lifecycle.w
    public final boolean f() {
        return ((t) this.f1895e.getLifecycle()).f1953c.a(Lifecycle$State.f1892d);
    }
}
