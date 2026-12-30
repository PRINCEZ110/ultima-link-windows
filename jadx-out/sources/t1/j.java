package t1;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;

/* JADX INFO: loaded from: classes.dex */
public final class j extends b {
    public final u1.j A;
    public u1.r B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f10265r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f10266s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p.e f10267t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p.e f10268u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f10269v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final GradientType f10270w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f10271x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final u1.j f10272y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final u1.j f10273z;

    /* JADX WARN: Illegal instructions before constructor call */
    public j(w wVar, z1.b bVar, y1.e eVar) {
        int iOrdinal = eVar.f10842h.ordinal();
        Paint.Cap cap = iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iOrdinal2 = eVar.f10843i.ordinal();
        super(wVar, bVar, cap, iOrdinal2 != 0 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, eVar.f10844j, eVar.f10839d, eVar.f10841g, eVar.f10845k, eVar.f10846l);
        this.f10267t = new p.e();
        this.f10268u = new p.e();
        this.f10269v = new RectF();
        this.f10265r = eVar.f10836a;
        this.f10270w = eVar.f10837b;
        this.f10266s = eVar.m;
        this.f10271x = (int) (wVar.f3086a.b() / 32.0f);
        u1.e eVarA = eVar.f10838c.a();
        this.f10272y = (u1.j) eVarA;
        eVarA.a(this);
        bVar.d(eVarA);
        u1.e eVarA2 = eVar.f10840e.a();
        this.f10273z = (u1.j) eVarA2;
        eVarA2.a(this);
        bVar.d(eVarA2);
        u1.e eVarA3 = eVar.f.a();
        this.A = (u1.j) eVarA3;
        eVarA3.a(this);
        bVar.d(eVarA3);
    }

    public final int[] d(int[] iArr) {
        u1.r rVar = this.B;
        if (rVar != null) {
            Integer[] numArr = (Integer[]) rVar.f();
            int i3 = 0;
            if (iArr.length == numArr.length) {
                while (i3 < iArr.length) {
                    iArr[i3] = numArr[i3].intValue();
                    i3++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i3 < numArr.length) {
                    iArr[i3] = numArr[i3].intValue();
                    i3++;
                }
            }
        }
        return iArr;
    }

    @Override // t1.b, t1.f
    public final void e(Canvas canvas, Matrix matrix, int i3) {
        Shader shader;
        Shader radialGradient;
        if (this.f10266s) {
            return;
        }
        a(this.f10269v, matrix, false);
        GradientType gradientType = this.f10270w;
        GradientType gradientType2 = GradientType.f3009a;
        u1.j jVar = this.f10272y;
        u1.j jVar2 = this.A;
        u1.j jVar3 = this.f10273z;
        if (gradientType == gradientType2) {
            long jI = i();
            p.e eVar = this.f10267t;
            shader = (LinearGradient) eVar.c(jI, null);
            if (shader == null) {
                PointF pointF = (PointF) jVar3.f();
                PointF pointF2 = (PointF) jVar2.f();
                y1.c cVar = (y1.c) jVar.f();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, d(cVar.f10828b), cVar.f10827a, Shader.TileMode.CLAMP);
                eVar.e(jI, radialGradient);
                shader = radialGradient;
            }
        } else {
            long jI2 = i();
            p.e eVar2 = this.f10268u;
            shader = (RadialGradient) eVar2.c(jI2, null);
            if (shader == null) {
                PointF pointF3 = (PointF) jVar3.f();
                PointF pointF4 = (PointF) jVar2.f();
                y1.c cVar2 = (y1.c) jVar.f();
                int[] iArrD = d(cVar2.f10828b);
                float[] fArr = cVar2.f10827a;
                float f = pointF3.x;
                float f3 = pointF3.y;
                radialGradient = new RadialGradient(f, f3, (float) Math.hypot(pointF4.x - f, pointF4.y - f3), iArrD, fArr, Shader.TileMode.CLAMP);
                eVar2.e(jI2, radialGradient);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        this.f10209i.setShader(shader);
        super.e(canvas, matrix, i3);
    }

    @Override // t1.b, w1.f
    public final void g(a0.u uVar, Object obj) {
        super.g(uVar, obj);
        if (obj == z.G) {
            u1.r rVar = this.B;
            z1.b bVar = this.f;
            if (rVar != null) {
                bVar.p(rVar);
            }
            u1.r rVar2 = new u1.r(uVar, null);
            this.B = rVar2;
            rVar2.a(this);
            bVar.d(this.B);
        }
    }

    @Override // t1.d
    public final String getName() {
        return this.f10265r;
    }

    public final int i() {
        float f = this.f10273z.f10478d;
        float f3 = this.f10271x;
        int iRound = Math.round(f * f3);
        int iRound2 = Math.round(this.A.f10478d * f3);
        int iRound3 = Math.round(this.f10272y.f10478d * f3);
        int i3 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i3 = i3 * 31 * iRound2;
        }
        return iRound3 != 0 ? i3 * 31 * iRound3 : i3;
    }
}
