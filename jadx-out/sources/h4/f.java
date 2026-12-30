package h4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f8562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f8563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f8564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f8565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f8566e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8567g;

    public f(e eVar, ArrayList arrayList, ArrayList arrayList2) {
        this.f8562a = eVar;
        this.f8563b = Collections.unmodifiableList(arrayList);
        this.f8564c = Collections.unmodifiableList(arrayList2);
        float f = ((e) arrayList.get(arrayList.size() - 1)).b().f8554a - eVar.b().f8554a;
        this.f = f;
        float f3 = eVar.d().f8554a - ((e) arrayList2.get(arrayList2.size() - 1)).d().f8554a;
        this.f8567g = f3;
        this.f8565d = a(f, arrayList, true);
        this.f8566e = a(f3, arrayList2, false);
    }

    public static float[] a(float f, ArrayList arrayList, boolean z4) {
        int size = arrayList.size();
        float[] fArr = new float[size];
        int i3 = 1;
        while (i3 < size) {
            int i6 = i3 - 1;
            e eVar = (e) arrayList.get(i6);
            e eVar2 = (e) arrayList.get(i3);
            fArr[i3] = i3 == size + (-1) ? 1.0f : fArr[i6] + ((z4 ? eVar2.b().f8554a - eVar.b().f8554a : eVar.d().f8554a - eVar2.d().f8554a) / f);
            i3++;
        }
        return fArr;
    }

    public static e b(List list, float f, float[] fArr) {
        int size = list.size();
        float f3 = fArr[0];
        int i3 = 1;
        while (i3 < size) {
            float f7 = fArr[i3];
            if (f <= f7) {
                float fB = a4.a.b(0.0f, 1.0f, f3, f7, f);
                e eVar = (e) list.get(i3 - 1);
                e eVar2 = (e) list.get(i3);
                float f8 = eVar.f8558a;
                List list2 = eVar.f8559b;
                if (f8 != eVar2.f8558a) {
                    throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
                }
                List list3 = eVar2.f8559b;
                if (list2.size() != list3.size()) {
                    throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < list2.size(); i6++) {
                    d dVar = (d) list2.get(i6);
                    d dVar2 = (d) list3.get(i6);
                    arrayList.add(new d(a4.a.a(dVar.f8554a, dVar2.f8554a, fB), a4.a.a(dVar.f8555b, dVar2.f8555b, fB), a4.a.a(dVar.f8556c, dVar2.f8556c, fB), a4.a.a(dVar.f8557d, dVar2.f8557d, fB)));
                }
                return new e(eVar.f8558a, arrayList, a4.a.c(eVar.f8560c, fB, eVar2.f8560c), a4.a.c(eVar.f8561d, fB, eVar2.f8561d));
            }
            i3++;
            f3 = f7;
        }
        return (e) list.get(0);
    }

    public static e c(e eVar, int i3, int i6, float f, int i7, int i8) {
        ArrayList arrayList = new ArrayList(eVar.f8559b);
        arrayList.add(i6, (d) arrayList.remove(i3));
        c cVar = new c(eVar.f8558a);
        int i9 = 0;
        while (i9 < arrayList.size()) {
            d dVar = (d) arrayList.get(i9);
            float f3 = dVar.f8557d;
            cVar.a((f3 / 2.0f) + f, dVar.f8556c, f3, i9 >= i7 && i9 <= i8);
            f += dVar.f8557d;
            i9++;
        }
        return cVar.b();
    }
}
