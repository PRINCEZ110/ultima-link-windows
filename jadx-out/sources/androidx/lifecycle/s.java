package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Lifecycle$State f1949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f1950b;

    public final void a(r rVar, Lifecycle$Event lifecycle$Event) {
        Lifecycle$State lifecycle$StateA = lifecycle$Event.a();
        Lifecycle$State lifecycle$State = this.f1949a;
        s5.d.e(lifecycle$State, "state1");
        if (lifecycle$StateA.compareTo(lifecycle$State) < 0) {
            lifecycle$State = lifecycle$StateA;
        }
        this.f1949a = lifecycle$State;
        this.f1950b.b(rVar, lifecycle$Event);
        this.f1949a = lifecycle$StateA;
    }
}
