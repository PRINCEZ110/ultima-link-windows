package b6;

import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes.dex */
public final class s implements okio.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okio.d f2766a = new okio.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f2769d;

    public s(v vVar) {
        this.f2769d = vVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    public final void b(boolean z4) {
        v vVar;
        long jMin;
        v vVar2;
        boolean z6;
        synchronized (this.f2769d) {
            this.f2769d.f2785j.i();
            while (true) {
                try {
                    vVar = this.f2769d;
                    if (vVar.f2778b > 0 || this.f2768c || this.f2767b || vVar.f2786k != null) {
                        break;
                    }
                    try {
                        vVar.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    this.f2769d.f2785j.n();
                    throw th;
                }
            }
            vVar.f2785j.n();
            this.f2769d.b();
            jMin = Math.min(this.f2769d.f2778b, this.f2766a.f9635b);
            vVar2 = this.f2769d;
            vVar2.f2778b -= jMin;
        }
        vVar2.f2785j.i();
        if (z4) {
            try {
                if (jMin == this.f2766a.f9635b) {
                    z6 = true;
                } else {
                    z6 = false;
                }
            } finally {
                this.f2769d.f2785j.n();
            }
        } else {
            z6 = false;
        }
        boolean z7 = z6;
        v vVar3 = this.f2769d;
        vVar3.f2780d.A(vVar3.f2779c, z7, this.f2766a, jMin);
    }

    @Override // okio.r, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f2769d) {
            try {
                if (this.f2767b) {
                    return;
                }
                v vVar = this.f2769d;
                if (!vVar.f2783h.f2768c) {
                    if (this.f2766a.f9635b > 0) {
                        while (this.f2766a.f9635b > 0) {
                            b(true);
                        }
                    } else {
                        vVar.f2780d.A(vVar.f2779c, true, null, 0L);
                    }
                }
                synchronized (this.f2769d) {
                    this.f2767b = true;
                }
                this.f2769d.f2780d.flush();
                this.f2769d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // okio.r
    public final okio.u e() {
        return this.f2769d.f2785j;
    }

    @Override // okio.r
    public final void f(long j2, okio.d dVar) {
        okio.d dVar2 = this.f2766a;
        dVar2.f(j2, dVar);
        while (dVar2.f9635b >= 16384) {
            b(false);
        }
    }

    @Override // okio.r, java.io.Flushable
    public final void flush() {
        synchronized (this.f2769d) {
            this.f2769d.b();
        }
        while (this.f2766a.f9635b > 0) {
            b(false);
            this.f2769d.f2780d.flush();
        }
    }
}
