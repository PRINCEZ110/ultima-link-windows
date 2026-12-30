package y3;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f10897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10898b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f10899c;

    public f(Executor executor, a aVar) {
        this.f10897a = executor;
        this.f10899c = aVar;
    }

    @Override // y3.g
    public final void a(b bVar) {
        synchronized (this.f10898b) {
            try {
                if (this.f10899c == null) {
                    return;
                }
                this.f10897a.execute(new a0.g(13, this, bVar, false));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // y3.g
    public final void d() {
        synchronized (this.f10898b) {
            this.f10899c = null;
        }
    }
}
