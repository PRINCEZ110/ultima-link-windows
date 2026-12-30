package w;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f10663a = new float[20];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorMatrix f10664b = new ColorMatrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorMatrix f10665c = new ColorMatrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10666d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10667e = 1.0f;
    public float f = 1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10668g = 1.0f;

    public final void a(ImageView imageView) {
        boolean z4;
        float f;
        char c2;
        float fLog;
        float fPow;
        float f3;
        float fLog2;
        ColorMatrix colorMatrix = this.f10664b;
        colorMatrix.reset();
        float f7 = this.f10667e;
        char c7 = 16;
        char c8 = 15;
        char c9 = 14;
        char c10 = '\r';
        char c11 = 11;
        float[] fArr = this.f10663a;
        boolean z6 = true;
        if (f7 != 1.0f) {
            float f8 = 1.0f - f7;
            float f9 = 0.2999f * f8;
            float f10 = 0.587f * f8;
            float f11 = f8 * 0.114f;
            fArr[0] = f9 + f7;
            fArr[1] = f10;
            fArr[2] = f11;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f9;
            fArr[6] = f10 + f7;
            fArr[7] = f11;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f9;
            fArr[11] = f10;
            fArr[12] = f11 + f7;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix.set(fArr);
            z4 = true;
        } else {
            z4 = false;
        }
        float f12 = this.f;
        ColorMatrix colorMatrix2 = this.f10665c;
        if (f12 != 1.0f) {
            colorMatrix2.setScale(f12, f12, f12, 1.0f);
            colorMatrix.postConcat(colorMatrix2);
            z4 = true;
        }
        float f13 = this.f10668g;
        if (f13 != 1.0f) {
            if (f13 <= 0.0f) {
                f13 = 0.01f;
            }
            float f14 = (5000.0f / f13) / 100.0f;
            f = 1.0f;
            if (f14 > 66.0f) {
                double d3 = f14 - 60.0f;
                fPow = ((float) Math.pow(d3, -0.13320475816726685d)) * 329.69873f;
                fLog = ((float) Math.pow(d3, 0.07551484555006027d)) * 288.12216f;
            } else {
                fLog = (((float) Math.log(f14)) * 99.4708f) - 161.11957f;
                fPow = 255.0f;
            }
            if (f14 >= 1115947008) {
                f3 = 305.0448f;
                fLog2 = 255.0f;
            } else if (f14 > 19.0f) {
                f3 = 305.0448f;
                fLog2 = (((float) Math.log(f14 - 10.0f)) * 138.51773f) - 305.0448f;
            } else {
                f3 = 305.0448f;
                fLog2 = 0.0f;
            }
            float fMin = Math.min(255.0f, Math.max(fPow, 0.0f));
            float fMin2 = Math.min(255.0f, Math.max(fLog, 0.0f));
            float fMin3 = Math.min(255.0f, Math.max(fLog2, 0.0f));
            float fLog3 = (((float) Math.log(50.0f)) * 99.4708f) - 161.11957f;
            c2 = '\f';
            float fLog4 = (((float) Math.log(40.0f)) * 138.51773f) - f3;
            float fMin4 = Math.min(255.0f, Math.max(255.0f, 0.0f));
            float fMin5 = Math.min(255.0f, Math.max(fLog3, 0.0f));
            float fMin6 = fMin3 / Math.min(255.0f, Math.max(fLog4, 0.0f));
            fArr[0] = fMin / fMin4;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = fMin2 / fMin5;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[c11] = 0.0f;
            fArr[12] = fMin6;
            fArr[c10] = 0.0f;
            fArr[c9] = 0.0f;
            fArr[c8] = 0.0f;
            fArr[c7] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix2.set(fArr);
            colorMatrix.postConcat(colorMatrix2);
            z4 = true;
        } else {
            f = 1.0f;
            c7 = 16;
            c8 = 15;
            c9 = 14;
            c10 = '\r';
            c2 = '\f';
            c11 = 11;
        }
        float f15 = this.f10666d;
        if (f15 != f) {
            fArr[0] = f15;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f15;
            fArr[7] = 0.0f;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = 0.0f;
            fArr[c11] = 0.0f;
            fArr[c2] = f15;
            fArr[c10] = 0.0f;
            fArr[c9] = 0.0f;
            fArr[c8] = 0.0f;
            fArr[c7] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = f;
            fArr[19] = 0.0f;
            colorMatrix2.set(fArr);
            colorMatrix.postConcat(colorMatrix2);
        } else {
            z6 = z4;
        }
        if (z6) {
            imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        } else {
            imageView.clearColorFilter();
        }
    }
}
