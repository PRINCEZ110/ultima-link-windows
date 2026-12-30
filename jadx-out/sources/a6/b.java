package a6;

import okio.r;
import okio.u;

/* JADX INFO: loaded from: classes.dex */
public final class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okio.g f197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f199c;

    public b(g gVar) {
        this.f199c = gVar;
        this.f197a = new okio.g(gVar.f212d.e());
    }

    @Override // okio.r, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f198b) {
            return;
        }
        this.f198b = true;
        this.f199c.f212d.J("0\r\n\r\n");
        okio.g gVar = this.f197a;
        u uVar = gVar.f9636e;
        gVar.f9636e = u.f9670d;
        uVar.a();
        uVar.b();
        this.f199c.f213e = 3;
    }

    @Override // okio.r
    public final u e() {
        return this.f197a;
    }

    @Override // okio.r
    public final void f(long j2, okio.d dVar) {
        okio.e eVar = this.f199c.f212d;
        if (this.f198b) {
            throw new IllegalStateException("closed");
        }
        if (j2 == 0) {
            return;
        }
        eVar.a(j2);
        eVar.J("\r\n");
        eVar.f(j2, dVar);
        eVar.J("\r\n");
    }

    @Override // okio.r, java.io.Flushable
    public final synchronized void flush() {
        if (this.f198b) {
            return;
        }
        this.f199c.f212d.flush();
    }
}
