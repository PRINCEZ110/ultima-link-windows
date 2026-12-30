package okio;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class b implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9625a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9627c;

    public b(u uVar, InputStream inputStream) {
        this.f9626b = uVar;
        this.f9627c = inputStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f9625a) {
            case 0:
                b6.u uVar = (b6.u) this.f9627c;
                uVar.i();
                try {
                    try {
                        ((b) this.f9626b).close();
                        uVar.j(true);
                        return;
                    } catch (IOException e7) {
                        if (!uVar.k()) {
                            throw e7;
                        }
                        throw uVar.l(e7);
                    }
                } catch (Throwable th) {
                    uVar.j(false);
                    throw th;
                }
            default:
                ((InputStream) this.f9627c).close();
                return;
        }
    }

    @Override // okio.s
    public final u e() {
        switch (this.f9625a) {
            case 0:
                return (b6.u) this.f9627c;
            default:
                return (u) this.f9626b;
        }
    }

    public final String toString() {
        switch (this.f9625a) {
            case 0:
                return "AsyncTimeout.source(" + ((b) this.f9626b) + ")";
            default:
                return "source(" + ((InputStream) this.f9627c) + ")";
        }
    }

    @Override // okio.s
    public final long y(long j2, d dVar) throws IOException {
        switch (this.f9625a) {
            case 0:
                b6.u uVar = (b6.u) this.f9627c;
                uVar.i();
                try {
                    try {
                        long jY = ((b) this.f9626b).y(8192L, dVar);
                        uVar.j(true);
                        return jY;
                    } catch (Throwable th) {
                        uVar.j(false);
                        throw th;
                    }
                } catch (IOException e7) {
                    if (uVar.k()) {
                        throw uVar.l(e7);
                    }
                    throw e7;
                }
            default:
                try {
                    ((u) this.f9626b).f();
                    p pVarK = dVar.K(1);
                    int i3 = ((InputStream) this.f9627c).read(pVarK.f9661a, pVarK.f9663c, (int) Math.min(8192L, 8192 - pVarK.f9663c));
                    if (i3 == -1) {
                        return -1L;
                    }
                    pVarK.f9663c += i3;
                    long j5 = i3;
                    dVar.f9635b += j5;
                    return j5;
                } catch (AssertionError e8) {
                    if (e8.getCause() == null || e8.getMessage() == null || !e8.getMessage().contains("getsockname failed")) {
                        throw e8;
                    }
                    throw new IOException(e8);
                }
        }
    }

    public b(b6.u uVar, b bVar) {
        this.f9627c = uVar;
        this.f9626b = bVar;
    }
}
