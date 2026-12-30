package n3;

/* JADX INFO: loaded from: classes.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f9265b;

    public /* synthetic */ i(a aVar, int i3) {
        this.f9264a = i3;
        this.f9265b = aVar;
    }

    @Override // n3.j
    public final int a() {
        switch (this.f9264a) {
            case 0:
                return 4;
            default:
                return 5;
        }
    }

    @Override // n3.j
    public final void b() {
        switch (this.f9264a) {
            case 0:
                this.f9265b.f9246a.onStart();
                break;
            default:
                this.f9265b.f9246a.a();
                break;
        }
    }
}
