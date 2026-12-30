package t1;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i implements f, u1.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z1.b f10248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p.e f10249d = new p.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p.e f10250e = new p.e();
    public final Path f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s1.a f10251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f10252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f10253i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final GradientType f10254j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u1.j f10255k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u1.f f10256l;
    public final u1.j m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final u1.j f10257n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public u1.r f10258o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public u1.r f10259p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final w f10260q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f10261r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u1.e f10262s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f10263t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final u1.h f10264u;

    public i(w wVar, com.airbnb.lottie.j jVar, z1.b bVar, y1.d dVar) {
        Path path = new Path();
        this.f = path;
        this.f10251g = new s1.a(1, 0);
        this.f10252h = new RectF();
        this.f10253i = new ArrayList();
        this.f10263t = 0.0f;
        this.f10248c = bVar;
        this.f10246a = dVar.f10834g;
        this.f10247b = dVar.f10835h;
        this.f10260q = wVar;
        this.f10254j = dVar.f10829a;
        path.setFillType(dVar.f10830b);
        this.f10261r = (int) (jVar.b() / 32.0f);
        u1.e eVarA = dVar.f10831c.a();
        this.f10255k = (u1.j) eVarA;
        eVarA.a(this);
        bVar.d(eVarA);
        u1.e eVarA2 = dVar.f10832d.a();
        this.f10256l = (u1.f) eVarA2;
        eVarA2.a(this);
        bVar.d(eVarA2);
        u1.e eVarA3 = dVar.f10833e.a();
        this.m = (u1.j) eVarA3;
        eVarA3.a(this);
        bVar.d(eVarA3);
        u1.e eVarA4 = dVar.f.a();
        this.f10257n = (u1.j) eVarA4;
        eVarA4.a(this);
        bVar.d(eVarA4);
        if (bVar.l() != null) {
            u1.e eVarA5 = ((x1.b) bVar.l().f10355a).a();
            this.f10262s = eVarA5;
            eVarA5.a(this);
            bVar.d(this.f10262s);
        }
        if (bVar.m() != null) {
            this.f10264u = new u1.h(this, bVar, bVar.m());
        }
    }

    @Override // t1.f
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        Path path = this.f;
        path.reset();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f10253i;
            if (i3 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((n) arrayList.get(i3)).f(), matrix);
                i3++;
            }
        }
    }

    @Override // u1.a
    public final void b() {
        this.f10260q.invalidateSelf();
    }

    @Override // t1.d
    public final void c(List list, List list2) {
        for (int i3 = 0; i3 < list2.size(); i3++) {
            d dVar = (d) list2.get(i3);
            if (dVar instanceof n) {
                this.f10253i.add((n) dVar);
            }
        }
    }

    public final int[] d(int[] iArr) {
        u1.r rVar = this.f10259p;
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

    @Override // t1.f
    public final void e(Canvas canvas, Matrix matrix, int i3) {
        Shader shader;
        Shader radialGradient;
        if (this.f10247b) {
            return;
        }
        Path path = this.f;
        path.reset();
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f10253i;
            if (i6 >= arrayList.size()) {
                break;
            }
            path.addPath(((n) arrayList.get(i6)).f(), matrix);
            i6++;
        }
        path.computeBounds(this.f10252h, false);
        GradientType gradientType = this.f10254j;
        GradientType gradientType2 = GradientType.f3009a;
        u1.j jVar = this.f10255k;
        u1.j jVar2 = this.f10257n;
        u1.j jVar3 = this.m;
        if (gradientType == gradientType2) {
            long jI = i();
            p.e eVar = this.f10249d;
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
            p.e eVar2 = this.f10250e;
            shader = (RadialGradient) eVar2.c(jI2, null);
            if (shader == null) {
                PointF pointF3 = (PointF) jVar3.f();
                PointF pointF4 = (PointF) jVar2.f();
                y1.c cVar2 = (y1.c) jVar.f();
                int[] iArrD = d(cVar2.f10828b);
                float[] fArr = cVar2.f10827a;
                float f = pointF3.x;
                float f3 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f, pointF4.y - f3);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                radialGradient = new RadialGradient(f, f3, fHypot, iArrD, fArr, Shader.TileMode.CLAMP);
                eVar2.e(jI2, radialGradient);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        s1.a aVar = this.f10251g;
        aVar.setShader(shader);
        u1.r rVar = this.f10258o;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        u1.e eVar3 = this.f10262s;
        if (eVar3 != null) {
            float fFloatValue = ((Float) eVar3.f()).floatValue();
            if (fFloatValue == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue != this.f10263t) {
                aVar.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f10263t = fFloatValue;
        }
        u1.h hVar = this.f10264u;
        if (hVar != null) {
            hVar.a(aVar);
        }
        int iIntValue = (int) ((((i3 / 255.0f) * ((Integer) this.f10256l.f()).intValue()) / 100.0f) * 255.0f);
        PointF pointF5 = d2.f.f8336a;
        aVar.setAlpha(Math.max(0, Math.min(255, iIntValue)));
        canvas.drawPath(path, aVar);
        u3.f.m();
    }

    @Override // w1.f
    public final void g(a0.u uVar, Object obj) {
        PointF pointF = z.f3114a;
        if (obj == 4) {
            this.f10256l.k(uVar);
            return;
        }
        ColorFilter colorFilter = z.F;
        z1.b bVar = this.f10248c;
        if (obj == colorFilter) {
            u1.r rVar = this.f10258o;
            if (rVar != null) {
                bVar.p(rVar);
            }
            u1.r rVar2 = new u1.r(uVar, null);
            this.f10258o = rVar2;
            rVar2.a(this);
            bVar.d(this.f10258o);
            return;
        }
        if (obj == z.G) {
            u1.r rVar3 = this.f10259p;
            if (rVar3 != null) {
                bVar.p(rVar3);
            }
            this.f10249d.a();
            this.f10250e.a();
            u1.r rVar4 = new u1.r(uVar, null);
            this.f10259p = rVar4;
            rVar4.a(this);
            bVar.d(this.f10259p);
            return;
        }
        if (obj == z.f3118e) {
            u1.e eVar = this.f10262s;
            if (eVar != null) {
                eVar.k(uVar);
                return;
            }
            u1.r rVar5 = new u1.r(uVar, null);
            this.f10262s = rVar5;
            rVar5.a(this);
            bVar.d(this.f10262s);
            return;
        }
        u1.h hVar = this.f10264u;
        if (obj == 5 && hVar != null) {
            hVar.f10485b.k(uVar);
            return;
        }
        if (obj == z.B && hVar != null) {
            hVar.c(uVar);
            return;
        }
        if (obj == z.C && hVar != null) {
            hVar.f10487d.k(uVar);
            return;
        }
        if (obj == z.D && hVar != null) {
            hVar.f10488e.k(uVar);
        } else {
            if (obj != z.E || hVar == null) {
                return;
            }
            hVar.f.k(uVar);
        }
    }

    @Override // t1.d
    public final String getName() {
        return this.f10246a;
    }

    @Override // w1.f
    public final void h(w1.e eVar, int i3, ArrayList arrayList, w1.e eVar2) {
        d2.f.e(eVar, i3, arrayList, eVar2, this);
    }

    public final int i() {
        float f = this.m.f10478d;
        float f3 = this.f10261r;
        int iRound = Math.round(f * f3);
        int iRound2 = Math.round(this.f10257n.f10478d * f3);
        int iRound3 = Math.round(this.f10255k.f10478d * f3);
        int i3 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i3 = i3 * 31 * iRound2;
        }
        return iRound3 != 0 ? i3 * 31 * iRound3 : i3;
    }
}
