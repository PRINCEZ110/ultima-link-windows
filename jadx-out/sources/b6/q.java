package b6;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class q implements okio.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okio.f f2756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f2758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2760e;
    public short f;

    public q(okio.f fVar) {
        this.f2756a = fVar;
    }

    @Override // okio.s
    public final okio.u e() {
        return this.f2756a.e();
    }

    @Override // okio.s
    public final long y(long j2, okio.d dVar) throws IOException {
        int i3;
        int i6;
        do {
            int i7 = this.f2760e;
            okio.f fVar = this.f2756a;
            if (i7 == 0) {
                fVar.skip(this.f);
                this.f = (short) 0;
                if ((this.f2758c & 4) == 0) {
                    i3 = this.f2759d;
                    int iX = r.x(fVar);
                    this.f2760e = iX;
                    this.f2757b = iX;
                    byte b3 = (byte) (fVar.readByte() & 255);
                    this.f2758c = (byte) (fVar.readByte() & 255);
                    Logger logger = r.f2761e;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(e.a(true, this.f2759d, this.f2757b, b3, this.f2758c));
                    }
                    i6 = fVar.readInt() & Integer.MAX_VALUE;
                    this.f2759d = i6;
                    if (b3 != 9) {
                        e.c("%s != TYPE_CONTINUATION", Byte.valueOf(b3));
                        throw null;
                    }
                }
            } else {
                long jY = fVar.y(Math.min(8192L, i7), dVar);
                if (jY != -1) {
                    this.f2760e = (int) (((long) this.f2760e) - jY);
                    return jY;
                }
            }
            return -1L;
        } while (i6 == i3);
        e.c("TYPE_CONTINUATION streamId changed", new Object[0]);
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
