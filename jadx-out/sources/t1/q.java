package t1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.w;
import com.airbnb.lottie.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class q implements f, n, k, u1.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f10302a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f10303b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f10304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z1.b f10305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10306e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u1.i f10307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u1.i f10308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u1.q f10309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f10310j;

    public q(w wVar, z1.b bVar, y1.i iVar) {
        this.f10304c = wVar;
        this.f10305d = bVar;
        this.f10306e = (String) iVar.f10864b;
        this.f = iVar.f10866d;
        u1.e eVarA = iVar.f10865c.a();
        this.f10307g = (u1.i) eVarA;
        bVar.d(eVarA);
        eVarA.a(this);
        u1.e eVarA2 = ((x1.b) iVar.f10867e).a();
        this.f10308h = (u1.i) eVarA2;
        bVar.d(eVarA2);
        eVarA2.a(this);
        x1.d dVar = (x1.d) iVar.f;
        dVar.getClass();
        u1.q qVar = new u1.q(dVar);
        this.f10309i = qVar;
        qVar.a(bVar);
        qVar.b(this);
    }

    @Override // t1.f
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        this.f10310j.a(rectF, matrix, z4);
    }

    @Override // u1.a
    public final void b() {
        this.f10304c.invalidateSelf();
    }

    @Override // t1.d
    public final void c(List list, List list2) {
        this.f10310j.c(list, list2);
    }

    @Override // t1.k
    public final void d(ListIterator listIterator) {
        if (this.f10310j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((d) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f10310j = new e(this.f10304c, this.f10305d, "Repeater", this.f, arrayList, null);
    }

    @Override // t1.f
    public final void e(Canvas canvas, Matrix matrix, int i3) {
        float fFloatValue = ((Float) this.f10307g.f()).floatValue();
        float fFloatValue2 = ((Float) this.f10308h.f()).floatValue();
        u1.q qVar = this.f10309i;
        float fFloatValue3 = ((Float) qVar.m.f()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) qVar.f10519n.f()).floatValue() / 100.0f;
        for (int i6 = ((int) fFloatValue) - 1; i6 >= 0; i6--) {
            Matrix matrix2 = this.f10302a;
            matrix2.set(matrix);
            float f = i6;
            matrix2.preConcat(qVar.f(f + fFloatValue2));
            this.f10310j.e(canvas, matrix2, (int) (d2.f.d(fFloatValue3, fFloatValue4, f / fFloatValue) * i3));
        }
    }

    @Override // t1.n
    public final Path f() {
        Path pathF = this.f10310j.f();
        Path path = this.f10303b;
        path.reset();
        float fFloatValue = ((Float) this.f10307g.f()).floatValue();
        float fFloatValue2 = ((Float) this.f10308h.f()).floatValue();
        for (int i3 = ((int) fFloatValue) - 1; i3 >= 0; i3--) {
            Matrix matrixF = this.f10309i.f(i3 + fFloatValue2);
            Matrix matrix = this.f10302a;
            matrix.set(matrixF);
            path.addPath(pathF, matrix);
        }
        return path;
    }

    @Override // w1.f
    public final void g(a0.u uVar, Object obj) {
        if (this.f10309i.c(uVar, obj)) {
            return;
        }
        if (obj == z.f3127p) {
            this.f10307g.k(uVar);
        } else if (obj == z.f3128q) {
            this.f10308h.k(uVar);
        }
    }

    @Override // t1.d
    public final String getName() {
        return this.f10306e;
    }

    @Override // w1.f
    public final void h(w1.e eVar, int i3, ArrayList arrayList, w1.e eVar2) {
        d2.f.e(eVar, i3, arrayList, eVar2, this);
        for (int i6 = 0; i6 < this.f10310j.f10224h.size(); i6++) {
            d dVar = (d) this.f10310j.f10224h.get(i6);
            if (dVar instanceof l) {
                d2.f.e(eVar, i3, arrayList, eVar2, (l) dVar);
            }
        }
    }
}
