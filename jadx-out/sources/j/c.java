package j;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f8700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f8701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f8702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2.b f8703d;

    public c(a2.b bVar, d dVar, m mVar, k kVar) {
        this.f8703d = bVar;
        this.f8700a = dVar;
        this.f8701b = mVar;
        this.f8702c = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = (e) this.f8703d.f65b;
        d dVar = this.f8700a;
        if (dVar != null) {
            eVar.f8747z = true;
            dVar.f8722b.c(false);
            eVar.f8747z = false;
        }
        m mVar = this.f8701b;
        if (mVar.isEnabled() && mVar.hasSubMenu()) {
            this.f8702c.q(mVar, null, 4);
        }
    }
}
