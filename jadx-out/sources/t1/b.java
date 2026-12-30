package t1;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements u1.a, l, f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f10206e;
    public final z1.b f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f10208h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s1.a f10209i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u1.i f10210j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u1.f f10211k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f10212l;
    public final u1.i m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public u1.r f10213n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public u1.e f10214o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f10215p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final u1.h f10216q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f10202a = new PathMeasure();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f10203b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f10204c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f10205d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f10207g = new ArrayList();

    public b(w wVar, z1.b bVar, Paint.Cap cap, Paint.Join join, float f, x1.a aVar, x1.b bVar2, ArrayList arrayList, x1.b bVar3) {
        s1.a aVar2 = new s1.a(1, 0);
        this.f10209i = aVar2;
        this.f10215p = 0.0f;
        this.f10206e = wVar;
        this.f = bVar;
        aVar2.setStyle(Paint.Style.STROKE);
        aVar2.setStrokeCap(cap);
        aVar2.setStrokeJoin(join);
        aVar2.setStrokeMiter(f);
        this.f10211k = (u1.f) aVar.a();
        this.f10210j = (u1.i) bVar2.a();
        if (bVar3 == null) {
            this.m = null;
        } else {
            this.m = (u1.i) bVar3.a();
        }
        this.f10212l = new ArrayList(arrayList.size());
        this.f10208h = new float[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.f10212l.add(((x1.b) arrayList.get(i3)).a());
        }
        bVar.d(this.f10211k);
        bVar.d(this.f10210j);
        for (int i6 = 0; i6 < this.f10212l.size(); i6++) {
            bVar.d((u1.e) this.f10212l.get(i6));
        }
        u1.i iVar = this.m;
        if (iVar != null) {
            bVar.d(iVar);
        }
        this.f10211k.a(this);
        this.f10210j.a(this);
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            ((u1.e) this.f10212l.get(i7)).a(this);
        }
        u1.i iVar2 = this.m;
        if (iVar2 != null) {
            iVar2.a(this);
        }
        if (bVar.l() != null) {
            u1.e eVarA = ((x1.b) bVar.l().f10355a).a();
            this.f10214o = eVarA;
            eVarA.a(this);
            bVar.d(this.f10214o);
        }
        if (bVar.m() != null) {
            this.f10216q = new u1.h(this, bVar, bVar.m());
        }
    }

    @Override // t1.f
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        Path path = this.f10203b;
        path.reset();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f10207g;
            if (i3 >= arrayList.size()) {
                RectF rectF2 = this.f10205d;
                path.computeBounds(rectF2, false);
                float fL = this.f10210j.l() / 2.0f;
                rectF2.set(rectF2.left - fL, rectF2.top - fL, rectF2.right + fL, rectF2.bottom + fL);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                u3.f.m();
                return;
            }
            a aVar = (a) arrayList.get(i3);
            for (int i6 = 0; i6 < aVar.f10200a.size(); i6++) {
                path.addPath(((n) aVar.f10200a.get(i6)).f(), matrix);
            }
            i3++;
        }
    }

    @Override // u1.a
    public final void b() {
        this.f10206e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063 A[SYNTHETIC] */
    @Override // t1.d
    public final void c(List list, List list2) {
        ShapeTrimPath$Type shapeTrimPath$Type;
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        int size = arrayList2.size() - 1;
        a aVar = null;
        u uVar = null;
        while (true) {
            shapeTrimPath$Type = ShapeTrimPath$Type.f3027b;
            if (size < 0) {
                break;
            }
            d dVar = (d) arrayList2.get(size);
            if (dVar instanceof u) {
                u uVar2 = (u) dVar;
                if (uVar2.f10326c == shapeTrimPath$Type) {
                    uVar = uVar2;
                }
            }
            size--;
        }
        if (uVar != null) {
            uVar.d(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f10207g;
            if (size2 < 0) {
                break;
            }
            d dVar2 = (d) list2.get(size2);
            if (dVar2 instanceof u) {
                u uVar3 = (u) dVar2;
                if (uVar3.f10326c == shapeTrimPath$Type) {
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                    a aVar2 = new a(uVar3);
                    uVar3.d(this);
                    aVar = aVar2;
                } else if (!(dVar2 instanceof n)) {
                    if (aVar == null) {
                        aVar = new a(uVar);
                    }
                    aVar.f10200a.add((n) dVar2);
                }
            } else if (!(dVar2 instanceof n)) {
                if (aVar == null) {
                    aVar = new a(uVar);
                }
                aVar.f10200a.add((n) dVar2);
            }
        }
        if (aVar != null) {
            arrayList.add(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0213  */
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
    public void e(Canvas canvas, Matrix matrix, int i3) {
        float[] fArr;
        int i6;
        float f;
        BlurMaskFilter blurMaskFilter;
        b bVar = this;
        float[] fArr2 = (float[]) d2.g.f8340d.get();
        boolean z4 = false;
        fArr2[0] = 0.0f;
        int i7 = 1;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            u3.f.m();
            return;
        }
        u1.f fVar = bVar.f10211k;
        float fL = (i3 / 255.0f) * fVar.l(fVar.b(), fVar.d());
        float f3 = 100.0f;
        PointF pointF = d2.f.f8336a;
        int iMax = Math.max(0, Math.min(255, (int) ((fL / 100.0f) * 255.0f)));
        s1.a aVar = bVar.f10209i;
        aVar.setAlpha(iMax);
        aVar.setStrokeWidth(d2.g.d(matrix) * bVar.f10210j.l());
        if (aVar.getStrokeWidth() <= 0.0f) {
            u3.f.m();
            return;
        }
        ArrayList arrayList = bVar.f10212l;
        if (arrayList.isEmpty()) {
            u3.f.m();
        } else {
            float fD = d2.g.d(matrix);
            int i8 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = bVar.f10208h;
                if (i8 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((u1.e) arrayList.get(i8)).f()).floatValue();
                fArr[i8] = fFloatValue;
                if (i8 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i8] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i8] = 0.1f;
                }
                fArr[i8] = fArr[i8] * fD;
                i8++;
            }
            u1.i iVar = bVar.m;
            aVar.setPathEffect(new DashPathEffect(fArr, iVar == null ? 0.0f : ((Float) iVar.f()).floatValue() * fD));
            u3.f.m();
        }
        u1.r rVar = bVar.f10213n;
        if (rVar != null) {
            aVar.setColorFilter((ColorFilter) rVar.f());
        }
        u1.e eVar = bVar.f10214o;
        if (eVar != null) {
            float fFloatValue2 = ((Float) eVar.f()).floatValue();
            if (fFloatValue2 == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue2 != bVar.f10215p) {
                z1.b bVar2 = bVar.f;
                if (bVar2.A == fFloatValue2) {
                    blurMaskFilter = bVar2.B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(fFloatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    bVar2.B = blurMaskFilter2;
                    bVar2.A = fFloatValue2;
                    blurMaskFilter = blurMaskFilter2;
                }
                aVar.setMaskFilter(blurMaskFilter);
            }
            bVar.f10215p = fFloatValue2;
        }
        u1.h hVar = bVar.f10216q;
        if (hVar != null) {
            hVar.a(aVar);
        }
        int i9 = 0;
        while (true) {
            ArrayList arrayList2 = bVar.f10207g;
            if (i9 >= arrayList2.size()) {
                u3.f.m();
                return;
            }
            a aVar2 = (a) arrayList2.get(i9);
            u uVar = aVar2.f10201b;
            ArrayList arrayList3 = aVar2.f10200a;
            Path path = bVar.f10203b;
            if (uVar != null) {
                path.reset();
                for (int size2 = arrayList3.size() - i7; size2 >= 0; size2--) {
                    path.addPath(((n) arrayList3.get(size2)).f(), matrix);
                }
                float fFloatValue3 = ((Float) uVar.f10327d.f()).floatValue() / f3;
                float fFloatValue4 = ((Float) uVar.f10328e.f()).floatValue() / f3;
                float fFloatValue5 = ((Float) uVar.f.f()).floatValue() / 360.0f;
                if (fFloatValue3 >= 0.01f || fFloatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = bVar.f10202a;
                    pathMeasure.setPath(path, z4);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length = pathMeasure.getLength() + length;
                    }
                    float f7 = fFloatValue5 * length;
                    float f8 = (fFloatValue3 * length) + f7;
                    float fMin = Math.min((fFloatValue4 * length) + f7, (f8 + length) - 1.0f);
                    int size3 = arrayList3.size() - i7;
                    float f9 = 0.0f;
                    while (size3 >= 0) {
                        int i10 = i7;
                        Path pathF = ((n) arrayList3.get(size3)).f();
                        Path path2 = bVar.f10204c;
                        path2.set(pathF);
                        path2.transform(matrix);
                        pathMeasure.setPath(path2, z4);
                        float length2 = pathMeasure.getLength();
                        if (fMin > length) {
                            float f10 = fMin - length;
                            if (f10 >= f9 + length2 || f9 >= f10) {
                                f = f9 + length2;
                                if (f < f8 && f9 <= fMin) {
                                    if (f > fMin || f8 >= f9) {
                                        d2.g.a(path2, f8 < f9 ? 0.0f : (f8 - f9) / length2, fMin > f ? 1.0f : (fMin - f9) / length2, 0.0f);
                                        canvas.drawPath(path2, aVar);
                                    } else {
                                        canvas.drawPath(path2, aVar);
                                    }
                                }
                            } else {
                                d2.g.a(path2, f8 > length ? (f8 - length) / length2 : 0.0f, Math.min(f10 / length2, 1.0f), 0.0f);
                                canvas.drawPath(path2, aVar);
                            }
                        } else {
                            f = f9 + length2;
                            if (f < f8) {
                            }
                        }
                        f9 += length2;
                        size3--;
                        bVar = this;
                        i7 = i10;
                        z4 = false;
                    }
                    i6 = i7;
                    u3.f.m();
                } else {
                    canvas.drawPath(path, aVar);
                    u3.f.m();
                    i6 = i7;
                }
            } else {
                i6 = i7;
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((n) arrayList3.get(size4)).f(), matrix);
                }
                u3.f.m();
                canvas.drawPath(path, aVar);
                u3.f.m();
            }
            i9++;
            bVar = this;
            i7 = i6;
            z4 = false;
            f3 = 100.0f;
        }
    }

    @Override // w1.f
    public void g(a0.u uVar, Object obj) {
        PointF pointF = z.f3114a;
        if (obj == 4) {
            this.f10211k.k(uVar);
            return;
        }
        if (obj == z.f3125n) {
            this.f10210j.k(uVar);
            return;
        }
        ColorFilter colorFilter = z.F;
        z1.b bVar = this.f;
        if (obj == colorFilter) {
            u1.r rVar = this.f10213n;
            if (rVar != null) {
                bVar.p(rVar);
            }
            u1.r rVar2 = new u1.r(uVar, null);
            this.f10213n = rVar2;
            rVar2.a(this);
            bVar.d(this.f10213n);
            return;
        }
        if (obj == z.f3118e) {
            u1.e eVar = this.f10214o;
            if (eVar != null) {
                eVar.k(uVar);
                return;
            }
            u1.r rVar3 = new u1.r(uVar, null);
            this.f10214o = rVar3;
            rVar3.a(this);
            bVar.d(this.f10214o);
            return;
        }
        u1.h hVar = this.f10216q;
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

    @Override // w1.f
    public final void h(w1.e eVar, int i3, ArrayList arrayList, w1.e eVar2) {
        d2.f.e(eVar, i3, arrayList, eVar2, this);
    }
}
