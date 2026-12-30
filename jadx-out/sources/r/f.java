package r;

/* JADX INFO: loaded from: classes.dex */
public final class f extends u3.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double[] f9946n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double[][] f9947o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double[][] f9948p;

    public static double f0(double d3, double d7, double d8, double d9, double d10, double d11) {
        double d12 = d7 * d7;
        double d13 = d7 * 6.0d;
        double d14 = 6.0d * d12 * d8;
        double d15 = (d14 + ((d13 * d9) + (((-6.0d) * d12) * d9))) - (d13 * d8);
        double d16 = 3.0d * d3;
        return (d3 * d10) + (((((d16 * d10) * d12) + (((d16 * d11) * d12) + d15)) - (((2.0d * d3) * d11) * d7)) - (((4.0d * d3) * d10) * d7));
    }

    public static double g0(double d3, double d7, double d8, double d9, double d10, double d11) {
        double d12 = d7 * d7;
        double d13 = d12 * d7;
        double d14 = 3.0d * d12;
        double d15 = d13 * 2.0d * d8;
        double d16 = ((d15 + ((d14 * d9) + (((-2.0d) * d13) * d9))) - (d14 * d8)) + d8;
        double d17 = d3 * d11;
        double d18 = (d17 * d13) + d16;
        double d19 = d3 * d10;
        return (d19 * d7) + ((((d13 * d19) + d18) - (d17 * d12)) - (((d3 * 2.0d) * d10) * d12));
    }

    @Override // u3.f
    public final void A(double d3, double[] dArr) {
        double[] dArr2 = this.f9946n;
        int length = dArr2.length;
        double[][] dArr3 = this.f9947o;
        int length2 = dArr3[0].length;
        double d7 = dArr2[0];
        if (d3 > d7) {
            d7 = dArr2[length - 1];
            if (d3 < d7) {
                d7 = d3;
            }
        }
        int i3 = 0;
        while (i3 < length - 1) {
            int i6 = i3 + 1;
            double d8 = dArr2[i6];
            if (d7 <= d8) {
                double d9 = dArr2[i3];
                double d10 = d8 - d9;
                double d11 = (d7 - d9) / d10;
                for (int i7 = 0; i7 < length2; i7++) {
                    double d12 = dArr3[i3][i7];
                    double d13 = dArr3[i6][i7];
                    double[][] dArr4 = this.f9948p;
                    dArr[i7] = f0(d10, d11, d12, d13, dArr4[i3][i7], dArr4[i6][i7]) / d10;
                }
                return;
            }
            i3 = i6;
        }
    }

    @Override // u3.f
    public final double[] C() {
        return this.f9946n;
    }

    @Override // u3.f
    public final double w(double d3) {
        double[][] dArr = this.f9947o;
        double[] dArr2 = this.f9946n;
        int length = dArr2.length;
        if (d3 <= dArr2[0]) {
            return dArr[0][0];
        }
        int i3 = length - 1;
        if (d3 >= dArr2[i3]) {
            return dArr[i3][0];
        }
        int i6 = 0;
        while (i6 < i3) {
            double d7 = dArr2[i6];
            if (d3 == d7) {
                return dArr[i6][0];
            }
            int i7 = i6 + 1;
            double d8 = dArr2[i7];
            if (d3 < d8) {
                double d9 = d8 - d7;
                double d10 = (d3 - d7) / d9;
                double d11 = dArr[i6][0];
                double d12 = dArr[i7][0];
                double[][] dArr3 = this.f9948p;
                return g0(d9, d10, d11, d12, dArr3[i6][0], dArr3[i7][0]);
            }
            i6 = i7;
        }
        return 0.0d;
    }

    @Override // u3.f
    public final void x(double d3, double[] dArr) {
        double[] dArr2 = this.f9946n;
        int length = dArr2.length;
        double[][] dArr3 = this.f9947o;
        int i3 = 0;
        int length2 = dArr3[0].length;
        if (d3 <= dArr2[0]) {
            for (int i6 = 0; i6 < length2; i6++) {
                dArr[i6] = dArr3[0][i6];
            }
            return;
        }
        int i7 = length - 1;
        if (d3 >= dArr2[i7]) {
            while (i3 < length2) {
                dArr[i3] = dArr3[i7][i3];
                i3++;
            }
            return;
        }
        int i8 = 0;
        while (i8 < i7) {
            if (d3 == dArr2[i8]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    dArr[i9] = dArr3[i8][i9];
                }
            }
            int i10 = i8 + 1;
            double d7 = dArr2[i10];
            if (d3 < d7) {
                double d8 = dArr2[i8];
                double d9 = d7 - d8;
                double d10 = (d3 - d8) / d9;
                while (i3 < length2) {
                    double d11 = dArr3[i8][i3];
                    double d12 = dArr3[i10][i3];
                    double[][] dArr4 = this.f9948p;
                    dArr[i3] = g0(d9, d10, d11, d12, dArr4[i8][i3], dArr4[i10][i3]);
                    i3++;
                }
                return;
            }
            i8 = i10;
        }
    }

    @Override // u3.f
    public final void y(double d3, float[] fArr) {
        double[] dArr = this.f9946n;
        int length = dArr.length;
        double[][] dArr2 = this.f9947o;
        int i3 = 0;
        int length2 = dArr2[0].length;
        if (d3 <= dArr[0]) {
            for (int i6 = 0; i6 < length2; i6++) {
                fArr[i6] = (float) dArr2[0][i6];
            }
            return;
        }
        int i7 = length - 1;
        if (d3 >= dArr[i7]) {
            while (i3 < length2) {
                fArr[i3] = (float) dArr2[i7][i3];
                i3++;
            }
            return;
        }
        int i8 = 0;
        while (i8 < i7) {
            if (d3 == dArr[i8]) {
                for (int i9 = 0; i9 < length2; i9++) {
                    fArr[i9] = (float) dArr2[i8][i9];
                }
            }
            int i10 = i8 + 1;
            double d7 = dArr[i10];
            if (d3 < d7) {
                double d8 = dArr[i8];
                double d9 = d7 - d8;
                double d10 = (d3 - d8) / d9;
                while (i3 < length2) {
                    double d11 = dArr2[i8][i3];
                    double d12 = dArr2[i10][i3];
                    double[][] dArr3 = this.f9948p;
                    fArr[i3] = (float) g0(d9, d10, d11, d12, dArr3[i8][i3], dArr3[i10][i3]);
                    i3++;
                }
                return;
            }
            i8 = i10;
        }
    }

    @Override // u3.f
    public final double z(double d3) {
        double[] dArr = this.f9946n;
        int length = dArr.length;
        double d7 = dArr[0];
        if (d3 >= d7) {
            d7 = dArr[length - 1];
            if (d3 < d7) {
                d7 = d3;
            }
        }
        int i3 = 0;
        while (i3 < length - 1) {
            int i6 = i3 + 1;
            double d8 = dArr[i6];
            if (d7 <= d8) {
                double d9 = dArr[i3];
                double d10 = d8 - d9;
                double[][] dArr2 = this.f9947o;
                double d11 = dArr2[i3][0];
                double d12 = dArr2[i6][0];
                double[][] dArr3 = this.f9948p;
                return f0(d10, (d7 - d9) / d10, d11, d12, dArr3[i3][0], dArr3[i6][0]) / d10;
            }
            i3 = i6;
        }
        return 0.0d;
    }
}
