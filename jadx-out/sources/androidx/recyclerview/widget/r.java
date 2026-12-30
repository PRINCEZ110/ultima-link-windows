package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f2276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f2277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f2278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2279e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2280g;

    public r(c cVar, ArrayList arrayList, int[] iArr, int[] iArr2) {
        this.f2275a = arrayList;
        this.f2276b = iArr;
        this.f2277c = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.f2278d = cVar;
        androidx.fragment.app.i1 i1Var = (androidx.fragment.app.i1) cVar.f2094a;
        int size = i1Var.f1766c.size();
        this.f2279e = size;
        int size2 = i1Var.f1767d.size();
        this.f = size2;
        this.f2280g = true;
        v vVar = arrayList.isEmpty() ? null : (v) arrayList.get(0);
        if (vVar == null || vVar.f2299a != 0 || vVar.f2300b != 0) {
            v vVar2 = new v();
            vVar2.f2299a = 0;
            vVar2.f2300b = 0;
            vVar2.f2302d = false;
            vVar2.f2301c = 0;
            vVar2.f2303e = false;
            arrayList.add(0, vVar2);
        }
        for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
            v vVar3 = (v) arrayList.get(size3);
            int i3 = vVar3.f2299a;
            int i6 = vVar3.f2301c;
            int i7 = i3 + i6;
            int i8 = vVar3.f2300b + i6;
            if (this.f2280g) {
                while (size > i7) {
                    if (iArr[size - 1] == 0) {
                        a(size, size2, size3, false);
                    }
                    size--;
                }
                while (size2 > i8) {
                    if (iArr2[size2 - 1] == 0) {
                        a(size, size2, size3, true);
                    }
                    size2--;
                }
            }
            for (int i9 = 0; i9 < vVar3.f2301c; i9++) {
                int i10 = vVar3.f2299a + i9;
                int i11 = vVar3.f2300b + i9;
                int i12 = this.f2278d.e(i10, i11) ? 1 : 2;
                iArr[i10] = (i11 << 5) | i12;
                iArr2[i11] = (i10 << 5) | i12;
            }
            size = vVar3.f2299a;
            size2 = vVar3.f2300b;
        }
    }

    public static t b(int i3, ArrayList arrayList, boolean z4) {
        int size = arrayList.size() - 1;
        while (size >= 0) {
            t tVar = (t) arrayList.get(size);
            if (tVar.f2288a == i3 && tVar.f2290c == z4) {
                arrayList.remove(size);
                while (size < arrayList.size()) {
                    ((t) arrayList.get(size)).f2289b += z4 ? 1 : -1;
                    size++;
                }
                return tVar;
            }
            size--;
        }
        return null;
    }

    public final void a(int i3, int i6, int i7, boolean z4) {
        int i8;
        int i9;
        int i10;
        if (z4) {
            i6--;
            i9 = i3;
            i8 = i6;
        } else {
            i8 = i3 - 1;
            i9 = i8;
        }
        while (i7 >= 0) {
            v vVar = (v) this.f2275a.get(i7);
            int i11 = vVar.f2299a;
            int i12 = vVar.f2301c;
            int i13 = i11 + i12;
            int i14 = vVar.f2300b + i12;
            int[] iArr = this.f2276b;
            int[] iArr2 = this.f2277c;
            c cVar = this.f2278d;
            if (z4) {
                for (int i15 = i9 - 1; i15 >= i13; i15--) {
                    if (cVar.f(i15, i8)) {
                        i10 = cVar.e(i15, i8) ? 8 : 4;
                        iArr2[i8] = (i15 << 5) | 16;
                        iArr[i15] = (i8 << 5) | i10;
                        return;
                    }
                }
            } else {
                for (int i16 = i6 - 1; i16 >= i14; i16--) {
                    if (cVar.f(i8, i16)) {
                        i10 = cVar.e(i8, i16) ? 8 : 4;
                        int i17 = i3 - 1;
                        iArr[i17] = (i16 << 5) | 16;
                        iArr2[i16] = (i17 << 5) | i10;
                        return;
                    }
                }
            }
            i9 = vVar.f2299a;
            i6 = vVar.f2300b;
            i7--;
        }
    }
}
