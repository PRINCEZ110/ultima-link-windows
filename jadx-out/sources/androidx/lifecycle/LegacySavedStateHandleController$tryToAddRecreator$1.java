package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class LegacySavedStateHandleController$tryToAddRecreator$1 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f1887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1.d f1888b;

    public LegacySavedStateHandleController$tryToAddRecreator$1(m mVar, h1.d dVar) {
        this.f1887a = mVar;
        this.f1888b = dVar;
    }

    @Override // androidx.lifecycle.p
    public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_START) {
            this.f1887a.b(this);
            this.f1888b.d();
        }
    }
}
