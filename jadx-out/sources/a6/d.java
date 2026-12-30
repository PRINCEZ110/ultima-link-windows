package a6;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f204e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, long j2) {
        super(gVar);
        this.f204e = gVar;
        this.f203d = j2;
        if (j2 == 0) {
            b();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zP;
        if (this.f195b) {
            return;
        }
        if (this.f203d != 0) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            try {
                zP = w5.c.p(this, 100);
            } catch (IOException unused) {
                zP = false;
            }
            if (!zP) {
                this.f204e.f210b.h();
                b();
            }
        }
        this.f195b = true;
    }

    @Override // a6.a, okio.s
    public final long y(long j2, okio.d dVar) throws IOException {
        if (this.f195b) {
            throw new IllegalStateException("closed");
        }
        long j5 = this.f203d;
        if (j5 == 0) {
            return -1L;
        }
        long jY = super.y(Math.min(j5, 8192L), dVar);
        if (jY == -1) {
            this.f204e.f210b.h();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            b();
            throw protocolException;
        }
        long j6 = this.f203d - jY;
        this.f203d = j6;
        if (j6 == 0) {
            b();
        }
        return jY;
    }
}
