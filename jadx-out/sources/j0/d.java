package j0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f8832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8833c;

    public final void a(c cVar) {
        synchronized (this) {
            while (this.f8833c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f8832b == cVar) {
                return;
            }
            this.f8832b = cVar;
            if (this.f8831a) {
                cVar.onCancel();
            }
        }
    }
}
