package s;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f10037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f10038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f10039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Path f10040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f10041e;
    public final Paint f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f10042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f10043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f10044i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f10045j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10046k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f10047l = new Rect();
    public final int m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f10048n;

    public r(MotionLayout motionLayout) {
        this.f10048n = motionLayout;
        Paint paint = new Paint();
        this.f10041e = paint;
        paint.setAntiAlias(true);
        paint.setColor(-21965);
        paint.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(-2067046);
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f10042g = paint3;
        paint3.setAntiAlias(true);
        paint3.setColor(-13391360);
        paint3.setStrokeWidth(2.0f);
        paint3.setStyle(style);
        Paint paint4 = new Paint();
        this.f10043h = paint4;
        paint4.setAntiAlias(true);
        paint4.setColor(-13391360);
        paint4.setTextSize(motionLayout.getContext().getResources().getDisplayMetrics().density * 12.0f);
        this.f10045j = new float[8];
        Paint paint5 = new Paint();
        this.f10044i = paint5;
        paint5.setAntiAlias(true);
        paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
        this.f10039c = new float[100];
        this.f10038b = new int[50];
    }

    public final void a(Canvas canvas, int i3, int i6, n nVar) {
        Canvas canvas2;
        int width;
        int height;
        float f;
        Paint paint = this.f10042g;
        int[] iArr = this.f10038b;
        boolean z4 = false;
        int i7 = 4;
        if (i3 == 4) {
            int i8 = 0;
            boolean z6 = false;
            boolean z7 = false;
            while (i8 < this.f10046k) {
                int i9 = iArr[i8];
                boolean z8 = z6;
                if (i9 == 1) {
                    z8 = true;
                }
                if (i9 == 2) {
                    z7 = true;
                }
                i8++;
                z6 = z8;
                z7 = z7;
            }
            if (z6) {
                float[] fArr = this.f10037a;
                canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], paint);
            }
            if (z7) {
                b(canvas);
            }
        }
        if (i3 == 2) {
            float[] fArr2 = this.f10037a;
            float f3 = fArr2[0];
            float f7 = fArr2[1];
            float f8 = fArr2[fArr2.length - 2];
            float f9 = fArr2[fArr2.length - 1];
            canvas2 = canvas;
            canvas2.drawLine(f3, f7, f8, f9, paint);
        } else {
            canvas2 = canvas;
        }
        if (i3 == 3) {
            b(canvas);
        }
        canvas2.drawLines(this.f10037a, this.f10041e);
        View view = nVar.f10009a;
        if (view != null) {
            width = view.getWidth();
            height = nVar.f10009a.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        int i10 = 1;
        while (i10 < i6 - 1) {
            if (i3 != i7 || iArr[i10 - 1] != 0) {
                int i11 = i10 * 2;
                float[] fArr3 = this.f10039c;
                float f10 = fArr3[i11];
                float f11 = fArr3[i11 + 1];
                this.f10040d.reset();
                this.f10040d.moveTo(f10, f11 + 10.0f);
                this.f10040d.lineTo(f10 + 10.0f, f11);
                this.f10040d.lineTo(f10, f11 - 10.0f);
                this.f10040d.lineTo(f10 - 10.0f, f11);
                this.f10040d.close();
                int i12 = i10 - 1;
                Paint paint2 = this.f10044i;
                if (i3 == i7) {
                    int i13 = iArr[i12];
                    if (i13 == 1) {
                        d(canvas2, f10 - 0.0f, f11 - 0.0f);
                    } else if (i13 == 2) {
                        c(canvas2, f10 - 0.0f, f11 - 0.0f);
                    } else {
                        if (i13 == 3) {
                            f = f11;
                            e(canvas2, f10 - 0.0f, f - 0.0f, width, height);
                        }
                        canvas2.drawPath(this.f10040d, paint2);
                    }
                    f = f11;
                    canvas2.drawPath(this.f10040d, paint2);
                } else {
                    f = f11;
                }
                if (i3 == 2) {
                    d(canvas2, f10 - 0.0f, f - 0.0f);
                }
                if (i3 == 3) {
                    c(canvas2, f10 - 0.0f, f - 0.0f);
                }
                if (i3 == 6) {
                    e(canvas2, f10 - 0.0f, f - 0.0f, width, height);
                }
                canvas2.drawPath(this.f10040d, paint2);
            }
            i10++;
            z4 = z4;
            i7 = 4;
        }
        boolean z9 = z4;
        float[] fArr4 = this.f10037a;
        if (fArr4.length > 1) {
            float f12 = fArr4[z9 ? 1 : 0];
            float f13 = fArr4[1];
            Paint paint3 = this.f;
            canvas2.drawCircle(f12, f13, 8.0f, paint3);
            float[] fArr5 = this.f10037a;
            canvas2.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, paint3);
        }
    }

    public final void b(Canvas canvas) {
        float[] fArr = this.f10037a;
        float f = fArr[0];
        float f3 = fArr[1];
        float f7 = fArr[fArr.length - 2];
        float f8 = fArr[fArr.length - 1];
        float fMin = Math.min(f, f7);
        float fMax = Math.max(f3, f8);
        float fMax2 = Math.max(f, f7);
        float fMax3 = Math.max(f3, f8);
        Paint paint = this.f10042g;
        canvas.drawLine(fMin, fMax, fMax2, fMax3, paint);
        canvas.drawLine(Math.min(f, f7), Math.min(f3, f8), Math.min(f, f7), Math.max(f3, f8), paint);
    }

    public final void c(Canvas canvas, float f, float f3) {
        float[] fArr = this.f10037a;
        float f7 = fArr[0];
        float f8 = fArr[1];
        float f9 = fArr[fArr.length - 2];
        float f10 = fArr[fArr.length - 1];
        float fMin = Math.min(f7, f9);
        float fMax = Math.max(f8, f10);
        float fMin2 = f - Math.min(f7, f9);
        float fMax2 = Math.max(f8, f10) - f3;
        String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f9 - f7))) + 0.5d)) / 100.0f);
        int length = str.length();
        Paint paint = this.f10043h;
        Rect rect = this.f10047l;
        paint.getTextBounds(str, 0, length, rect);
        canvas.drawText(str, ((fMin2 / 2.0f) - (rect.width() / 2)) + fMin, f3 - 20.0f, paint);
        float fMin3 = Math.min(f7, f9);
        Paint paint2 = this.f10042g;
        canvas.drawLine(f, f3, fMin3, f3, paint2);
        String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f10 - f8))) + 0.5d)) / 100.0f);
        paint.getTextBounds(str2, 0, str2.length(), rect);
        canvas.drawText(str2, f + 5.0f, fMax - ((fMax2 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f, f3, f, Math.max(f8, f10), paint2);
    }

    public final void d(Canvas canvas, float f, float f3) {
        float[] fArr = this.f10037a;
        float f7 = fArr[0];
        float f8 = fArr[1];
        float f9 = fArr[fArr.length - 2];
        float f10 = fArr[fArr.length - 1];
        float fHypot = (float) Math.hypot(f7 - f9, f8 - f10);
        float f11 = f9 - f7;
        float f12 = f10 - f8;
        float f13 = (((f3 - f8) * f12) + ((f - f7) * f11)) / (fHypot * fHypot);
        float f14 = (f11 * f13) + f7;
        float f15 = (f13 * f12) + f8;
        Path path = new Path();
        path.moveTo(f, f3);
        path.lineTo(f14, f15);
        float fHypot2 = (float) Math.hypot(f14 - f, f15 - f3);
        String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
        int length = str.length();
        Paint paint = this.f10043h;
        Rect rect = this.f10047l;
        paint.getTextBounds(str, 0, length, rect);
        canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (rect.width() / 2), -20.0f, paint);
        canvas.drawLine(f, f3, f14, f15, this.f10042g);
    }

    public final void e(Canvas canvas, float f, float f3, int i3, int i6) {
        StringBuilder sb = new StringBuilder("");
        MotionLayout motionLayout = this.f10048n;
        sb.append(((int) (((double) (((f - (i3 / 2)) * 100.0f) / (motionLayout.getWidth() - i3))) + 0.5d)) / 100.0f);
        String string = sb.toString();
        int length = string.length();
        Paint paint = this.f10043h;
        Rect rect = this.f10047l;
        paint.getTextBounds(string, 0, length, rect);
        canvas.drawText(string, ((f / 2.0f) - (rect.width() / 2)) + 0.0f, f3 - 20.0f, paint);
        float fMin = Math.min(0.0f, 1.0f);
        Paint paint2 = this.f10042g;
        canvas.drawLine(f, f3, fMin, f3, paint2);
        String str = "" + (((int) (((double) (((f3 - (i6 / 2)) * 100.0f) / (motionLayout.getHeight() - i6))) + 0.5d)) / 100.0f);
        paint.getTextBounds(str, 0, str.length(), rect);
        canvas.drawText(str, f + 5.0f, 0.0f - ((f3 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f, f3, f, Math.max(0.0f, 1.0f), paint2);
    }
}
