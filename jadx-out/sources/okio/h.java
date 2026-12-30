package okio;

import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.logging.Logger;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class h implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f9638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Inflater f9639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f9640d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9637a = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CRC32 f9641e = new CRC32();

    public h(s sVar) {
        if (sVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.f9639c = inflater;
        Logger logger = j.f9646a;
        o oVar = new o(sVar);
        this.f9638b = oVar;
        this.f9640d = new i(oVar, inflater);
    }

    public static void b(int i3, int i6, String str) throws IOException {
        if (i6 != i3) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i6), Integer.valueOf(i3)));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f9640d.close();
    }

    public final void d(d dVar, long j2, long j5) {
        p pVar = dVar.f9634a;
        while (true) {
            int i3 = pVar.f9663c;
            int i6 = pVar.f9662b;
            if (j2 < i3 - i6) {
                break;
            }
            j2 -= (long) (i3 - i6);
            pVar = pVar.f;
        }
        while (j5 > 0) {
            int i7 = (int) (((long) pVar.f9662b) + j2);
            int iMin = (int) Math.min(pVar.f9663c - i7, j5);
            this.f9641e.update(pVar.f9661a, i7, iMin);
            j5 -= (long) iMin;
            pVar = pVar.f;
            j2 = 0;
        }
    }

    @Override // okio.s
    public final u e() {
        return this.f9638b.f9659b.e();
    }

    @Override // okio.s
    public final long y(long j2, d dVar) throws IOException {
        long j5;
        h hVar = this;
        int i3 = hVar.f9637a;
        CRC32 crc32 = hVar.f9641e;
        o oVar = hVar.f9638b;
        if (i3 == 0) {
            oVar.I(10L);
            d dVar2 = oVar.f9658a;
            byte bN = dVar2.n(3L);
            boolean z4 = ((bN >> 1) & 1) == 1;
            if (z4) {
                hVar.d(dVar2, 0L, 10L);
            }
            b(8075, oVar.readShort(), "ID1ID2");
            oVar.skip(8L);
            if (((bN >> 2) & 1) == 1) {
                oVar.I(2L);
                if (z4) {
                    d(dVar2, 0L, 2L);
                }
                short s4 = dVar2.readShort();
                Charset charset = v.f9674a;
                long j6 = (short) (((s4 & 255) << 8) | ((s4 & 65280) >>> 8));
                oVar.I(j6);
                if (z4) {
                    d(dVar2, 0L, j6);
                }
                oVar.skip(j6);
            }
            if (((bN >> 3) & 1) == 1) {
                long jD = oVar.d((byte) 0, 0L, Long.MAX_VALUE);
                if (jD == -1) {
                    throw new EOFException();
                }
                if (z4) {
                    j5 = 2;
                    d(dVar2, 0L, jD + 1);
                } else {
                    j5 = 2;
                }
                oVar.skip(jD + 1);
            } else {
                j5 = 2;
            }
            if (((bN >> 4) & 1) == 1) {
                j5 = j5;
                long jD2 = oVar.d((byte) 0, 0L, Long.MAX_VALUE);
                if (jD2 == -1) {
                    throw new EOFException();
                }
                if (z4) {
                    hVar = this;
                    hVar.d(dVar2, 0L, jD2 + 1);
                } else {
                    hVar = this;
                }
                oVar.skip(jD2 + 1);
            } else {
                hVar = this;
            }
            if (z4) {
                oVar.I(j5);
                short s6 = dVar2.readShort();
                Charset charset2 = v.f9674a;
                b((short) (((s6 & 255) << 8) | ((s6 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            hVar.f9637a = 1;
        }
        if (hVar.f9637a == 1) {
            long j7 = dVar.f9635b;
            long jY = hVar.f9640d.y(8192L, dVar);
            if (jY != -1) {
                hVar.d(dVar, j7, jY);
                return jY;
            }
            hVar.f9637a = 2;
        }
        if (hVar.f9637a == 2) {
            oVar.I(4L);
            d dVar3 = oVar.f9658a;
            int i6 = dVar3.readInt();
            Charset charset3 = v.f9674a;
            b(((i6 & 255) << 24) | ((i6 & (-16777216)) >>> 24) | ((i6 & 16711680) >>> 8) | ((i6 & 65280) << 8), (int) crc32.getValue(), "CRC");
            oVar.I(4L);
            int i7 = dVar3.readInt();
            b(((i7 & 255) << 24) | ((i7 & (-16777216)) >>> 24) | ((i7 & 16711680) >>> 8) | ((i7 & 65280) << 8), (int) hVar.f9639c.getBytesWritten(), "ISIZE");
            hVar.f9637a = 3;
            if (!oVar.b()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}
