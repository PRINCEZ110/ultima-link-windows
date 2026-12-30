package okio;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class g extends u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u f9636e;

    public g(u uVar) {
        if (uVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f9636e = uVar;
    }

    @Override // okio.u
    public final u a() {
        return this.f9636e.a();
    }

    @Override // okio.u
    public final u b() {
        return this.f9636e.b();
    }

    @Override // okio.u
    public final long c() {
        return this.f9636e.c();
    }

    @Override // okio.u
    public final u d(long j2) {
        return this.f9636e.d(j2);
    }

    @Override // okio.u
    public final boolean e() {
        return this.f9636e.e();
    }

    @Override // okio.u
    public final void f() throws InterruptedIOException {
        this.f9636e.f();
    }

    @Override // okio.u
    public final u g(long j2) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return this.f9636e.g(j2);
    }
}
