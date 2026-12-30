package a6;

import okio.r;
import okio.u;

/* JADX INFO: loaded from: classes.dex */
public final class e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okio.g f205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f207c;

    public e(g gVar) {
        this.f207c = gVar;
        this.f205a = new okio.g(gVar.f212d.e());
    }

    @Override // okio.r, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f206b) {
            return;
        }
        this.f206b = true;
        okio.g gVar = this.f205a;
        u uVar = gVar.f9636e;
        gVar.f9636e = u.f9670d;
        uVar.a();
        uVar.b();
        this.f207c.f213e = 3;
    }

    @Override // okio.r
    public final u e() {
        return this.f205a;
    }

    @Override // okio.r
    public final void f(long j2, okio.d dVar) {
        if (this.f206b) {
            throw new IllegalStateException("closed");
        }
        long j5 = dVar.f9635b;
        byte[] bArr = w5.c.f10743a;
        if (j2 < 0 || 0 > j5 || j5 < j2) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.f207c.f212d.f(j2, dVar);
    }

    @Override // okio.r, java.io.Flushable
    public final void flush() {
        if (this.f206b) {
            return;
        }
        this.f207c.f212d.flush();
    }
}
