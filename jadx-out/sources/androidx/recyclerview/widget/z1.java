package androidx.recyclerview.widget;

import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2349b;

    public z1(b1 b1Var) {
        this.f2348a = b1Var;
        c2 c2Var = new c2();
        c2Var.f2104a = 0;
        this.f2349b = c2Var;
    }

    public static int d(int i3, int i6) {
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < i3; i9++) {
            i7++;
            if (i7 == i6) {
                i8++;
                i7 = 0;
            } else if (i7 > i6) {
                i8++;
                i7 = 1;
            }
        }
        return i7 + 1 > i6 ? i8 + 1 : i8;
    }

    public void a(s1 s1Var, y0 y0Var) {
        p.k kVar = (p.k) this.f2348a;
        d2 d2VarA = (d2) kVar.getOrDefault(s1Var, null);
        if (d2VarA == null) {
            d2VarA = d2.a();
            kVar.put(s1Var, d2VarA);
        }
        d2VarA.f2129c = y0Var;
        d2VarA.f2127a |= 8;
    }

    public void b(int i3) {
        int[] iArr = (int[]) this.f2348a;
        if (iArr == null) {
            int[] iArr2 = new int[Math.max(i3, 10) + 1];
            this.f2348a = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i3 >= iArr.length) {
            int length = iArr.length;
            while (length <= i3) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.f2348a = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = (int[]) this.f2348a;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public View c(int i3, int i6, int i7, int i8) {
        View viewU;
        c2 c2Var = (c2) this.f2349b;
        b1 b1Var = (b1) this.f2348a;
        int iD = b1Var.d();
        int iC = b1Var.c();
        int i9 = i6 > i3 ? 1 : -1;
        View view = null;
        while (i3 != i6) {
            switch (b1Var.f2087a) {
                case 0:
                    viewU = b1Var.f2088b.u(i3);
                    break;
                default:
                    viewU = b1Var.f2088b.u(i3);
                    break;
            }
            int iB = b1Var.b(viewU);
            int iA = b1Var.a(viewU);
            c2Var.f2105b = iD;
            c2Var.f2106c = iC;
            c2Var.f2107d = iB;
            c2Var.f2108e = iA;
            if (i7 != 0) {
                c2Var.f2104a = i7;
                if (c2Var.a()) {
                    return viewU;
                }
            }
            if (i8 != 0) {
                c2Var.f2104a = i8;
                if (c2Var.a()) {
                    view = viewU;
                }
            }
            i3 += i9;
        }
        return view;
    }

    public void e() {
        ((SparseIntArray) this.f2348a).clear();
    }

    public boolean f(View view) {
        c2 c2Var = (c2) this.f2349b;
        b1 b1Var = (b1) this.f2348a;
        int iD = b1Var.d();
        int iC = b1Var.c();
        int iB = b1Var.b(view);
        int iA = b1Var.a(view);
        c2Var.f2105b = iD;
        c2Var.f2106c = iC;
        c2Var.f2107d = iB;
        c2Var.f2108e = iA;
        c2Var.f2104a = 24579;
        return c2Var.a();
    }

    public void g(int i3, int i6) {
        int[] iArr = (int[]) this.f2348a;
        if (iArr == null || i3 >= iArr.length) {
            return;
        }
        int i7 = i3 + i6;
        b(i7);
        int[] iArr2 = (int[]) this.f2348a;
        System.arraycopy(iArr2, i3, iArr2, i7, (iArr2.length - i3) - i6);
        Arrays.fill((int[]) this.f2348a, i3, i7, -1);
        ArrayList arrayList = (ArrayList) this.f2349b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) this.f2349b).get(size);
            int i8 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2056a;
            if (i8 >= i3) {
                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2056a = i8 + i6;
            }
        }
    }

    public void h(int i3, int i6) {
        int[] iArr = (int[]) this.f2348a;
        if (iArr == null || i3 >= iArr.length) {
            return;
        }
        int i7 = i3 + i6;
        b(i7);
        int[] iArr2 = (int[]) this.f2348a;
        System.arraycopy(iArr2, i7, iArr2, i3, (iArr2.length - i3) - i6);
        int[] iArr3 = (int[]) this.f2348a;
        Arrays.fill(iArr3, iArr3.length - i6, iArr3.length, -1);
        ArrayList arrayList = (ArrayList) this.f2349b;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) this.f2349b).get(size);
            int i8 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2056a;
            if (i8 >= i3) {
                if (i8 < i7) {
                    ((ArrayList) this.f2349b).remove(size);
                } else {
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2056a = i8 - i6;
                }
            }
        }
    }

    public y0 i(s1 s1Var, int i3) {
        d2 d2Var;
        y0 y0Var;
        p.k kVar = (p.k) this.f2348a;
        int iE = kVar.e(s1Var);
        if (iE >= 0 && (d2Var = (d2) kVar.j(iE)) != null) {
            int i6 = d2Var.f2127a;
            if ((i6 & i3) != 0) {
                int i7 = i6 & (~i3);
                d2Var.f2127a = i7;
                if (i3 == 4) {
                    y0Var = d2Var.f2128b;
                } else {
                    if (i3 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    y0Var = d2Var.f2129c;
                }
                if ((i7 & 12) == 0) {
                    kVar.i(iE);
                    d2Var.f2127a = 0;
                    d2Var.f2128b = null;
                    d2Var.f2129c = null;
                    d2.f2126d.c(d2Var);
                }
                return y0Var;
            }
        }
        return null;
    }

    public void j(s1 s1Var) {
        d2 d2Var = (d2) ((p.k) this.f2348a).getOrDefault(s1Var, null);
        if (d2Var == null) {
            return;
        }
        d2Var.f2127a &= -2;
    }

    public void k(s1 s1Var) {
        p.e eVar = (p.e) this.f2349b;
        for (int iG = eVar.g() - 1; iG >= 0; iG--) {
            if (s1Var == eVar.h(iG)) {
                Object[] objArr = eVar.f9764c;
                Object obj = objArr[iG];
                Object obj2 = p.e.f9761e;
                if (obj == obj2) {
                    break;
                }
                objArr[iG] = obj2;
                eVar.f9762a = true;
                break;
            }
        }
        d2 d2Var = (d2) ((p.k) this.f2348a).remove(s1Var);
        if (d2Var != null) {
            d2Var.f2127a = 0;
            d2Var.f2128b = null;
            d2Var.f2129c = null;
            d2.f2126d.c(d2Var);
        }
    }

    public z1(int i3) {
        switch (i3) {
            case 4:
                this.f2348a = new p.k();
                this.f2349b = new p.e();
                break;
            default:
                this.f2348a = new SparseIntArray();
                this.f2349b = new SparseIntArray();
                break;
        }
    }
}
