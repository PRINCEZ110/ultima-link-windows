package m0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8955d;

    public e(int i3) {
        super(i3);
        this.f8955d = new Object();
    }

    @Override // m0.d
    public final Object a() {
        Object objA;
        synchronized (this.f8955d) {
            objA = super.a();
        }
        return objA;
    }

    @Override // m0.d
    public final boolean c(Object obj) {
        boolean zC;
        synchronized (this.f8955d) {
            zC = super.c(obj);
        }
        return zC;
    }
}
