package r;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b extends u3.f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f9935n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double[] f9936o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object[] f9937p;

    public /* synthetic */ b() {
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0016 A[PHI: r5
  0x0016: PHI (r5v7 double) = (r5v1 double), (r5v3 double) binds: [B:5:0x0014, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // u3.f
    public final void A(double d3, double[] dArr) {
        switch (this.f9935n) {
            case 0:
                a[] aVarArr = (a[]) this.f9937p;
                double d7 = aVarArr[0].f9921c;
                if (d3 < d7) {
                    d3 = d7;
                } else if (d3 > aVarArr[aVarArr.length - 1].f9922d) {
                    d3 = aVarArr[aVarArr.length - 1].f9922d;
                }
                for (int i3 = 0; i3 < aVarArr.length; i3++) {
                    a aVar = aVarArr[i3];
                    if (d3 <= aVar.f9922d) {
                        if (aVar.f9934r) {
                            dArr[0] = aVar.f9929l;
                            dArr[1] = aVar.m;
                        } else {
                            aVar.d(d3);
                            dArr[0] = aVarArr[i3].a();
                            a aVar2 = aVarArr[i3];
                            double d8 = aVar2.f9927j * aVar2.f9932p;
                            double d9 = (-aVar2.f9928k) * aVar2.f9931o;
                            double dHypot = aVar2.f9930n / Math.hypot(d8, d9);
                            dArr[1] = aVar2.f9933q ? (-d9) * dHypot : d9 * dHypot;
                        }
                    }
                    break;
                }
                break;
            default:
                double[] dArr2 = this.f9936o;
                int length = dArr2.length;
                double[][] dArr3 = (double[][]) this.f9937p;
                int length2 = dArr3[0].length;
                double d10 = dArr2[0];
                if (d3 <= d10) {
                    d3 = d10;
                } else {
                    d10 = dArr2[length - 1];
                    if (d3 >= d10) {
                        d3 = d10;
                    }
                }
                int i6 = 0;
                while (i6 < length - 1) {
                    int i7 = i6 + 1;
                    double d11 = dArr2[i7];
                    if (d3 <= d11) {
                        double d12 = d11 - dArr2[i6];
                        for (int i8 = 0; i8 < length2; i8++) {
                            dArr[i8] = (dArr3[i7][i8] - dArr3[i6][i8]) / d12;
                        }
                    } else {
                        i6 = i7;
                    }
                    break;
                }
                break;
        }
    }

    @Override // u3.f
    public final double[] C() {
        switch (this.f9935n) {
            case 0:
                break;
        }
        return this.f9936o;
    }

    @Override // u3.f
    public final double w(double d3) {
        switch (this.f9935n) {
            case 0:
                a[] aVarArr = (a[]) this.f9937p;
                double d7 = aVarArr[0].f9921c;
                if (d3 < d7) {
                    d3 = d7;
                } else if (d3 > aVarArr[aVarArr.length - 1].f9922d) {
                    d3 = aVarArr[aVarArr.length - 1].f9922d;
                }
                for (int i3 = 0; i3 < aVarArr.length; i3++) {
                    a aVar = aVarArr[i3];
                    if (d3 <= aVar.f9922d) {
                        if (aVar.f9934r) {
                            return aVar.b(d3);
                        }
                        aVar.d(d3);
                        a aVar2 = aVarArr[i3];
                        return (aVar2.f9927j * aVar2.f9931o) + aVar2.f9929l;
                    }
                }
                return Double.NaN;
            default:
                double[][] dArr = (double[][]) this.f9937p;
                double[] dArr2 = this.f9936o;
                int length = dArr2.length;
                if (d3 <= dArr2[0]) {
                    return dArr[0][0];
                }
                int i6 = length - 1;
                if (d3 >= dArr2[i6]) {
                    return dArr[i6][0];
                }
                int i7 = 0;
                while (i7 < i6) {
                    double d8 = dArr2[i7];
                    if (d3 == d8) {
                        return dArr[i7][0];
                    }
                    int i8 = i7 + 1;
                    double d9 = dArr2[i8];
                    if (d3 < d9) {
                        double d10 = (d3 - d8) / (d9 - d8);
                        return (dArr[i8][0] * d10) + ((1.0d - d10) * dArr[i7][0]);
                    }
                    i7 = i8;
                }
                return 0.0d;
        }
    }

    @Override // u3.f
    public final void x(double d3, double[] dArr) {
        switch (this.f9935n) {
            case 0:
                a[] aVarArr = (a[]) this.f9937p;
                double d7 = aVarArr[0].f9921c;
                if (d3 < d7) {
                    d3 = d7;
                }
                if (d3 > aVarArr[aVarArr.length - 1].f9922d) {
                    d3 = aVarArr[aVarArr.length - 1].f9922d;
                }
                for (int i3 = 0; i3 < aVarArr.length; i3++) {
                    a aVar = aVarArr[i3];
                    if (d3 <= aVar.f9922d) {
                        if (aVar.f9934r) {
                            dArr[0] = aVar.b(d3);
                            dArr[1] = aVarArr[i3].c(d3);
                        } else {
                            aVar.d(d3);
                            a aVar2 = aVarArr[i3];
                            dArr[0] = (aVar2.f9927j * aVar2.f9931o) + aVar2.f9929l;
                            dArr[1] = (aVar2.f9928k * aVar2.f9932p) + aVar2.m;
                        }
                    }
                    break;
                }
                break;
            default:
                double[] dArr2 = this.f9936o;
                int length = dArr2.length;
                double[][] dArr3 = (double[][]) this.f9937p;
                int i6 = 0;
                int length2 = dArr3[0].length;
                if (d3 <= dArr2[0]) {
                    for (int i7 = 0; i7 < length2; i7++) {
                        dArr[i7] = dArr3[0][i7];
                    }
                } else {
                    int i8 = length - 1;
                    if (d3 >= dArr2[i8]) {
                        while (i6 < length2) {
                            dArr[i6] = dArr3[i8][i6];
                            i6++;
                        }
                    } else {
                        int i9 = 0;
                        while (i9 < i8) {
                            if (d3 == dArr2[i9]) {
                                for (int i10 = 0; i10 < length2; i10++) {
                                    dArr[i10] = dArr3[i9][i10];
                                }
                            }
                            int i11 = i9 + 1;
                            double d8 = dArr2[i11];
                            if (d3 < d8) {
                                double d9 = dArr2[i9];
                                double d10 = (d3 - d9) / (d8 - d9);
                                while (i6 < length2) {
                                    dArr[i6] = (dArr3[i11][i6] * d10) + ((1.0d - d10) * dArr3[i9][i6]);
                                    i6++;
                                }
                            } else {
                                i9 = i11;
                            }
                        }
                    }
                }
                break;
        }
    }

    @Override // u3.f
    public final void y(double d3, float[] fArr) {
        switch (this.f9935n) {
            case 0:
                a[] aVarArr = (a[]) this.f9937p;
                double d7 = aVarArr[0].f9921c;
                if (d3 < d7) {
                    d3 = d7;
                } else if (d3 > aVarArr[aVarArr.length - 1].f9922d) {
                    d3 = aVarArr[aVarArr.length - 1].f9922d;
                }
                for (int i3 = 0; i3 < aVarArr.length; i3++) {
                    a aVar = aVarArr[i3];
                    if (d3 <= aVar.f9922d) {
                        if (aVar.f9934r) {
                            fArr[0] = (float) aVar.b(d3);
                            fArr[1] = (float) aVarArr[i3].c(d3);
                        } else {
                            aVar.d(d3);
                            a aVar2 = aVarArr[i3];
                            fArr[0] = (float) ((aVar2.f9927j * aVar2.f9931o) + aVar2.f9929l);
                            fArr[1] = (float) ((aVar2.f9928k * aVar2.f9932p) + aVar2.m);
                        }
                    }
                    break;
                }
                break;
            default:
                double[] dArr = this.f9936o;
                int length = dArr.length;
                double[][] dArr2 = (double[][]) this.f9937p;
                int i6 = 0;
                int length2 = dArr2[0].length;
                if (d3 <= dArr[0]) {
                    for (int i7 = 0; i7 < length2; i7++) {
                        fArr[i7] = (float) dArr2[0][i7];
                    }
                } else {
                    int i8 = length - 1;
                    if (d3 >= dArr[i8]) {
                        while (i6 < length2) {
                            fArr[i6] = (float) dArr2[i8][i6];
                            i6++;
                        }
                    } else {
                        int i9 = 0;
                        while (i9 < i8) {
                            if (d3 == dArr[i9]) {
                                for (int i10 = 0; i10 < length2; i10++) {
                                    fArr[i10] = (float) dArr2[i9][i10];
                                }
                            }
                            int i11 = i9 + 1;
                            double d8 = dArr[i11];
                            if (d3 < d8) {
                                double d9 = dArr[i9];
                                double d10 = (d3 - d9) / (d8 - d9);
                                while (i6 < length2) {
                                    fArr[i6] = (float) ((dArr2[i11][i6] * d10) + ((1.0d - d10) * dArr2[i9][i6]));
                                    i6++;
                                }
                            } else {
                                i9 = i11;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f A[PHI: r3
  0x000f: PHI (r3v9 double) = (r3v3 double), (r3v5 double) binds: [B:5:0x000d, B:8:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // u3.f
    public final double z(double d3) {
        switch (this.f9935n) {
            case 0:
                a[] aVarArr = (a[]) this.f9937p;
                double d7 = aVarArr[0].f9921c;
                if (d3 < d7) {
                    d3 = d7;
                }
                if (d3 > aVarArr[aVarArr.length - 1].f9922d) {
                    d3 = aVarArr[aVarArr.length - 1].f9922d;
                }
                for (int i3 = 0; i3 < aVarArr.length; i3++) {
                    a aVar = aVarArr[i3];
                    if (d3 <= aVar.f9922d) {
                        if (aVar.f9934r) {
                            return aVar.f9929l;
                        }
                        aVar.d(d3);
                        return aVarArr[i3].a();
                    }
                }
                return Double.NaN;
            default:
                double[] dArr = this.f9936o;
                int length = dArr.length;
                double d8 = dArr[0];
                if (d3 < d8) {
                    d3 = d8;
                } else {
                    d8 = dArr[length - 1];
                    if (d3 >= d8) {
                        d3 = d8;
                    }
                }
                int i6 = 0;
                while (i6 < length - 1) {
                    int i7 = i6 + 1;
                    double d9 = dArr[i7];
                    if (d3 <= d9) {
                        double d10 = d9 - dArr[i6];
                        double[][] dArr2 = (double[][]) this.f9937p;
                        return (dArr2[i7][0] - dArr2[i6][0]) / d10;
                    }
                    i6 = i7;
                }
                return 0.0d;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, r.b] */
    public b(int[] iArr, double[] dArr, double[][] dArr2) {
        int i3;
        double[] dArr3;
        double[] dArr4 = dArr;
        ?? obj = new Object();
        obj.f9936o = dArr4;
        int i6 = 1;
        obj.f9937p = new a[dArr4.length - 1];
        boolean z4 = false;
        int i7 = 0;
        int i8 = 1;
        int i9 = 1;
        b bVar = obj;
        while (true) {
            a[] aVarArr = (a[]) bVar.f9937p;
            if (i7 >= aVarArr.length) {
                return;
            }
            int i10 = iArr[i7];
            if (i10 == 0) {
                i9 = 3;
            } else if (i10 == i6) {
                i8 = i6;
                i9 = i8;
            } else {
                if (i10 != 2) {
                    if (i10 == 3) {
                        if (i8 != i6) {
                            i8 = i6;
                        }
                        i9 = i8;
                    }
                }
                i8 = 2;
                i9 = i8;
            }
            double d3 = dArr4[i7];
            int i11 = i7 + 1;
            double d7 = dArr4[i11];
            double[] dArr5 = dArr2[i7];
            double d8 = dArr5[z4 ? 1 : 0];
            boolean z6 = i6;
            int i12 = i7;
            double d9 = dArr5[z6 ? 1 : 0];
            double[] dArr6 = dArr2[i11];
            double d10 = dArr6[z4 ? 1 : 0];
            double d11 = dArr6[z6 ? 1 : 0];
            a aVar = new a();
            aVar.f9934r = z4;
            z4 = i9 == z6 ? z6 ? 1 : 0 : z4;
            aVar.f9933q = z4;
            aVar.f9921c = d3;
            aVar.f9922d = d7;
            double d12 = d7 - d3;
            double d13 = 1.0d / d12;
            aVar.f9926i = d13;
            if (3 == i9) {
                aVar.f9934r = z6;
            }
            double d14 = d10 - d8;
            int i13 = i8;
            int i14 = i9;
            double d15 = d11 - d9;
            if (aVar.f9934r || Math.abs(d14) < 0.001d || Math.abs(d15) < 0.001d) {
                i3 = 1;
                aVar.f9934r = true;
                aVar.f9923e = d8;
                aVar.f = d10;
                aVar.f9924g = d9;
                aVar.f9925h = d11;
                double dHypot = Math.hypot(d15, d14);
                aVar.f9920b = dHypot;
                aVar.f9930n = dHypot * d13;
                aVar.f9929l = d14 / d12;
                aVar.m = d15 / d12;
            } else {
                double[] dArr7 = new double[101];
                aVar.f9919a = dArr7;
                aVar.f9927j = ((double) (z4 ? -1 : 1)) * d14;
                aVar.f9928k = d15 * ((double) (z4 ? 1 : -1));
                aVar.f9929l = z4 ? d10 : d8;
                aVar.m = z4 ? d9 : d11;
                double d16 = d9 - d11;
                int i15 = 0;
                double dHypot2 = 0.0d;
                double d17 = 0.0d;
                double d18 = 0.0d;
                while (true) {
                    dArr3 = a.f9918s;
                    if (i15 >= 91) {
                        break;
                    }
                    double d19 = d16;
                    int i16 = i15;
                    double radians = Math.toRadians((((double) i15) * 90.0d) / ((double) 90));
                    double dSin = Math.sin(radians) * d14;
                    double dCos = Math.cos(radians) * d19;
                    if (i16 > 0) {
                        dHypot2 += Math.hypot(dSin - d17, dCos - d18);
                        dArr3[i16] = dHypot2;
                    }
                    d18 = dCos;
                    d17 = dSin;
                    i15 = i16 + 1;
                    d16 = d19;
                }
                aVar.f9920b = dHypot2;
                for (int i17 = 0; i17 < 91; i17++) {
                    dArr3[i17] = dArr3[i17] / dHypot2;
                }
                for (int i18 = 0; i18 < 101; i18++) {
                    double d20 = ((double) i18) / ((double) 100);
                    int iBinarySearch = Arrays.binarySearch(dArr3, d20);
                    if (iBinarySearch >= 0) {
                        dArr7[i18] = iBinarySearch / 90;
                    } else if (iBinarySearch == -1) {
                        dArr7[i18] = 0.0d;
                    } else {
                        int i19 = -iBinarySearch;
                        int i20 = i19 - 2;
                        double d21 = dArr3[i20];
                        dArr7[i18] = (((d20 - d21) / (dArr3[i19 - 1] - d21)) + ((double) i20)) / ((double) 90);
                    }
                }
                aVar.f9930n = aVar.f9920b * aVar.f9926i;
                i3 = 1;
            }
            aVarArr[i12] = aVar;
            bVar = this;
            dArr4 = dArr;
            i6 = i3;
            i8 = i13;
            i7 = i11;
            i9 = i14;
            z4 = false;
        }
    }
}
