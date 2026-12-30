package d0;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f8250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f8251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8254e;
    public float f;

    public a(float f, float f3, float f7, float f8, float f9, float f10) {
        this.f8250a = f;
        this.f8251b = f3;
        this.f8252c = f7;
        this.f8253d = f8;
        this.f8254e = f9;
        this.f = f10;
    }

    public static a b(int i3) {
        o oVar = o.f8280k;
        float fE = b.e(Color.red(i3));
        float fE2 = b.e(Color.green(i3));
        float fE3 = b.e(Color.blue(i3));
        float[][] fArr = b.f8258d;
        float[] fArr2 = fArr[0];
        float f = (fArr2[2] * fE3) + (fArr2[1] * fE2) + (fArr2[0] * fE);
        float[] fArr3 = fArr[1];
        float f3 = (fArr3[2] * fE3) + (fArr3[1] * fE2) + (fArr3[0] * fE);
        float[] fArr4 = fArr[2];
        float[] fArr5 = {f, f3, (fE3 * fArr4[2]) + (fE2 * fArr4[1]) + (fE * fArr4[0])};
        float[][] fArr6 = b.f8255a;
        float f7 = fArr5[0];
        float[] fArr7 = fArr6[0];
        float f8 = fArr7[0] * f7;
        float f9 = fArr5[1];
        float f10 = (fArr7[1] * f9) + f8;
        float f11 = fArr5[2];
        float f12 = (fArr7[2] * f11) + f10;
        float[] fArr8 = fArr6[1];
        float f13 = (fArr8[2] * f11) + (fArr8[1] * f9) + (fArr8[0] * f7);
        float[] fArr9 = fArr6[2];
        float f14 = (f11 * fArr9[2]) + (f9 * fArr9[1]) + (f7 * fArr9[0]);
        float[] fArr10 = oVar.f8286g;
        float f15 = oVar.f8288i;
        float f16 = oVar.f8284d;
        float f17 = oVar.f8281a;
        float f18 = fArr10[0] * f12;
        float f19 = fArr10[1] * f13;
        float f20 = fArr10[2] * f14;
        float f21 = oVar.f8287h;
        float fPow = (float) Math.pow(((double) (Math.abs(f18) * f21)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f19) * f21)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f20) * f21)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f18) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f19) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f20) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d3 = fSignum3;
        float f22 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d3)) / 11.0f;
        float f23 = ((float) (((double) (fSignum + fSignum2)) - (d3 * 2.0d))) / 9.0f;
        float f24 = fSignum2 * 20.0f;
        float f25 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f24)) / 20.0f;
        float f26 = (((fSignum * 40.0f) + f24) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f23, f22)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f27 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f26 * oVar.f8282b) / f17, oVar.f8289j * f16)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f28 = f17 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, oVar.f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * oVar.f8285e) * oVar.f8283c) * ((float) Math.sqrt((f23 * f23) + (f22 * f22)))) / (f25 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        Math.sqrt((fPow5 * f16) / f28);
        float f29 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f15 * fSqrt * 0.0228f) + 1.0f)) * 43.85965f;
        double d7 = f27;
        return new a(fAtan2, fSqrt, fPow4, f29, fLog * ((float) Math.cos(d7)), fLog * ((float) Math.sin(d7)));
    }

    public static a c(float f, float f3, float f7) {
        o oVar = o.f8280k;
        float f8 = oVar.f8284d;
        double d3 = ((double) f) / 100.0d;
        Math.sqrt(d3);
        float f9 = oVar.f8281a + 4.0f;
        float f10 = oVar.f8288i * f3;
        Math.sqrt(((f3 / ((float) Math.sqrt(d3))) * oVar.f8284d) / f9);
        float f11 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((((double) f10) * 0.0228d) + 1.0d)) * 43.85965f;
        double d7 = (3.1415927f * f7) / 180.0f;
        return new a(f7, f3, f, f11, fLog * ((float) Math.cos(d7)), fLog * ((float) Math.sin(d7)));
    }

    public void a(float f, float f3, int i3, int i6, float[] fArr) {
        float f7 = fArr[0];
        float f8 = fArr[1];
        float f9 = (f - 0.5f) * 2.0f;
        float f10 = (f3 - 0.5f) * 2.0f;
        float f11 = f7 + this.f8252c;
        float f12 = f8 + this.f8253d;
        float f13 = (this.f8250a * f9) + f11;
        float f14 = (this.f8251b * f10) + f12;
        float radians = (float) Math.toRadians(this.f);
        float radians2 = (float) Math.toRadians(this.f8254e);
        double d3 = radians;
        double d7 = i6 * f10;
        float fSin = (((float) ((Math.sin(d3) * ((double) ((-i3) * f9))) - (Math.cos(d3) * d7))) * radians2) + f13;
        float fCos = (radians2 * ((float) ((Math.cos(d3) * ((double) (i3 * f9))) - (Math.sin(d3) * d7)))) + f14;
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public int d(o oVar) {
        float fSqrt;
        float f = this.f8252c;
        float f3 = this.f8251b;
        if (f3 != 0.0d) {
            double d3 = f;
            if (d3 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f3 / ((float) Math.sqrt(d3 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float f7 = oVar.f;
        float f8 = oVar.f8287h;
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, f7), 0.73d), 1.1111111111111112d);
        double d7 = (this.f8250a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d7) + 3.8d)) * 0.25f;
        float fPow2 = oVar.f8281a * ((float) Math.pow(((double) f) / 100.0d, (1.0d / ((double) oVar.f8284d)) / ((double) oVar.f8289j)));
        float f9 = fCos * 3846.1538f * oVar.f8285e * oVar.f8283c;
        float f10 = fPow2 / oVar.f8282b;
        float fSin = (float) Math.sin(d7);
        float fCos2 = (float) Math.cos(d7);
        float f11 = (((0.305f + f10) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f9 * 23.0f)));
        float f12 = fCos2 * f11;
        float f13 = f11 * fSin;
        float f14 = f10 * 460.0f;
        float f15 = ((288.0f * f13) + ((451.0f * f12) + f14)) / 1403.0f;
        float f16 = ((f14 - (891.0f * f12)) - (261.0f * f13)) / 1403.0f;
        float f17 = ((f14 - (f12 * 220.0f)) - (f13 * 6300.0f)) / 1403.0f;
        float f18 = 100.0f / f8;
        float fSignum = Math.signum(f15) * f18 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f15)) * 27.13d) / (400.0d - ((double) Math.abs(f15)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f16) * f18 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f16)) * 27.13d) / (400.0d - ((double) Math.abs(f16)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f17) * f18 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f17)) * 27.13d) / (400.0d - ((double) Math.abs(f17)))), 2.380952380952381d));
        float[] fArr = oVar.f8286g;
        float f19 = fSignum / fArr[0];
        float f20 = fSignum2 / fArr[1];
        float f21 = fSignum3 / fArr[2];
        float[][] fArr2 = b.f8256b;
        float[] fArr3 = fArr2[0];
        float f22 = (fArr3[2] * f21) + (fArr3[1] * f20) + (fArr3[0] * f19);
        float[] fArr4 = fArr2[1];
        float f23 = (fArr4[2] * f21) + (fArr4[1] * f20) + (fArr4[0] * f19);
        float[] fArr5 = fArr2[2];
        return e0.a.a(f22, f23, (f21 * fArr5[2]) + (f20 * fArr5[1]) + (f19 * fArr5[0]));
    }
}
