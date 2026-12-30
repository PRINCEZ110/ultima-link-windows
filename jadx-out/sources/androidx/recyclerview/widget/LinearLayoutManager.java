package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.jieli.bluetooth.bean.charging_case.ChargingCaseInfo;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends d1 implements o1 {
    public final f0 A;
    public final g0 B;
    public final int C;
    public final int[] D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1983p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public h0 f1984q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.emoji2.text.g f1985r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1986s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f1987t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1988u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1989v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1990w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1991x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1992y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public SavedState f1993z;

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new i0();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1996c;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f1994a);
            parcel.writeInt(this.f1995b);
            parcel.writeInt(this.f1996c ? 1 : 0);
        }
    }

    public LinearLayoutManager(int i3) {
        this.f1983p = 1;
        this.f1987t = false;
        this.f1988u = false;
        this.f1989v = false;
        this.f1990w = true;
        this.f1991x = -1;
        this.f1992y = Integer.MIN_VALUE;
        this.f1993z = null;
        this.A = new f0();
        this.B = new g0();
        this.C = 2;
        this.D = new int[2];
        Y0(i3);
        c(null);
        if (this.f1987t) {
            this.f1987t = false;
            j0();
        }
    }

    public final int A0(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        E0();
        androidx.emoji2.text.g gVar = this.f1985r;
        boolean z4 = !this.f1990w;
        return d.a(p1Var, gVar, H0(z4), G0(z4), this, this.f1990w);
    }

    public final int B0(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        E0();
        androidx.emoji2.text.g gVar = this.f1985r;
        boolean z4 = !this.f1990w;
        return d.b(p1Var, gVar, H0(z4), G0(z4), this, this.f1990w, this.f1988u);
    }

    public final int C0(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        E0();
        androidx.emoji2.text.g gVar = this.f1985r;
        boolean z4 = !this.f1990w;
        return d.c(p1Var, gVar, H0(z4), G0(z4), this, this.f1990w);
    }

    public final int D0(int i3) {
        if (i3 == 1) {
            return (this.f1983p != 1 && R0()) ? 1 : -1;
        }
        if (i3 == 2) {
            return (this.f1983p != 1 && R0()) ? -1 : 1;
        }
        if (i3 == 17) {
            return this.f1983p == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i3 == 33) {
            return this.f1983p == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i3 != 66) {
            return (i3 == 130 && this.f1983p == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f1983p == 0 ? 1 : Integer.MIN_VALUE;
    }

    public final void E0() {
        if (this.f1984q == null) {
            h0 h0Var = new h0();
            h0Var.f2164a = true;
            h0Var.f2170h = 0;
            h0Var.f2171i = 0;
            h0Var.f2173k = null;
            this.f1984q = h0Var;
        }
    }

    public final int F0(j1 j1Var, h0 h0Var, p1 p1Var, boolean z4) {
        int i3;
        int i6 = h0Var.f2166c;
        int i7 = h0Var.f2169g;
        if (i7 != Integer.MIN_VALUE) {
            if (i6 < 0) {
                h0Var.f2169g = i7 + i6;
            }
            U0(j1Var, h0Var);
        }
        int i8 = h0Var.f2166c + h0Var.f2170h;
        while (true) {
            if ((!h0Var.f2174l && i8 <= 0) || (i3 = h0Var.f2167d) < 0 || i3 >= p1Var.b()) {
                break;
            }
            g0 g0Var = this.B;
            g0Var.f2155a = 0;
            g0Var.f2156b = false;
            g0Var.f2157c = false;
            g0Var.f2158d = false;
            S0(j1Var, p1Var, h0Var, g0Var);
            if (!g0Var.f2156b) {
                int i9 = h0Var.f2165b;
                int i10 = g0Var.f2155a;
                h0Var.f2165b = (h0Var.f * i10) + i9;
                if (!g0Var.f2157c || h0Var.f2173k != null || !p1Var.f2265g) {
                    h0Var.f2166c -= i10;
                    i8 -= i10;
                }
                int i11 = h0Var.f2169g;
                if (i11 != Integer.MIN_VALUE) {
                    int i12 = i11 + i10;
                    h0Var.f2169g = i12;
                    int i13 = h0Var.f2166c;
                    if (i13 < 0) {
                        h0Var.f2169g = i12 + i13;
                    }
                    U0(j1Var, h0Var);
                }
                if (z4 && g0Var.f2158d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i6 - h0Var.f2166c;
    }

    public final View G0(boolean z4) {
        return this.f1988u ? L0(0, v(), z4) : L0(v() - 1, -1, z4);
    }

    public final View H0(boolean z4) {
        return this.f1988u ? L0(v() - 1, -1, z4) : L0(0, v(), z4);
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean I() {
        return true;
    }

    public final int I0() {
        View viewL0 = L0(0, v(), false);
        if (viewL0 == null) {
            return -1;
        }
        return d1.E(viewL0);
    }

    public final int J0() {
        View viewL0 = L0(v() - 1, -1, false);
        if (viewL0 == null) {
            return -1;
        }
        return d1.E(viewL0);
    }

    public final View K0(int i3, int i6) {
        int i7;
        int i8;
        E0();
        if (i6 <= i3 && i6 >= i3) {
            return u(i3);
        }
        if (this.f1985r.e(u(i3)) < this.f1985r.k()) {
            i7 = 16644;
            i8 = ErrorCode.SUB_ERR_OFFSET_OVER;
        } else {
            i7 = 4161;
            i8 = 4097;
        }
        return this.f1983p == 0 ? this.f2115c.c(i3, i6, i7, i8) : this.f2116d.c(i3, i6, i7, i8);
    }

    public final View L0(int i3, int i6, boolean z4) {
        E0();
        int i7 = z4 ? 24579 : 320;
        return this.f1983p == 0 ? this.f2115c.c(i3, i6, i7, ChargingCaseInfo.SCREEN_WIDTH) : this.f2116d.c(i3, i6, i7, ChargingCaseInfo.SCREEN_WIDTH);
    }

    public View M0(j1 j1Var, p1 p1Var, int i3, int i6, int i7) {
        E0();
        int iK = this.f1985r.k();
        int iG = this.f1985r.g();
        int i8 = i6 > i3 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i3 != i6) {
            View viewU = u(i3);
            int iE = d1.E(viewU);
            if (iE >= 0 && iE < i7) {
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

    public final int N0(int i3, j1 j1Var, p1 p1Var, boolean z4) {
        int iG;
        int iG2 = this.f1985r.g() - i3;
        if (iG2 <= 0) {
            return 0;
        }
        int i6 = -X0(-iG2, j1Var, p1Var);
        int i7 = i3 + i6;
        if (!z4 || (iG = this.f1985r.g() - i7) <= 0) {
            return i6;
        }
        this.f1985r.o(iG);
        return iG + i6;
    }

    @Override // androidx.recyclerview.widget.d1
    public View O(View view, int i3, j1 j1Var, p1 p1Var) {
        int iD0;
        View viewK0;
        W0();
        if (v() != 0 && (iD0 = D0(i3)) != Integer.MIN_VALUE) {
            E0();
            a1(iD0, (int) (this.f1985r.l() * 0.33333334f), false, p1Var);
            h0 h0Var = this.f1984q;
            h0Var.f2169g = Integer.MIN_VALUE;
            h0Var.f2164a = false;
            F0(j1Var, h0Var, p1Var, true);
            if (iD0 == -1) {
                viewK0 = this.f1988u ? K0(v() - 1, -1) : K0(0, v());
            } else {
                viewK0 = this.f1988u ? K0(0, v()) : K0(v() - 1, -1);
            }
            View viewQ0 = iD0 == -1 ? Q0() : P0();
            if (!viewQ0.hasFocusable()) {
                return viewK0;
            }
            if (viewK0 != null) {
                return viewQ0;
            }
        }
        return null;
    }

    public final int O0(int i3, j1 j1Var, p1 p1Var, boolean z4) {
        int iK;
        int iK2 = i3 - this.f1985r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i6 = -X0(iK2, j1Var, p1Var);
        int i7 = i3 + i6;
        if (!z4 || (iK = i7 - this.f1985r.k()) <= 0) {
            return i6;
        }
        this.f1985r.o(-iK);
        return i6 - iK;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void P(AccessibilityEvent accessibilityEvent) {
        super.P(accessibilityEvent);
        if (v() > 0) {
            accessibilityEvent.setFromIndex(I0());
            accessibilityEvent.setToIndex(J0());
        }
    }

    public final View P0() {
        return u(this.f1988u ? 0 : v() - 1);
    }

    public final View Q0() {
        return u(this.f1988u ? v() - 1 : 0);
    }

    public final boolean R0() {
        return z() == 1;
    }

    public void S0(j1 j1Var, p1 p1Var, h0 h0Var, g0 g0Var) {
        int iB;
        int i3;
        int i6;
        int iD;
        View viewB = h0Var.b(j1Var);
        if (viewB == null) {
            g0Var.f2156b = true;
            return;
        }
        e1 e1Var = (e1) viewB.getLayoutParams();
        if (h0Var.f2173k == null) {
            if (this.f1988u == (h0Var.f == -1)) {
                b(viewB, -1, false);
            } else {
                b(viewB, 0, false);
            }
        } else {
            if (this.f1988u == (h0Var.f == -1)) {
                b(viewB, -1, true);
            } else {
                b(viewB, 0, true);
            }
        }
        e1 e1Var2 = (e1) viewB.getLayoutParams();
        Rect rectK = this.f2114b.K(viewB);
        int i7 = rectK.left + rectK.right;
        int i8 = rectK.top + rectK.bottom;
        int iW = d1.w(this.f2124n, this.f2123l, C() + B() + ((ViewGroup.MarginLayoutParams) e1Var2).leftMargin + ((ViewGroup.MarginLayoutParams) e1Var2).rightMargin + i7, ((ViewGroup.MarginLayoutParams) e1Var2).width, d());
        int iW2 = d1.w(this.f2125o, this.m, A() + D() + ((ViewGroup.MarginLayoutParams) e1Var2).topMargin + ((ViewGroup.MarginLayoutParams) e1Var2).bottomMargin + i8, ((ViewGroup.MarginLayoutParams) e1Var2).height, e());
        if (s0(viewB, iW, iW2, e1Var2)) {
            viewB.measure(iW, iW2);
        }
        g0Var.f2155a = this.f1985r.c(viewB);
        if (this.f1983p == 1) {
            if (R0()) {
                iD = this.f2124n - C();
                iB = iD - this.f1985r.d(viewB);
            } else {
                iB = B();
                iD = this.f1985r.d(viewB) + iB;
            }
            if (h0Var.f == -1) {
                i3 = h0Var.f2165b;
                i6 = i3 - g0Var.f2155a;
            } else {
                i6 = h0Var.f2165b;
                i3 = g0Var.f2155a + i6;
            }
        } else {
            int iD2 = D();
            int iD3 = this.f1985r.d(viewB) + iD2;
            if (h0Var.f == -1) {
                int i9 = h0Var.f2165b;
                int i10 = i9 - g0Var.f2155a;
                iD = i9;
                i3 = iD3;
                iB = i10;
                i6 = iD2;
            } else {
                int i11 = h0Var.f2165b;
                int i12 = g0Var.f2155a + i11;
                iB = i11;
                i3 = iD3;
                i6 = iD2;
                iD = i12;
            }
        }
        d1.K(viewB, iB, i6, iD, i3);
        if (e1Var.f2138a.isRemoved() || e1Var.f2138a.isUpdated()) {
            g0Var.f2157c = true;
        }
        g0Var.f2158d = viewB.hasFocusable();
    }

    public void T0(j1 j1Var, p1 p1Var, f0 f0Var, int i3) {
    }

    public final void U0(j1 j1Var, h0 h0Var) {
        if (!h0Var.f2164a || h0Var.f2174l) {
            return;
        }
        int i3 = h0Var.f2169g;
        int i6 = h0Var.f2171i;
        if (h0Var.f == -1) {
            int iV = v();
            if (i3 < 0) {
                return;
            }
            int iF = (this.f1985r.f() - i3) + i6;
            if (this.f1988u) {
                for (int i7 = 0; i7 < iV; i7++) {
                    View viewU = u(i7);
                    if (this.f1985r.e(viewU) < iF || this.f1985r.n(viewU) < iF) {
                        V0(j1Var, 0, i7);
                        return;
                    }
                }
                return;
            }
            int i8 = iV - 1;
            for (int i9 = i8; i9 >= 0; i9--) {
                View viewU2 = u(i9);
                if (this.f1985r.e(viewU2) < iF || this.f1985r.n(viewU2) < iF) {
                    V0(j1Var, i8, i9);
                    return;
                }
            }
            return;
        }
        if (i3 < 0) {
            return;
        }
        int i10 = i3 - i6;
        int iV2 = v();
        if (!this.f1988u) {
            for (int i11 = 0; i11 < iV2; i11++) {
                View viewU3 = u(i11);
                if (this.f1985r.b(viewU3) > i10 || this.f1985r.m(viewU3) > i10) {
                    V0(j1Var, 0, i11);
                    return;
                }
            }
            return;
        }
        int i12 = iV2 - 1;
        for (int i13 = i12; i13 >= 0; i13--) {
            View viewU4 = u(i13);
            if (this.f1985r.b(viewU4) > i10 || this.f1985r.m(viewU4) > i10) {
                V0(j1Var, i12, i13);
                return;
            }
        }
    }

    public final void V0(j1 j1Var, int i3, int i6) {
        if (i3 == i6) {
            return;
        }
        if (i6 <= i3) {
            while (i3 > i6) {
                View viewU = u(i3);
                h0(i3);
                j1Var.f(viewU);
                i3--;
            }
            return;
        }
        for (int i7 = i6 - 1; i7 >= i3; i7--) {
            View viewU2 = u(i7);
            h0(i7);
            j1Var.f(viewU2);
        }
    }

    public final void W0() {
        if (this.f1983p == 1 || !R0()) {
            this.f1988u = this.f1987t;
        } else {
            this.f1988u = !this.f1987t;
        }
    }

    public final int X0(int i3, j1 j1Var, p1 p1Var) {
        if (v() != 0 && i3 != 0) {
            E0();
            this.f1984q.f2164a = true;
            int i6 = i3 > 0 ? 1 : -1;
            int iAbs = Math.abs(i3);
            a1(i6, iAbs, true, p1Var);
            h0 h0Var = this.f1984q;
            int iF0 = F0(j1Var, h0Var, p1Var, false) + h0Var.f2169g;
            if (iF0 >= 0) {
                if (iAbs > iF0) {
                    i3 = i6 * iF0;
                }
                this.f1985r.o(-i3);
                this.f1984q.f2172j = i3;
                return i3;
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:124:0x0216  */
    /* JADX WARN: Code duplicated, block: B:126:0x021a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0230  */
    /* JADX WARN: Code duplicated, block: B:129:0x0245  */
    /* JADX WARN: Code duplicated, block: B:139:0x0276  */
    /* JADX WARN: Code duplicated, block: B:140:0x027d  */
    /* JADX WARN: Code duplicated, block: B:144:0x028d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0293  */
    /* JADX WARN: Code duplicated, block: B:97:0x0192  */
    /* JADX WARN: Code duplicated, block: B:98:0x0196  */
    @Override // androidx.recyclerview.widget.d1
    public void Y(j1 j1Var, p1 p1Var) {
        View focusedChild;
        RecyclerView recyclerView;
        View focusedChild2;
        j1 j1Var2;
        View viewM0;
        int iK;
        e1 e1Var;
        int iB;
        int i3;
        int iE;
        int i6;
        int i7;
        List list;
        int i8;
        int i9;
        int iN0;
        int i10;
        View viewQ;
        int iE2;
        int iG;
        int i11;
        LinearLayoutManager linearLayoutManager = this;
        p1 p1Var2 = p1Var;
        int i12 = -1;
        if (!(linearLayoutManager.f1993z == null && linearLayoutManager.f1991x == -1) && p1Var2.b() == 0) {
            e0(j1Var);
            return;
        }
        SavedState savedState = linearLayoutManager.f1993z;
        if (savedState != null && (i11 = savedState.f1994a) >= 0) {
            linearLayoutManager.f1991x = i11;
        }
        linearLayoutManager.E0();
        linearLayoutManager.f1984q.f2164a = false;
        linearLayoutManager.W0();
        RecyclerView recyclerView2 = linearLayoutManager.f2114b;
        if (recyclerView2 == null || (focusedChild = recyclerView2.getFocusedChild()) == null || ((ArrayList) linearLayoutManager.f2113a.f424d).contains(focusedChild)) {
            focusedChild = null;
        }
        f0 f0Var = linearLayoutManager.A;
        if (f0Var.f2147e && linearLayoutManager.f1991x == -1 && linearLayoutManager.f1993z == null) {
            if (focusedChild != null && (linearLayoutManager.f1985r.e(focusedChild) >= linearLayoutManager.f1985r.g() || linearLayoutManager.f1985r.b(focusedChild) <= linearLayoutManager.f1985r.k())) {
                f0Var.c(focusedChild, d1.E(focusedChild));
            }
            j1Var2 = j1Var;
        } else {
            f0Var.d();
            f0Var.f2146d = linearLayoutManager.f1988u ^ linearLayoutManager.f1989v;
            if (!p1Var2.f2265g && (i3 = linearLayoutManager.f1991x) != -1) {
                if (i3 < 0 || i3 >= p1Var2.b()) {
                    linearLayoutManager.f1991x = -1;
                    linearLayoutManager.f1992y = Integer.MIN_VALUE;
                    if (linearLayoutManager.v() != 0) {
                        recyclerView = linearLayoutManager.f2114b;
                        if (recyclerView != null) {
                            focusedChild2 = null;
                        } else {
                            focusedChild2 = null;
                        }
                        if (focusedChild2 != null) {
                            e1Var = (e1) focusedChild2.getLayoutParams();
                            if (e1Var.f2138a.isRemoved()) {
                            }
                        }
                        if (linearLayoutManager.f1986s != linearLayoutManager.f1989v) {
                            j1Var2 = j1Var;
                        } else {
                            if (f0Var.f2146d) {
                                if (linearLayoutManager.f1988u) {
                                    viewM0 = linearLayoutManager.M0(j1Var, p1Var2, 0, linearLayoutManager.v(), p1Var2.b());
                                    linearLayoutManager = this;
                                } else {
                                    linearLayoutManager = this;
                                    viewM0 = linearLayoutManager.M0(j1Var, p1Var, v() - 1, -1, p1Var.b());
                                }
                                j1Var2 = j1Var;
                                p1Var2 = p1Var;
                            } else if (linearLayoutManager.f1988u) {
                                j1Var2 = j1Var;
                                p1Var2 = p1Var;
                                viewM0 = linearLayoutManager.M0(j1Var2, p1Var2, linearLayoutManager.v() - 1, -1, p1Var.b());
                                linearLayoutManager = this;
                            } else {
                                linearLayoutManager = this;
                                j1Var2 = j1Var;
                                p1Var2 = p1Var;
                                viewM0 = linearLayoutManager.M0(j1Var2, p1Var2, 0, v(), p1Var.b());
                            }
                            if (viewM0 != null) {
                                f0Var.b(viewM0, d1.E(viewM0));
                                if (!p1Var2.f2265g) {
                                    if (f0Var.f2146d) {
                                        iK = linearLayoutManager.f1985r.g();
                                    } else {
                                        iK = linearLayoutManager.f1985r.k();
                                    }
                                    f0Var.f2145c = iK;
                                }
                            }
                        }
                        f0Var.a();
                        if (linearLayoutManager.f1989v) {
                            iB = p1Var2.b() - 1;
                        } else {
                            iB = 0;
                        }
                        f0Var.f2144b = iB;
                    } else {
                        j1Var2 = j1Var;
                        f0Var.a();
                        if (linearLayoutManager.f1989v) {
                            iB = p1Var2.b() - 1;
                        } else {
                            iB = 0;
                        }
                        f0Var.f2144b = iB;
                    }
                } else {
                    int i13 = linearLayoutManager.f1991x;
                    f0Var.f2144b = i13;
                    SavedState savedState2 = linearLayoutManager.f1993z;
                    if (savedState2 != null && savedState2.f1994a >= 0) {
                        boolean z4 = savedState2.f1996c;
                        f0Var.f2146d = z4;
                        if (z4) {
                            f0Var.f2145c = linearLayoutManager.f1985r.g() - linearLayoutManager.f1993z.f1995b;
                        } else {
                            f0Var.f2145c = linearLayoutManager.f1985r.k() + linearLayoutManager.f1993z.f1995b;
                        }
                    } else if (linearLayoutManager.f1992y == Integer.MIN_VALUE) {
                        View viewQ2 = linearLayoutManager.q(i13);
                        if (viewQ2 == null) {
                            if (linearLayoutManager.v() > 0) {
                                f0Var.f2146d = (linearLayoutManager.f1991x < d1.E(linearLayoutManager.u(0))) == linearLayoutManager.f1988u;
                            }
                            f0Var.a();
                        } else if (linearLayoutManager.f1985r.c(viewQ2) > linearLayoutManager.f1985r.l()) {
                            f0Var.a();
                        } else if (linearLayoutManager.f1985r.e(viewQ2) - linearLayoutManager.f1985r.k() < 0) {
                            f0Var.f2145c = linearLayoutManager.f1985r.k();
                            f0Var.f2146d = false;
                        } else if (linearLayoutManager.f1985r.g() - linearLayoutManager.f1985r.b(viewQ2) < 0) {
                            f0Var.f2145c = linearLayoutManager.f1985r.g();
                            f0Var.f2146d = true;
                        } else {
                            if (f0Var.f2146d) {
                                int iB2 = linearLayoutManager.f1985r.b(viewQ2);
                                androidx.emoji2.text.g gVar = linearLayoutManager.f1985r;
                                iE = (Integer.MIN_VALUE == gVar.f1585a ? 0 : gVar.l() - gVar.f1585a) + iB2;
                            } else {
                                iE = linearLayoutManager.f1985r.e(viewQ2);
                            }
                            f0Var.f2145c = iE;
                        }
                    } else {
                        boolean z6 = linearLayoutManager.f1988u;
                        f0Var.f2146d = z6;
                        if (z6) {
                            f0Var.f2145c = linearLayoutManager.f1985r.g() - linearLayoutManager.f1992y;
                        } else {
                            f0Var.f2145c = linearLayoutManager.f1985r.k() + linearLayoutManager.f1992y;
                        }
                    }
                }
                j1Var2 = j1Var;
            } else if (linearLayoutManager.v() != 0) {
                recyclerView = linearLayoutManager.f2114b;
                if (recyclerView != null || (focusedChild2 = recyclerView.getFocusedChild()) == null || ((ArrayList) linearLayoutManager.f2113a.f424d).contains(focusedChild2)) {
                    focusedChild2 = null;
                }
                if (focusedChild2 != null) {
                    e1Var = (e1) focusedChild2.getLayoutParams();
                    if (e1Var.f2138a.isRemoved() && e1Var.f2138a.getLayoutPosition() >= 0 && e1Var.f2138a.getLayoutPosition() < p1Var2.b()) {
                        f0Var.c(focusedChild2, d1.E(focusedChild2));
                        j1Var2 = j1Var;
                    }
                }
                if (linearLayoutManager.f1986s != linearLayoutManager.f1989v) {
                    j1Var2 = j1Var;
                } else {
                    if (f0Var.f2146d) {
                        if (linearLayoutManager.f1988u) {
                            viewM0 = linearLayoutManager.M0(j1Var, p1Var2, 0, linearLayoutManager.v(), p1Var2.b());
                            linearLayoutManager = this;
                        } else {
                            linearLayoutManager = this;
                            viewM0 = linearLayoutManager.M0(j1Var, p1Var, v() - 1, -1, p1Var.b());
                        }
                        j1Var2 = j1Var;
                        p1Var2 = p1Var;
                    } else if (linearLayoutManager.f1988u) {
                        j1Var2 = j1Var;
                        p1Var2 = p1Var;
                        viewM0 = linearLayoutManager.M0(j1Var2, p1Var2, linearLayoutManager.v() - 1, -1, p1Var.b());
                        linearLayoutManager = this;
                    } else {
                        linearLayoutManager = this;
                        j1Var2 = j1Var;
                        p1Var2 = p1Var;
                        viewM0 = linearLayoutManager.M0(j1Var2, p1Var2, 0, v(), p1Var.b());
                    }
                    if (viewM0 != null) {
                        f0Var.b(viewM0, d1.E(viewM0));
                        if (!p1Var2.f2265g && linearLayoutManager.x0() && (linearLayoutManager.f1985r.e(viewM0) >= linearLayoutManager.f1985r.g() || linearLayoutManager.f1985r.b(viewM0) < linearLayoutManager.f1985r.k())) {
                            if (f0Var.f2146d) {
                                iK = linearLayoutManager.f1985r.g();
                            } else {
                                iK = linearLayoutManager.f1985r.k();
                            }
                            f0Var.f2145c = iK;
                        }
                    }
                }
                f0Var.a();
                if (linearLayoutManager.f1989v) {
                    iB = p1Var2.b() - 1;
                } else {
                    iB = 0;
                }
                f0Var.f2144b = iB;
            } else {
                j1Var2 = j1Var;
                f0Var.a();
                if (linearLayoutManager.f1989v) {
                    iB = p1Var2.b() - 1;
                } else {
                    iB = 0;
                }
                f0Var.f2144b = iB;
            }
            f0Var.f2147e = true;
        }
        h0 h0Var = linearLayoutManager.f1984q;
        h0Var.f = h0Var.f2172j >= 0 ? 1 : -1;
        int[] iArr = linearLayoutManager.D;
        iArr[0] = 0;
        iArr[1] = 0;
        linearLayoutManager.y0(p1Var2, iArr);
        int iK2 = linearLayoutManager.f1985r.k() + Math.max(0, iArr[0]);
        int iH = linearLayoutManager.f1985r.h() + Math.max(0, iArr[1]);
        if (p1Var2.f2265g && (i10 = linearLayoutManager.f1991x) != -1 && linearLayoutManager.f1992y != Integer.MIN_VALUE && (viewQ = linearLayoutManager.q(i10)) != null) {
            if (linearLayoutManager.f1988u) {
                iG = linearLayoutManager.f1985r.g() - linearLayoutManager.f1985r.b(viewQ);
                iE2 = linearLayoutManager.f1992y;
            } else {
                iE2 = linearLayoutManager.f1985r.e(viewQ) - linearLayoutManager.f1985r.k();
                iG = linearLayoutManager.f1992y;
            }
            int i14 = iG - iE2;
            if (i14 > 0) {
                iK2 += i14;
            } else {
                iH -= i14;
            }
        }
        if (!f0Var.f2146d ? !linearLayoutManager.f1988u : linearLayoutManager.f1988u) {
            i12 = 1;
        }
        linearLayoutManager.T0(j1Var2, p1Var2, f0Var, i12);
        p(j1Var);
        linearLayoutManager.f1984q.f2174l = linearLayoutManager.f1985r.i() == 0 && linearLayoutManager.f1985r.f() == 0;
        linearLayoutManager.f1984q.getClass();
        linearLayoutManager.f1984q.f2171i = 0;
        if (f0Var.f2146d) {
            linearLayoutManager.c1(f0Var.f2144b, f0Var.f2145c);
            h0 h0Var2 = linearLayoutManager.f1984q;
            h0Var2.f2170h = iK2;
            linearLayoutManager.F0(j1Var2, h0Var2, p1Var2, false);
            h0 h0Var3 = linearLayoutManager.f1984q;
            i7 = h0Var3.f2165b;
            int i15 = h0Var3.f2167d;
            int i16 = h0Var3.f2166c;
            if (i16 > 0) {
                iH += i16;
            }
            linearLayoutManager.b1(f0Var.f2144b, f0Var.f2145c);
            h0 h0Var4 = linearLayoutManager.f1984q;
            h0Var4.f2170h = iH;
            h0Var4.f2167d += h0Var4.f2168e;
            linearLayoutManager.F0(j1Var2, h0Var4, p1Var2, false);
            h0 h0Var5 = linearLayoutManager.f1984q;
            i6 = h0Var5.f2165b;
            int i17 = h0Var5.f2166c;
            if (i17 > 0) {
                linearLayoutManager.c1(i15, i7);
                h0 h0Var6 = linearLayoutManager.f1984q;
                h0Var6.f2170h = i17;
                linearLayoutManager.F0(j1Var2, h0Var6, p1Var2, false);
                i7 = linearLayoutManager.f1984q.f2165b;
            }
        } else {
            linearLayoutManager.b1(f0Var.f2144b, f0Var.f2145c);
            h0 h0Var7 = linearLayoutManager.f1984q;
            h0Var7.f2170h = iH;
            linearLayoutManager.F0(j1Var2, h0Var7, p1Var2, false);
            h0 h0Var8 = linearLayoutManager.f1984q;
            i6 = h0Var8.f2165b;
            int i18 = h0Var8.f2167d;
            int i19 = h0Var8.f2166c;
            if (i19 > 0) {
                iK2 += i19;
            }
            linearLayoutManager.c1(f0Var.f2144b, f0Var.f2145c);
            h0 h0Var9 = linearLayoutManager.f1984q;
            h0Var9.f2170h = iK2;
            h0Var9.f2167d += h0Var9.f2168e;
            linearLayoutManager.F0(j1Var2, h0Var9, p1Var2, false);
            h0 h0Var10 = linearLayoutManager.f1984q;
            i7 = h0Var10.f2165b;
            int i20 = h0Var10.f2166c;
            if (i20 > 0) {
                linearLayoutManager.b1(i18, i6);
                h0 h0Var11 = linearLayoutManager.f1984q;
                h0Var11.f2170h = i20;
                linearLayoutManager.F0(j1Var2, h0Var11, p1Var2, false);
                i6 = linearLayoutManager.f1984q.f2165b;
            }
        }
        if (linearLayoutManager.v() > 0) {
            if (linearLayoutManager.f1988u ^ linearLayoutManager.f1989v) {
                int iN1 = linearLayoutManager.N0(i6, j1Var2, p1Var2, true);
                i8 = i7 + iN1;
                i9 = i6 + iN1;
                iN0 = linearLayoutManager.O0(i8, j1Var2, p1Var2, false);
            } else {
                int iO0 = linearLayoutManager.O0(i7, j1Var2, p1Var2, true);
                i8 = i7 + iO0;
                i9 = i6 + iO0;
                iN0 = linearLayoutManager.N0(i9, j1Var2, p1Var2, false);
            }
            i7 = i8 + iN0;
            i6 = i9 + iN0;
        }
        if (p1Var2.f2269k && linearLayoutManager.v() != 0 && !p1Var2.f2265g && linearLayoutManager.x0()) {
            List list2 = j1Var2.f2203d;
            int size = list2.size();
            int iE3 = d1.E(linearLayoutManager.u(0));
            int iC = 0;
            int iC2 = 0;
            for (int i21 = 0; i21 < size; i21++) {
                s1 s1Var = (s1) list2.get(i21);
                if (!s1Var.isRemoved()) {
                    if ((s1Var.getLayoutPosition() < iE3) != linearLayoutManager.f1988u) {
                        iC += linearLayoutManager.f1985r.c(s1Var.itemView);
                    } else {
                        iC2 += linearLayoutManager.f1985r.c(s1Var.itemView);
                    }
                }
            }
            linearLayoutManager.f1984q.f2173k = list2;
            if (iC > 0) {
                linearLayoutManager.c1(d1.E(linearLayoutManager.Q0()), i7);
                h0 h0Var12 = linearLayoutManager.f1984q;
                h0Var12.f2170h = iC;
                h0Var12.f2166c = 0;
                h0Var12.a(null);
                linearLayoutManager.F0(j1Var2, linearLayoutManager.f1984q, p1Var2, false);
            }
            if (iC2 > 0) {
                linearLayoutManager.b1(d1.E(linearLayoutManager.P0()), i6);
                h0 h0Var13 = linearLayoutManager.f1984q;
                h0Var13.f2170h = iC2;
                h0Var13.f2166c = 0;
                list = null;
                h0Var13.a(null);
                linearLayoutManager.F0(j1Var2, linearLayoutManager.f1984q, p1Var2, false);
            } else {
                list = null;
            }
            linearLayoutManager.f1984q.f2173k = list;
        }
        if (p1Var2.f2265g) {
            f0Var.d();
        } else {
            androidx.emoji2.text.g gVar2 = linearLayoutManager.f1985r;
            gVar2.f1585a = gVar2.l();
        }
        linearLayoutManager.f1986s = linearLayoutManager.f1989v;
    }

    public final void Y0(int i3) {
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException(a3.n.e(i3, "invalid orientation:"));
        }
        c(null);
        if (i3 != this.f1983p || this.f1985r == null) {
            androidx.emoji2.text.g gVarA = androidx.emoji2.text.g.a(this, i3);
            this.f1985r = gVarA;
            this.A.f2143a = gVarA;
            this.f1983p = i3;
            j0();
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public void Z(p1 p1Var) {
        this.f1993z = null;
        this.f1991x = -1;
        this.f1992y = Integer.MIN_VALUE;
        this.A.d();
    }

    public void Z0(boolean z4) {
        c(null);
        if (this.f1989v == z4) {
            return;
        }
        this.f1989v = z4;
        j0();
    }

    @Override // androidx.recyclerview.widget.o1
    public final PointF a(int i3) {
        if (v() == 0) {
            return null;
        }
        int i6 = (i3 < d1.E(u(0))) != this.f1988u ? -1 : 1;
        return this.f1983p == 0 ? new PointF(i6, 0.0f) : new PointF(0.0f, i6);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void a0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f1993z = (SavedState) parcelable;
            j0();
        }
    }

    public final void a1(int i3, int i6, boolean z4, p1 p1Var) {
        int iK;
        this.f1984q.f2174l = this.f1985r.i() == 0 && this.f1985r.f() == 0;
        this.f1984q.f = i3;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        y0(p1Var, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z6 = i3 == 1;
        h0 h0Var = this.f1984q;
        int i7 = z6 ? iMax2 : iMax;
        h0Var.f2170h = i7;
        if (!z6) {
            iMax = iMax2;
        }
        h0Var.f2171i = iMax;
        if (z6) {
            h0Var.f2170h = this.f1985r.h() + i7;
            View viewP0 = P0();
            h0 h0Var2 = this.f1984q;
            h0Var2.f2168e = this.f1988u ? -1 : 1;
            int iE = d1.E(viewP0);
            h0 h0Var3 = this.f1984q;
            h0Var2.f2167d = iE + h0Var3.f2168e;
            h0Var3.f2165b = this.f1985r.b(viewP0);
            iK = this.f1985r.b(viewP0) - this.f1985r.g();
        } else {
            View viewQ0 = Q0();
            h0 h0Var4 = this.f1984q;
            h0Var4.f2170h = this.f1985r.k() + h0Var4.f2170h;
            h0 h0Var5 = this.f1984q;
            h0Var5.f2168e = this.f1988u ? 1 : -1;
            int iE2 = d1.E(viewQ0);
            h0 h0Var6 = this.f1984q;
            h0Var5.f2167d = iE2 + h0Var6.f2168e;
            h0Var6.f2165b = this.f1985r.e(viewQ0);
            iK = (-this.f1985r.e(viewQ0)) + this.f1985r.k();
        }
        h0 h0Var7 = this.f1984q;
        h0Var7.f2166c = i6;
        if (z4) {
            h0Var7.f2166c = i6 - iK;
        }
        h0Var7.f2169g = iK;
    }

    @Override // androidx.recyclerview.widget.d1
    public final Parcelable b0() {
        SavedState savedState = this.f1993z;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.f1994a = savedState.f1994a;
            savedState2.f1995b = savedState.f1995b;
            savedState2.f1996c = savedState.f1996c;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        if (v() <= 0) {
            savedState3.f1994a = -1;
            return savedState3;
        }
        E0();
        boolean z4 = this.f1986s ^ this.f1988u;
        savedState3.f1996c = z4;
        if (z4) {
            View viewP0 = P0();
            savedState3.f1995b = this.f1985r.g() - this.f1985r.b(viewP0);
            savedState3.f1994a = d1.E(viewP0);
            return savedState3;
        }
        View viewQ0 = Q0();
        savedState3.f1994a = d1.E(viewQ0);
        savedState3.f1995b = this.f1985r.e(viewQ0) - this.f1985r.k();
        return savedState3;
    }

    public final void b1(int i3, int i6) {
        this.f1984q.f2166c = this.f1985r.g() - i6;
        h0 h0Var = this.f1984q;
        h0Var.f2168e = this.f1988u ? -1 : 1;
        h0Var.f2167d = i3;
        h0Var.f = 1;
        h0Var.f2165b = i6;
        h0Var.f2169g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void c(String str) {
        if (this.f1993z == null) {
            super.c(str);
        }
    }

    public final void c1(int i3, int i6) {
        this.f1984q.f2166c = i6 - this.f1985r.k();
        h0 h0Var = this.f1984q;
        h0Var.f2167d = i3;
        h0Var.f2168e = this.f1988u ? 1 : -1;
        h0Var.f = -1;
        h0Var.f2165b = i6;
        h0Var.f2169g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean d() {
        return this.f1983p == 0;
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean e() {
        return this.f1983p == 1;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void h(int i3, int i6, p1 p1Var, a0 a0Var) {
        if (this.f1983p != 0) {
            i3 = i6;
        }
        if (v() == 0 || i3 == 0) {
            return;
        }
        E0();
        a1(i3 > 0 ? 1 : -1, Math.abs(i3), true, p1Var);
        z0(p1Var, this.f1984q, a0Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void i(int i3, a0 a0Var) {
        boolean z4;
        int i6;
        SavedState savedState = this.f1993z;
        if (savedState == null || (i6 = savedState.f1994a) < 0) {
            W0();
            z4 = this.f1988u;
            i6 = this.f1991x;
            if (i6 == -1) {
                i6 = z4 ? i3 - 1 : 0;
            }
        } else {
            z4 = savedState.f1996c;
        }
        int i7 = z4 ? -1 : 1;
        for (int i8 = 0; i8 < this.C && i6 >= 0 && i6 < i3; i8++) {
            a0Var.a(i6, 0);
            i6 += i7;
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final int j(p1 p1Var) {
        return A0(p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public int k(p1 p1Var) {
        return B0(p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public int k0(int i3, j1 j1Var, p1 p1Var) {
        if (this.f1983p == 1) {
            return 0;
        }
        return X0(i3, j1Var, p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public int l(p1 p1Var) {
        return C0(p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void l0(int i3) {
        this.f1991x = i3;
        this.f1992y = Integer.MIN_VALUE;
        SavedState savedState = this.f1993z;
        if (savedState != null) {
            savedState.f1994a = -1;
        }
        j0();
    }

    @Override // androidx.recyclerview.widget.d1
    public final int m(p1 p1Var) {
        return A0(p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public int m0(int i3, j1 j1Var, p1 p1Var) {
        if (this.f1983p == 0) {
            return 0;
        }
        return X0(i3, j1Var, p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public int n(p1 p1Var) {
        return B0(p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public int o(p1 p1Var) {
        return C0(p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final View q(int i3) {
        int iV = v();
        if (iV == 0) {
            return null;
        }
        int iE = i3 - d1.E(u(0));
        if (iE >= 0 && iE < iV) {
            View viewU = u(iE);
            if (d1.E(viewU) == i3) {
                return viewU;
            }
        }
        return super.q(i3);
    }

    @Override // androidx.recyclerview.widget.d1
    public e1 r() {
        return new e1(-2, -2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean t0() {
        if (this.m != 1073741824 && this.f2123l != 1073741824) {
            int iV = v();
            for (int i3 = 0; i3 < iV; i3++) {
                ViewGroup.LayoutParams layoutParams = u(i3).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.d1
    public void v0(RecyclerView recyclerView, int i3) {
        j0 j0Var = new j0(recyclerView.getContext());
        j0Var.f2186a = i3;
        w0(j0Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public boolean x0() {
        return this.f1993z == null && this.f1986s == this.f1989v;
    }

    public void y0(p1 p1Var, int[] iArr) {
        int i3;
        int iL = p1Var.f2260a != -1 ? this.f1985r.l() : 0;
        if (this.f1984q.f == -1) {
            i3 = 0;
        } else {
            i3 = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i3;
    }

    public void z0(p1 p1Var, h0 h0Var, a0 a0Var) {
        int i3 = h0Var.f2167d;
        if (i3 < 0 || i3 >= p1Var.b()) {
            return;
        }
        a0Var.a(i3, Math.max(0, h0Var.f2169g));
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i3, int i6) {
        this.f1983p = 1;
        this.f1987t = false;
        this.f1988u = false;
        this.f1989v = false;
        this.f1990w = true;
        this.f1991x = -1;
        this.f1992y = Integer.MIN_VALUE;
        this.f1993z = null;
        this.A = new f0();
        this.B = new g0();
        this.C = 2;
        this.D = new int[2];
        c1 c1VarF = d1.F(context, attributeSet, i3, i6);
        Y0(c1VarF.f2100a);
        boolean z4 = c1VarF.f2102c;
        c(null);
        if (z4 != this.f1987t) {
            this.f1987t = z4;
            j0();
        }
        Z0(c1VarF.f2103d);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void N(RecyclerView recyclerView) {
    }
}
