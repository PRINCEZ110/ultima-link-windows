package u1;

import a0.u;
import android.graphics.Matrix;
import android.graphics.PointF;
import com.airbnb.lottie.z;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f10508a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f10509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f10510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f10511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f10512e;
    public e f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f10513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f10514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f10515i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f10516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f10517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i f10518l;
    public e m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public e f10519n;

    public q(x1.d dVar) {
        t1.c cVar = dVar.f10758a;
        this.f = cVar == null ? null : cVar.a();
        x1.e eVar = dVar.f10759b;
        this.f10513g = eVar == null ? null : eVar.a();
        x1.a aVar = dVar.f10760c;
        this.f10514h = aVar == null ? null : aVar.a();
        x1.b bVar = dVar.f10761d;
        this.f10515i = bVar == null ? null : bVar.a();
        x1.b bVar2 = dVar.f;
        i iVar = bVar2 == null ? null : (i) bVar2.a();
        this.f10517k = iVar;
        if (iVar != null) {
            this.f10509b = new Matrix();
            this.f10510c = new Matrix();
            this.f10511d = new Matrix();
            this.f10512e = new float[9];
        } else {
            this.f10509b = null;
            this.f10510c = null;
            this.f10511d = null;
            this.f10512e = null;
        }
        x1.b bVar3 = dVar.f10763g;
        this.f10518l = bVar3 == null ? null : (i) bVar3.a();
        x1.a aVar2 = dVar.f10762e;
        if (aVar2 != null) {
            this.f10516j = aVar2.a();
        }
        x1.b bVar4 = dVar.f10764h;
        if (bVar4 != null) {
            this.m = bVar4.a();
        } else {
            this.m = null;
        }
        x1.b bVar5 = dVar.f10765i;
        if (bVar5 != null) {
            this.f10519n = bVar5.a();
        } else {
            this.f10519n = null;
        }
    }

    public final void a(z1.b bVar) {
        bVar.d(this.f10516j);
        bVar.d(this.m);
        bVar.d(this.f10519n);
        bVar.d(this.f);
        bVar.d(this.f10513g);
        bVar.d(this.f10514h);
        bVar.d(this.f10515i);
        bVar.d(this.f10517k);
        bVar.d(this.f10518l);
    }

    public final void b(a aVar) {
        e eVar = this.f10516j;
        if (eVar != null) {
            eVar.a(aVar);
        }
        e eVar2 = this.m;
        if (eVar2 != null) {
            eVar2.a(aVar);
        }
        e eVar3 = this.f10519n;
        if (eVar3 != null) {
            eVar3.a(aVar);
        }
        e eVar4 = this.f;
        if (eVar4 != null) {
            eVar4.a(aVar);
        }
        e eVar5 = this.f10513g;
        if (eVar5 != null) {
            eVar5.a(aVar);
        }
        e eVar6 = this.f10514h;
        if (eVar6 != null) {
            eVar6.a(aVar);
        }
        e eVar7 = this.f10515i;
        if (eVar7 != null) {
            eVar7.a(aVar);
        }
        i iVar = this.f10517k;
        if (iVar != null) {
            iVar.a(aVar);
        }
        i iVar2 = this.f10518l;
        if (iVar2 != null) {
            iVar2.a(aVar);
        }
    }

    public final boolean c(u uVar, Object obj) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (obj == z.f3114a) {
            e eVar = this.f;
            if (eVar == null) {
                this.f = new r(uVar, new PointF());
                return true;
            }
            eVar.k(uVar);
            return true;
        }
        if (obj == z.f3115b) {
            e eVar2 = this.f10513g;
            if (eVar2 == null) {
                this.f10513g = new r(uVar, new PointF());
                return true;
            }
            eVar2.k(uVar);
            return true;
        }
        if (obj == z.f3116c) {
            e eVar3 = this.f10513g;
            if (eVar3 instanceof o) {
                ((o) eVar3).m = uVar;
                return true;
            }
        }
        if (obj == z.f3117d) {
            e eVar4 = this.f10513g;
            if (eVar4 instanceof o) {
                ((o) eVar4).f10505n = uVar;
                return true;
            }
        }
        if (obj == z.f3122j) {
            e eVar5 = this.f10514h;
            if (eVar5 == null) {
                this.f10514h = new r(uVar, new e2.c());
                return true;
            }
            eVar5.k(uVar);
            return true;
        }
        if (obj == z.f3123k) {
            e eVar6 = this.f10515i;
            if (eVar6 == null) {
                this.f10515i = new r(uVar, fValueOf2);
                return true;
            }
            eVar6.k(uVar);
            return true;
        }
        if (obj == 3) {
            e eVar7 = this.f10516j;
            if (eVar7 == null) {
                this.f10516j = new r(uVar, 100);
                return true;
            }
            eVar7.k(uVar);
            return true;
        }
        if (obj == z.f3135x) {
            e eVar8 = this.m;
            if (eVar8 == null) {
                this.m = new r(uVar, fValueOf);
                return true;
            }
            eVar8.k(uVar);
            return true;
        }
        if (obj == z.f3136y) {
            e eVar9 = this.f10519n;
            if (eVar9 == null) {
                this.f10519n = new r(uVar, fValueOf);
                return true;
            }
            eVar9.k(uVar);
            return true;
        }
        if (obj == z.f3124l) {
            if (this.f10517k == null) {
                this.f10517k = new i(Collections.singletonList(new e2.a(fValueOf2)));
            }
            this.f10517k.k(uVar);
            return true;
        }
        if (obj != z.m) {
            return false;
        }
        if (this.f10518l == null) {
            this.f10518l = new i(Collections.singletonList(new e2.a(fValueOf2)));
        }
        this.f10518l.k(uVar);
        return true;
    }

    public final void d() {
        for (int i3 = 0; i3 < 9; i3++) {
            this.f10512e[i3] = 0.0f;
        }
    }

    public final Matrix e() {
        PointF pointF;
        PointF pointF2;
        Matrix matrix = this.f10508a;
        matrix.reset();
        e eVar = this.f10513g;
        if (eVar != null && (pointF2 = (PointF) eVar.f()) != null) {
            float f = pointF2.x;
            if (f != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f, pointF2.y);
            }
        }
        e eVar2 = this.f10515i;
        if (eVar2 != null) {
            float fFloatValue = eVar2 instanceof r ? ((Float) eVar2.f()).floatValue() : ((i) eVar2).l();
            if (fFloatValue != 0.0f) {
                matrix.preRotate(fFloatValue);
            }
        }
        i iVar = this.f10517k;
        if (iVar != null) {
            i iVar2 = this.f10518l;
            float fCos = iVar2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-iVar2.l()) + 90.0f));
            i iVar3 = this.f10518l;
            float fSin = iVar3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-iVar3.l()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(iVar.l()));
            d();
            float[] fArr = this.f10512e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f3 = -fSin;
            fArr[3] = f3;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.f10509b;
            matrix2.setValues(fArr);
            d();
            fArr[0] = 1.0f;
            fArr[3] = fTan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.f10510c;
            matrix3.setValues(fArr);
            d();
            fArr[0] = fCos;
            fArr[1] = f3;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.f10511d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        e eVar3 = this.f10514h;
        if (eVar3 != null) {
            e2.c cVar = (e2.c) eVar3.f();
            float f7 = cVar.f8418a;
            if (f7 != 1.0f || cVar.f8419b != 1.0f) {
                matrix.preScale(f7, cVar.f8419b);
            }
        }
        e eVar4 = this.f;
        if (eVar4 != null && (((pointF = (PointF) eVar4.f()) != null && pointF.x != 0.0f) || pointF.y != 0.0f)) {
            matrix.preTranslate(-pointF.x, -pointF.y);
        }
        return matrix;
    }

    public final Matrix f(float f) {
        e eVar = this.f10513g;
        PointF pointF = eVar == null ? null : (PointF) eVar.f();
        e eVar2 = this.f10514h;
        e2.c cVar = eVar2 == null ? null : (e2.c) eVar2.f();
        Matrix matrix = this.f10508a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f, pointF.y * f);
        }
        if (cVar != null) {
            double d3 = f;
            matrix.preScale((float) Math.pow(cVar.f8418a, d3), (float) Math.pow(cVar.f8419b, d3));
        }
        e eVar3 = this.f10515i;
        if (eVar3 != null) {
            float fFloatValue = ((Float) eVar3.f()).floatValue();
            e eVar4 = this.f;
            PointF pointF2 = eVar4 != null ? (PointF) eVar4.f() : null;
            matrix.preRotate(fFloatValue * f, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return matrix;
    }
}
