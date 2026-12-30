package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class v1 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2304a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f2305b;

    public v1(p0 p0Var) {
        this.f2305b = p0Var;
    }

    @Override // androidx.recyclerview.widget.g1
    public final void a(RecyclerView recyclerView, int i3) {
        if (i3 == 0 && this.f2304a) {
            this.f2304a = false;
            this.f2305b.h();
        }
    }

    @Override // androidx.recyclerview.widget.g1
    public final void b(RecyclerView recyclerView, int i3, int i6) {
        if (i3 == 0 && i6 == 0) {
            return;
        }
        this.f2304a = true;
    }
}
