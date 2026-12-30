package b6;

import com.bluetrum.fota.OtaConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Logger;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final okio.o f2686b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2685a = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a[] f2689e = new a[8];
    public int f = 7;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2690g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2691h = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2687c = OtaConstants.DEFAULT_BLOCK_SIZE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2688d = OtaConstants.DEFAULT_BLOCK_SIZE;

    public b(q qVar) {
        Logger logger = okio.j.f9646a;
        this.f2686b = new okio.o(qVar);
    }

    public final int a(int i3) {
        int i6;
        int i7 = 0;
        if (i3 > 0) {
            int length = this.f2689e.length;
            while (true) {
                length--;
                i6 = this.f;
                if (length < i6 || i3 <= 0) {
                    break;
                }
                int i8 = this.f2689e[length].f2684c;
                i3 -= i8;
                this.f2691h -= i8;
                this.f2690g--;
                i7++;
            }
            a[] aVarArr = this.f2689e;
            System.arraycopy(aVarArr, i6 + 1, aVarArr, i6 + 1 + i7, this.f2690g);
            this.f += i7;
        }
        return i7;
    }

    public final ByteString b(int i3) throws IOException {
        if (i3 >= 0) {
            a[] aVarArr = d.f2699a;
            if (i3 <= aVarArr.length - 1) {
                return aVarArr[i3].f2682a;
            }
        }
        int length = this.f + 1 + (i3 - d.f2699a.length);
        if (length >= 0) {
            a[] aVarArr2 = this.f2689e;
            if (length < aVarArr2.length) {
                return aVarArr2[length].f2682a;
            }
        }
        throw new IOException("Header index too large " + (i3 + 1));
    }

    public final void c(a aVar) {
        this.f2685a.add(aVar);
        int i3 = aVar.f2684c;
        int i6 = this.f2688d;
        if (i3 > i6) {
            Arrays.fill(this.f2689e, (Object) null);
            this.f = this.f2689e.length - 1;
            this.f2690g = 0;
            this.f2691h = 0;
            return;
        }
        a((this.f2691h + i3) - i6);
        int i7 = this.f2690g + 1;
        a[] aVarArr = this.f2689e;
        if (i7 > aVarArr.length) {
            a[] aVarArr2 = new a[aVarArr.length * 2];
            System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
            this.f = this.f2689e.length - 1;
            this.f2689e = aVarArr2;
        }
        int i8 = this.f;
        this.f = i8 - 1;
        this.f2689e[i8] = aVar;
        this.f2690g++;
        this.f2691h += i3;
    }

    public final ByteString d() {
        okio.o oVar = this.f2686b;
        byte b3 = oVar.readByte();
        int i3 = b3 & 255;
        boolean z4 = (b3 & 128) == 128;
        int iE = e(i3, 127);
        if (!z4) {
            return oVar.j(iE);
        }
        y yVar = y.f2799d;
        long j2 = iE;
        oVar.I(j2);
        byte[] bArrT = oVar.f9658a.t(j2);
        yVar.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        x xVar = yVar.f2800a;
        x xVar2 = xVar;
        int i6 = 0;
        int i7 = 0;
        for (byte b5 : bArrT) {
            i6 = (i6 << 8) | (b5 & 255);
            i7 += 8;
            while (i7 >= 8) {
                xVar2 = ((x[]) xVar2.f2796c)[(i6 >>> (i7 - 8)) & 255];
                if (((x[]) xVar2.f2796c) == null) {
                    byteArrayOutputStream.write(xVar2.f2794a);
                    i7 -= xVar2.f2795b;
                    xVar2 = xVar;
                } else {
                    i7 -= 8;
                }
            }
        }
        while (i7 > 0) {
            x xVar3 = ((x[]) xVar2.f2796c)[(i6 << (8 - i7)) & 255];
            x[] xVarArr = (x[]) xVar3.f2796c;
            int i8 = xVar3.f2795b;
            if (xVarArr != null || i8 > i7) {
                break;
            }
            byteArrayOutputStream.write(xVar3.f2794a);
            i7 -= i8;
            xVar2 = xVar;
        }
        return ByteString.i(byteArrayOutputStream.toByteArray());
    }

    public final int e(int i3, int i6) {
        int i7 = i3 & i6;
        if (i7 < i6) {
            return i7;
        }
        int i8 = 0;
        while (true) {
            byte b3 = this.f2686b.readByte();
            int i9 = b3 & 255;
            if ((b3 & 128) == 0) {
                return i6 + (i9 << i8);
            }
            i6 += (b3 & 127) << i8;
            i8 += 7;
        }
    }
}
