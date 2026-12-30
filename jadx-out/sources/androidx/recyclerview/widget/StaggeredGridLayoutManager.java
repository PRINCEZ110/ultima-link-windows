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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends d1 implements o1 {
    public final z1 B;
    public final int C;
    public boolean D;
    public boolean E;
    public SavedState F;
    public final Rect G;
    public final w1 H;
    public final boolean I;
    public int[] J;
    public final w K;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2045p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b2[] f2046q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.emoji2.text.g f2047r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.emoji2.text.g f2048s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f2049t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2050u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final e0 f2051v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f2052w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final BitSet f2054y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2053x = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f2055z = -1;
    public int A = Integer.MIN_VALUE;

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a2();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f2063d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2064e;
        public int[] f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ArrayList f2065g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f2066h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2067i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f2068j;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f2060a);
            parcel.writeInt(this.f2061b);
            parcel.writeInt(this.f2062c);
            if (this.f2062c > 0) {
                parcel.writeIntArray(this.f2063d);
            }
            parcel.writeInt(this.f2064e);
            if (this.f2064e > 0) {
                parcel.writeIntArray(this.f);
            }
            parcel.writeInt(this.f2066h ? 1 : 0);
            parcel.writeInt(this.f2067i ? 1 : 0);
            parcel.writeInt(this.f2068j ? 1 : 0);
            parcel.writeList(this.f2065g);
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i6) {
        this.f2045p = -1;
        this.f2052w = false;
        z1 z1Var = new z1();
        this.B = z1Var;
        this.C = 2;
        this.G = new Rect();
        this.H = new w1(this);
        this.I = true;
        this.K = new w(1, this);
        c1 c1VarF = d1.F(context, attributeSet, i3, i6);
        int i7 = c1VarF.f2100a;
        if (i7 != 0 && i7 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        c(null);
        if (i7 != this.f2049t) {
            this.f2049t = i7;
            androidx.emoji2.text.g gVar = this.f2047r;
            this.f2047r = this.f2048s;
            this.f2048s = gVar;
            j0();
        }
        int i8 = c1VarF.f2101b;
        c(null);
        if (i8 != this.f2045p) {
            int[] iArr = (int[]) z1Var.f2348a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            z1Var.f2349b = null;
            j0();
            this.f2045p = i8;
            this.f2054y = new BitSet(this.f2045p);
            this.f2046q = new b2[this.f2045p];
            for (int i9 = 0; i9 < this.f2045p; i9++) {
                this.f2046q[i9] = new b2(this, i9);
            }
            j0();
        }
        boolean z4 = c1VarF.f2102c;
        c(null);
        SavedState savedState = this.F;
        if (savedState != null && savedState.f2066h != z4) {
            savedState.f2066h = z4;
        }
        this.f2052w = z4;
        j0();
        e0 e0Var = new e0();
        e0Var.f2130a = true;
        e0Var.f = 0;
        e0Var.f2135g = 0;
        this.f2051v = e0Var;
        this.f2047r = androidx.emoji2.text.g.a(this, this.f2049t);
        this.f2048s = androidx.emoji2.text.g.a(this, 1 - this.f2049t);
    }

    public static int Y0(int i3, int i6, int i7) {
        int mode;
        return (!(i6 == 0 && i7 == 0) && ((mode = View.MeasureSpec.getMode(i3)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i3) - i6) - i7), mode) : i3;
    }

    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    public final int A0(j1 j1Var, e0 e0Var, p1 p1Var) {
        b2 b2Var;
        ?? r8;
        int iH;
        int iC;
        int iK;
        int iC2;
        int i3;
        int i6;
        int i7;
        int i8 = 0;
        int i9 = 1;
        this.f2054y.set(0, this.f2045p, true);
        e0 e0Var2 = this.f2051v;
        int i10 = e0Var2.f2137i ? e0Var.f2134e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : e0Var.f2134e == 1 ? e0Var.f2135g + e0Var.f2131b : e0Var.f - e0Var.f2131b;
        int i11 = e0Var.f2134e;
        for (int i12 = 0; i12 < this.f2045p; i12++) {
            if (!this.f2046q[i12].f2089a.isEmpty()) {
                X0(this.f2046q[i12], i11, i10);
            }
        }
        int iG = this.f2053x ? this.f2047r.g() : this.f2047r.k();
        boolean z4 = false;
        while (true) {
            int i13 = e0Var.f2132c;
            if (i13 < 0 || i13 >= p1Var.b() || (!e0Var2.f2137i && this.f2054y.isEmpty())) {
                break;
            }
            View view = j1Var.i(e0Var.f2132c, Long.MAX_VALUE).itemView;
            e0Var.f2132c += e0Var.f2133d;
            x1 x1Var = (x1) view.getLayoutParams();
            int layoutPosition = x1Var.f2138a.getLayoutPosition();
            z1 z1Var = this.B;
            int[] iArr = (int[]) z1Var.f2348a;
            int i14 = (iArr == null || layoutPosition >= iArr.length) ? -1 : iArr[layoutPosition];
            if (i14 == -1) {
                if (O0(e0Var.f2134e)) {
                    i7 = this.f2045p - i9;
                    i6 = -1;
                    i3 = -1;
                } else {
                    i3 = i9;
                    i6 = this.f2045p;
                    i7 = i8;
                }
                b2 b2Var2 = null;
                if (e0Var.f2134e == i9) {
                    int iK2 = this.f2047r.k();
                    int i15 = Integer.MAX_VALUE;
                    while (i7 != i6) {
                        b2 b2Var3 = this.f2046q[i7];
                        int iF = b2Var3.f(iK2);
                        if (iF < i15) {
                            i15 = iF;
                            b2Var2 = b2Var3;
                        }
                        i7 += i3;
                    }
                } else {
                    int iG2 = this.f2047r.g();
                    int i16 = Integer.MIN_VALUE;
                    while (i7 != i6) {
                        b2 b2Var4 = this.f2046q[i7];
                        int iH2 = b2Var4.h(iG2);
                        if (iH2 > i16) {
                            b2Var2 = b2Var4;
                            i16 = iH2;
                        }
                        i7 += i3;
                    }
                }
                b2Var = b2Var2;
                z1Var.b(layoutPosition);
                ((int[]) z1Var.f2348a)[layoutPosition] = b2Var.f2093e;
            } else {
                b2Var = this.f2046q[i14];
            }
            x1Var.f2315e = b2Var;
            if (e0Var.f2134e == 1) {
                r8 = 0;
                b(view, -1, false);
            } else {
                r8 = 0;
                b(view, 0, false);
            }
            if (this.f2049t == 1) {
                M0(view, d1.w(this.f2050u, this.f2123l, r8, ((ViewGroup.MarginLayoutParams) x1Var).width, r8), d1.w(this.f2125o, this.m, A() + D(), ((ViewGroup.MarginLayoutParams) x1Var).height, true));
            } else {
                M0(view, d1.w(this.f2124n, this.f2123l, C() + B(), ((ViewGroup.MarginLayoutParams) x1Var).width, true), d1.w(this.f2050u, this.m, 0, ((ViewGroup.MarginLayoutParams) x1Var).height, false));
            }
            if (e0Var.f2134e == 1) {
                iC = b2Var.f(iG);
                iH = this.f2047r.c(view) + iC;
            } else {
                iH = b2Var.h(iG);
                iC = iH - this.f2047r.c(view);
            }
            if (e0Var.f2134e == 1) {
                b2 b2Var5 = x1Var.f2315e;
                b2Var5.getClass();
                x1 x1Var2 = (x1) view.getLayoutParams();
                x1Var2.f2315e = b2Var5;
                ArrayList arrayList = b2Var5.f2089a;
                arrayList.add(view);
                b2Var5.f2091c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    b2Var5.f2090b = Integer.MIN_VALUE;
                }
                if (x1Var2.f2138a.isRemoved() || x1Var2.f2138a.isUpdated()) {
                    b2Var5.f2092d = b2Var5.f.f2047r.c(view) + b2Var5.f2092d;
                }
            } else {
                b2 b2Var6 = x1Var.f2315e;
                b2Var6.getClass();
                x1 x1Var3 = (x1) view.getLayoutParams();
                x1Var3.f2315e = b2Var6;
                ArrayList arrayList2 = b2Var6.f2089a;
                arrayList2.add(0, view);
                b2Var6.f2090b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    b2Var6.f2091c = Integer.MIN_VALUE;
                }
                if (x1Var3.f2138a.isRemoved() || x1Var3.f2138a.isUpdated()) {
                    b2Var6.f2092d = b2Var6.f.f2047r.c(view) + b2Var6.f2092d;
                }
            }
            if (L0() && this.f2049t == 1) {
                iC2 = this.f2048s.g() - (((this.f2045p - 1) - b2Var.f2093e) * this.f2050u);
                iK = iC2 - this.f2048s.c(view);
            } else {
                iK = this.f2048s.k() + (b2Var.f2093e * this.f2050u);
                iC2 = this.f2048s.c(view) + iK;
            }
            if (this.f2049t == 1) {
                d1.K(view, iK, iC, iC2, iH);
            } else {
                d1.K(view, iC, iK, iH, iC2);
            }
            X0(b2Var, e0Var2.f2134e, i10);
            Q0(j1Var, e0Var2);
            if (e0Var2.f2136h && view.hasFocusable()) {
                this.f2054y.set(b2Var.f2093e, false);
            }
            i9 = 1;
            z4 = true;
            i8 = 0;
        }
        if (!z4) {
            Q0(j1Var, e0Var2);
        }
        int iK3 = e0Var2.f2134e == -1 ? this.f2047r.k() - I0(this.f2047r.k()) : H0(this.f2047r.g()) - this.f2047r.g();
        if (iK3 > 0) {
            return Math.min(e0Var.f2131b, iK3);
        }
        return 0;
    }

    public final View B0(boolean z4) {
        int iK = this.f2047r.k();
        int iG = this.f2047r.g();
        View view = null;
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            int iE = this.f2047r.e(viewU);
            int iB = this.f2047r.b(viewU);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z4) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final View C0(boolean z4) {
        int iK = this.f2047r.k();
        int iG = this.f2047r.g();
        int iV = v();
        View view = null;
        for (int i3 = 0; i3 < iV; i3++) {
            View viewU = u(i3);
            int iE = this.f2047r.e(viewU);
            if (this.f2047r.b(viewU) > iK && iE < iG) {
                if (iE >= iK || !z4) {
                    return viewU;
                }
                if (view == null) {
                    view = viewU;
                }
            }
        }
        return view;
    }

    public final void D0(j1 j1Var, p1 p1Var, boolean z4) {
        int iG;
        int iH0 = H0(Integer.MIN_VALUE);
        if (iH0 != Integer.MIN_VALUE && (iG = this.f2047r.g() - iH0) > 0) {
            int i3 = iG - (-U0(-iG, j1Var, p1Var));
            if (!z4 || i3 <= 0) {
                return;
            }
            this.f2047r.o(i3);
        }
    }

    public final void E0(j1 j1Var, p1 p1Var, boolean z4) {
        int iK;
        int iI0 = I0(Integer.MAX_VALUE);
        if (iI0 != Integer.MAX_VALUE && (iK = iI0 - this.f2047r.k()) > 0) {
            int iU0 = iK - U0(iK, j1Var, p1Var);
            if (!z4 || iU0 <= 0) {
                return;
            }
            this.f2047r.o(-iU0);
        }
    }

    public final int F0() {
        if (v() == 0) {
            return 0;
        }
        return d1.E(u(0));
    }

    @Override // androidx.recyclerview.widget.d1
    public final int G(j1 j1Var, p1 p1Var) {
        return this.f2049t == 0 ? this.f2045p : super.G(j1Var, p1Var);
    }

    public final int G0() {
        int iV = v();
        if (iV == 0) {
            return 0;
        }
        return d1.E(u(iV - 1));
    }

    public final int H0(int i3) {
        int iF = this.f2046q[0].f(i3);
        for (int i6 = 1; i6 < this.f2045p; i6++) {
            int iF2 = this.f2046q[i6].f(i3);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean I() {
        return this.C != 0;
    }

    public final int I0(int i3) {
        int iH = this.f2046q[0].h(i3);
        for (int i6 = 1; i6 < this.f2045p; i6++) {
            int iH2 = this.f2046q[i6].h(i3);
            if (iH2 < iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0039  */
    /* JADX WARN: Code duplicated, block: B:26:0x0041  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050 A[LOOP:0: B:25:0x003f->B:29:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0053 A[EDGE_INSN: B:30:0x0053->B:31:0x0054 BREAK  A[LOOP:0: B:25:0x003f->B:29:0x0050]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x0077 A[LOOP:1: B:34:0x0066->B:38:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0092  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:49:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x0053 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0054 A[EDGE_INSN: B:64:0x0054->B:31:0x0054 BREAK  A[LOOP:0: B:25:0x003f->B:29:0x0050], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x007b A[EDGE_INSN: B:66:0x007b->B:40:0x007b BREAK  A[LOOP:1: B:34:0x0066->B:38:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public final void J0(int i3, int i6, int i7) {
        int i8;
        int i9;
        z1 z1Var;
        int[] iArr;
        int iG0;
        ArrayList arrayList;
        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
        int size;
        int i10;
        int i11;
        int size2;
        int iG1 = this.f2053x ? G0() : F0();
        if (i7 == 8) {
            if (i3 < i6) {
                i8 = i6 + 1;
            } else {
                i8 = i3 + 1;
                i9 = i6;
            }
            z1Var = this.B;
            iArr = (int[]) z1Var.f2348a;
            if (iArr != null && i9 < iArr.length) {
                arrayList = (ArrayList) z1Var.f2349b;
                if (arrayList != null) {
                    if (arrayList == null) {
                        size2 = arrayList.size() - 1;
                        while (true) {
                            if (size2 >= 0) {
                                staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                                break;
                            }
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) z1Var.f2349b).get(size2);
                            if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2056a == i9) {
                                break;
                            } else {
                                size2--;
                            }
                        }
                    } else {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                        break;
                    }
                    if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                        ((ArrayList) z1Var.f2349b).remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                    }
                    size = ((ArrayList) z1Var.f2349b).size();
                    i10 = 0;
                    while (true) {
                        if (i10 < size) {
                            i10 = -1;
                            break;
                        } else if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) z1Var.f2349b).get(i10)).f2056a >= i9) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                    if (i10 != -1) {
                        StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) z1Var.f2349b).get(i10);
                        ((ArrayList) z1Var.f2349b).remove(i10);
                        i11 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem2.f2056a;
                    } else {
                        i11 = -1;
                    }
                } else {
                    i11 = -1;
                }
                if (i11 == -1) {
                    int[] iArr2 = (int[]) z1Var.f2348a;
                    Arrays.fill(iArr2, i9, iArr2.length, -1);
                    int length = ((int[]) z1Var.f2348a).length;
                } else {
                    Arrays.fill((int[]) z1Var.f2348a, i9, i11 + 1, -1);
                }
            }
            if (i7 != 1) {
                z1Var.g(i3, i6);
            } else if (i7 != 2) {
                z1Var.h(i3, i6);
            } else if (i7 == 8) {
                z1Var.h(i3, 1);
                z1Var.g(i6, 1);
            }
            if (i8 <= iG1) {
                return;
            }
            if (this.f2053x) {
                iG0 = F0();
            } else {
                iG0 = G0();
            }
            if (i9 <= iG0) {
                j0();
            }
        }
        i8 = i3 + i6;
        i9 = i3;
        z1Var = this.B;
        iArr = (int[]) z1Var.f2348a;
        if (iArr != null) {
            arrayList = (ArrayList) z1Var.f2349b;
            if (arrayList != null) {
                if (arrayList == null) {
                    size2 = arrayList.size() - 1;
                    while (true) {
                        if (size2 >= 0) {
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                            break;
                        }
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) z1Var.f2349b).get(size2);
                        if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.f2056a == i9) {
                            break;
                            break;
                        }
                        size2--;
                    }
                } else {
                    staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = null;
                    break;
                }
                if (staggeredGridLayoutManager$LazySpanLookup$FullSpanItem != null) {
                    ((ArrayList) z1Var.f2349b).remove(staggeredGridLayoutManager$LazySpanLookup$FullSpanItem);
                }
                size = ((ArrayList) z1Var.f2349b).size();
                i10 = 0;
                while (true) {
                    if (i10 < size) {
                        i10 = -1;
                        break;
                    } else {
                        if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) z1Var.f2349b).get(i10)).f2056a >= i9) {
                            break;
                            break;
                        }
                        i10++;
                    }
                }
                if (i10 != -1) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem3 = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) ((ArrayList) z1Var.f2349b).get(i10);
                    ((ArrayList) z1Var.f2349b).remove(i10);
                    i11 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem3.f2056a;
                } else {
                    i11 = -1;
                }
            } else {
                i11 = -1;
            }
            if (i11 == -1) {
                int[] iArr3 = (int[]) z1Var.f2348a;
                Arrays.fill(iArr3, i9, iArr3.length, -1);
                int length2 = ((int[]) z1Var.f2348a).length;
            } else {
                Arrays.fill((int[]) z1Var.f2348a, i9, i11 + 1, -1);
            }
        }
        if (i7 != 1) {
            z1Var.g(i3, i6);
        } else if (i7 != 2) {
            z1Var.h(i3, i6);
        } else if (i7 == 8) {
            z1Var.h(i3, 1);
            z1Var.g(i6, 1);
        }
        if (i8 <= iG1) {
            return;
        }
        if (this.f2053x) {
            iG0 = F0();
        } else {
            iG0 = G0();
        }
        if (i9 <= iG0) {
            j0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x002c A[SYNTHETIC] */
    public final View K0() {
        boolean z4;
        boolean z6;
        int iV = v();
        int i3 = iV - 1;
        BitSet bitSet = new BitSet(this.f2045p);
        bitSet.set(0, this.f2045p, true);
        byte b3 = (this.f2049t == 1 && L0()) ? (byte) 1 : (byte) -1;
        if (this.f2053x) {
            iV = -1;
        } else {
            i3 = 0;
        }
        int i6 = i3 < iV ? 1 : -1;
        while (i3 != iV) {
            View viewU = u(i3);
            x1 x1Var = (x1) viewU.getLayoutParams();
            if (bitSet.get(x1Var.f2315e.f2093e)) {
                b2 b2Var = x1Var.f2315e;
                if (this.f2053x) {
                    int i7 = b2Var.f2091c;
                    if (i7 == Integer.MIN_VALUE) {
                        b2Var.a();
                        i7 = b2Var.f2091c;
                    }
                    if (i7 < this.f2047r.g()) {
                        ArrayList arrayList = b2Var.f2089a;
                        ((x1) ((View) arrayList.get(arrayList.size() - 1)).getLayoutParams()).getClass();
                        return viewU;
                    }
                } else {
                    int i8 = b2Var.f2090b;
                    ArrayList arrayList2 = b2Var.f2089a;
                    if (i8 == Integer.MIN_VALUE) {
                        View view = (View) arrayList2.get(0);
                        x1 x1Var2 = (x1) view.getLayoutParams();
                        b2Var.f2090b = b2Var.f.f2047r.e(view);
                        x1Var2.getClass();
                        i8 = b2Var.f2090b;
                    }
                    if (i8 > this.f2047r.k()) {
                        ((x1) ((View) arrayList2.get(0)).getLayoutParams()).getClass();
                        return viewU;
                    }
                }
                bitSet.clear(x1Var.f2315e.f2093e);
            }
            i3 += i6;
            if (i3 != iV) {
                View viewU2 = u(i3);
                if (this.f2053x) {
                    int iB = this.f2047r.b(viewU);
                    int iB2 = this.f2047r.b(viewU2);
                    if (iB >= iB2) {
                        if (iB == iB2) {
                            if (x1Var.f2315e.f2093e - ((x1) viewU2.getLayoutParams()).f2315e.f2093e < 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (b3 < 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z4 != z6) {
                            }
                        } else {
                            continue;
                        }
                    }
                    return viewU;
                }
                int iE = this.f2047r.e(viewU);
                int iE2 = this.f2047r.e(viewU2);
                if (iE <= iE2) {
                    if (iE == iE2) {
                        if (x1Var.f2315e.f2093e - ((x1) viewU2.getLayoutParams()).f2315e.f2093e < 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (b3 < 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z4 != z6) {
                        }
                    } else {
                        continue;
                    }
                }
                return viewU;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void L(int i3) {
        super.L(i3);
        for (int i6 = 0; i6 < this.f2045p; i6++) {
            b2 b2Var = this.f2046q[i6];
            int i7 = b2Var.f2090b;
            if (i7 != Integer.MIN_VALUE) {
                b2Var.f2090b = i7 + i3;
            }
            int i8 = b2Var.f2091c;
            if (i8 != Integer.MIN_VALUE) {
                b2Var.f2091c = i8 + i3;
            }
        }
    }

    public final boolean L0() {
        return z() == 1;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void M(int i3) {
        super.M(i3);
        for (int i6 = 0; i6 < this.f2045p; i6++) {
            b2 b2Var = this.f2046q[i6];
            int i7 = b2Var.f2090b;
            if (i7 != Integer.MIN_VALUE) {
                b2Var.f2090b = i7 + i3;
            }
            int i8 = b2Var.f2091c;
            if (i8 != Integer.MIN_VALUE) {
                b2Var.f2091c = i8 + i3;
            }
        }
    }

    public final void M0(View view, int i3, int i6) {
        RecyclerView recyclerView = this.f2114b;
        Rect rect = this.G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.K(view));
        }
        x1 x1Var = (x1) view.getLayoutParams();
        int iY0 = Y0(i3, ((ViewGroup.MarginLayoutParams) x1Var).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) x1Var).rightMargin + rect.right);
        int iY1 = Y0(i6, ((ViewGroup.MarginLayoutParams) x1Var).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) x1Var).bottomMargin + rect.bottom);
        if (s0(view, iY0, iY1, x1Var)) {
            view.measure(iY0, iY1);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void N(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f2114b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.K);
        }
        for (int i3 = 0; i3 < this.f2045p; i3++) {
            this.f2046q[i3].b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:131:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:133:0x0209  */
    /* JADX WARN: Code duplicated, block: B:257:0x041f  */
    /* JADX WARN: Code duplicated, block: B:268:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x01fc A[SYNTHETIC] */
    public final void N0(j1 j1Var, p1 p1Var, boolean z4) {
        boolean z6;
        SavedState savedState;
        int iV;
        int i3;
        int iE;
        int iE2;
        int iV2;
        int i6;
        boolean z7;
        SavedState savedState2 = this.F;
        w1 w1Var = this.H;
        if (!(savedState2 == null && this.f2055z == -1) && p1Var.b() == 0) {
            e0(j1Var);
            w1Var.a();
            return;
        }
        boolean z8 = w1Var.f2312e;
        StaggeredGridLayoutManager staggeredGridLayoutManager = w1Var.f2313g;
        boolean z9 = (z8 && this.f2055z == -1 && this.F == null) ? false : true;
        z1 z1Var = this.B;
        if (z9) {
            w1Var.a();
            SavedState savedState3 = this.F;
            if (savedState3 != null) {
                int i7 = savedState3.f2062c;
                if (i7 > 0) {
                    if (i7 == this.f2045p) {
                        for (int i8 = 0; i8 < this.f2045p; i8++) {
                            this.f2046q[i8].b();
                            SavedState savedState4 = this.F;
                            int iG = savedState4.f2063d[i8];
                            if (iG != Integer.MIN_VALUE) {
                                iG += savedState4.f2067i ? this.f2047r.g() : this.f2047r.k();
                            }
                            b2 b2Var = this.f2046q[i8];
                            b2Var.f2090b = iG;
                            b2Var.f2091c = iG;
                        }
                    } else {
                        savedState3.f2063d = null;
                        savedState3.f2062c = 0;
                        savedState3.f2064e = 0;
                        savedState3.f = null;
                        savedState3.f2065g = null;
                        savedState3.f2060a = savedState3.f2061b;
                    }
                }
                SavedState savedState5 = this.F;
                this.E = savedState5.f2068j;
                boolean z10 = savedState5.f2066h;
                c(null);
                SavedState savedState6 = this.F;
                if (savedState6 != null && savedState6.f2066h != z10) {
                    savedState6.f2066h = z10;
                }
                this.f2052w = z10;
                j0();
                T0();
                SavedState savedState7 = this.F;
                int i9 = savedState7.f2060a;
                if (i9 != -1) {
                    this.f2055z = i9;
                    w1Var.f2310c = savedState7.f2067i;
                } else {
                    w1Var.f2310c = this.f2053x;
                }
                if (savedState7.f2064e > 1) {
                    z1Var.f2348a = savedState7.f;
                    z1Var.f2349b = savedState7.f2065g;
                }
            } else {
                T0();
                w1Var.f2310c = this.f2053x;
            }
            if (p1Var.f2265g || (i6 = this.f2055z) == -1) {
                if (this.D) {
                    int iB = p1Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iE2 = 0;
                            break;
                        }
                        iE2 = d1.E(u(iV2));
                        if (iE2 < 0 && iE2 < iB) {
                            break;
                        } else {
                            iV2--;
                        }
                    }
                } else {
                    int iB2 = p1Var.b();
                    iV = v();
                    i3 = 0;
                    while (true) {
                        if (i3 >= iV) {
                            iE2 = 0;
                            break;
                        }
                        iE = d1.E(u(i3));
                        if (iE < 0 && iE < iB2) {
                            iE2 = iE;
                            break;
                        }
                        i3++;
                    }
                }
                w1Var.f2308a = iE2;
                w1Var.f2309b = Integer.MIN_VALUE;
            } else if (i6 < 0 || i6 >= p1Var.b()) {
                this.f2055z = -1;
                this.A = Integer.MIN_VALUE;
                if (this.D) {
                    int iB3 = p1Var.b();
                    iV2 = v() - 1;
                    while (true) {
                        if (iV2 < 0) {
                            iE2 = 0;
                            break;
                        } else {
                            iE2 = d1.E(u(iV2));
                            if (iE2 < 0) {
                            }
                            iV2--;
                        }
                    }
                } else {
                    int iB4 = p1Var.b();
                    iV = v();
                    i3 = 0;
                    while (true) {
                        if (i3 >= iV) {
                            iE2 = 0;
                            break;
                        } else {
                            iE = d1.E(u(i3));
                            if (iE < 0) {
                            }
                            i3++;
                        }
                    }
                }
                w1Var.f2308a = iE2;
                w1Var.f2309b = Integer.MIN_VALUE;
            } else {
                SavedState savedState8 = this.F;
                if (savedState8 == null || savedState8.f2060a == -1 || savedState8.f2062c < 1) {
                    View viewQ = q(this.f2055z);
                    if (viewQ != null) {
                        w1Var.f2308a = this.f2053x ? G0() : F0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (w1Var.f2310c) {
                                w1Var.f2309b = (this.f2047r.g() - this.A) - this.f2047r.b(viewQ);
                            } else {
                                w1Var.f2309b = (this.f2047r.k() + this.A) - this.f2047r.e(viewQ);
                            }
                        } else if (this.f2047r.c(viewQ) > this.f2047r.l()) {
                            w1Var.f2309b = w1Var.f2310c ? this.f2047r.g() : this.f2047r.k();
                        } else {
                            int iE3 = this.f2047r.e(viewQ) - this.f2047r.k();
                            if (iE3 < 0) {
                                w1Var.f2309b = -iE3;
                            } else {
                                int iG2 = this.f2047r.g() - this.f2047r.b(viewQ);
                                if (iG2 < 0) {
                                    w1Var.f2309b = iG2;
                                } else {
                                    w1Var.f2309b = Integer.MIN_VALUE;
                                }
                            }
                        }
                    } else {
                        int i10 = this.f2055z;
                        w1Var.f2308a = i10;
                        int i11 = this.A;
                        if (i11 == Integer.MIN_VALUE) {
                            if (v() != 0) {
                                if ((i10 < F0()) != this.f2053x) {
                                    z7 = false;
                                } else {
                                    z7 = true;
                                }
                            } else if (this.f2053x) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            w1Var.f2310c = z7;
                            w1Var.f2309b = z7 ? staggeredGridLayoutManager.f2047r.g() : staggeredGridLayoutManager.f2047r.k();
                        } else if (w1Var.f2310c) {
                            w1Var.f2309b = staggeredGridLayoutManager.f2047r.g() - i11;
                        } else {
                            w1Var.f2309b = staggeredGridLayoutManager.f2047r.k() + i11;
                        }
                        w1Var.f2311d = true;
                    }
                } else {
                    w1Var.f2309b = Integer.MIN_VALUE;
                    w1Var.f2308a = this.f2055z;
                }
            }
            w1Var.f2312e = true;
        }
        if (this.F == null && this.f2055z == -1 && (w1Var.f2310c != this.D || L0() != this.E)) {
            int[] iArr = (int[]) z1Var.f2348a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            z1Var.f2349b = null;
            w1Var.f2311d = true;
        }
        if (v() > 0 && ((savedState = this.F) == null || savedState.f2062c < 1)) {
            if (w1Var.f2311d) {
                for (int i12 = 0; i12 < this.f2045p; i12++) {
                    this.f2046q[i12].b();
                    int i13 = w1Var.f2309b;
                    if (i13 != Integer.MIN_VALUE) {
                        b2 b2Var2 = this.f2046q[i12];
                        b2Var2.f2090b = i13;
                        b2Var2.f2091c = i13;
                    }
                }
            } else if (z9 || w1Var.f == null) {
                for (int i14 = 0; i14 < this.f2045p; i14++) {
                    b2 b2Var3 = this.f2046q[i14];
                    boolean z11 = this.f2053x;
                    int i15 = w1Var.f2309b;
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = b2Var3.f;
                    int iF = z11 ? b2Var3.f(Integer.MIN_VALUE) : b2Var3.h(Integer.MIN_VALUE);
                    b2Var3.b();
                    if (iF != Integer.MIN_VALUE && ((!z11 || iF >= staggeredGridLayoutManager2.f2047r.g()) && (z11 || iF <= staggeredGridLayoutManager2.f2047r.k()))) {
                        if (i15 != Integer.MIN_VALUE) {
                            iF += i15;
                        }
                        b2Var3.f2091c = iF;
                        b2Var3.f2090b = iF;
                    }
                }
                b2[] b2VarArr = this.f2046q;
                int length = b2VarArr.length;
                int[] iArr2 = w1Var.f;
                if (iArr2 == null || iArr2.length < length) {
                    w1Var.f = new int[staggeredGridLayoutManager.f2046q.length];
                }
                for (int i16 = 0; i16 < length; i16++) {
                    w1Var.f[i16] = b2VarArr[i16].h(Integer.MIN_VALUE);
                }
            } else {
                for (int i17 = 0; i17 < this.f2045p; i17++) {
                    b2 b2Var4 = this.f2046q[i17];
                    b2Var4.b();
                    int i18 = w1Var.f[i17];
                    b2Var4.f2090b = i18;
                    b2Var4.f2091c = i18;
                }
            }
        }
        p(j1Var);
        e0 e0Var = this.f2051v;
        e0Var.f2130a = false;
        int iL = this.f2048s.l();
        this.f2050u = iL / this.f2045p;
        View.MeasureSpec.makeMeasureSpec(iL, this.f2048s.i());
        W0(w1Var.f2308a, p1Var);
        if (w1Var.f2310c) {
            V0(-1);
            A0(j1Var, e0Var, p1Var);
            V0(1);
            e0Var.f2132c = w1Var.f2308a + e0Var.f2133d;
            A0(j1Var, e0Var, p1Var);
        } else {
            V0(1);
            A0(j1Var, e0Var, p1Var);
            V0(-1);
            e0Var.f2132c = w1Var.f2308a + e0Var.f2133d;
            A0(j1Var, e0Var, p1Var);
        }
        if (this.f2048s.i() != 1073741824) {
            int iV3 = v();
            float fMax = 0.0f;
            for (int i19 = 0; i19 < iV3; i19++) {
                View viewU = u(i19);
                float fC = this.f2048s.c(viewU);
                if (fC >= fMax) {
                    ((x1) viewU.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i20 = this.f2050u;
            int iRound = Math.round(fMax * this.f2045p);
            if (this.f2048s.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.f2048s.l());
            }
            this.f2050u = iRound / this.f2045p;
            View.MeasureSpec.makeMeasureSpec(iRound, this.f2048s.i());
            if (this.f2050u != i20) {
                for (int i21 = 0; i21 < iV3; i21++) {
                    View viewU2 = u(i21);
                    x1 x1Var = (x1) viewU2.getLayoutParams();
                    x1Var.getClass();
                    if (L0() && this.f2049t == 1) {
                        int i22 = -((this.f2045p - 1) - x1Var.f2315e.f2093e);
                        viewU2.offsetLeftAndRight((this.f2050u * i22) - (i22 * i20));
                    } else {
                        int i23 = x1Var.f2315e.f2093e;
                        int i24 = this.f2050u * i23;
                        int i25 = i23 * i20;
                        if (this.f2049t == 1) {
                            viewU2.offsetLeftAndRight(i24 - i25);
                        } else {
                            viewU2.offsetTopAndBottom(i24 - i25);
                        }
                    }
                }
            }
        }
        if (v() > 0) {
            if (this.f2053x) {
                D0(j1Var, p1Var, true);
                E0(j1Var, p1Var, false);
            } else {
                E0(j1Var, p1Var, true);
                D0(j1Var, p1Var, false);
            }
        }
        if (z4 && !p1Var.f2265g && this.C != 0 && v() > 0 && K0() != null) {
            RecyclerView recyclerView = this.f2114b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.K);
            }
            z6 = y0();
        }
        if (p1Var.f2265g) {
            w1Var.a();
        }
        this.D = w1Var.f2310c;
        this.E = L0();
        if (z6) {
            w1Var.a();
            N0(j1Var, p1Var, false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0048  */
    /* JADX WARN: Code duplicated, block: B:37:0x0053  */
    @Override // androidx.recyclerview.widget.d1
    public final View O(View view, int i3, j1 j1Var, p1 p1Var) {
        View viewB;
        int i6;
        if (v() != 0) {
            RecyclerView recyclerView = this.f2114b;
            if (recyclerView == null || (viewB = recyclerView.B(view)) == null || ((ArrayList) this.f2113a.f424d).contains(viewB)) {
                viewB = null;
            }
            if (viewB != null) {
                T0();
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 17) {
                            if (i3 != 33) {
                                if (i3 == 66 ? this.f2049t == 0 : !(i3 != 130 || this.f2049t != 1)) {
                                    i6 = 1;
                                }
                            } else if (this.f2049t == 1) {
                                i6 = -1;
                            }
                            i6 = Integer.MIN_VALUE;
                        } else if (this.f2049t == 0) {
                            i6 = -1;
                        } else {
                            i6 = Integer.MIN_VALUE;
                        }
                    } else if (this.f2049t != 1 && L0()) {
                        i6 = -1;
                    } else {
                        i6 = 1;
                    }
                } else if (this.f2049t != 1 && L0()) {
                    i6 = 1;
                } else {
                    i6 = -1;
                }
                if (i6 != Integer.MIN_VALUE) {
                    x1 x1Var = (x1) viewB.getLayoutParams();
                    x1Var.getClass();
                    b2 b2Var = x1Var.f2315e;
                    int iG0 = i6 == 1 ? G0() : F0();
                    W0(iG0, p1Var);
                    V0(i6);
                    e0 e0Var = this.f2051v;
                    e0Var.f2132c = e0Var.f2133d + iG0;
                    e0Var.f2131b = (int) (this.f2047r.l() * 0.33333334f);
                    e0Var.f2136h = true;
                    e0Var.f2130a = false;
                    A0(j1Var, e0Var, p1Var);
                    this.D = this.f2053x;
                    View viewG = b2Var.g(iG0, i6);
                    if (viewG != null && viewG != viewB) {
                        return viewG;
                    }
                    if (O0(i6)) {
                        for (int i7 = this.f2045p - 1; i7 >= 0; i7--) {
                            View viewG2 = this.f2046q[i7].g(iG0, i6);
                            if (viewG2 != null && viewG2 != viewB) {
                                return viewG2;
                            }
                        }
                    } else {
                        for (int i8 = 0; i8 < this.f2045p; i8++) {
                            View viewG3 = this.f2046q[i8].g(iG0, i6);
                            if (viewG3 != null && viewG3 != viewB) {
                                return viewG3;
                            }
                        }
                    }
                    boolean z4 = (this.f2052w ^ true) == (i6 == -1);
                    View viewQ = q(z4 ? b2Var.c() : b2Var.d());
                    if (viewQ != null && viewQ != viewB) {
                        return viewQ;
                    }
                    if (O0(i6)) {
                        for (int i9 = this.f2045p - 1; i9 >= 0; i9--) {
                            if (i9 != b2Var.f2093e) {
                                View viewQ2 = q(z4 ? this.f2046q[i9].c() : this.f2046q[i9].d());
                                if (viewQ2 != null && viewQ2 != viewB) {
                                    return viewQ2;
                                }
                            }
                        }
                    } else {
                        for (int i10 = 0; i10 < this.f2045p; i10++) {
                            View viewQ3 = q(z4 ? this.f2046q[i10].c() : this.f2046q[i10].d());
                            if (viewQ3 != null && viewQ3 != viewB) {
                                return viewQ3;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final boolean O0(int i3) {
        if (this.f2049t == 0) {
            return (i3 == -1) != this.f2053x;
        }
        return ((i3 == -1) == this.f2053x) == L0();
    }

    @Override // androidx.recyclerview.widget.d1
    public final void P(AccessibilityEvent accessibilityEvent) {
        super.P(accessibilityEvent);
        if (v() > 0) {
            View viewC0 = C0(false);
            View viewB0 = B0(false);
            if (viewC0 == null || viewB0 == null) {
                return;
            }
            int iE = d1.E(viewC0);
            int iE2 = d1.E(viewB0);
            if (iE < iE2) {
                accessibilityEvent.setFromIndex(iE);
                accessibilityEvent.setToIndex(iE2);
            } else {
                accessibilityEvent.setFromIndex(iE2);
                accessibilityEvent.setToIndex(iE);
            }
        }
    }

    public final void P0(int i3, p1 p1Var) {
        int iF0;
        int i6;
        if (i3 > 0) {
            iF0 = G0();
            i6 = 1;
        } else {
            iF0 = F0();
            i6 = -1;
        }
        e0 e0Var = this.f2051v;
        e0Var.f2130a = true;
        W0(iF0, p1Var);
        V0(i6);
        e0Var.f2132c = iF0 + e0Var.f2133d;
        e0Var.f2131b = Math.abs(i3);
    }

    public final void Q0(j1 j1Var, e0 e0Var) {
        int iMin;
        if (!e0Var.f2130a || e0Var.f2137i) {
            return;
        }
        if (e0Var.f2131b == 0) {
            if (e0Var.f2134e == -1) {
                R0(j1Var, e0Var.f2135g);
                return;
            } else {
                S0(j1Var, e0Var.f);
                return;
            }
        }
        int i3 = 1;
        if (e0Var.f2134e == -1) {
            int i6 = e0Var.f;
            int iH = this.f2046q[0].h(i6);
            while (i3 < this.f2045p) {
                int iH2 = this.f2046q[i3].h(i6);
                if (iH2 > iH) {
                    iH = iH2;
                }
                i3++;
            }
            int i7 = i6 - iH;
            R0(j1Var, i7 < 0 ? e0Var.f2135g : e0Var.f2135g - Math.min(i7, e0Var.f2131b));
            return;
        }
        int i8 = e0Var.f2135g;
        int iF = this.f2046q[0].f(i8);
        while (i3 < this.f2045p) {
            int iF2 = this.f2046q[i3].f(i8);
            if (iF2 < iF) {
                iF = iF2;
            }
            i3++;
        }
        int i9 = iF - e0Var.f2135g;
        if (i9 < 0) {
            iMin = e0Var.f;
        } else {
            iMin = Math.min(i9, e0Var.f2131b) + e0Var.f;
        }
        S0(j1Var, iMin);
    }

    public final void R0(j1 j1Var, int i3) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            if (this.f2047r.e(viewU) < i3 || this.f2047r.n(viewU) < i3) {
                return;
            }
            x1 x1Var = (x1) viewU.getLayoutParams();
            x1Var.getClass();
            if (x1Var.f2315e.f2089a.size() == 1) {
                return;
            }
            b2 b2Var = x1Var.f2315e;
            ArrayList arrayList = b2Var.f2089a;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            x1 x1Var2 = (x1) view.getLayoutParams();
            x1Var2.f2315e = null;
            if (x1Var2.f2138a.isRemoved() || x1Var2.f2138a.isUpdated()) {
                b2Var.f2092d -= b2Var.f.f2047r.c(view);
            }
            if (size == 1) {
                b2Var.f2090b = Integer.MIN_VALUE;
            }
            b2Var.f2091c = Integer.MIN_VALUE;
            g0(viewU, j1Var);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void S(j1 j1Var, p1 p1Var, View view, o0.h hVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof x1)) {
            R(view, hVar);
            return;
        }
        x1 x1Var = (x1) layoutParams;
        if (this.f2049t == 0) {
            b2 b2Var = x1Var.f2315e;
            hVar.i(a5.e.a(b2Var != null ? b2Var.f2093e : -1, 1, -1, -1, false, false));
        } else {
            b2 b2Var2 = x1Var.f2315e;
            hVar.i(a5.e.a(-1, -1, b2Var2 != null ? b2Var2.f2093e : -1, 1, false, false));
        }
    }

    public final void S0(j1 j1Var, int i3) {
        while (v() > 0) {
            View viewU = u(0);
            if (this.f2047r.b(viewU) > i3 || this.f2047r.m(viewU) > i3) {
                return;
            }
            x1 x1Var = (x1) viewU.getLayoutParams();
            x1Var.getClass();
            if (x1Var.f2315e.f2089a.size() == 1) {
                return;
            }
            b2 b2Var = x1Var.f2315e;
            ArrayList arrayList = b2Var.f2089a;
            View view = (View) arrayList.remove(0);
            x1 x1Var2 = (x1) view.getLayoutParams();
            x1Var2.f2315e = null;
            if (arrayList.size() == 0) {
                b2Var.f2091c = Integer.MIN_VALUE;
            }
            if (x1Var2.f2138a.isRemoved() || x1Var2.f2138a.isUpdated()) {
                b2Var.f2092d -= b2Var.f.f2047r.c(view);
            }
            b2Var.f2090b = Integer.MIN_VALUE;
            g0(viewU, j1Var);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void T(int i3, int i6) {
        J0(i3, i6, 1);
    }

    public final void T0() {
        if (this.f2049t == 1 || !L0()) {
            this.f2053x = this.f2052w;
        } else {
            this.f2053x = !this.f2052w;
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void U() {
        z1 z1Var = this.B;
        int[] iArr = (int[]) z1Var.f2348a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        z1Var.f2349b = null;
        j0();
    }

    public final int U0(int i3, j1 j1Var, p1 p1Var) {
        if (v() == 0 || i3 == 0) {
            return 0;
        }
        P0(i3, p1Var);
        e0 e0Var = this.f2051v;
        int iA0 = A0(j1Var, e0Var, p1Var);
        if (e0Var.f2131b >= iA0) {
            i3 = i3 < 0 ? -iA0 : iA0;
        }
        this.f2047r.o(-i3);
        this.D = this.f2053x;
        e0Var.f2131b = 0;
        Q0(j1Var, e0Var);
        return i3;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void V(int i3, int i6) {
        J0(i3, i6, 8);
    }

    public final void V0(int i3) {
        e0 e0Var = this.f2051v;
        e0Var.f2134e = i3;
        e0Var.f2133d = this.f2053x != (i3 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void W(int i3, int i6) {
        J0(i3, i6, 2);
    }

    public final void W0(int i3, p1 p1Var) {
        int iL;
        int iL2;
        int i6;
        e0 e0Var = this.f2051v;
        boolean z4 = false;
        e0Var.f2131b = 0;
        e0Var.f2132c = i3;
        j0 j0Var = this.f2117e;
        if (j0Var == null || !j0Var.f2190e || (i6 = p1Var.f2260a) == -1) {
            iL = 0;
            iL2 = 0;
        } else {
            if (this.f2053x == (i6 < i3)) {
                iL = this.f2047r.l();
                iL2 = 0;
            } else {
                iL2 = this.f2047r.l();
                iL = 0;
            }
        }
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView == null || !recyclerView.f2011g) {
            e0Var.f2135g = this.f2047r.f() + iL;
            e0Var.f = -iL2;
        } else {
            e0Var.f = this.f2047r.k() - iL2;
            e0Var.f2135g = this.f2047r.g() + iL;
        }
        e0Var.f2136h = false;
        e0Var.f2130a = true;
        if (this.f2047r.i() == 0 && this.f2047r.f() == 0) {
            z4 = true;
        }
        e0Var.f2137i = z4;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void X(int i3, int i6) {
        J0(i3, i6, 4);
    }

    public final void X0(b2 b2Var, int i3, int i6) {
        int i7 = b2Var.f2092d;
        int i8 = b2Var.f2093e;
        if (i3 != -1) {
            int i9 = b2Var.f2091c;
            if (i9 == Integer.MIN_VALUE) {
                b2Var.a();
                i9 = b2Var.f2091c;
            }
            if (i9 - i7 >= i6) {
                this.f2054y.set(i8, false);
                return;
            }
            return;
        }
        int i10 = b2Var.f2090b;
        if (i10 == Integer.MIN_VALUE) {
            View view = (View) b2Var.f2089a.get(0);
            x1 x1Var = (x1) view.getLayoutParams();
            b2Var.f2090b = b2Var.f.f2047r.e(view);
            x1Var.getClass();
            i10 = b2Var.f2090b;
        }
        if (i10 + i7 <= i6) {
            this.f2054y.set(i8, false);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void Y(j1 j1Var, p1 p1Var) {
        N0(j1Var, p1Var, true);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void Z(p1 p1Var) {
        this.f2055z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.a();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    @Override // androidx.recyclerview.widget.o1
    public final PointF a(int i3) {
        int i6 = -1;
        if (v() != 0) {
            if ((i3 < F0()) == this.f2053x) {
                i6 = 1;
            }
        } else if (this.f2053x) {
            i6 = 1;
        }
        PointF pointF = new PointF();
        if (i6 == 0) {
            return null;
        }
        if (this.f2049t == 0) {
            pointF.x = i6;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = i6;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void a0(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.F = (SavedState) parcelable;
            j0();
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final Parcelable b0() {
        int iH;
        int iK;
        int[] iArr;
        SavedState savedState = this.F;
        if (savedState != null) {
            SavedState savedState2 = new SavedState();
            savedState2.f2062c = savedState.f2062c;
            savedState2.f2060a = savedState.f2060a;
            savedState2.f2061b = savedState.f2061b;
            savedState2.f2063d = savedState.f2063d;
            savedState2.f2064e = savedState.f2064e;
            savedState2.f = savedState.f;
            savedState2.f2066h = savedState.f2066h;
            savedState2.f2067i = savedState.f2067i;
            savedState2.f2068j = savedState.f2068j;
            savedState2.f2065g = savedState.f2065g;
            return savedState2;
        }
        SavedState savedState3 = new SavedState();
        savedState3.f2066h = this.f2052w;
        savedState3.f2067i = this.D;
        savedState3.f2068j = this.E;
        z1 z1Var = this.B;
        if (z1Var == null || (iArr = (int[]) z1Var.f2348a) == null) {
            savedState3.f2064e = 0;
        } else {
            savedState3.f = iArr;
            savedState3.f2064e = iArr.length;
            savedState3.f2065g = (ArrayList) z1Var.f2349b;
        }
        if (v() <= 0) {
            savedState3.f2060a = -1;
            savedState3.f2061b = -1;
            savedState3.f2062c = 0;
            return savedState3;
        }
        savedState3.f2060a = this.D ? G0() : F0();
        View viewB0 = this.f2053x ? B0(true) : C0(true);
        savedState3.f2061b = viewB0 != null ? d1.E(viewB0) : -1;
        int i3 = this.f2045p;
        savedState3.f2062c = i3;
        savedState3.f2063d = new int[i3];
        for (int i6 = 0; i6 < this.f2045p; i6++) {
            if (this.D) {
                iH = this.f2046q[i6].f(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iK = this.f2047r.g();
                    iH -= iK;
                }
            } else {
                iH = this.f2046q[i6].h(Integer.MIN_VALUE);
                if (iH != Integer.MIN_VALUE) {
                    iK = this.f2047r.k();
                    iH -= iK;
                }
            }
            savedState3.f2063d[i6] = iH;
        }
        return savedState3;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void c(String str) {
        if (this.F == null) {
            super.c(str);
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final void c0(int i3) {
        if (i3 == 0) {
            y0();
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean d() {
        return this.f2049t == 0;
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean e() {
        return this.f2049t == 1;
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean f(e1 e1Var) {
        return e1Var instanceof x1;
    }

    @Override // androidx.recyclerview.widget.d1
    public final void h(int i3, int i6, p1 p1Var, a0 a0Var) {
        e0 e0Var;
        int iF;
        int iH;
        if (this.f2049t != 0) {
            i3 = i6;
        }
        if (v() == 0 || i3 == 0) {
            return;
        }
        P0(i3, p1Var);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.f2045p) {
            this.J = new int[this.f2045p];
        }
        int i7 = 0;
        int i8 = 0;
        while (true) {
            int i9 = this.f2045p;
            e0Var = this.f2051v;
            if (i7 >= i9) {
                break;
            }
            if (e0Var.f2133d == -1) {
                iF = e0Var.f;
                iH = this.f2046q[i7].h(iF);
            } else {
                iF = this.f2046q[i7].f(e0Var.f2135g);
                iH = e0Var.f2135g;
            }
            int i10 = iF - iH;
            if (i10 >= 0) {
                this.J[i8] = i10;
                i8++;
            }
            i7++;
        }
        Arrays.sort(this.J, 0, i8);
        for (int i11 = 0; i11 < i8; i11++) {
            int i12 = e0Var.f2132c;
            if (i12 < 0 || i12 >= p1Var.b()) {
                return;
            }
            a0Var.a(e0Var.f2132c, this.J[i11]);
            e0Var.f2132c += e0Var.f2133d;
        }
    }

    @Override // androidx.recyclerview.widget.d1
    public final int j(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z4 = !this.I;
        return d.a(p1Var, this.f2047r, C0(z4), B0(z4), this, this.I);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int k(p1 p1Var) {
        return z0(p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int k0(int i3, j1 j1Var, p1 p1Var) {
        return U0(i3, j1Var, p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int l(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z4 = !this.I;
        return d.c(p1Var, this.f2047r, C0(z4), B0(z4), this, this.I);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void l0(int i3) {
        SavedState savedState = this.F;
        if (savedState != null && savedState.f2060a != i3) {
            savedState.f2063d = null;
            savedState.f2062c = 0;
            savedState.f2060a = -1;
            savedState.f2061b = -1;
        }
        this.f2055z = i3;
        this.A = Integer.MIN_VALUE;
        j0();
    }

    @Override // androidx.recyclerview.widget.d1
    public final int m(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z4 = !this.I;
        return d.a(p1Var, this.f2047r, C0(z4), B0(z4), this, this.I);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int m0(int i3, j1 j1Var, p1 p1Var) {
        return U0(i3, j1Var, p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int n(p1 p1Var) {
        return z0(p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int o(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z4 = !this.I;
        return d.c(p1Var, this.f2047r, C0(z4), B0(z4), this, this.I);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void p0(Rect rect, int i3, int i6) {
        int iG;
        int iG2;
        int iC = C() + B();
        int iA = A() + D();
        int i7 = this.f2049t;
        int i8 = this.f2045p;
        if (i7 == 1) {
            int iHeight = rect.height() + iA;
            RecyclerView recyclerView = this.f2114b;
            WeakHashMap weakHashMap = n0.a1.f9068a;
            iG2 = d1.g(i6, iHeight, n0.i0.d(recyclerView));
            iG = d1.g(i3, (this.f2050u * i8) + iC, n0.i0.e(this.f2114b));
        } else {
            int iWidth = rect.width() + iC;
            RecyclerView recyclerView2 = this.f2114b;
            WeakHashMap weakHashMap2 = n0.a1.f9068a;
            iG = d1.g(i3, iWidth, n0.i0.e(recyclerView2));
            iG2 = d1.g(i6, (this.f2050u * i8) + iA, n0.i0.d(this.f2114b));
        }
        this.f2114b.setMeasuredDimension(iG, iG2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 r() {
        return this.f2049t == 0 ? new x1(-2, -1) : new x1(-1, -2);
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 s(Context context, AttributeSet attributeSet) {
        return new x1(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.d1
    public final e1 t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new x1((ViewGroup.MarginLayoutParams) layoutParams) : new x1(layoutParams);
    }

    @Override // androidx.recyclerview.widget.d1
    public final void v0(RecyclerView recyclerView, int i3) {
        j0 j0Var = new j0(recyclerView.getContext());
        j0Var.f2186a = i3;
        w0(j0Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final int x(j1 j1Var, p1 p1Var) {
        return this.f2049t == 1 ? this.f2045p : super.x(j1Var, p1Var);
    }

    @Override // androidx.recyclerview.widget.d1
    public final boolean x0() {
        return this.F == null;
    }

    public final boolean y0() {
        int iF0;
        if (v() != 0 && this.C != 0 && this.f2118g) {
            if (this.f2053x) {
                iF0 = G0();
                F0();
            } else {
                iF0 = F0();
                G0();
            }
            if (iF0 == 0 && K0() != null) {
                z1 z1Var = this.B;
                int[] iArr = (int[]) z1Var.f2348a;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                z1Var.f2349b = null;
                this.f = true;
                j0();
                return true;
            }
        }
        return false;
    }

    public final int z0(p1 p1Var) {
        if (v() == 0) {
            return 0;
        }
        boolean z4 = !this.I;
        return d.b(p1Var, this.f2047r, C0(z4), B0(z4), this, this.I, this.f2053x);
    }
}
