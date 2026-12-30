package okio;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class SegmentedByteString extends ByteString {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient byte[][] f9621e;
    public final transient int[] f;

    public SegmentedByteString(d dVar, int i3) {
        super(null);
        v.a(dVar.f9635b, 0L, i3);
        p pVar = dVar.f9634a;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i3) {
            int i9 = pVar.f9663c;
            int i10 = pVar.f9662b;
            if (i9 == i10) {
                throw new AssertionError("s.limit == s.pos");
            }
            i7 += i9 - i10;
            i8++;
            pVar = pVar.f;
        }
        this.f9621e = new byte[i8][];
        this.f = new int[i8 * 2];
        p pVar2 = dVar.f9634a;
        int i11 = 0;
        while (i6 < i3) {
            byte[][] bArr = this.f9621e;
            bArr[i11] = pVar2.f9661a;
            int i12 = pVar2.f9663c;
            int i13 = pVar2.f9662b;
            int i14 = (i12 - i13) + i6;
            i6 = i14 > i3 ? i3 : i14;
            int[] iArr = this.f;
            iArr[i11] = i6;
            iArr[bArr.length + i11] = i13;
            pVar2.f9664d = true;
            i11++;
            pVar2 = pVar2.f;
        }
    }

    private Object writeReplace() {
        return s();
    }

    @Override // okio.ByteString
    public final String a() {
        throw null;
    }

    @Override // okio.ByteString
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString)) {
            return false;
        }
        ByteString byteString = (ByteString) obj;
        return byteString.l() == l() && k(byteString, l());
    }

    @Override // okio.ByteString
    public final byte f(int i3) {
        byte[][] bArr = this.f9621e;
        int length = bArr.length - 1;
        int[] iArr = this.f;
        v.a(iArr[length], i3, 1L);
        int iR = r(i3);
        return bArr[iR][(i3 - (iR == 0 ? 0 : iArr[iR - 1])) + iArr[bArr.length + iR]];
    }

    @Override // okio.ByteString
    public final String g() {
        return s().g();
    }

    @Override // okio.ByteString
    public final byte[] h() {
        return o();
    }

    @Override // okio.ByteString
    public final int hashCode() {
        int i3 = this.f9619a;
        if (i3 != 0) {
            return i3;
        }
        byte[][] bArr = this.f9621e;
        int length = bArr.length;
        int i6 = 0;
        int i7 = 1;
        int i8 = 0;
        while (i6 < length) {
            byte[] bArr2 = bArr[i6];
            int[] iArr = this.f;
            int i9 = iArr[length + i6];
            int i10 = iArr[i6];
            int i11 = (i10 - i8) + i9;
            while (i9 < i11) {
                i7 = (i7 * 31) + bArr2[i9];
                i9++;
            }
            i6++;
            i8 = i10;
        }
        this.f9619a = i7;
        return i7;
    }

    @Override // okio.ByteString
    public final boolean j(int i3, int i6, int i7, byte[] bArr) {
        if (i3 >= 0 && i3 <= l() - i7 && i6 >= 0 && i6 <= bArr.length - i7) {
            int iR = r(i3);
            while (i7 > 0) {
                int[] iArr = this.f;
                int i8 = iR == 0 ? 0 : iArr[iR - 1];
                int iMin = Math.min(i7, ((iArr[iR] - i8) + i8) - i3);
                byte[][] bArr2 = this.f9621e;
                int i9 = (i3 - i8) + iArr[bArr2.length + iR];
                byte[] bArr3 = bArr2[iR];
                Charset charset = v.f9674a;
                for (int i10 = 0; i10 < iMin; i10++) {
                    if (bArr3[i10 + i9] == bArr[i10 + i6]) {
                    }
                }
                i3 += iMin;
                i6 += iMin;
                i7 -= iMin;
                iR++;
            }
            return true;
        }
        return false;
    }

    @Override // okio.ByteString
    public final boolean k(ByteString byteString, int i3) {
        if (l() - i3 >= 0) {
            int iR = r(0);
            int i6 = 0;
            int i7 = 0;
            while (i3 > 0) {
                int[] iArr = this.f;
                int i8 = iR == 0 ? 0 : iArr[iR - 1];
                int iMin = Math.min(i3, ((iArr[iR] - i8) + i8) - i6);
                byte[][] bArr = this.f9621e;
                if (byteString.j(i7, (i6 - i8) + iArr[bArr.length + iR], iMin, bArr[iR])) {
                    i6 += iMin;
                    i7 += iMin;
                    i3 -= iMin;
                    iR++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // okio.ByteString
    public final int l() {
        return this.f[this.f9621e.length - 1];
    }

    @Override // okio.ByteString
    public final ByteString m() {
        return s().m();
    }

    @Override // okio.ByteString
    public final ByteString n() {
        return s().n();
    }

    @Override // okio.ByteString
    public final byte[] o() {
        byte[][] bArr = this.f9621e;
        int length = bArr.length - 1;
        int[] iArr = this.f;
        byte[] bArr2 = new byte[iArr[length]];
        int length2 = bArr.length;
        int i3 = 0;
        int i6 = 0;
        while (i3 < length2) {
            int i7 = iArr[length2 + i3];
            int i8 = iArr[i3];
            System.arraycopy(bArr[i3], i7, bArr2, i6, i8 - i6);
            i3++;
            i6 = i8;
        }
        return bArr2;
    }

    @Override // okio.ByteString
    public final String p() {
        return s().p();
    }

    @Override // okio.ByteString
    public final void q(d dVar) {
        byte[][] bArr = this.f9621e;
        int length = bArr.length;
        int i3 = 0;
        int i6 = 0;
        while (i3 < length) {
            int[] iArr = this.f;
            int i7 = iArr[length + i3];
            int i8 = iArr[i3];
            p pVar = new p(bArr[i3], i7, (i7 + i8) - i6);
            p pVar2 = dVar.f9634a;
            if (pVar2 == null) {
                pVar.f9666g = pVar;
                pVar.f = pVar;
                dVar.f9634a = pVar;
            } else {
                pVar2.f9666g.b(pVar);
            }
            i3++;
            i6 = i8;
        }
        dVar.f9635b += (long) i6;
    }

    public final int r(int i3) {
        int iBinarySearch = Arrays.binarySearch(this.f, 0, this.f9621e.length, i3 + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    public final ByteString s() {
        return new ByteString(o());
    }

    @Override // okio.ByteString
    public final String toString() {
        return s().toString();
    }
}
