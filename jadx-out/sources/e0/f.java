package e0;

import android.graphics.Path;
import android.util.Log;
import com.bluetrum.fota.OtaError;
import com.umeng.commonsdk.statistics.UMErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char f8378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f8379b;

    public static void a(Path path, float f, float f3, float f7, float f8, float f9, float f10, float f11, boolean z4, boolean z6) {
        double d3;
        double d7;
        double radians = Math.toRadians(f11);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d8 = f;
        double d9 = f3;
        double d10 = f9;
        double d11 = ((d9 * dSin) + (d8 * dCos)) / d10;
        double d12 = f10;
        double d13 = ((d9 * dCos) + (((double) (-f)) * dSin)) / d12;
        double d14 = f8;
        double d15 = ((d14 * dSin) + (((double) f7) * dCos)) / d10;
        double d16 = ((d14 * dCos) + (((double) (-f7)) * dSin)) / d12;
        double d17 = d11 - d15;
        double d18 = d13 - d16;
        double d19 = (d11 + d15) / 2.0d;
        double d20 = (d13 + d16) / 2.0d;
        double d21 = (d18 * d18) + (d17 * d17);
        if (d21 == 0.0d) {
            Log.w("PathParser", " Points are coincident");
            return;
        }
        double d22 = (1.0d / d21) - 0.25d;
        if (d22 < 0.0d) {
            Log.w("PathParser", "Points are too far apart " + d21);
            float fSqrt = (float) (Math.sqrt(d21) / 1.99999d);
            a(path, f, f3, f7, f8, f9 * fSqrt, fSqrt * f10, f11, z4, z6);
            return;
        }
        double dSqrt = Math.sqrt(d22);
        double d23 = dSqrt * d17;
        double d24 = dSqrt * d18;
        if (z4 == z6) {
            d3 = d19 - d24;
            d7 = d20 + d23;
        } else {
            d3 = d19 + d24;
            d7 = d20 - d23;
        }
        double dAtan2 = Math.atan2(d13 - d7, d11 - d3);
        double dAtan3 = Math.atan2(d16 - d7, d15 - d3) - dAtan2;
        if (z6 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d25 = d3 * d10;
        double d26 = d7 * d12;
        double d27 = (d25 * dCos) - (d26 * dSin);
        double d28 = (d26 * dCos) + (d25 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(radians);
        double dSin2 = Math.sin(radians);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d29 = -d10;
        double d30 = d29 * dCos2;
        double d31 = d12 * dSin2;
        double d32 = (d30 * dSin3) - (d31 * dCos3);
        double d33 = d29 * dSin2;
        double d34 = d12 * dCos2;
        double d35 = dAtan3 / ((double) iCeil);
        double d36 = (dCos3 * d34) + (dSin3 * d33);
        double d37 = d8;
        double d38 = d9;
        int i3 = 0;
        double d39 = dAtan2;
        while (i3 < iCeil) {
            double d40 = d39 + d35;
            double dSin4 = Math.sin(d40);
            double dCos4 = Math.cos(d40);
            int i6 = iCeil;
            double d41 = (((d10 * dCos2) * dCos4) + d27) - (d31 * dSin4);
            double d42 = (d34 * dSin4) + (d10 * dSin2 * dCos4) + d28;
            double d43 = (d30 * dSin4) - (d31 * dCos4);
            double d44 = (dCos4 * d34) + (dSin4 * d33);
            double d45 = d40 - d39;
            double dTan = Math.tan(d45 / 2.0d);
            double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d45)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d32 * dSqrt2) + d37), (float) ((d36 * dSqrt2) + d38), (float) (d41 - (dSqrt2 * d43)), (float) (d42 - (dSqrt2 * d44)), (float) d41, (float) d42);
            i3++;
            d38 = d42;
            dCos2 = dCos2;
            d33 = d33;
            d39 = d40;
            d36 = d44;
            d37 = d41;
            iCeil = i6;
            d32 = d43;
            d35 = d35;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(f[] fVarArr, Path path) {
        int i3;
        int i6;
        int i7;
        float f;
        float f3;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        int i8 = 6;
        float[] fArr = new float[6];
        int i9 = 0;
        char c2 = 'm';
        int i10 = 0;
        while (i10 < fVarArr.length) {
            f fVar = fVarArr[i10];
            char c7 = fVar.f8378a;
            float[] fArr2 = fVar.f8379b;
            float f16 = fArr[i9];
            float f17 = fArr[1];
            float f18 = fArr[2];
            float f19 = fArr[3];
            float f20 = fArr[4];
            float f21 = fArr[5];
            switch (c7) {
                case OtaError.ERROR_CODE_WRONG_DATA_LEN /* 65 */:
                case 'a':
                    i3 = 7;
                    break;
                case 'C':
                case 'c':
                    i3 = i8;
                    break;
                case 'H':
                case 'V':
                case com.umeng.ccg.c.f7654e /* 104 */:
                case 'v':
                    i3 = 1;
                    break;
                case 'Q':
                case 'S':
                case UMErrorCode.E_UM_BE_RAW_OVERSIZE /* 113 */:
                case 's':
                    i3 = 4;
                    break;
                case 'Z':
                case UMErrorCode.E_UM_BE_ERROR_WORK_MODE /* 122 */:
                    path.close();
                    path.moveTo(f20, f21);
                    f16 = f20;
                    f18 = f16;
                    f17 = f21;
                    f19 = f17;
                default:
                    i3 = 2;
                    break;
            }
            float f22 = f17;
            float f23 = f20;
            float f24 = f21;
            float f25 = f16;
            int i11 = i9;
            while (i11 < fArr2.length) {
                if (c7 == 'A') {
                    i6 = i11;
                    fArr2 = fArr2;
                    i7 = i9;
                    float f26 = f22;
                    c7 = c7;
                    int i12 = i6 + 5;
                    int i13 = i6 + 6;
                    a(path, f25, f26, fArr2[i12], fArr2[i13], fArr2[i6], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3] != 0.0f ? 1 : i7, fArr2[i6 + 4] != 0.0f ? 1 : i7);
                    f18 = fArr2[i12];
                    f25 = f18;
                    f = fArr2[i13];
                    f19 = f;
                } else if (c7 == 'C') {
                    i6 = i11;
                    c7 = c7;
                    fArr2 = fArr2;
                    i7 = i9;
                    int i14 = i6 + 2;
                    int i15 = i6 + 3;
                    int i16 = i6 + 4;
                    int i17 = i6 + 5;
                    path.cubicTo(fArr2[i6], fArr2[i6 + 1], fArr2[i14], fArr2[i15], fArr2[i16], fArr2[i17]);
                    float f27 = fArr2[i16];
                    float f28 = fArr2[i17];
                    f25 = f27;
                    f18 = fArr2[i14];
                    f19 = fArr2[i15];
                    f = f28;
                } else if (c7 != 'H') {
                    if (c7 != 'Q') {
                        i7 = i9;
                        if (c7 == 'V') {
                            i6 = i11;
                            c7 = c7;
                            fArr2 = fArr2;
                            path.lineTo(f25, fArr2[i6]);
                            f = fArr2[i6];
                        } else if (c7 != 'a') {
                            if (c7 == 'c') {
                                i6 = i11;
                                int i18 = i6 + 2;
                                int i19 = i6 + 3;
                                int i20 = i6 + 4;
                                int i21 = i6 + 5;
                                path.rCubicTo(fArr2[i6], fArr2[i6 + 1], fArr2[i18], fArr2[i19], fArr2[i20], fArr2[i21]);
                                float f29 = fArr2[i18] + f25;
                                float f30 = f22 + fArr2[i19];
                                f25 += fArr2[i20];
                                f22 += fArr2[i21];
                                f18 = f29;
                                f19 = f30;
                            } else if (c7 != 'h') {
                                if (c7 != 'q') {
                                    if (c7 != 'v') {
                                        if (c7 == 'L') {
                                            i6 = i11;
                                            int i22 = i6 + 1;
                                            path.lineTo(fArr2[i6], fArr2[i22]);
                                            f11 = fArr2[i6];
                                            f = fArr2[i22];
                                        } else if (c7 == 'M') {
                                            i6 = i11;
                                            f11 = fArr2[i6];
                                            f = fArr2[i6 + 1];
                                            if (i6 > 0) {
                                                path.lineTo(f11, f);
                                            } else {
                                                path.moveTo(f11, f);
                                                f25 = f11;
                                                f23 = f25;
                                                f24 = f;
                                            }
                                            c7 = c7;
                                            fArr2 = fArr2;
                                        } else if (c7 == 'S') {
                                            i6 = i11;
                                            if (c2 == 'c' || c2 == 's' || c2 == 'C' || c2 == 'S') {
                                                f25 = (f25 * 2.0f) - f18;
                                                f22 = (f22 * 2.0f) - f19;
                                            }
                                            float f31 = f25;
                                            int i23 = i6 + 1;
                                            int i24 = i6 + 2;
                                            int i25 = i6 + 3;
                                            path.cubicTo(f31, f22, fArr2[i6], fArr2[i23], fArr2[i24], fArr2[i25]);
                                            f3 = fArr2[i6];
                                            f19 = fArr2[i23];
                                            f25 = fArr2[i24];
                                            f = fArr2[i25];
                                            fArr2 = fArr2;
                                        } else if (c7 != 'T') {
                                            if (c7 == 'l') {
                                                i6 = i11;
                                                int i26 = i6 + 1;
                                                path.rLineTo(fArr2[i6], fArr2[i26]);
                                                f25 += fArr2[i6];
                                                f10 = fArr2[i26];
                                            } else if (c7 == 'm') {
                                                i6 = i11;
                                                float f32 = fArr2[i6];
                                                f25 += f32;
                                                float f33 = fArr2[i6 + 1];
                                                f22 += f33;
                                                if (i6 > 0) {
                                                    path.rLineTo(f32, f33);
                                                } else {
                                                    path.rMoveTo(f32, f33);
                                                    f23 = f25;
                                                    f = f22;
                                                    f24 = f;
                                                }
                                            } else if (c7 == 's') {
                                                if (c2 == 'c' || c2 == 's' || c2 == 'C' || c2 == 'S') {
                                                    f12 = f22 - f19;
                                                    f13 = f25 - f18;
                                                } else {
                                                    f13 = 0.0f;
                                                    f12 = 0.0f;
                                                }
                                                int i27 = i11 + 1;
                                                int i28 = i11 + 2;
                                                int i29 = i11 + 3;
                                                i6 = i11;
                                                path.rCubicTo(f13, f12, fArr2[i11], fArr2[i27], fArr2[i28], fArr2[i29]);
                                                f7 = fArr2[i6] + f25;
                                                f8 = f22 + fArr2[i27];
                                                f25 += fArr2[i28];
                                                f9 = fArr2[i29];
                                            } else if (c7 != 't') {
                                                i6 = i11;
                                            } else {
                                                if (c2 == 'q' || c2 == 't' || c2 == 'Q' || c2 == 'T') {
                                                    f14 = f25 - f18;
                                                    f15 = f22 - f19;
                                                } else {
                                                    f15 = 0.0f;
                                                    f14 = 0.0f;
                                                }
                                                int i30 = i11 + 1;
                                                path.rQuadTo(f14, f15, fArr2[i11], fArr2[i30]);
                                                float f34 = f14 + f25;
                                                float f35 = f22 + f15;
                                                f25 += fArr2[i11];
                                                f22 += fArr2[i30];
                                                f19 = f35;
                                                i6 = i11;
                                                f18 = f34;
                                            }
                                            c7 = c7;
                                        } else {
                                            i6 = i11;
                                            if (c2 == 'q' || c2 == 't' || c2 == 'Q' || c2 == 'T') {
                                                f25 = (f25 * 2.0f) - f18;
                                                f22 = (f22 * 2.0f) - f19;
                                            }
                                            float f36 = f22;
                                            int i31 = i6 + 1;
                                            path.quadTo(f25, f36, fArr2[i6], fArr2[i31]);
                                            f19 = f36;
                                            c7 = c7;
                                            fArr2 = fArr2;
                                            f18 = f25;
                                            f25 = fArr2[i6];
                                            f = fArr2[i31];
                                        }
                                        f25 = f11;
                                        c7 = c7;
                                        fArr2 = fArr2;
                                    } else {
                                        i6 = i11;
                                        path.rLineTo(0.0f, fArr2[i6]);
                                        f10 = fArr2[i6];
                                    }
                                    f22 += f10;
                                } else {
                                    i6 = i11;
                                    int i32 = i6 + 1;
                                    int i33 = i6 + 2;
                                    int i34 = i6 + 3;
                                    path.rQuadTo(fArr2[i6], fArr2[i32], fArr2[i33], fArr2[i34]);
                                    f7 = fArr2[i6] + f25;
                                    f8 = f22 + fArr2[i32];
                                    f25 += fArr2[i33];
                                    f9 = fArr2[i34];
                                }
                                f22 += f9;
                                f18 = f7;
                                f19 = f8;
                            } else {
                                i6 = i11;
                                path.rLineTo(fArr2[i6], 0.0f);
                                f25 += fArr2[i6];
                            }
                            f = f22;
                            c7 = c7;
                        } else {
                            i6 = i11;
                            int i35 = i6 + 5;
                            float f37 = fArr2[i35] + f25;
                            int i36 = i6 + 6;
                            float f38 = fArr2[i36] + f22;
                            fArr2 = fArr2;
                            float f39 = f25;
                            float f40 = f22;
                            c7 = c7;
                            a(path, f39, f40, f37, f38, fArr2[i6], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3] != 0.0f ? 1 : i7, fArr2[i6 + 4] != 0.0f ? 1 : i7);
                            f25 = f39 + fArr2[i35];
                            f = fArr2[i36] + f40;
                            f19 = f;
                            f18 = f25;
                        }
                    } else {
                        i6 = i11;
                        fArr2 = fArr2;
                        i7 = i9;
                        int i37 = i6 + 1;
                        int i38 = i6 + 2;
                        int i39 = i6 + 3;
                        path.quadTo(fArr2[i6], fArr2[i37], fArr2[i38], fArr2[i39]);
                        f3 = fArr2[i6];
                        f19 = fArr2[i37];
                        f25 = fArr2[i38];
                        f = fArr2[i39];
                    }
                    f18 = f3;
                } else {
                    i6 = i11;
                    fArr2 = fArr2;
                    i7 = i9;
                    f = f22;
                    c7 = c7;
                    path.lineTo(fArr2[i6], f);
                    f25 = fArr2[i6];
                }
                c2 = c7;
                c7 = c2;
                i9 = i7;
                fArr2 = fArr2;
                f22 = f;
                i11 = i6 + i3;
                path = path;
            }
            fArr[i9] = f25;
            fArr[1] = f22;
            fArr[2] = f18;
            fArr[3] = f19;
            fArr[4] = f23;
            fArr[5] = f24;
            c2 = fVarArr[i10].f8378a;
            i10++;
            i8 = 6;
        }
    }
}
