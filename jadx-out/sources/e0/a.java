package e0;

import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f8371a = new ThreadLocal();

    public static int a(double d3, double d7, double d8) {
        double d9 = (((-0.4986d) * d8) + (((-1.5372d) * d7) + (3.2406d * d3))) / 100.0d;
        double d10 = ((0.0415d * d8) + ((1.8758d * d7) + ((-0.9689d) * d3))) / 100.0d;
        double d11 = ((1.057d * d8) + (((-0.204d) * d7) + (0.0557d * d3))) / 100.0d;
        double dPow = d9 > 0.0031308d ? (Math.pow(d9, 0.4166666666666667d) * 1.055d) - 0.055d : d9 * 12.92d;
        double dPow2 = d10 > 0.0031308d ? (Math.pow(d10, 0.4166666666666667d) * 1.055d) - 0.055d : d10 * 12.92d;
        double dPow3 = d11 > 0.0031308d ? (Math.pow(d11, 0.4166666666666667d) * 1.055d) - 0.055d : d11 * 12.92d;
        int iRound = (int) Math.round(dPow * 255.0d);
        int iMin = iRound < 0 ? 0 : Math.min(iRound, 255);
        int iRound2 = (int) Math.round(dPow2 * 255.0d);
        int iMin2 = iRound2 < 0 ? 0 : Math.min(iRound2, 255);
        int iRound3 = (int) Math.round(dPow3 * 255.0d);
        return Color.rgb(iMin, iMin2, iRound3 >= 0 ? Math.min(iRound3, 255) : 0);
    }

    public static int b(int i3, float f, int i6) {
        float f3 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i6) * f) + (Color.alpha(i3) * f3)), (int) ((Color.red(i6) * f) + (Color.red(i3) * f3)), (int) ((Color.green(i6) * f) + (Color.green(i3) * f3)), (int) ((Color.blue(i6) * f) + (Color.blue(i3) * f3)));
    }

    public static int c(int i3, int i6) {
        int iAlpha = Color.alpha(i6);
        int iAlpha2 = Color.alpha(i3);
        int i7 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / 255);
        return Color.argb(i7, d(Color.red(i3), iAlpha2, Color.red(i6), iAlpha, i7), d(Color.green(i3), iAlpha2, Color.green(i6), iAlpha, i7), d(Color.blue(i3), iAlpha2, Color.blue(i6), iAlpha, i7));
    }

    public static int d(int i3, int i6, int i7, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        return (((255 - i6) * (i7 * i8)) + ((i3 * 255) * i6)) / (i9 * 255);
    }

    public static int e(int i3, int i6) {
        if (i6 < 0 || i6 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i3 & 16777215) | (i6 << 24);
    }
}
