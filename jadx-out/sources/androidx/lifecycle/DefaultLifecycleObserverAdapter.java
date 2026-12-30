package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f1885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f1886b;

    public DefaultLifecycleObserverAdapter(e eVar, p pVar) {
        s5.d.e(eVar, "defaultLifecycleObserver");
        this.f1885a = eVar;
        this.f1886b = pVar;
    }

    @Override // androidx.lifecycle.p
    public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
        int i3 = f.f1918a[lifecycle$Event.ordinal()];
        e eVar = this.f1885a;
        switch (i3) {
            case 1:
                eVar.getClass();
                break;
            case 2:
                eVar.getClass();
                break;
            case 3:
                eVar.a();
                break;
            case 4:
                eVar.getClass();
                break;
            case 5:
                eVar.getClass();
                break;
            case 6:
                eVar.getClass();
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        p pVar = this.f1886b;
        if (pVar != null) {
            pVar.b(rVar, lifecycle$Event);
        }
    }
}
