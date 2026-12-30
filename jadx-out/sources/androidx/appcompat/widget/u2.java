package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class u2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchView f967b;

    public /* synthetic */ u2(SearchView searchView, int i3) {
        this.f966a = i3;
        this.f967b = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f966a) {
            case 0:
                this.f967b.s();
                break;
            default:
                r0.b bVar = this.f967b.O;
                if (bVar instanceof j3) {
                    bVar.b(null);
                }
                break;
        }
    }
}
