package y4;

/* JADX INFO: loaded from: classes.dex */
public final class h implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f10916a;

    public h(float f) {
        this.f10916a = f;
    }

    @Override // y4.o
    public final d a(d dVar) {
        return dVar instanceof l ? dVar : new b(this.f10916a, dVar);
    }
}
