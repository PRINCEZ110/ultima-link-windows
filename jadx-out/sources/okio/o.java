package okio;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class o implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f9658a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f9659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9660c;

    public o(s sVar) {
        if (sVar == null) {
            throw new NullPointerException("source == null");
        }
        this.f9659b = sVar;
    }

    @Override // okio.f
    public final String C(long j2) throws EOFException {
        if (j2 < 0) {
            throw new IllegalArgumentException("limit < 0: " + j2);
        }
        long j5 = j2 == Long.MAX_VALUE ? Long.MAX_VALUE : j2 + 1;
        long jD = d((byte) 10, 0L, j5);
        d dVar = this.f9658a;
        if (jD != -1) {
            return dVar.A(jD);
        }
        if (j5 < Long.MAX_VALUE && request(j5) && dVar.n(j5 - 1) == 13 && request(j5 + 1) && dVar.n(j5) == 10) {
            return dVar.A(j5);
        }
        d dVar2 = new d();
        dVar.d(dVar2, 0L, Math.min(32L, dVar.f9635b));
        StringBuilder sb = new StringBuilder("\\n not found: limit=");
        sb.append(Math.min(dVar.f9635b, j2));
        sb.append(" content=");
        try {
            sb.append(new ByteString(dVar2.t(dVar2.f9635b)).g());
            sb.append((char) 8230);
            throw new EOFException(sb.toString());
        } catch (EOFException e7) {
            throw new AssertionError(e7);
        }
    }

    @Override // okio.f
    public final void I(long j2) throws EOFException {
        if (!request(j2)) {
            throw new EOFException();
        }
    }

    @Override // okio.f
    public final long N() throws EOFException {
        d dVar;
        I(1L);
        int i3 = 0;
        while (true) {
            int i6 = i3 + 1;
            boolean zRequest = request(i6);
            dVar = this.f9658a;
            if (!zRequest) {
                break;
            }
            byte bN = dVar.n(i3);
            if ((bN < 48 || bN > 57) && ((bN < 97 || bN > 102) && (bN < 65 || bN > 70))) {
                if (i3 != 0) {
                    break;
                }
                throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bN)));
            }
            i3 = i6;
        }
        return dVar.N();
    }

    @Override // okio.f
    public final String O(Charset charset) {
        d dVar;
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        s sVar = this.f9659b;
        if (sVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        do {
            dVar = this.f9658a;
        } while (sVar.y(8192L, dVar) != -1);
        return dVar.O(charset);
    }

    @Override // okio.f
    public final int Q(k kVar) throws EOFException {
        d dVar;
        if (this.f9660c) {
            throw new IllegalStateException("closed");
        }
        do {
            dVar = this.f9658a;
            int iH = dVar.H(kVar, true);
            if (iH == -1) {
                break;
            }
            if (iH != -2) {
                dVar.skip(kVar.f9647a[iH].l());
                return iH;
            }
        } while (this.f9659b.y(8192L, dVar) != -1);
        return -1;
    }

    public final boolean b() {
        if (this.f9660c) {
            throw new IllegalStateException("closed");
        }
        d dVar = this.f9658a;
        return dVar.m() && this.f9659b.y(8192L, dVar) == -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.f9660c) {
            return;
        }
        this.f9660c = true;
        this.f9659b.close();
        this.f9658a.b();
    }

    public final long d(byte b3, long j2, long j5) {
        if (this.f9660c) {
            throw new IllegalStateException("closed");
        }
        if (j5 < 0) {
            throw new IllegalArgumentException("fromIndex=0 toIndex=" + j5);
        }
        long jMax = 0;
        while (jMax < j5) {
            d dVar = this.f9658a;
            byte b5 = b3;
            long j6 = j5;
            long jQ = dVar.q(b5, jMax, j6);
            if (jQ != -1) {
                return jQ;
            }
            long j7 = dVar.f9635b;
            if (j7 >= j6 || this.f9659b.y(8192L, dVar) == -1) {
                break;
            }
            jMax = Math.max(jMax, j7);
            b3 = b5;
            j5 = j6;
        }
        return -1L;
    }

    @Override // okio.s
    public final u e() {
        return this.f9659b.e();
    }

    @Override // okio.f
    public final d i() {
        return this.f9658a;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f9660c;
    }

    @Override // okio.f
    public final ByteString j(long j2) throws EOFException {
        I(j2);
        return this.f9658a.j(j2);
    }

    public final long m(ByteString byteString) {
        long j2;
        long j5;
        if (this.f9660c) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        while (true) {
            long j6 = 0;
            d dVar = this.f9658a;
            if (jMax < 0) {
                dVar.getClass();
                throw new IllegalArgumentException("fromIndex < 0");
            }
            p pVar = dVar.f9634a;
            if (pVar == null) {
                j2 = -1;
            } else {
                long j7 = dVar.f9635b;
                if (j7 - jMax < jMax) {
                    while (j7 > jMax) {
                        pVar = pVar.f9666g;
                        j7 -= (long) (pVar.f9663c - pVar.f9662b);
                    }
                } else {
                    while (true) {
                        long j8 = ((long) (pVar.f9663c - pVar.f9662b)) + j6;
                        if (j8 >= jMax) {
                            break;
                        }
                        pVar = pVar.f;
                        j6 = j8;
                    }
                    j7 = j6;
                }
                int i3 = 0;
                if (byteString.l() == 2) {
                    byte bF = byteString.f(0);
                    byte bF2 = byteString.f(1);
                    long j9 = jMax;
                    while (true) {
                        if (j7 < dVar.f9635b) {
                            byte[] bArr = pVar.f9661a;
                            int i6 = (int) ((((long) pVar.f9662b) + j9) - j7);
                            int i7 = pVar.f9663c;
                            while (true) {
                                if (i6 >= i7) {
                                    j9 = ((long) (pVar.f9663c - pVar.f9662b)) + j7;
                                    pVar = pVar.f;
                                    j7 = j9;
                                } else {
                                    byte b3 = bArr[i6];
                                    if (b3 == bF || b3 == bF2) {
                                        j5 = i6 - pVar.f9662b;
                                        j2 = j5 + j7;
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                        } else {
                            j2 = -1;
                        }
                    }
                } else {
                    byte[] bArrH = byteString.h();
                    long j10 = jMax;
                    while (true) {
                        if (j7 < dVar.f9635b) {
                            byte[] bArr2 = pVar.f9661a;
                            int i8 = (int) ((((long) pVar.f9662b) + j10) - j7);
                            int i9 = pVar.f9663c;
                            while (true) {
                                if (i8 < i9) {
                                    byte b5 = bArr2[i8];
                                    int length = bArrH.length;
                                    int i10 = i3;
                                    while (true) {
                                        if (i10 >= length) {
                                            i8++;
                                            i3 = 0;
                                        } else if (b5 == bArrH[i10]) {
                                            j5 = i8 - pVar.f9662b;
                                            j2 = j5 + j7;
                                        } else {
                                            i10++;
                                        }
                                    }
                                } else {
                                    j10 = j7 + ((long) (pVar.f9663c - pVar.f9662b));
                                    pVar = pVar.f;
                                    j7 = j10;
                                    i3 = 0;
                                }
                            }
                        } else {
                            j2 = -1;
                        }
                    }
                }
            }
            if (j2 != -1) {
                return j2;
            }
            long j11 = dVar.f9635b;
            if (this.f9659b.y(8192L, dVar) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j11);
        }
    }

    public final void n(byte[] bArr) throws EOFException {
        d dVar = this.f9658a;
        int i3 = 0;
        try {
            I(bArr.length);
            while (i3 < bArr.length) {
                int i6 = dVar.read(bArr, i3, bArr.length - i3);
                if (i6 == -1) {
                    throw new EOFException();
                }
                i3 += i6;
            }
        } catch (EOFException e7) {
            while (true) {
                long j2 = dVar.f9635b;
                if (j2 <= 0) {
                    throw e7;
                }
                int i7 = dVar.read(bArr, i3, (int) j2);
                if (i7 == -1) {
                    throw new AssertionError();
                }
                i3 += i7;
            }
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        d dVar = this.f9658a;
        if (dVar.f9635b == 0 && this.f9659b.y(8192L, dVar) == -1) {
            return -1;
        }
        return dVar.read(byteBuffer);
    }

    @Override // okio.f
    public final byte readByte() throws EOFException {
        I(1L);
        return this.f9658a.readByte();
    }

    @Override // okio.f
    public final int readInt() throws EOFException {
        I(4L);
        return this.f9658a.readInt();
    }

    @Override // okio.f
    public final short readShort() throws EOFException {
        I(2L);
        return this.f9658a.readShort();
    }

    @Override // okio.f
    public final boolean request(long j2) {
        d dVar;
        if (j2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        }
        if (this.f9660c) {
            throw new IllegalStateException("closed");
        }
        do {
            dVar = this.f9658a;
            if (dVar.f9635b >= j2) {
                return true;
            }
        } while (this.f9659b.y(8192L, dVar) != -1);
        return false;
    }

    @Override // okio.f
    public final void skip(long j2) throws EOFException {
        if (this.f9660c) {
            throw new IllegalStateException("closed");
        }
        while (j2 > 0) {
            d dVar = this.f9658a;
            if (dVar.f9635b == 0 && this.f9659b.y(8192L, dVar) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j2, dVar.f9635b);
            dVar.skip(jMin);
            j2 -= jMin;
        }
    }

    public final String toString() {
        return "buffer(" + this.f9659b + ")";
    }

    @Override // okio.f
    public final String u() {
        return C(Long.MAX_VALUE);
    }

    @Override // okio.s
    public final long y(long j2, d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        }
        if (this.f9660c) {
            throw new IllegalStateException("closed");
        }
        d dVar2 = this.f9658a;
        if (dVar2.f9635b == 0 && this.f9659b.y(8192L, dVar2) == -1) {
            return -1L;
        }
        return dVar2.y(Math.min(j2, dVar2.f9635b), dVar);
    }
}
