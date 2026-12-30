package b6;

import java.io.IOException;
import java.io.InterruptedIOException;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: loaded from: classes.dex */
public final class t implements okio.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okio.d f2770a = new okio.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final okio.d f2771b = new okio.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2774e;
    public final /* synthetic */ v f;

    public t(v vVar, long j2) {
        this.f = vVar;
        this.f2772c = j2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j2;
        synchronized (this.f) {
            this.f2773d = true;
            okio.d dVar = this.f2771b;
            j2 = dVar.f9635b;
            dVar.b();
            this.f.notifyAll();
        }
        if (j2 > 0) {
            this.f.f2780d.z(j2);
        }
        this.f.a();
    }

    @Override // okio.s
    public final okio.u e() {
        return this.f.f2784i;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0095  */
    /* JADX WARN: Code duplicated, block: B:42:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    @Override // okio.s
    public final long y(long j2, okio.d dVar) throws Throwable {
        Throwable streamResetException;
        long jY;
        while (true) {
            synchronized (this.f) {
                this.f.f2784i.i();
                try {
                    v vVar = this.f;
                    if (vVar.f2786k != null) {
                        streamResetException = vVar.f2787l;
                        if (streamResetException == null) {
                            streamResetException = new StreamResetException(this.f.f2786k);
                        }
                    } else {
                        streamResetException = null;
                    }
                    if (this.f2773d) {
                        throw new IOException("stream closed");
                    }
                    okio.d dVar2 = this.f2771b;
                    long j5 = dVar2.f9635b;
                    if (j5 > 0) {
                        jY = dVar2.y(Math.min(8192L, j5), dVar);
                        v vVar2 = this.f;
                        long j6 = vVar2.f2777a + jY;
                        vVar2.f2777a = j6;
                        if (streamResetException != null || j6 < vVar2.f2780d.f2743q.c() / 2) {
                            break;
                            break;
                        }
                        v vVar3 = this.f;
                        vVar3.f2780d.K(vVar3.f2779c, vVar3.f2777a);
                        this.f.f2777a = 0L;
                        break;
                    }
                    if (this.f2774e || streamResetException != null) {
                        jY = -1;
                        break;
                    }
                    try {
                        this.f.wait();
                        this.f.f2784i.n();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    this.f.f2784i.n();
                    throw th;
                }
            }
            if (jY != -1) {
                this.f.f2780d.z(jY);
                return jY;
            }
            if (streamResetException == null) {
                return -1L;
            }
            throw streamResetException;
        }
        this.f.f2784i.n();
        if (jY != -1) {
            this.f.f2780d.z(jY);
            return jY;
        }
        if (streamResetException == null) {
            return -1L;
        }
        throw streamResetException;
    }
}
