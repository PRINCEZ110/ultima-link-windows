package n1;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import androidx.appcompat.widget.d0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Matrix f9208p = new Matrix();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f9209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f9210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f9211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Paint f9212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f9213e;
    public PathMeasure f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f9214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9218k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9219l;
    public String m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Boolean f9220n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p.b f9221o;

    public m() {
        this.f9211c = new Matrix();
        this.f9215h = 0.0f;
        this.f9216i = 0.0f;
        this.f9217j = 0.0f;
        this.f9218k = 0.0f;
        this.f9219l = 255;
        this.m = null;
        this.f9220n = null;
        this.f9221o = new p.b();
        this.f9214g = new j();
        this.f9209a = new Path();
        this.f9210b = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(j jVar, Matrix matrix, Canvas canvas, int i3, int i6) {
        int i7;
        float f;
        int i8;
        Matrix matrix2 = jVar.f9195a;
        ArrayList arrayList = jVar.f9196b;
        matrix2.set(matrix);
        Matrix matrix3 = jVar.f9195a;
        matrix3.preConcat(jVar.f9203j);
        canvas.save();
        char c2 = 0;
        int i9 = 0;
        while (i9 < arrayList.size()) {
            k kVar = (k) arrayList.get(i9);
            if (kVar instanceof j) {
                a((j) kVar, matrix3, canvas, i3, i6);
            } else {
                if (kVar instanceof l) {
                    l lVar = (l) kVar;
                    float f3 = i3 / this.f9217j;
                    float f7 = i6 / this.f9218k;
                    float fMin = Math.min(f3, f7);
                    Matrix matrix4 = this.f9211c;
                    matrix4.set(matrix3);
                    matrix4.postScale(f3, f7);
                    float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                    matrix3.mapVectors(fArr);
                    float fHypot = (float) Math.hypot(fArr[c2], fArr[1]);
                    boolean z4 = c2;
                    i7 = i9;
                    float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                    float f8 = (fArr[z4 ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                    float fMax = Math.max(fHypot, fHypot2);
                    float fAbs = fMax > 0.0f ? Math.abs(f8) / fMax : 0.0f;
                    if (fAbs != 0.0f) {
                        Path path = this.f9209a;
                        path.reset();
                        e0.f[] fVarArr = lVar.f9205a;
                        if (fVarArr != null) {
                            e0.f.b(fVarArr, path);
                        }
                        Path path2 = this.f9210b;
                        path2.reset();
                        if (lVar instanceof h) {
                            path2.setFillType(lVar.f9207c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            path2.addPath(path, matrix4);
                            canvas.clipPath(path2);
                        } else {
                            i iVar = (i) lVar;
                            float f9 = iVar.f9190i;
                            if (f9 != 0.0f || iVar.f9191j != 1.0f) {
                                float f10 = iVar.f9192k;
                                float f11 = (f9 + f10) % 1.0f;
                                float f12 = (iVar.f9191j + f10) % 1.0f;
                                if (this.f == null) {
                                    this.f = new PathMeasure();
                                }
                                this.f.setPath(path, z4);
                                float length = this.f.getLength();
                                float f13 = f11 * length;
                                float f14 = f12 * length;
                                path.reset();
                                if (f13 > f14) {
                                    this.f.getSegment(f13, length, path, true);
                                    f = 0.0f;
                                    this.f.getSegment(0.0f, f14, path, true);
                                } else {
                                    f = 0.0f;
                                    this.f.getSegment(f13, f14, path, true);
                                }
                                path.rLineTo(f, f);
                            }
                            path2.addPath(path, matrix4);
                            d0 d0Var = iVar.f;
                            float f15 = 255.0f;
                            if (((Shader) d0Var.f755c) == null && d0Var.f754b == 0) {
                                f15 = 255.0f;
                                i8 = 16777215;
                            } else {
                                if (this.f9213e == null) {
                                    i8 = 16777215;
                                    Paint paint = new Paint(1);
                                    this.f9213e = paint;
                                    paint.setStyle(Paint.Style.FILL);
                                } else {
                                    i8 = 16777215;
                                }
                                Paint paint2 = this.f9213e;
                                Shader shader = (Shader) d0Var.f755c;
                                if (shader != null) {
                                    shader.setLocalMatrix(matrix4);
                                    paint2.setShader(shader);
                                    paint2.setAlpha(Math.round(iVar.f9189h * 255.0f));
                                } else {
                                    paint2.setShader(null);
                                    paint2.setAlpha(255);
                                    int i10 = d0Var.f754b;
                                    float f16 = iVar.f9189h;
                                    PorterDuff.Mode mode = p.f9234j;
                                    paint2.setColor((i10 & i8) | (((int) (Color.alpha(i10) * f16)) << 24));
                                }
                                paint2.setColorFilter(null);
                                path2.setFillType(iVar.f9207c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                canvas.drawPath(path2, paint2);
                            }
                            d0 d0Var2 = iVar.f9186d;
                            if (((Shader) d0Var2.f755c) != null || d0Var2.f754b != 0) {
                                if (this.f9212d == null) {
                                    Paint paint3 = new Paint(1);
                                    this.f9212d = paint3;
                                    paint3.setStyle(Paint.Style.STROKE);
                                }
                                Paint paint4 = this.f9212d;
                                Paint.Join join = iVar.m;
                                if (join != null) {
                                    paint4.setStrokeJoin(join);
                                }
                                Paint.Cap cap = iVar.f9193l;
                                if (cap != null) {
                                    paint4.setStrokeCap(cap);
                                }
                                paint4.setStrokeMiter(iVar.f9194n);
                                Shader shader2 = (Shader) d0Var2.f755c;
                                if (shader2 != null) {
                                    shader2.setLocalMatrix(matrix4);
                                    paint4.setShader(shader2);
                                    paint4.setAlpha(Math.round(iVar.f9188g * f15));
                                } else {
                                    paint4.setShader(null);
                                    paint4.setAlpha(255);
                                    int i11 = d0Var2.f754b;
                                    float f17 = iVar.f9188g;
                                    PorterDuff.Mode mode2 = p.f9234j;
                                    paint4.setColor((i11 & i8) | (((int) (Color.alpha(i11) * f17)) << 24));
                                }
                                paint4.setColorFilter(null);
                                paint4.setStrokeWidth(iVar.f9187e * fMin * fAbs);
                                canvas.drawPath(path2, paint4);
                            }
                        }
                    }
                }
                i9 = i7 + 1;
                c2 = 0;
            }
            i7 = i9;
            i9 = i7 + 1;
            c2 = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f9219l;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i3) {
        this.f9219l = i3;
    }

    public m(m mVar) {
        this.f9211c = new Matrix();
        this.f9215h = 0.0f;
        this.f9216i = 0.0f;
        this.f9217j = 0.0f;
        this.f9218k = 0.0f;
        this.f9219l = 255;
        this.m = null;
        this.f9220n = null;
        p.b bVar = new p.b();
        this.f9221o = bVar;
        this.f9214g = new j(mVar.f9214g, bVar);
        this.f9209a = new Path(mVar.f9209a);
        this.f9210b = new Path(mVar.f9210b);
        this.f9215h = mVar.f9215h;
        this.f9216i = mVar.f9216i;
        this.f9217j = mVar.f9217j;
        this.f9218k = mVar.f9218k;
        this.f9219l = mVar.f9219l;
        this.m = mVar.m;
        String str = mVar.m;
        if (str != null) {
            bVar.put(str, this);
        }
        this.f9220n = mVar.f9220n;
    }
}
