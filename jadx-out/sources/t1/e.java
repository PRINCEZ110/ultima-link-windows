package t1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.w;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f, n, u1.a, w1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s1.a f10218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f10219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f10220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Path f10221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f10222e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f10224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f10225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f10226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u1.q f10227k;

    public e(w wVar, z1.b bVar, y1.m mVar, com.airbnb.lottie.j jVar) {
        x1.d dVar;
        String str = mVar.f10877a;
        boolean z4 = mVar.f10879c;
        List list = mVar.f10878b;
        ArrayList arrayList = new ArrayList(list.size());
        int i3 = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            d dVarA = ((y1.b) list.get(i6)).a(wVar, jVar, bVar);
            if (dVarA != null) {
                arrayList.add(dVarA);
            }
        }
        while (true) {
            if (i3 >= list.size()) {
                dVar = null;
                break;
            }
            y1.b bVar2 = (y1.b) list.get(i3);
            if (bVar2 instanceof x1.d) {
                dVar = (x1.d) bVar2;
                break;
            }
            i3++;
        }
        this(wVar, bVar, str, z4, arrayList, dVar);
    }

    @Override // t1.f
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        Matrix matrix2 = this.f10220c;
        matrix2.set(matrix);
        u1.q qVar = this.f10227k;
        if (qVar != null) {
            matrix2.preConcat(qVar.e());
        }
        RectF rectF2 = this.f10222e;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        ArrayList arrayList = this.f10224h;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar = (d) arrayList.get(size);
            if (dVar instanceof f) {
                ((f) dVar).a(rectF2, matrix2, z4);
                rectF.union(rectF2);
            }
        }
    }

    @Override // u1.a
    public final void b() {
        this.f10225i.invalidateSelf();
    }

    @Override // t1.d
    public final void c(List list, List list2) {
        int size = list.size();
        ArrayList arrayList = this.f10224h;
        ArrayList arrayList2 = new ArrayList(arrayList.size() + size);
        arrayList2.addAll(list);
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            d dVar = (d) arrayList.get(size2);
            dVar.c(arrayList2, arrayList.subList(0, size2));
            arrayList2.add(dVar);
        }
    }

    public final List d() {
        if (this.f10226j == null) {
            this.f10226j = new ArrayList();
            int i3 = 0;
            while (true) {
                ArrayList arrayList = this.f10224h;
                if (i3 >= arrayList.size()) {
                    break;
                }
                d dVar = (d) arrayList.get(i3);
                if (dVar instanceof n) {
                    this.f10226j.add((n) dVar);
                }
                i3++;
            }
        }
        return this.f10226j;
    }

    @Override // t1.f
    public final void e(Canvas canvas, Matrix matrix, int i3) {
        if (this.f10223g) {
            return;
        }
        Matrix matrix2 = this.f10220c;
        matrix2.set(matrix);
        u1.q qVar = this.f10227k;
        if (qVar != null) {
            matrix2.preConcat(qVar.e());
            u1.e eVar = qVar.f10516j;
            i3 = (int) (((((eVar == null ? 100 : ((Integer) eVar.f()).intValue()) / 100.0f) * i3) / 255.0f) * 255.0f);
        }
        boolean z4 = this.f10225i.f3103t;
        boolean z6 = false;
        ArrayList arrayList = this.f10224h;
        if (z4) {
            int i6 = 0;
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                if ((arrayList.get(i7) instanceof f) && (i6 = i6 + 1) >= 2) {
                    if (i3 == 255) {
                        break;
                    }
                    z6 = true;
                    break;
                }
            }
        }
        if (z6) {
            RectF rectF = this.f10219b;
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            a(rectF, matrix2, true);
            s1.a aVar = this.f10218a;
            aVar.setAlpha(i3);
            d2.g.e(canvas, rectF, aVar);
        }
        if (z6) {
            i3 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Object obj = arrayList.get(size);
            if (obj instanceof f) {
                ((f) obj).e(canvas, matrix2, i3);
            }
        }
        if (z6) {
            canvas.restore();
        }
    }

    @Override // t1.n
    public final Path f() {
        Matrix matrix = this.f10220c;
        matrix.reset();
        u1.q qVar = this.f10227k;
        if (qVar != null) {
            matrix.set(qVar.e());
        }
        Path path = this.f10221d;
        path.reset();
        if (!this.f10223g) {
            ArrayList arrayList = this.f10224h;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                d dVar = (d) arrayList.get(size);
                if (dVar instanceof n) {
                    path.addPath(((n) dVar).f(), matrix);
                }
            }
        }
        return path;
    }

    @Override // w1.f
    public final void g(a0.u uVar, Object obj) {
        u1.q qVar = this.f10227k;
        if (qVar != null) {
            qVar.c(uVar, obj);
        }
    }

    @Override // t1.d
    public final String getName() {
        throw null;
    }

    @Override // w1.f
    public final void h(w1.e eVar, int i3, ArrayList arrayList, w1.e eVar2) {
        String str = this.f;
        if (!eVar.c(i3, str) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            w1.e eVar3 = new w1.e(eVar2);
            eVar3.f10726a.add(str);
            if (eVar.a(i3, str)) {
                w1.e eVar4 = new w1.e(eVar3);
                eVar4.f10727b = this;
                arrayList.add(eVar4);
            }
            eVar2 = eVar3;
        }
        if (!eVar.d(i3, str)) {
            return;
        }
        int iB = eVar.b(i3, str) + i3;
        int i6 = 0;
        while (true) {
            ArrayList arrayList2 = this.f10224h;
            if (i6 >= arrayList2.size()) {
                return;
            }
            d dVar = (d) arrayList2.get(i6);
            if (dVar instanceof w1.f) {
                ((w1.f) dVar).h(eVar, iB, arrayList, eVar2);
            }
            i6++;
        }
    }

    public e(w wVar, z1.b bVar, String str, boolean z4, ArrayList arrayList, x1.d dVar) {
        this.f10218a = new s1.a();
        this.f10219b = new RectF();
        this.f10220c = new Matrix();
        this.f10221d = new Path();
        this.f10222e = new RectF();
        this.f = str;
        this.f10225i = wVar;
        this.f10223g = z4;
        this.f10224h = arrayList;
        if (dVar != null) {
            u1.q qVar = new u1.q(dVar);
            this.f10227k = qVar;
            qVar.a(bVar);
            qVar.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar2 = (d) arrayList.get(size);
            if (dVar2 instanceof k) {
                arrayList2.add((k) dVar2);
            }
        }
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ((k) arrayList2.get(size2)).d(arrayList.listIterator(arrayList.size()));
        }
    }
}
