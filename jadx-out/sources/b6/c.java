package b6;

import com.bluetrum.fota.OtaConstants;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okio.d f2692a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2694c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2693b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a[] f2696e = new a[8];
    public int f = 7;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2697g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2698h = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2695d = OtaConstants.DEFAULT_BLOCK_SIZE;

    public c(okio.d dVar) {
        this.f2692a = dVar;
    }

    public final void a(int i3) {
        int i6;
        if (i3 > 0) {
            int length = this.f2696e.length - 1;
            int i7 = 0;
            while (true) {
                i6 = this.f;
                if (length < i6 || i3 <= 0) {
                    break;
                }
                int i8 = this.f2696e[length].f2684c;
                i3 -= i8;
                this.f2698h -= i8;
                this.f2697g--;
                i7++;
                length--;
            }
            a[] aVarArr = this.f2696e;
            int i9 = i6 + 1;
            System.arraycopy(aVarArr, i9, aVarArr, i9 + i7, this.f2697g);
            a[] aVarArr2 = this.f2696e;
            int i10 = this.f + 1;
            Arrays.fill(aVarArr2, i10, i10 + i7, (Object) null);
            this.f += i7;
        }
    }

    public final void b(a aVar) {
        int i3 = aVar.f2684c;
        int i6 = this.f2695d;
        if (i3 > i6) {
            Arrays.fill(this.f2696e, (Object) null);
            this.f = this.f2696e.length - 1;
            this.f2697g = 0;
            this.f2698h = 0;
            return;
        }
        a((this.f2698h + i3) - i6);
        int i7 = this.f2697g + 1;
        a[] aVarArr = this.f2696e;
        if (i7 > aVarArr.length) {
            a[] aVarArr2 = new a[aVarArr.length * 2];
            System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
            this.f = this.f2696e.length - 1;
            this.f2696e = aVarArr2;
        }
        int i8 = this.f;
        this.f = i8 - 1;
        this.f2696e[i8] = aVar;
        this.f2697g++;
        this.f2698h += i3;
    }

    public final void c(ByteString byteString) {
        y.f2799d.getClass();
        long j2 = 0;
        long j5 = 0;
        for (int i3 = 0; i3 < byteString.l(); i3++) {
            j5 += (long) y.f2798c[byteString.f(i3) & 255];
        }
        int i6 = (int) ((j5 + 7) >> 3);
        int iL = byteString.l();
        okio.d dVar = this.f2692a;
        if (i6 >= iL) {
            e(byteString.l(), 127, 0);
            byteString.q(dVar);
            return;
        }
        okio.d dVar2 = new okio.d();
        y.f2799d.getClass();
        int i7 = 0;
        for (int i8 = 0; i8 < byteString.l(); i8++) {
            int iF = byteString.f(i8) & 255;
            int i9 = y.f2797b[iF];
            byte b3 = y.f2798c[iF];
            j2 = (j2 << b3) | ((long) i9);
            i7 += b3;
            while (i7 >= 8) {
                i7 -= 8;
                dVar2.R((int) (j2 >> i7));
            }
        }
        if (i7 > 0) {
            dVar2.R((int) ((j2 << (8 - i7)) | ((long) (255 >>> i7))));
        }
        try {
            ByteString byteString2 = new ByteString(dVar2.t(dVar2.f9635b));
            e(byteString2.l(), 127, 128);
            byteString2.q(dVar);
        } catch (EOFException e7) {
            throw new AssertionError(e7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final void d(ArrayList arrayList) {
        int length;
        int length2;
        if (this.f2694c) {
            int i3 = this.f2693b;
            if (i3 < this.f2695d) {
                e(i3, 31, 32);
            }
            this.f2694c = false;
            this.f2693b = Integer.MAX_VALUE;
            e(this.f2695d, 31, 32);
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            a aVar = (a) arrayList.get(i6);
            ByteString byteStringN = aVar.f2682a.n();
            ByteString byteString = aVar.f2683b;
            Integer num = (Integer) d.f2700b.get(byteStringN);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (length2 <= 1 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    a[] aVarArr = d.f2699a;
                    if (Objects.equals(aVarArr[iIntValue].f2683b, byteString)) {
                        length = length2;
                    } else if (Objects.equals(aVarArr[length2].f2683b, byteString)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.f2696e.length;
                for (int i7 = this.f + 1; i7 < length3; i7++) {
                    if (Objects.equals(this.f2696e[i7].f2682a, byteStringN)) {
                        if (Objects.equals(this.f2696e[i7].f2683b, byteString)) {
                            length2 = (i7 - this.f) + d.f2699a.length;
                            break;
                        } else if (length == -1) {
                            length = (i7 - this.f) + d.f2699a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else if (length == -1) {
                this.f2692a.R(64);
                c(byteStringN);
                c(byteString);
                b(aVar);
            } else {
                ByteString byteString2 = a.f2677d;
                byteStringN.getClass();
                if (!byteStringN.k(byteString2, byteString2.l()) || a.f2681i.equals(byteStringN)) {
                    e(length, 63, 64);
                    c(byteString);
                    b(aVar);
                } else {
                    e(length, 15, 0);
                    c(byteString);
                }
            }
        }
    }

    public final void e(int i3, int i6, int i7) {
        okio.d dVar = this.f2692a;
        if (i3 < i6) {
            dVar.R(i3 | i7);
            return;
        }
        dVar.R(i7 | i6);
        int i8 = i3 - i6;
        while (i8 >= 128) {
            dVar.R(128 | (i8 & 127));
            i8 >>>= 7;
        }
        dVar.R(i8);
    }
}
