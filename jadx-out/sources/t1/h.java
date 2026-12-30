package t1;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h implements f, u1.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f10235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s1.a f10236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z1.b f10237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10239e;
    public final ArrayList f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u1.f f10240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u1.f f10241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u1.r f10242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final w f10243j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u1.e f10244k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10245l;
    public final u1.h m;

    public h(w wVar, z1.b bVar, y1.l lVar) {
        Path path = new Path();
        this.f10235a = path;
        this.f10236b = new s1.a(1, 0);
        this.f = new ArrayList();
        this.f10237c = bVar;
        String str = lVar.f10874c;
        x1.a aVar = lVar.f10876e;
        x1.a aVar2 = lVar.f10875d;
        this.f10238d = str;
        this.f10239e = lVar.f;
        this.f10243j = wVar;
        if (bVar.l() != null) {
            u1.e eVarA = ((x1.b) bVar.l().f10355a).a();
            this.f10244k = eVarA;
            eVarA.a(this);
            bVar.d(this.f10244k);
        }
        if (bVar.m() != null) {
            this.m = new u1.h(this, bVar, bVar.m());
        }
        if (aVar2 == null) {
            this.f10240g = null;
            this.f10241h = null;
            return;
        }
        path.setFillType(lVar.f10873b);
        u1.e eVarA2 = aVar2.a();
        this.f10240g = (u1.f) eVarA2;
        eVarA2.a(this);
        bVar.d(eVarA2);
        u1.e eVarA3 = aVar.a();
        this.f10241h = (u1.f) eVarA3;
        eVarA3.a(this);
        bVar.d(eVarA3);
    }

    @Override // t1.f
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        Path path = this.f10235a;
        path.reset();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f;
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
        this.f10243j.invalidateSelf();
    }

    @Override // t1.d
    public final void c(List list, List list2) {
        for (int i3 = 0; i3 < list2.size(); i3++) {
            d dVar = (d) list2.get(i3);
            if (dVar instanceof n) {
                this.f.add((n) dVar);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // t1.f
    public final void e(Canvas canvas, Matrix matrix, int i3) {
        BlurMaskFilter blurMaskFilter;
        if (this.f10239e) {
            return;
        }
        u1.f fVar = this.f10240g;
        int iL = fVar.l(fVar.b(), fVar.d());
        int iIntValue = (int) ((((i3 / 255.0f) * ((Integer) this.f10241h.f()).intValue()) / 100.0f) * 255.0f);
        PointF pointF = d2.f.f8336a;
        int i6 = 0;
        int iMax = (Math.max(0, Math.min(255, iIntValue)) << 24) | (iL & 16777215);
        s1.a aVar = this.f10236b;
        aVar.setColor(iMax);
        u1.r rVar = this.f10242i;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        u1.e eVar = this.f10244k;
        if (eVar != null) {
            float fFloatValue = ((Float) eVar.f()).floatValue();
            if (fFloatValue == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue != this.f10245l) {
                z1.b bVar = this.f10237c;
                if (bVar.A == fFloatValue) {
                    blurMaskFilter = bVar.B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    bVar.B = blurMaskFilter2;
                    bVar.A = fFloatValue;
                    blurMaskFilter = blurMaskFilter2;
                }
                aVar.setMaskFilter(blurMaskFilter);
            }
            this.f10245l = fFloatValue;
        }
        u1.h hVar = this.m;
        if (hVar != null) {
            hVar.a(aVar);
        }
        Path path = this.f10235a;
        path.reset();
        while (true) {
            ArrayList arrayList = this.f;
            if (i6 >= arrayList.size()) {
                canvas.drawPath(path, aVar);
                u3.f.m();
                return;
            } else {
                path.addPath(((n) arrayList.get(i6)).f(), matrix);
                i6++;
            }
        }
    }

    @Override // w1.f
    public final void g(a0.u uVar, Object obj) {
        PointF pointF = z.f3114a;
        if (obj == 1) {
            this.f10240g.k(uVar);
            return;
        }
        if (obj == 4) {
            this.f10241h.k(uVar);
            return;
        }
        ColorFilter colorFilter = z.F;
        z1.b bVar = this.f10237c;
        if (obj == colorFilter) {
            u1.r rVar = this.f10242i;
            if (rVar != null) {
                bVar.p(rVar);
            }
            u1.r rVar2 = new u1.r(uVar, null);
            this.f10242i = rVar2;
            rVar2.a(this);
            bVar.d(this.f10242i);
            return;
        }
        if (obj == z.f3118e) {
            u1.e eVar = this.f10244k;
            if (eVar != null) {
                eVar.k(uVar);
                return;
            }
            u1.r rVar3 = new u1.r(uVar, null);
            this.f10244k = rVar3;
            rVar3.a(this);
            bVar.d(this.f10244k);
            return;
        }
        u1.h hVar = this.m;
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
        return this.f10238d;
    }

    @Override // w1.f
    public final void h(w1.e eVar, int i3, ArrayList arrayList, w1.e eVar2) {
        d2.f.e(eVar, i3, arrayList, eVar2, this);
    }
}
