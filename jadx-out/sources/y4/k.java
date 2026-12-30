package y4;

/* JADX INFO: loaded from: classes.dex */
public final class k extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f10954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f10955d;

    public k(g gVar, float f) {
        super(0);
        this.f10954c = gVar;
        this.f10955d = f;
    }

    @Override // y4.f
    public final boolean k() {
        return true;
    }

    @Override // y4.f
    public final void l(float f, float f3, float f7, z zVar) {
        this.f10954c.l(f, f3 - this.f10955d, f7, zVar);
    }
}
