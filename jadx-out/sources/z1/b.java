package z1;

import a0.u;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.appcompat.app.u0;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.model.content.Mask$MaskMode;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import com.airbnb.lottie.w;
import com.blankj.utilcode.util.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import u1.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements t1.f, u1.a, w1.f {
    public float A;
    public BlurMaskFilter B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f11084a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix f11085b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f11086c = new Matrix();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s1.a f11087d = new s1.a(1, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s1.a f11088e;
    public final s1.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s1.a f11089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s1.a f11090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f11091i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f11092j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f11093k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RectF f11094l;
    public final RectF m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Matrix f11095n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final w f11096o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final e f11097p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final u0 f11098q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final u1.i f11099r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public b f11100s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public b f11101t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public List f11102u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ArrayList f11103v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final q f11104w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f11105x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f11106y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public s1.a f11107z;

    public b(w wVar, e eVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f11088e = new s1.a(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new s1.a(mode2);
        s1.a aVar = new s1.a(1, 0);
        this.f11089g = aVar;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        s1.a aVar2 = new s1.a();
        aVar2.setXfermode(new PorterDuffXfermode(mode3));
        this.f11090h = aVar2;
        this.f11091i = new RectF();
        this.f11092j = new RectF();
        this.f11093k = new RectF();
        this.f11094l = new RectF();
        this.m = new RectF();
        this.f11095n = new Matrix();
        this.f11103v = new ArrayList();
        this.f11105x = true;
        this.A = 0.0f;
        this.f11096o = wVar;
        this.f11097p = eVar;
        String str = eVar.f11110c;
        List list = eVar.f11114h;
        str.concat("#draw");
        if (eVar.f11126u == Layer$MatteType.f3034b) {
            aVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            aVar.setXfermode(new PorterDuffXfermode(mode));
        }
        x1.d dVar = eVar.f11115i;
        dVar.getClass();
        q qVar = new q(dVar);
        this.f11104w = qVar;
        qVar.b(this);
        if (list != null && !list.isEmpty()) {
            u0 u0Var = new u0(list);
            this.f11098q = u0Var;
            ArrayList arrayList = (ArrayList) u0Var.f422b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((u1.e) obj).a(this);
            }
            ArrayList arrayList2 = (ArrayList) this.f11098q.f423c;
            int size2 = arrayList2.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj2 = arrayList2.get(i6);
                i6++;
                u1.e eVar2 = (u1.e) obj2;
                d(eVar2);
                eVar2.a(this);
            }
        }
        e eVar3 = this.f11097p;
        if (eVar3.f11125t.isEmpty()) {
            if (true != this.f11105x) {
                this.f11105x = true;
                this.f11096o.invalidateSelf();
                return;
            }
            return;
        }
        u1.i iVar = new u1.i(eVar3.f11125t);
        this.f11099r = iVar;
        iVar.f10476b = true;
        iVar.a(new u1.a() { // from class: z1.a
            @Override // u1.a
            public final void b() {
                b bVar = this.f11083a;
                boolean z4 = bVar.f11099r.l() == 1.0f;
                if (z4 != bVar.f11105x) {
                    bVar.f11105x = z4;
                    bVar.f11096o.invalidateSelf();
                }
            }
        });
        boolean z4 = ((Float) this.f11099r.f()).floatValue() == 1.0f;
        if (z4 != this.f11105x) {
            this.f11105x = z4;
            this.f11096o.invalidateSelf();
        }
        d(this.f11099r);
    }

    @Override // t1.f
    public void a(RectF rectF, Matrix matrix, boolean z4) {
        this.f11091i.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        Matrix matrix2 = this.f11095n;
        matrix2.set(matrix);
        if (z4) {
            List list = this.f11102u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((b) this.f11102u.get(size)).f11104w.e());
                }
            } else {
                b bVar = this.f11101t;
                if (bVar != null) {
                    matrix2.preConcat(bVar.f11104w.e());
                }
            }
        }
        matrix2.preConcat(this.f11104w.e());
    }

    @Override // u1.a
    public final void b() {
        this.f11096o.invalidateSelf();
    }

    public final void d(u1.e eVar) {
        if (eVar == null) {
            return;
        }
        this.f11103v.add(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0110  */
    @Override // t1.f
    public final void e(Canvas canvas, Matrix matrix, int i3) {
        float f;
        RectF rectF;
        s1.a aVar;
        Integer num;
        if (this.f11105x) {
            e eVar = this.f11097p;
            if (!eVar.f11127v) {
                i();
                Matrix matrix2 = this.f11085b;
                matrix2.reset();
                matrix2.set(matrix);
                int i6 = 1;
                for (int size = this.f11102u.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((b) this.f11102u.get(size)).f11104w.e());
                }
                u3.f.m();
                q qVar = this.f11104w;
                u1.e eVar2 = qVar.f10516j;
                int iIntValue = (int) ((((i3 / 255.0f) * ((eVar2 == null || (num = (Integer) eVar2.f()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
                if (this.f11100s == null && !n()) {
                    matrix2.preConcat(qVar.e());
                    k(canvas, matrix2, iIntValue);
                    u3.f.m();
                    u3.f.m();
                    o();
                    return;
                }
                RectF rectF2 = this.f11091i;
                a(rectF2, matrix2, false);
                if (this.f11100s != null && eVar.f11126u != Layer$MatteType.f3034b) {
                    RectF rectF3 = this.f11094l;
                    rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                    this.f11100s.a(rectF3, matrix, true);
                    if (!rectF2.intersect(rectF3)) {
                        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                }
                matrix2.preConcat(qVar.e());
                RectF rectF4 = this.f11093k;
                rectF4.set(0.0f, 0.0f, 0.0f, 0.0f);
                boolean zN = n();
                int i7 = 3;
                int i8 = 2;
                u0 u0Var = this.f11098q;
                Path path = this.f11084a;
                if (zN) {
                    int size2 = ((List) u0Var.f424d).size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size2) {
                            y1.f fVar = (y1.f) ((List) u0Var.f424d).get(i9);
                            Path path2 = (Path) ((u1.e) ((ArrayList) u0Var.f422b).get(i9)).f();
                            if (path2 != null) {
                                path.set(path2);
                                path.transform(matrix2);
                                int iOrdinal = fVar.f10847a.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal != i6) {
                                        if (iOrdinal != i8) {
                                            if (iOrdinal == i7) {
                                            }
                                            rectF = this.m;
                                            path.computeBounds(rectF, false);
                                            if (i9 == 0) {
                                                rectF4.set(rectF);
                                            } else {
                                                rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                                            }
                                        }
                                    }
                                }
                                if (fVar.f10850d) {
                                }
                                rectF = this.m;
                                path.computeBounds(rectF, false);
                                if (i9 == 0) {
                                    rectF4.set(rectF);
                                } else {
                                    rectF4.set(Math.min(rectF4.left, rectF.left), Math.min(rectF4.top, rectF.top), Math.max(rectF4.right, rectF.right), Math.max(rectF4.bottom, rectF.bottom));
                                }
                            }
                            i9++;
                            i6 = 1;
                            i7 = 3;
                            i8 = 2;
                        } else if (!rectF2.intersect(rectF4)) {
                            f = 0.0f;
                            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                            break;
                        }
                        f = 0.0f;
                        break;
                    }
                } else {
                    f = 0.0f;
                }
                float width = canvas.getWidth();
                float height = canvas.getHeight();
                RectF rectF5 = this.f11092j;
                rectF5.set(f, f, width, height);
                Matrix matrix3 = this.f11086c;
                canvas.getMatrix(matrix3);
                if (!matrix3.isIdentity()) {
                    matrix3.invert(matrix3);
                    matrix3.mapRect(rectF5);
                }
                if (!rectF2.intersect(rectF5)) {
                    rectF2.set(f, f, f, f);
                }
                u3.f.m();
                if (rectF2.width() >= 1.0f && rectF2.height() >= 1.0f) {
                    s1.a aVar2 = this.f11087d;
                    aVar2.setAlpha(255);
                    r rVar = d2.g.f8337a;
                    canvas.saveLayer(rectF2, aVar2);
                    u3.f.m();
                    u3.f.m();
                    j(canvas);
                    k(canvas, matrix2, iIntValue);
                    u3.f.m();
                    if (n()) {
                        s1.a aVar3 = this.f11088e;
                        canvas.saveLayer(rectF2, aVar3);
                        u3.f.m();
                        if (Build.VERSION.SDK_INT < 28) {
                            j(canvas);
                        }
                        u3.f.m();
                        int i10 = 0;
                        while (true) {
                            List list = (List) u0Var.f424d;
                            ArrayList arrayList = (ArrayList) u0Var.f422b;
                            if (i10 >= list.size()) {
                                break;
                            }
                            y1.f fVar2 = (y1.f) list.get(i10);
                            u1.e eVar3 = (u1.e) arrayList.get(i10);
                            u1.e eVar4 = (u1.e) ((ArrayList) u0Var.f423c).get(i10);
                            Mask$MaskMode mask$MaskMode = fVar2.f10847a;
                            boolean z4 = fVar2.f10850d;
                            int iOrdinal2 = mask$MaskMode.ordinal();
                            int i11 = i10;
                            s1.a aVar4 = this.f;
                            if (iOrdinal2 != 0) {
                                if (iOrdinal2 == 1) {
                                    if (i11 == 0) {
                                        aVar2.setColor(-16777216);
                                        aVar2.setAlpha(255);
                                        canvas.drawRect(rectF2, aVar2);
                                    }
                                    if (z4) {
                                        canvas.saveLayer(rectF2, aVar4);
                                        u3.f.m();
                                        canvas.drawRect(rectF2, aVar2);
                                        aVar4.setAlpha((int) (((Integer) eVar4.f()).intValue() * 2.55f));
                                        path.set((Path) eVar3.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, aVar4);
                                        canvas.restore();
                                    } else {
                                        path.set((Path) eVar3.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, aVar4);
                                    }
                                } else if (iOrdinal2 != 2) {
                                    if (iOrdinal2 == 3 && !arrayList.isEmpty()) {
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 >= list.size()) {
                                                aVar2.setAlpha(255);
                                                canvas.drawRect(rectF2, aVar2);
                                                break;
                                            } else if (((y1.f) list.get(i12)).f10847a != Mask$MaskMode.f3015d) {
                                                break;
                                            } else {
                                                i12++;
                                            }
                                        }
                                    }
                                } else if (z4) {
                                    canvas.saveLayer(rectF2, aVar3);
                                    u3.f.m();
                                    canvas.drawRect(rectF2, aVar2);
                                    aVar4.setAlpha((int) (((Integer) eVar4.f()).intValue() * 2.55f));
                                    path.set((Path) eVar3.f());
                                    path.transform(matrix2);
                                    canvas.drawPath(path, aVar4);
                                    canvas.restore();
                                } else {
                                    canvas.saveLayer(rectF2, aVar3);
                                    u3.f.m();
                                    path.set((Path) eVar3.f());
                                    path.transform(matrix2);
                                    aVar2.setAlpha((int) (((Integer) eVar4.f()).intValue() * 2.55f));
                                    canvas.drawPath(path, aVar2);
                                    canvas.restore();
                                }
                            } else if (z4) {
                                canvas.saveLayer(rectF2, aVar2);
                                u3.f.m();
                                canvas.drawRect(rectF2, aVar2);
                                path.set((Path) eVar3.f());
                                path.transform(matrix2);
                                aVar2.setAlpha((int) (((Integer) eVar4.f()).intValue() * 2.55f));
                                canvas.drawPath(path, aVar4);
                                canvas.restore();
                            } else {
                                path.set((Path) eVar3.f());
                                path.transform(matrix2);
                                aVar2.setAlpha((int) (((Integer) eVar4.f()).intValue() * 2.55f));
                                canvas.drawPath(path, aVar2);
                            }
                            i10 = i11 + 1;
                        }
                        canvas.restore();
                        u3.f.m();
                    }
                    if (this.f11100s != null) {
                        canvas.saveLayer(rectF2, this.f11089g);
                        u3.f.m();
                        u3.f.m();
                        j(canvas);
                        this.f11100s.e(canvas, matrix, iIntValue);
                        canvas.restore();
                        u3.f.m();
                        u3.f.m();
                    }
                    canvas.restore();
                    u3.f.m();
                }
                if (this.f11106y && (aVar = this.f11107z) != null) {
                    aVar.setStyle(Paint.Style.STROKE);
                    this.f11107z.setColor(-251901);
                    this.f11107z.setStrokeWidth(4.0f);
                    canvas.drawRect(rectF2, this.f11107z);
                    this.f11107z.setStyle(Paint.Style.FILL);
                    this.f11107z.setColor(1357638635);
                    canvas.drawRect(rectF2, this.f11107z);
                }
                u3.f.m();
                o();
                return;
            }
        }
        u3.f.m();
    }

    @Override // w1.f
    public void g(u uVar, Object obj) {
        this.f11104w.c(uVar, obj);
    }

    @Override // w1.f
    public final void h(w1.e eVar, int i3, ArrayList arrayList, w1.e eVar2) {
        b bVar = this.f11100s;
        e eVar3 = this.f11097p;
        if (bVar != null) {
            String str = bVar.f11097p.f11110c;
            w1.e eVar4 = new w1.e(eVar2);
            eVar4.f10726a.add(str);
            if (eVar.a(i3, this.f11100s.f11097p.f11110c)) {
                b bVar2 = this.f11100s;
                w1.e eVar5 = new w1.e(eVar4);
                eVar5.f10727b = bVar2;
                arrayList.add(eVar5);
            }
            if (eVar.d(i3, eVar3.f11110c)) {
                this.f11100s.q(eVar, eVar.b(i3, this.f11100s.f11097p.f11110c) + i3, arrayList, eVar4);
            }
        }
        String str2 = eVar3.f11110c;
        String str3 = eVar3.f11110c;
        if (eVar.c(i3, str2)) {
            if (!"__container".equals(str3)) {
                w1.e eVar6 = new w1.e(eVar2);
                eVar6.f10726a.add(str3);
                if (eVar.a(i3, str3)) {
                    w1.e eVar7 = new w1.e(eVar6);
                    eVar7.f10727b = this;
                    arrayList.add(eVar7);
                }
                eVar2 = eVar6;
            }
            if (eVar.d(i3, str3)) {
                q(eVar, eVar.b(i3, str3) + i3, arrayList, eVar2);
            }
        }
    }

    public final void i() {
        if (this.f11102u != null) {
            return;
        }
        if (this.f11101t == null) {
            this.f11102u = Collections.EMPTY_LIST;
            return;
        }
        this.f11102u = new ArrayList();
        for (b bVar = this.f11101t; bVar != null; bVar = bVar.f11101t) {
            this.f11102u.add(bVar);
        }
    }

    public final void j(Canvas canvas) {
        RectF rectF = this.f11091i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f11090h);
        u3.f.m();
    }

    public abstract void k(Canvas canvas, Matrix matrix, int i3);

    public t4.b l() {
        return this.f11097p.f11128w;
    }

    public b2.i m() {
        return this.f11097p.f11129x;
    }

    public final boolean n() {
        u0 u0Var = this.f11098q;
        return (u0Var == null || ((ArrayList) u0Var.f422b).isEmpty()) ? false : true;
    }

    public final void o() {
        d0 d0Var = this.f11096o.f3086a.f2985a;
        String str = this.f11097p.f11110c;
        HashMap map = d0Var.f2978c;
        if (d0Var.f2976a) {
            d2.e eVar = (d2.e) map.get(str);
            if (eVar == null) {
                eVar = new d2.e();
                map.put(str, eVar);
            }
            int i3 = eVar.f8335a + 1;
            eVar.f8335a = i3;
            if (i3 == Integer.MAX_VALUE) {
                eVar.f8335a = i3 / 2;
            }
            if (str.equals("__container")) {
                p.g gVar = (p.g) d0Var.f2977b.iterator();
                if (gVar.hasNext()) {
                    gVar.next().getClass();
                    throw new ClassCastException();
                }
            }
        }
    }

    public final void p(u1.e eVar) {
        this.f11103v.remove(eVar);
    }

    public void r(boolean z4) {
        if (z4 && this.f11107z == null) {
            this.f11107z = new s1.a();
        }
        this.f11106y = z4;
    }

    public void s(float f) {
        q qVar = this.f11104w;
        u1.e eVar = qVar.f10516j;
        if (eVar != null) {
            eVar.j(f);
        }
        u1.e eVar2 = qVar.m;
        if (eVar2 != null) {
            eVar2.j(f);
        }
        u1.e eVar3 = qVar.f10519n;
        if (eVar3 != null) {
            eVar3.j(f);
        }
        u1.e eVar4 = qVar.f;
        if (eVar4 != null) {
            eVar4.j(f);
        }
        u1.e eVar5 = qVar.f10513g;
        if (eVar5 != null) {
            eVar5.j(f);
        }
        u1.e eVar6 = qVar.f10514h;
        if (eVar6 != null) {
            eVar6.j(f);
        }
        u1.e eVar7 = qVar.f10515i;
        if (eVar7 != null) {
            eVar7.j(f);
        }
        u1.i iVar = qVar.f10517k;
        if (iVar != null) {
            iVar.j(f);
        }
        u1.i iVar2 = qVar.f10518l;
        if (iVar2 != null) {
            iVar2.j(f);
        }
        int i3 = 0;
        u0 u0Var = this.f11098q;
        if (u0Var != null) {
            ArrayList arrayList = (ArrayList) u0Var.f422b;
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                ((u1.e) arrayList.get(i6)).j(f);
            }
        }
        u1.i iVar3 = this.f11099r;
        if (iVar3 != null) {
            iVar3.j(f);
        }
        b bVar = this.f11100s;
        if (bVar != null) {
            bVar.s(f);
        }
        while (true) {
            ArrayList arrayList2 = this.f11103v;
            if (i3 >= arrayList2.size()) {
                return;
            }
            ((u1.e) arrayList2.get(i3)).j(f);
            i3++;
        }
    }

    @Override // t1.d
    public final void c(List list, List list2) {
    }

    public void q(w1.e eVar, int i3, ArrayList arrayList, w1.e eVar2) {
    }
}
