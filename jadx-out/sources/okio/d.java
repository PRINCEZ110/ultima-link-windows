package okio;

import com.bluetrum.devicemanager.cmd.Command;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class d implements f, e, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f9633c = {48, 49, 50, Command.COMMAND_ONE_DRAG_TWO, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f9634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9635b;

    public final String A(long j2) throws EOFException {
        if (j2 > 0) {
            long j5 = j2 - 1;
            if (n(j5) == 13) {
                String strX = x(j5, v.f9674a);
                skip(2L);
                return strX;
            }
        }
        String strX2 = x(j2, v.f9674a);
        skip(1L);
        return strX2;
    }

    @Override // okio.f
    public final String C(long j2) throws EOFException {
        if (j2 < 0) {
            throw new IllegalArgumentException("limit < 0: " + j2);
        }
        long j5 = j2 != Long.MAX_VALUE ? j2 + 1 : Long.MAX_VALUE;
        long jQ = q((byte) 10, 0L, j5);
        if (jQ != -1) {
            return A(jQ);
        }
        if (j5 < this.f9635b && n(j5 - 1) == 13 && n(j5) == 10) {
            return A(j5);
        }
        d dVar = new d();
        d(dVar, 0L, Math.min(32L, this.f9635b));
        StringBuilder sb = new StringBuilder("\\n not found: limit=");
        sb.append(Math.min(this.f9635b, j2));
        sb.append(" content=");
        try {
            sb.append(new ByteString(dVar.t(dVar.f9635b)).g());
            sb.append((char) 8230);
            throw new EOFException(sb.toString());
        } catch (EOFException e7) {
            throw new AssertionError(e7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0096 A[LOOP:0: B:9:0x001f->B:48:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0095 A[SYNTHETIC] */
    public final int H(k kVar, boolean z4) {
        int i3;
        int i6;
        p pVar;
        int i7;
        int i8;
        p pVar2 = this.f9634a;
        if (pVar2 == null) {
            if (z4) {
                return -2;
            }
            return kVar.indexOf(ByteString.f9618d);
        }
        byte[] bArr = pVar2.f9661a;
        int i9 = pVar2.f9662b;
        int i10 = pVar2.f9663c;
        int[] iArr = kVar.f9648b;
        p pVar3 = pVar2;
        int i11 = 0;
        int i12 = -1;
        loop0: while (true) {
            int i13 = i11 + 1;
            int i14 = iArr[i11];
            int i15 = i11 + 2;
            int i16 = iArr[i13];
            if (i16 != -1) {
                i12 = i16;
            }
            if (pVar3 == null) {
                break;
            }
            if (i14 >= 0) {
                i3 = i9 + 1;
                int i17 = bArr[i9] & 255;
                int i18 = i15 + i14;
                while (i15 != i18) {
                    if (i17 == iArr[i15]) {
                        i6 = iArr[i15 + i14];
                        if (i3 == i10) {
                            pVar3 = pVar3.f;
                            i3 = pVar3.f9662b;
                            bArr = pVar3.f9661a;
                            i10 = pVar3.f9663c;
                            if (pVar3 == pVar2) {
                                pVar3 = null;
                            }
                        }
                        if (i6 >= 0) {
                            return i6;
                        }
                        i11 = -i6;
                        i9 = i3;
                    } else {
                        i15++;
                    }
                }
                return i12;
            }
            int i19 = (i14 * (-1)) + i15;
            while (true) {
                int i20 = i9 + 1;
                int i21 = i15 + 1;
                if ((bArr[i9] & 255) == iArr[i15]) {
                    boolean z6 = i21 == i19;
                    if (i20 == i10) {
                        p pVar4 = pVar3.f;
                        i8 = pVar4.f9662b;
                        byte[] bArr2 = pVar4.f9661a;
                        i7 = pVar4.f9663c;
                        if (pVar4 != pVar2) {
                            pVar = pVar4;
                            bArr = bArr2;
                        } else {
                            if (!z6) {
                                break loop0;
                            }
                            bArr = bArr2;
                            pVar = null;
                        }
                    } else {
                        pVar = pVar3;
                        i7 = i10;
                        i8 = i20;
                    }
                    if (z6) {
                        i6 = iArr[i21];
                        i3 = i8;
                        i10 = i7;
                        pVar3 = pVar;
                        break;
                    }
                    i9 = i8;
                    i10 = i7;
                    pVar3 = pVar;
                    i15 = i21;
                }
                return i12;
            }
            if (i6 >= 0) {
                return i6;
            }
            i11 = -i6;
            i9 = i3;
        }
        if (z4) {
            return -2;
        }
        return i12;
    }

    @Override // okio.f
    public final void I(long j2) throws EOFException {
        if (this.f9635b < j2) {
            throw new EOFException();
        }
    }

    @Override // okio.e
    public final e J(String str) {
        V(0, str.length(), str);
        return this;
    }

    public final p K(int i3) {
        if (i3 < 1 || i3 > 8192) {
            throw new IllegalArgumentException();
        }
        p pVar = this.f9634a;
        if (pVar == null) {
            p pVarB = q.b();
            this.f9634a = pVarB;
            pVarB.f9666g = pVarB;
            pVarB.f = pVarB;
            return pVarB;
        }
        p pVar2 = pVar.f9666g;
        if (pVar2.f9663c + i3 <= 8192 && pVar2.f9665e) {
            return pVar2;
        }
        p pVarB2 = q.b();
        pVar2.b(pVarB2);
        return pVarB2;
    }

    @Override // okio.f
    public final long N() {
        int i3;
        if (this.f9635b == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i6 = 0;
        boolean z4 = false;
        long j2 = 0;
        do {
            p pVar = this.f9634a;
            byte[] bArr = pVar.f9661a;
            int i7 = pVar.f9662b;
            int i8 = pVar.f9663c;
            while (i7 < i8) {
                byte b3 = bArr[i7];
                if (b3 >= 48 && b3 <= 57) {
                    i3 = b3 - 48;
                } else if (b3 >= 97 && b3 <= 102) {
                    i3 = b3 - 87;
                } else {
                    if (b3 < 65 || b3 > 70) {
                        if (i6 != 0) {
                            z4 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b3));
                    }
                    i3 = b3 - 55;
                }
                if (((-1152921504606846976L) & j2) != 0) {
                    d dVar = new d();
                    dVar.S(j2);
                    dVar.R(b3);
                    throw new NumberFormatException("Number too large: ".concat(dVar.z()));
                }
                j2 = (j2 << 4) | ((long) i3);
                i7++;
                i6++;
            }
            if (i7 == i8) {
                this.f9634a = pVar.a();
                q.a(pVar);
            } else {
                pVar.f9662b = i7;
            }
            if (z4) {
                break;
            }
        } while (this.f9634a != null);
        this.f9635b -= (long) i6;
        return j2;
    }

    @Override // okio.f
    public final String O(Charset charset) {
        try {
            return x(this.f9635b, charset);
        } catch (EOFException e7) {
            throw new AssertionError(e7);
        }
    }

    public final void P(int i3, byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        int i6 = 0;
        long j2 = i3;
        v.a(bArr.length, 0, j2);
        while (i6 < i3) {
            p pVarK = K(1);
            int iMin = Math.min(i3 - i6, 8192 - pVarK.f9663c);
            System.arraycopy(bArr, i6, pVarK.f9661a, pVarK.f9663c, iMin);
            i6 += iMin;
            pVarK.f9663c += iMin;
        }
        this.f9635b += j2;
    }

    @Override // okio.f
    public final int Q(k kVar) {
        int iH = H(kVar, false);
        if (iH == -1) {
            return -1;
        }
        try {
            skip(kVar.f9647a[iH].l());
            return iH;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public final void R(int i3) {
        p pVarK = K(1);
        byte[] bArr = pVarK.f9661a;
        int i6 = pVarK.f9663c;
        pVarK.f9663c = i6 + 1;
        bArr[i6] = (byte) i3;
        this.f9635b++;
    }

    public final void S(long j2) {
        if (j2 == 0) {
            R(48);
            return;
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j2)) / 4) + 1;
        p pVarK = K(iNumberOfTrailingZeros);
        byte[] bArr = pVarK.f9661a;
        int i3 = pVarK.f9663c;
        for (int i6 = (i3 + iNumberOfTrailingZeros) - 1; i6 >= i3; i6--) {
            bArr[i6] = f9633c[(int) (15 & j2)];
            j2 >>>= 4;
        }
        pVarK.f9663c += iNumberOfTrailingZeros;
        this.f9635b += (long) iNumberOfTrailingZeros;
    }

    public final void T(int i3) {
        p pVarK = K(4);
        byte[] bArr = pVarK.f9661a;
        int i6 = pVarK.f9663c;
        bArr[i6] = (byte) ((i3 >>> 24) & 255);
        bArr[i6 + 1] = (byte) ((i3 >>> 16) & 255);
        bArr[i6 + 2] = (byte) ((i3 >>> 8) & 255);
        bArr[i6 + 3] = (byte) (i3 & 255);
        pVarK.f9663c = i6 + 4;
        this.f9635b += 4;
    }

    public final void U(int i3) {
        p pVarK = K(2);
        byte[] bArr = pVarK.f9661a;
        int i6 = pVarK.f9663c;
        bArr[i6] = (byte) ((i3 >>> 8) & 255);
        bArr[i6 + 1] = (byte) (i3 & 255);
        pVarK.f9663c = i6 + 2;
        this.f9635b += 2;
    }

    public final void V(int i3, int i6, String str) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException(a3.n.e(i3, "beginIndex < 0: "));
        }
        if (i6 < i3) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i6 + " < " + i3);
        }
        if (i6 > str.length()) {
            StringBuilder sbP = a3.n.p(i6, "endIndex > string.length: ", " > ");
            sbP.append(str.length());
            throw new IllegalArgumentException(sbP.toString());
        }
        while (i3 < i6) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 128) {
                p pVarK = K(1);
                byte[] bArr = pVarK.f9661a;
                int i7 = pVarK.f9663c - i3;
                int iMin = Math.min(i6, 8192 - i7);
                int i8 = i3 + 1;
                bArr[i3 + i7] = (byte) cCharAt;
                while (i8 < iMin) {
                    char cCharAt2 = str.charAt(i8);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i8 + i7] = (byte) cCharAt2;
                    i8++;
                }
                int i9 = pVarK.f9663c;
                int i10 = (i7 + i8) - i9;
                pVarK.f9663c = i9 + i10;
                this.f9635b += (long) i10;
                i3 = i8;
            } else {
                if (cCharAt < 2048) {
                    R((cCharAt >> 6) | com.jieli.bluetooth.constant.Command.CMD_ADV_SETTINGS);
                    R((cCharAt & '?') | 128);
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    R((cCharAt >> '\f') | 224);
                    R(((cCharAt >> 6) & 63) | 128);
                    R((cCharAt & '?') | 128);
                } else {
                    int i11 = i3 + 1;
                    char cCharAt3 = i11 < i6 ? str.charAt(i11) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        R(63);
                        i3 = i11;
                    } else {
                        int i12 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        R((i12 >> 18) | 240);
                        R(((i12 >> 12) & 63) | 128);
                        R(((i12 >> 6) & 63) | 128);
                        R((i12 & 63) | 128);
                        i3 += 2;
                    }
                }
                i3++;
            }
        }
    }

    public final void W(int i3) {
        if (i3 < 128) {
            R(i3);
            return;
        }
        if (i3 < 2048) {
            R((i3 >> 6) | com.jieli.bluetooth.constant.Command.CMD_ADV_SETTINGS);
            R((i3 & 63) | 128);
            return;
        }
        if (i3 < 65536) {
            if (i3 >= 55296 && i3 <= 57343) {
                R(63);
                return;
            }
            R((i3 >> 12) | 224);
            R(((i3 >> 6) & 63) | 128);
            R((i3 & 63) | 128);
            return;
        }
        if (i3 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i3));
        }
        R((i3 >> 18) | 240);
        R(((i3 >> 12) & 63) | 128);
        R(((i3 >> 6) & 63) | 128);
        R((i3 & 63) | 128);
    }

    @Override // okio.e
    public final /* bridge */ /* synthetic */ e a(long j2) {
        S(j2);
        return this;
    }

    public final void b() {
        try {
            skip(this.f9635b);
        } catch (EOFException e7) {
            throw new AssertionError(e7);
        }
    }

    public final Object clone() {
        d dVar = new d();
        if (this.f9635b == 0) {
            return dVar;
        }
        p pVarC = this.f9634a.c();
        dVar.f9634a = pVarC;
        pVarC.f9666g = pVarC;
        pVarC.f = pVarC;
        p pVar = this.f9634a;
        while (true) {
            pVar = pVar.f;
            if (pVar == this.f9634a) {
                dVar.f9635b = this.f9635b;
                return dVar;
            }
            dVar.f9634a.f9666g.b(pVar.c());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, okio.r
    public final void close() {
    }

    public final void d(d dVar, long j2, long j5) {
        if (dVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        long j6 = j2;
        v.a(this.f9635b, j6, j5);
        if (j5 == 0) {
            return;
        }
        dVar.f9635b += j5;
        p pVar = this.f9634a;
        while (true) {
            long j7 = pVar.f9663c - pVar.f9662b;
            if (j6 < j7) {
                break;
            }
            j6 -= j7;
            pVar = pVar.f;
        }
        p pVar2 = pVar;
        long j8 = j5;
        while (j8 > 0) {
            p pVarC = pVar2.c();
            int i3 = (int) (((long) pVarC.f9662b) + j6);
            pVarC.f9662b = i3;
            pVarC.f9663c = Math.min(i3 + ((int) j8), pVarC.f9663c);
            p pVar3 = dVar.f9634a;
            if (pVar3 == null) {
                pVarC.f9666g = pVarC;
                pVarC.f = pVarC;
                dVar.f9634a = pVarC;
            } else {
                pVar3.f9666g.b(pVarC);
            }
            j8 -= (long) (pVarC.f9663c - pVarC.f9662b);
            pVar2 = pVar2.f;
            j6 = 0;
        }
    }

    @Override // okio.s
    public final u e() {
        return u.f9670d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        long j2 = this.f9635b;
        if (j2 != dVar.f9635b) {
            return false;
        }
        long j5 = 0;
        if (j2 == 0) {
            return true;
        }
        p pVar = this.f9634a;
        p pVar2 = dVar.f9634a;
        int i3 = pVar.f9662b;
        int i6 = pVar2.f9662b;
        while (j5 < this.f9635b) {
            long jMin = Math.min(pVar.f9663c - i3, pVar2.f9663c - i6);
            int i7 = 0;
            while (i7 < jMin) {
                int i8 = i3 + 1;
                int i9 = i6 + 1;
                if (pVar.f9661a[i3] != pVar2.f9661a[i6]) {
                    return false;
                }
                i7++;
                i3 = i8;
                i6 = i9;
            }
            if (i3 == pVar.f9663c) {
                pVar = pVar.f;
                i3 = pVar.f9662b;
            }
            if (i6 == pVar2.f9663c) {
                pVar2 = pVar2.f;
                i6 = pVar2.f9662b;
            }
            j5 += jMin;
        }
        return true;
    }

    @Override // okio.r
    public final void f(long j2, d dVar) {
        p pVarB;
        if (dVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (dVar == this) {
            throw new IllegalArgumentException("source == this");
        }
        v.a(dVar.f9635b, 0L, j2);
        while (j2 > 0) {
            p pVar = dVar.f9634a;
            int i3 = pVar.f9663c - pVar.f9662b;
            if (j2 < i3) {
                p pVar2 = this.f9634a;
                p pVar3 = pVar2 != null ? pVar2.f9666g : null;
                if (pVar3 != null && pVar3.f9665e) {
                    if ((((long) pVar3.f9663c) + j2) - ((long) (pVar3.f9664d ? 0 : pVar3.f9662b)) <= 8192) {
                        pVar.d(pVar3, (int) j2);
                        dVar.f9635b -= j2;
                        this.f9635b += j2;
                        return;
                    }
                }
                int i6 = (int) j2;
                if (i6 <= 0 || i6 > i3) {
                    throw new IllegalArgumentException();
                }
                if (i6 >= 1024) {
                    pVarB = pVar.c();
                } else {
                    pVarB = q.b();
                    System.arraycopy(pVar.f9661a, pVar.f9662b, pVarB.f9661a, 0, i6);
                }
                pVarB.f9663c = pVarB.f9662b + i6;
                pVar.f9662b += i6;
                pVar.f9666g.b(pVarB);
                dVar.f9634a = pVarB;
            }
            p pVar4 = dVar.f9634a;
            long j5 = pVar4.f9663c - pVar4.f9662b;
            dVar.f9634a = pVar4.a();
            p pVar5 = this.f9634a;
            if (pVar5 == null) {
                this.f9634a = pVar4;
                pVar4.f9666g = pVar4;
                pVar4.f = pVar4;
            } else {
                pVar5.f9666g.b(pVar4);
                p pVar6 = pVar4.f9666g;
                if (pVar6 == pVar4) {
                    throw new IllegalStateException();
                }
                if (pVar6.f9665e) {
                    int i7 = pVar4.f9663c - pVar4.f9662b;
                    if (i7 <= (8192 - pVar6.f9663c) + (pVar6.f9664d ? 0 : pVar6.f9662b)) {
                        pVar4.d(pVar6, i7);
                        pVar4.a();
                        q.a(pVar4);
                    }
                }
            }
            dVar.f9635b -= j5;
            this.f9635b += j5;
            j2 -= j5;
        }
    }

    @Override // okio.e, okio.r, java.io.Flushable
    public final void flush() {
    }

    public final int hashCode() {
        p pVar = this.f9634a;
        if (pVar == null) {
            return 0;
        }
        int i3 = 1;
        do {
            int i6 = pVar.f9663c;
            for (int i7 = pVar.f9662b; i7 < i6; i7++) {
                i3 = (i3 * 31) + pVar.f9661a[i7];
            }
            pVar = pVar.f;
        } while (pVar != this.f9634a);
        return i3;
    }

    @Override // okio.f
    public final d i() {
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // okio.f
    public final ByteString j(long j2) {
        return new ByteString(t(j2));
    }

    public final boolean m() {
        return this.f9635b == 0;
    }

    public final byte n(long j2) {
        int i3;
        long j5 = j2;
        v.a(this.f9635b, j5, 1L);
        long j6 = this.f9635b;
        if (j6 - j5 <= j5) {
            long j7 = j5 - j6;
            p pVar = this.f9634a;
            do {
                pVar = pVar.f9666g;
                int i6 = pVar.f9663c;
                i3 = pVar.f9662b;
                j7 += (long) (i6 - i3);
            } while (j7 < 0);
            return pVar.f9661a[i3 + ((int) j7)];
        }
        p pVar2 = this.f9634a;
        while (true) {
            int i7 = pVar2.f9663c;
            int i8 = pVar2.f9662b;
            long j8 = i7 - i8;
            if (j5 < j8) {
                return pVar2.f9661a[i8 + ((int) j5)];
            }
            j5 -= j8;
            pVar2 = pVar2.f;
        }
    }

    public final long q(byte b3, long j2, long j5) {
        p pVar;
        long j6 = 0;
        if (j2 < 0 || j5 < j2) {
            throw new IllegalArgumentException("size=" + this.f9635b + " fromIndex=" + j2 + " toIndex=" + j5);
        }
        long j7 = this.f9635b;
        if (j5 > j7) {
            j5 = j7;
        }
        if (j2 == j5 || (pVar = this.f9634a) == null) {
            return -1L;
        }
        if (j7 - j2 < j2) {
            while (j7 > j2) {
                pVar = pVar.f9666g;
                j7 -= (long) (pVar.f9663c - pVar.f9662b);
            }
        } else {
            while (true) {
                long j8 = ((long) (pVar.f9663c - pVar.f9662b)) + j6;
                if (j8 >= j2) {
                    break;
                }
                pVar = pVar.f;
                j6 = j8;
            }
            j7 = j6;
        }
        while (j7 < j5) {
            byte[] bArr = pVar.f9661a;
            int iMin = (int) Math.min(pVar.f9663c, (((long) pVar.f9662b) + j5) - j7);
            for (int i3 = (int) ((((long) pVar.f9662b) + j2) - j7); i3 < iMin; i3++) {
                if (bArr[i3] == b3) {
                    return ((long) (i3 - pVar.f9662b)) + j7;
                }
            }
            j7 += (long) (pVar.f9663c - pVar.f9662b);
            pVar = pVar.f;
            j2 = j7;
        }
        return -1L;
    }

    public final int read(byte[] bArr, int i3, int i6) {
        v.a(bArr.length, i3, i6);
        p pVar = this.f9634a;
        if (pVar == null) {
            return -1;
        }
        int iMin = Math.min(i6, pVar.f9663c - pVar.f9662b);
        System.arraycopy(pVar.f9661a, pVar.f9662b, bArr, i3, iMin);
        int i7 = pVar.f9662b + iMin;
        pVar.f9662b = i7;
        this.f9635b -= (long) iMin;
        if (i7 == pVar.f9663c) {
            this.f9634a = pVar.a();
            q.a(pVar);
        }
        return iMin;
    }

    @Override // okio.f
    public final byte readByte() {
        long j2 = this.f9635b;
        if (j2 == 0) {
            throw new IllegalStateException("size == 0");
        }
        p pVar = this.f9634a;
        int i3 = pVar.f9662b;
        int i6 = pVar.f9663c;
        int i7 = i3 + 1;
        byte b3 = pVar.f9661a[i3];
        this.f9635b = j2 - 1;
        if (i7 != i6) {
            pVar.f9662b = i7;
            return b3;
        }
        this.f9634a = pVar.a();
        q.a(pVar);
        return b3;
    }

    @Override // okio.f
    public final int readInt() {
        long j2 = this.f9635b;
        if (j2 < 4) {
            throw new IllegalStateException("size < 4: " + this.f9635b);
        }
        p pVar = this.f9634a;
        int i3 = pVar.f9662b;
        int i6 = pVar.f9663c;
        if (i6 - i3 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = pVar.f9661a;
        int i7 = i3 + 3;
        int i8 = ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 2] & 255) << 8);
        int i9 = i3 + 4;
        int i10 = (bArr[i7] & 255) | i8;
        this.f9635b = j2 - 4;
        if (i9 != i6) {
            pVar.f9662b = i9;
            return i10;
        }
        this.f9634a = pVar.a();
        q.a(pVar);
        return i10;
    }

    @Override // okio.f
    public final short readShort() {
        long j2 = this.f9635b;
        if (j2 < 2) {
            throw new IllegalStateException("size < 2: " + this.f9635b);
        }
        p pVar = this.f9634a;
        int i3 = pVar.f9662b;
        int i6 = pVar.f9663c;
        if (i6 - i3 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = pVar.f9661a;
        int i7 = i3 + 1;
        int i8 = (bArr[i3] & 255) << 8;
        int i9 = i3 + 2;
        int i10 = (bArr[i7] & 255) | i8;
        this.f9635b = j2 - 2;
        if (i9 == i6) {
            this.f9634a = pVar.a();
            q.a(pVar);
        } else {
            pVar.f9662b = i9;
        }
        return (short) i10;
    }

    @Override // okio.f
    public final boolean request(long j2) {
        return this.f9635b >= j2;
    }

    @Override // okio.f
    public final void skip(long j2) throws EOFException {
        while (j2 > 0) {
            p pVar = this.f9634a;
            if (pVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j2, pVar.f9663c - pVar.f9662b);
            long j5 = iMin;
            this.f9635b -= j5;
            j2 -= j5;
            p pVar2 = this.f9634a;
            int i3 = pVar2.f9662b + iMin;
            pVar2.f9662b = i3;
            if (i3 == pVar2.f9663c) {
                this.f9634a = pVar2.a();
                q.a(pVar2);
            }
        }
    }

    public final byte[] t(long j2) throws EOFException {
        v.a(this.f9635b, 0L, j2);
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j2);
        }
        int i3 = (int) j2;
        byte[] bArr = new byte[i3];
        int i6 = 0;
        while (i6 < i3) {
            int i7 = read(bArr, i6, i3 - i6);
            if (i7 == -1) {
                throw new EOFException();
            }
            i6 += i7;
        }
        return bArr;
    }

    public final String toString() {
        long j2 = this.f9635b;
        if (j2 <= 2147483647L) {
            int i3 = (int) j2;
            return (i3 == 0 ? ByteString.f9618d : new SegmentedByteString(this, i3)).toString();
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f9635b);
    }

    @Override // okio.f
    public final String u() {
        return C(Long.MAX_VALUE);
    }

    @Override // okio.e
    public final e write(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        P(bArr.length, bArr);
        return this;
    }

    @Override // okio.e
    public final /* bridge */ /* synthetic */ e writeByte(int i3) {
        R(i3);
        return this;
    }

    @Override // okio.e
    public final /* bridge */ /* synthetic */ e writeInt(int i3) {
        T(i3);
        return this;
    }

    @Override // okio.e
    public final /* bridge */ /* synthetic */ e writeShort(int i3) {
        U(i3);
        return this;
    }

    public final String x(long j2, Charset charset) {
        v.a(this.f9635b, 0L, j2);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j2 > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j2);
        }
        if (j2 == 0) {
            return "";
        }
        p pVar = this.f9634a;
        int i3 = pVar.f9662b;
        if (((long) i3) + j2 > pVar.f9663c) {
            return new String(t(j2), charset);
        }
        String str = new String(pVar.f9661a, i3, (int) j2, charset);
        int i6 = (int) (((long) pVar.f9662b) + j2);
        pVar.f9662b = i6;
        this.f9635b -= j2;
        if (i6 == pVar.f9663c) {
            this.f9634a = pVar.a();
            q.a(pVar);
        }
        return str;
    }

    @Override // okio.s
    public final long y(long j2, d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        }
        long j5 = this.f9635b;
        if (j5 == 0) {
            return -1L;
        }
        if (j2 > j5) {
            j2 = j5;
        }
        dVar.f(j2, this);
        return j2;
    }

    public final String z() {
        try {
            return x(this.f9635b, v.f9674a);
        } catch (EOFException e7) {
            throw new AssertionError(e7);
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int iRemaining = byteBuffer.remaining();
            int i3 = iRemaining;
            while (i3 > 0) {
                p pVarK = K(1);
                int iMin = Math.min(i3, 8192 - pVarK.f9663c);
                byteBuffer.get(pVarK.f9661a, pVarK.f9663c, iMin);
                i3 -= iMin;
                pVarK.f9663c += iMin;
            }
            this.f9635b += (long) iRemaining;
            return iRemaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        p pVar = this.f9634a;
        if (pVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), pVar.f9663c - pVar.f9662b);
        byteBuffer.put(pVar.f9661a, pVar.f9662b, iMin);
        int i3 = pVar.f9662b + iMin;
        pVar.f9662b = i3;
        this.f9635b -= (long) iMin;
        if (i3 == pVar.f9663c) {
            this.f9634a = pVar.a();
            q.a(pVar);
        }
        return iMin;
    }
}
