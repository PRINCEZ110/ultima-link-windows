package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleAttacher implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f1898a;

    public SavedStateHandleAttacher(j0 j0Var) {
        this.f1898a = j0Var;
    }

    @Override // androidx.lifecycle.p
    public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_CREATE) {
            rVar.getLifecycle().b(this);
            this.f1898a.a();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + lifecycle$Event).toString());
        }
    }
}
