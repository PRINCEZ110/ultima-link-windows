package a6;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f208d;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f195b) {
            return;
        }
        if (!this.f208d) {
            b();
        }
        this.f195b = true;
    }

    @Override // a6.a, okio.s
    public final long y(long j2, okio.d dVar) throws IOException {
        if (this.f195b) {
            throw new IllegalStateException("closed");
        }
        if (this.f208d) {
            return -1L;
        }
        long jY = super.y(8192L, dVar);
        if (jY != -1) {
            return jY;
        }
        this.f208d = true;
        b();
        return -1L;
    }
}
