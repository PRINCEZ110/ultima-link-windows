package s;

import android.view.View;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u3.f f9971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f9972b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f9973c = new float[10];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9975e;

    public final float a(float f) {
        return (float) this.f9971a.w(f);
    }

    public void b(int i3, float f) {
        int[] iArr = this.f9972b;
        if (iArr.length < this.f9974d + 1) {
            this.f9972b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f9973c;
            this.f9973c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f9972b;
        int i6 = this.f9974d;
        iArr2[i6] = i3;
        this.f9973c[i6] = f;
        this.f9974d = i6 + 1;
    }

    public abstract void c(View view, float f);

    /* JADX WARN: Code duplicated, block: B:31:0x009d  */
    public void d(int i3) {
        int i6 = this.f9974d;
        if (i6 == 0) {
            return;
        }
        int[] iArr = this.f9972b;
        float[] fArr = this.f9973c;
        int[] iArr2 = new int[iArr.length + 10];
        iArr2[0] = i6 - 1;
        iArr2[1] = 0;
        int i7 = 2;
        while (i7 > 0) {
            int i8 = i7 - 1;
            int i9 = iArr2[i8];
            int i10 = i7 - 2;
            int i11 = iArr2[i10];
            if (i9 < i11) {
                int i12 = iArr[i11];
                int i13 = i9;
                int i14 = i13;
                while (i13 < i11) {
                    int i15 = iArr[i13];
                    if (i15 <= i12) {
                        int i16 = iArr[i14];
                        iArr[i14] = i15;
                        iArr[i13] = i16;
                        float f = fArr[i14];
                        fArr[i14] = fArr[i13];
                        fArr[i13] = f;
                        i14++;
                    }
                    i13++;
                }
                int i17 = iArr[i14];
                iArr[i14] = iArr[i11];
                iArr[i11] = i17;
                float f3 = fArr[i14];
                fArr[i14] = fArr[i11];
                fArr[i11] = f3;
                iArr2[i10] = i14 - 1;
                iArr2[i8] = i9;
                int i18 = i7 + 1;
                iArr2[i7] = i11;
                i7 += 2;
                iArr2[i18] = i14 + 1;
            } else {
                i7 = i10;
            }
        }
        int i19 = 1;
        for (int i20 = 1; i20 < this.f9974d; i20++) {
            int[] iArr3 = this.f9972b;
            if (iArr3[i20 - 1] != iArr3[i20]) {
                i19++;
            }
        }
        double[] dArr = new double[i19];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i19, 1);
        int i21 = 0;
        for (int i22 = 0; i22 < this.f9974d; i22++) {
            if (i22 > 0) {
                int[] iArr4 = this.f9972b;
                if (iArr4[i22] != iArr4[i22 - 1]) {
                    dArr[i21] = ((double) this.f9972b[i22]) * 0.01d;
                    dArr2[i21][0] = this.f9973c[i22];
                    i21++;
                }
            } else {
                dArr[i21] = ((double) this.f9972b[i22]) * 0.01d;
                dArr2[i21][0] = this.f9973c[i22];
                i21++;
            }
        }
        this.f9971a = u3.f.n(i3, dArr, dArr2);
    }

    public final String toString() {
        String str = this.f9975e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i3 = 0; i3 < this.f9974d; i3++) {
            str = str + "[" + this.f9972b[i3] + " , " + decimalFormat.format(this.f9973c[i3]) + "] ";
        }
        return str;
    }
}
