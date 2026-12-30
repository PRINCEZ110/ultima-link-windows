package okio;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b6.u f9623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9624c;

    public /* synthetic */ a(b6.u uVar, Object obj, int i3) {
        this.f9622a = i3;
        this.f9623b = uVar;
        this.f9624c = obj;
    }

    @Override // okio.r, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f9622a) {
            case 0:
                b6.u uVar = this.f9623b;
                uVar.i();
                try {
                    try {
                        ((a) this.f9624c).close();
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
                ((OutputStream) this.f9624c).close();
                return;
        }
    }

    @Override // okio.r
    public final u e() {
        switch (this.f9622a) {
            case 0:
                break;
        }
        return this.f9623b;
    }

    @Override // okio.r
    public final void f(long j2, d dVar) throws IOException {
        b6.u uVar;
        switch (this.f9622a) {
            case 0:
                v.a(dVar.f9635b, 0L, j2);
                long j5 = j2;
                while (true) {
                    long j6 = 0;
                    if (j5 <= 0) {
                        return;
                    }
                    p pVar = dVar.f9634a;
                    try {
                        try {
                            while (j6 < 65536) {
                                j6 += (long) (pVar.f9663c - pVar.f9662b);
                                if (j6 >= j5) {
                                    j6 = j5;
                                    uVar = this.f9623b;
                                    uVar.i();
                                    ((a) this.f9624c).f(j6, dVar);
                                    j5 -= j6;
                                    uVar.j(true);
                                } else {
                                    pVar = pVar.f;
                                }
                            }
                            ((a) this.f9624c).f(j6, dVar);
                            j5 -= j6;
                            uVar.j(true);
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
                    uVar = this.f9623b;
                    uVar.i();
                }
                break;
            default:
                v.a(dVar.f9635b, 0L, j2);
                while (j2 > 0) {
                    this.f9623b.f();
                    p pVar2 = dVar.f9634a;
                    int iMin = (int) Math.min(j2, pVar2.f9663c - pVar2.f9662b);
                    ((OutputStream) this.f9624c).write(pVar2.f9661a, pVar2.f9662b, iMin);
                    int i3 = pVar2.f9662b + iMin;
                    pVar2.f9662b = i3;
                    long j7 = iMin;
                    j2 -= j7;
                    dVar.f9635b -= j7;
                    if (i3 == pVar2.f9663c) {
                        dVar.f9634a = pVar2.a();
                        q.a(pVar2);
                    }
                }
                return;
        }
    }

    @Override // okio.r, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.f9622a) {
            case 0:
                b6.u uVar = this.f9623b;
                uVar.i();
                try {
                    try {
                        ((a) this.f9624c).flush();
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
                ((OutputStream) this.f9624c).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.f9622a) {
            case 0:
                return "AsyncTimeout.sink(" + ((a) this.f9624c) + ")";
            default:
                return "sink(" + ((OutputStream) this.f9624c) + ")";
        }
    }
}
