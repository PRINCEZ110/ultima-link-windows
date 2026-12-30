package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public final z1 K;
    public final Rect L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i6) {
        super(context, attributeSet, i3, i6);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new z1(2);
        this.L = new Rect();
        k1(d1.F(context, attributeSet, i3, i6).f2101b);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int G(j1 j1Var, p1 p1Var) {
        if (this.f1983p == 0) {
            return this.F;
        }
        if (p1Var.b() < 1) {
            return 0;
        }
        return g1(p1Var.b() - 1, j1Var, p1Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View M0(j1 j1Var, p1 p1Var, int i3, int i6, int i7) {
        E0();
        int iK = this.f1985r.k();
        int iG = this.f1985r.g();
        int i8 = i6 > i3 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i3 != i6) {
            View viewU = u(i3);
            int iE = d1.E(viewU);
            if (iE >= 0 && iE < i7 && h1(iE, j1Var, p1Var) == 0) {
                if (((e1) viewU.getLayoutParams()).f2138a.isRemoved()) {
                    if (view2 == null) {
                        view2 = viewU;
                    }
                } else {
                    if (this.f1985r.e(viewU) < iG && this.f1985r.b(viewU) >= iK) {
                        return viewU;
                    }
                    if (view == null) {
                        view = viewU;
                    }
                }
            }
            i3 += i8;
        }
        return view != null ? view : view2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e2, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View O(android.view.View r23, int r24, androidx.recyclerview.widget.j1 r25, androidx.recyclerview.widget.p1 r26) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.O(android.view.View, int, androidx.recyclerview.widget.j1, androidx.recyclerview.widget.p1):android.view.View");
    }

    @Override // androidx.recyclerview.widget.d1
    public final void S(j1 j1Var, p1 p1Var, View view, o0.h hVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof d0)) {
            R(view, hVar);
            return;
        }
        d0 d0Var = (d0) layoutParams;
        int iG1 = g1(d0Var.f2138a.getLayoutPosition(), j1Var, p1Var);
        if (this.f1983p == 0) {
            hVar.i(a5.e.a(d0Var.f2112e, d0Var.f, iG1, 1, false, false));
        } else {
            hVar.i(a5.e.a(iG1, 1, d0Var.f2112e, d0Var.f, false, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v35 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void S0(j1 j1Var, p1 p1Var, h0 h0Var, g0 g0Var) {
        int i3;
        int i6;
        int i7;
        int iD;
        int iB;
        int i8;
        int iW;
        int iW2;
        ?? r12;
        int i9;
        View viewB;
        int iJ = this.f1985r.j();
        boolean z4 = iJ != 1073741824;
        int i10 = v() > 0 ? this.G[this.F] : 0;
        if (z4) {
            l1();
        }
        boolean z6 = h0Var.f2168e == 1;
        int iH1 = this.F;
        if (!z6) {
            iH1 = h1(h0Var.f2167d, j1Var, p1Var) + i1(h0Var.f2167d, j1Var, p1Var);
        }
        int i11 = 0;
        while (i11 < this.F && (i9 = h0Var.f2167d) >= 0 && i9 < p1Var.b() && iH1 > 0) {
            int i12 = h0Var.f2167d;
            int iI1 = i1(i12, j1Var, p1Var);
            if (iI1 > this.F) {
                StringBuilder sb = new StringBuilder("Item at position ");
                sb.append(i12);
                sb.append(" requires ");
                sb.append(iI1);
                sb.append(" spans but GridLayoutManager has only ");
                throw new IllegalArgumentException(a3.n.l(sb, this.F, " spans."));
            }
            iH1 -= iI1;
            if (iH1 < 0 || (viewB = h0Var.b(j1Var)) == null) {
                break;
            }
            this.H[i11] = viewB;
            i11++;
        }
        if (i11 == 0) {
            g0Var.f2156b = true;
            return;
        }
        if (z6) {
            i7 = 1;
            i6 = i11;
            i3 = 0;
        } else {
            i3 = i11 - 1;
            i6 = -1;
            i7 = -1;
        }
        int i13 = 0;
        while (i3 != i6) {
            View view = this.H[i3];
            d0 d0Var = (d0) view.getLayoutParams();
            int iI2 = i1(d1.E(view), j1Var, p1Var);
            d0Var.f = iI2;
            d0Var.f2112e = i13;
            i13 += iI2;
            i3 += i7;
        }
        float f = 0.0f;
        int i14 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            View view2 = this.H[i15];
            if (h0Var.f2173k != null) {
                r12 = 0;
                r12 = 0;
                if (z6) {
                    b(view2, -1, true);
                } else {
                    b(view2, 0, true);
                }
            } else if (z6) {
                r12 = 0;
                b(view2, -1, false);
            } else {
                r12 = 0;
                b(view2, 0, false);
            }
            RecyclerView recyclerView = this.f2114b;
            Rect rect = this.L;
            if (recyclerView == null) {
                rect.set(r12, r12, r12, r12);
            } else {
                rect.set(recyclerView.K(view2));
            }
            j1(view2, iJ, r12);
            int iC = this.f1985r.c(view2);
            if (iC > i14) {
                i14 = iC;
            }
            float fD = (this.f1985r.d(view2) * 1.0f) / ((d0) view2.getLayoutParams()).f;
            if (fD > f) {
                f = fD;
            }
        }
        if (z4) {
            d1(Math.max(Math.round(f * this.F), i10));
            i14 = 0;
            for (int i16 = 0; i16 < i11; i16++) {
                View view3 = this.H[i16];
                j1(view3, 1073741824, true);
                int iC2 = this.f1985r.c(view3);
                if (iC2 > i14) {
                    i14 = iC2;
                }
            }
        }
        for (int i17 = 0; i17 < i11; i17++) {
            View view4 = this.H[i17];
            if (this.f1985r.c(view4) != i14) {
                d0 d0Var2 = (d0) view4.getLayoutParams();
                Rect rect2 = d0Var2.f2139b;
                int i18 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) d0Var2).topMargin + ((ViewGroup.MarginLayoutParams) d0Var2).bottomMargin;
                int i19 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) d0Var2).leftMargin + ((ViewGroup.MarginLayoutParams) d0Var2).rightMargin;
                int iF1 = f1(d0Var2.f2112e, d0Var2.f);
                if (this.f1983p == 1) {
                    iW2 = d1.w(iF1, 1073741824, i19, ((ViewGroup.MarginLayoutParams) d0Var2).width, false);
                    iW = View.MeasureSpec.makeMeasureSpec(i14 - i18, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14 - i19, 1073741824);
                    iW = d1.w(iF1, 1073741824, i18, ((ViewGroup.MarginLayoutParams) d0Var2).height, false);
                    iW2 = iMakeMeasureSpec;
                }
                if (u0(view4, iW2, iW, (e1) view4.getLayoutParams())) {
                    view4.measure(iW2, iW);
                }
            }
        }
        int iD2 = 0;
        g0Var.f2155a = i14;
        if (this.f1983p == 1) {
            if (h0Var.f == -1) {
                int i20 = h0Var.f2165b;
                i8 = i20 - i14;
                iD2 = i20;
            } else {
                i8 = h0Var.f2165b;
                iD2 = i8 + i14;
            }
            iB = 0;
            iD = 0;
        } else {
            if (h0Var.f == -1) {
                int i21 = h0Var.f2165b;
                iB = i21 - i14;
                iD = i21;
            } else {
                int i22 = h0Var.f2165b;
                iD = i22 + i14;
                iB = i22;
            }
            i8 = iD2;
        }
        for (int i23 = 0; i23 < i11; i23++) {
            View view5 = this.H[i23];
            d0 d0Var3 = (d0) view5.getLayoutParams();
            if (this.f1983p != 1) {
                int iD3 = D() + this.G[d0Var3.f2112e];
                i8 = iD3;
                iD2 = this.f1985r.d(view5) + iD3;
            } else if (R0()) {
                int iB2 = B() + this.G[this.F - d0Var3.f2112e];
                iD = iB2;
                iB = iB2 - this.f1985r.d(view5);
            } else {
                iB = B() + this.G[d0Var3.f2112e];
                iD = this.f1985r.d(view5) + iB;
            }
            d1.K(view5, iB, i8, iD, iD2);
            if (d0Var3.f2138a.isRemoved() || d0Var3.f2138a.isUpdated()) {
                g0Var.f2157c = true;
            }
            g0Var.f2158d = view5.hasFocusable() | g0Var.f2158d;
        }
        Arrays.fill(this.H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void T(int i3, int i6) {
        z1 z1Var = this.K;
        z1Var.e();
        ((SparseIntArray) z1Var.f2349b).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void T0(j1 j1Var, p1 p1Var, f0 f0Var, int i3) {
        l1();
        if (p1Var.b() > 0 && !p1Var.f2265g) {
            boolean z4 = i3 == 1;
            int iH1 = h1(f0Var.f2144b, j1Var, p1Var);
            if (z4) {
                while (iH1 > 0) {
                    int i6 = f0Var.f2144b;
                    if (i6 <= 0) {
                        break;
                    }
                    int i7 = i6 - 1;
                    f0Var.f2144b = i7;
                    iH1 = h1(i7, j1Var, p1Var);
                }
            } else {
                int iB = p1Var.b() - 1;
                int i8 = f0Var.f2144b;
                while (i8 < iB) {
                    int i9 = i8 + 1;
                    int iH2 = h1(i9, j1Var, p1Var);
                    if (iH2 <= iH1) {
                        break;
                    }
                    i8 = i9;
                    iH1 = iH2;
                }
                f0Var.f2144b = i8;
            }
        }
        e1();
    }

    @Override // androidx.recyclerview.widget.d1
    public final void U() {
        z1 z1Var = this.K;
        z1Var.e();
        ((SparseIntArray) z1Var.f2349b).clear();
    }

    @Override // androidx.recyclerview.widget.d1
    public final void V(int i3, int i6) {
        z1 z1Var = this.K;
        z1Var.e();
        ((SparseIntArray) z1Var.f2349b).clear();
    }

    @Override // androidx.recyclerview.widget.d1
    public final void W(int i3, int i6) {
        z1 z1Var = this.K;
        z1Var.e();
        ((SparseIntArray) z1Var.f2349b).clear();
    }

    @Override // androidx.recyclerview.widget.d1
    public final void X(int i3, int i6) {
        z1 z1Var = this.K;
        z1Var.e();
        ((SparseIntArray) z1Var.f2349b).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final void Y(j1 j1Var, p1 p1Var) {
        boolean z4 = p1Var.f2265g;
        SparseIntArray sparseIntArray = this.J;
        SparseIntArray sparseIntArray2 = this.I;
        if (z4) {
            int iV = v();
            for (int i3 = 0; i3 < iV; i3++) {
                d0 d0Var = (d0) u(i3).getLayoutParams();
                int layoutPosition = d0Var.f2138a.getLayoutPosition();
                sparseIntArray2.put(layoutPosition, d0Var.f);
                sparseIntArray.put(layoutPosition, d0Var.f2112e);
            }
        }
        super.Y(j1Var, p1Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final void Z(p1 p1Var) {
        super.Z(p1Var);
        this.E = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Z0(boolean z4) {
        if (z4) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.Z0(false);
    }

    public final void d1(int i3) {
        int i6;
        int[] iArr = this.G;
        int i7 = this.F;
        if (iArr == null || iArr.length != i7 + 1 || iArr[iArr.length - 1] != i3) {
            iArr = new int[i7 + 1];
        }
        int i8 = 0;
        iArr[0] = 0;
        int i9 = i3 / i7;
        int i10 = i3 % i7;
        int i11 = 0;
        for (int i12 = 1; i12 <= i7; i12++) {
            i8 += i10;
            if (i8 <= 0 || i7 - i8 >= i10) {
                i6 = i9;
            } else {
                i6 = i9 + 1;
                i8 -= i7;
            }
            i11 += i6;
            iArr[i12] = i11;
        }
        this.G = iArr;
    }

    public final void e1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean f(e1 e1Var) {
        return e1Var instanceof d0;
    }

    public final int f1(int i3, int i6) {
        if (this.f1983p != 1 || !R0()) {
            int[] iArr = this.G;
            return iArr[i6 + i3] - iArr[i3];
        }
        int[] iArr2 = this.G;
        int i7 = this.F;
        return iArr2[i7 - i3] - iArr2[(i7 - i3) - i6];
    }

    public final int g1(int i3, j1 j1Var, p1 p1Var) {
        boolean z4 = p1Var.f2265g;
        z1 z1Var = this.K;
        if (!z4) {
            int i6 = this.F;
            z1Var.getClass();
            return z1.d(i3, i6);
        }
        int iB = j1Var.b(i3);
        if (iB != -1) {
            int i7 = this.F;
            z1Var.getClass();
            return z1.d(iB, i7);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i3);
        return 0;
    }

    public final int h1(int i3, j1 j1Var, p1 p1Var) {
        boolean z4 = p1Var.f2265g;
        z1 z1Var = this.K;
        if (!z4) {
            int i6 = this.F;
            z1Var.getClass();
            return i3 % i6;
        }
        int i7 = this.J.get(i3, -1);
        if (i7 != -1) {
            return i7;
        }
        int iB = j1Var.b(i3);
        if (iB != -1) {
            int i8 = this.F;
            z1Var.getClass();
            return iB % i8;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i3);
        return 0;
    }

    public final int i1(int i3, j1 j1Var, p1 p1Var) {
        boolean z4 = p1Var.f2265g;
        z1 z1Var = this.K;
        if (!z4) {
            z1Var.getClass();
            return 1;
        }
        int i6 = this.I.get(i3, -1);
        if (i6 != -1) {
            return i6;
        }
        if (j1Var.b(i3) != -1) {
            z1Var.getClass();
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i3);
        return 1;
    }

    public final void j1(View view, int i3, boolean z4) {
        int iW;
        int iW2;
        d0 d0Var = (d0) view.getLayoutParams();
        Rect rect = d0Var.f2139b;
        int i6 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) d0Var).topMargin + ((ViewGroup.MarginLayoutParams) d0Var).bottomMargin;
        int i7 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) d0Var).leftMargin + ((ViewGroup.MarginLayoutParams) d0Var).rightMargin;
        int iF1 = f1(d0Var.f2112e, d0Var.f);
        if (this.f1983p == 1) {
            iW2 = d1.w(iF1, i3, i7, ((ViewGroup.MarginLayoutParams) d0Var).width, false);
            iW = d1.w(this.f1985r.l(), this.m, i6, ((ViewGroup.MarginLayoutParams) d0Var).height, true);
        } else {
            int iW3 = d1.w(iF1, i3, i6, ((ViewGroup.MarginLayoutParams) d0Var).height, false);
            int iW4 = d1.w(this.f1985r.l(), this.f2123l, i7, ((ViewGroup.MarginLayoutParams) d0Var).width, true);
            iW = iW3;
            iW2 = iW4;
        }
        e1 e1Var = (e1) view.getLayoutParams();
        if (z4 ? u0(view, iW2, iW, e1Var) : s0(view, iW2, iW, e1Var)) {
            view.measure(iW2, iW);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int k(p1 p1Var) {
        return B0(p1Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int k0(int i3, j1 j1Var, p1 p1Var) {
        l1();
        e1();
        return super.k0(i3, j1Var, p1Var);
    }

    public final void k1(int i3) {
        if (i3 == this.F) {
            return;
        }
        this.E = true;
        if (i3 < 1) {
            throw new IllegalArgumentException(a3.n.e(i3, "Span count should be at least 1. Provided "));
        }
        this.F = i3;
        this.K.e();
        j0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int l(p1 p1Var) {
        return C0(p1Var);
    }

    public final void l1() {
        int iA;
        int iD;
        if (this.f1983p == 1) {
            iA = this.f2124n - C();
            iD = B();
        } else {
            iA = this.f2125o - A();
            iD = D();
        }
        d1(iA - iD);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int m0(int i3, j1 j1Var, p1 p1Var) {
        l1();
        e1();
        return super.m0(i3, j1Var, p1Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int n(p1 p1Var) {
        return B0(p1Var);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final int o(p1 p1Var) {
        return C0(p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void p0(Rect rect, int i3, int i6) {
        int iG;
        int iG2;
        if (this.G == null) {
            super.p0(rect, i3, i6);
        }
        int iC = C() + B();
        int iA = A() + D();
        if (this.f1983p == 1) {
            int iHeight = rect.height() + iA;
            RecyclerView recyclerView = this.f2114b;
            WeakHashMap weakHashMap = n0.a1.f9068a;
            iG2 = d1.g(i6, iHeight, n0.i0.d(recyclerView));
            int[] iArr = this.G;
            iG = d1.g(i3, iArr[iArr.length - 1] + iC, n0.i0.e(this.f2114b));
        } else {
            int iWidth = rect.width() + iC;
            RecyclerView recyclerView2 = this.f2114b;
            WeakHashMap weakHashMap2 = n0.a1.f9068a;
            iG = d1.g(i3, iWidth, n0.i0.e(recyclerView2));
            int[] iArr2 = this.G;
            iG2 = d1.g(i6, iArr2[iArr2.length - 1] + iA, n0.i0.d(this.f2114b));
        }
        this.f2114b.setMeasuredDimension(iG, iG2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final e1 r() {
        return this.f1983p == 0 ? new d0(-2, -1) : new d0(-1, -2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 s(Context context, AttributeSet attributeSet) {
        d0 d0Var = new d0(context, attributeSet);
        d0Var.f2112e = -1;
        d0Var.f = 0;
        return d0Var;
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            d0 d0Var = new d0((ViewGroup.MarginLayoutParams) layoutParams);
            d0Var.f2112e = -1;
            d0Var.f = 0;
            return d0Var;
        }
        d0 d0Var2 = new d0(layoutParams);
        d0Var2.f2112e = -1;
        d0Var2.f = 0;
        return d0Var2;
    }

    @Override // androidx.recyclerview.widget.d1
    public final int x(j1 j1Var, p1 p1Var) {
        if (this.f1983p == 1) {
            return this.F;
        }
        if (p1Var.b() < 1) {
            return 0;
        }
        return g1(p1Var.b() - 1, j1Var, p1Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.d1
    public final boolean x0() {
        return this.f1993z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void z0(p1 p1Var, h0 h0Var, a0 a0Var) {
        int i3;
        int i6 = this.F;
        for (int i7 = 0; i7 < this.F && (i3 = h0Var.f2167d) >= 0 && i3 < p1Var.b() && i6 > 0; i7++) {
            a0Var.a(h0Var.f2167d, Math.max(0, h0Var.f2169g));
            this.K.getClass();
            i6--;
            h0Var.f2167d += h0Var.f2168e;
        }
    }

    public GridLayoutManager(int i3) {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new z1(2);
        this.L = new Rect();
        k1(i3);
    }

    public GridLayoutManager() {
        super(1);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new z1(2);
        this.L = new Rect();
        k1(2);
    }
}
