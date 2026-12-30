package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.bluetrum.fota.OtaConstants;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.app.u0 f2113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f2114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z1 f2115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z1 f2116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j0 f2117e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2122k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2123l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2124n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2125o;

    public d1() {
        b1 b1Var = new b1(this, 0);
        b1 b1Var2 = new b1(this, 1);
        this.f2115c = new z1(b1Var);
        this.f2116d = new z1(b1Var2);
        this.f = false;
        this.f2118g = false;
        this.f2119h = true;
        this.f2120i = true;
    }

    public static int E(View view) {
        return ((e1) view.getLayoutParams()).f2138a.getLayoutPosition();
    }

    public static c1 F(Context context, AttributeSet attributeSet, int i3, int i6) {
        c1 c1Var = new c1();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e1.a.f8397a, i3, i6);
        c1Var.f2100a = typedArrayObtainStyledAttributes.getInt(0, 1);
        c1Var.f2101b = typedArrayObtainStyledAttributes.getInt(10, 1);
        c1Var.f2102c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        c1Var.f2103d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return c1Var;
    }

    public static boolean J(int i3, int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (i7 > 0 && i3 != i7) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i3;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i3;
        }
        return true;
    }

    public static void K(View view, int i3, int i6, int i7, int i8) {
        e1 e1Var = (e1) view.getLayoutParams();
        Rect rect = e1Var.f2139b;
        view.layout(i3 + rect.left + ((ViewGroup.MarginLayoutParams) e1Var).leftMargin, i6 + rect.top + ((ViewGroup.MarginLayoutParams) e1Var).topMargin, (i7 - rect.right) - ((ViewGroup.MarginLayoutParams) e1Var).rightMargin, (i8 - rect.bottom) - ((ViewGroup.MarginLayoutParams) e1Var).bottomMargin);
    }

    public static int g(int i3, int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? Math.max(i6, i7) : size;
        }
        return Math.min(size, Math.max(i6, i7));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:5:0x0010  */
    public static int w(int i3, int i6, int i7, int i8, boolean z4) {
        int iMax = Math.max(0, i3 - i7);
        if (z4) {
            if (i8 >= 0) {
                i6 = 1073741824;
            } else if (i8 != -1 || (i6 != Integer.MIN_VALUE && (i6 == 0 || i6 != 1073741824))) {
                i6 = 0;
                i8 = 0;
            } else {
                i8 = iMax;
            }
        } else if (i8 >= 0) {
            i6 = 1073741824;
        } else if (i8 == -1) {
            i8 = iMax;
        } else if (i8 != -2) {
            i6 = 0;
            i8 = 0;
        } else if (i6 == Integer.MIN_VALUE || i6 == 1073741824) {
            i8 = iMax;
            i6 = Integer.MIN_VALUE;
        } else {
            i8 = iMax;
            i6 = 0;
        }
        return View.MeasureSpec.makeMeasureSpec(i8, i6);
    }

    public final int A() {
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public final int B() {
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public final int C() {
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public final int D() {
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int G(j1 j1Var, p1 p1Var) {
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView == null || recyclerView.f2020l == null || !e()) {
            return 1;
        }
        return this.f2114b.f2020l.getItemCount();
    }

    public final void H(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((e1) view.getLayoutParams()).f2139b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f2114b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f2114b.f2018k;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public boolean I() {
        return false;
    }

    public void L(int i3) {
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView != null) {
            int iW = recyclerView.f2008e.w();
            for (int i6 = 0; i6 < iW; i6++) {
                recyclerView.f2008e.v(i6).offsetLeftAndRight(i3);
            }
        }
    }

    public void M(int i3) {
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView != null) {
            int iW = recyclerView.f2008e.w();
            for (int i6 = 0; i6 < iW; i6++) {
                recyclerView.f2008e.v(i6).offsetTopAndBottom(i3);
            }
        }
    }

    public View O(View view, int i3, j1 j1Var, p1 p1Var) {
        return null;
    }

    public void P(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f2114b;
        j1 j1Var = recyclerView.f2002b;
        p1 p1Var = recyclerView.f2012g0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z4 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f2114b.canScrollVertically(-1) && !this.f2114b.canScrollHorizontally(-1) && !this.f2114b.canScrollHorizontally(1)) {
            z4 = false;
        }
        accessibilityEvent.setScrollable(z4);
        t0 t0Var = this.f2114b.f2020l;
        if (t0Var != null) {
            accessibilityEvent.setItemCount(t0Var.getItemCount());
        }
    }

    public void Q(j1 j1Var, p1 p1Var, o0.h hVar) {
        if (this.f2114b.canScrollVertically(-1) || this.f2114b.canScrollHorizontally(-1)) {
            hVar.a(8192);
            hVar.o(true);
        }
        if (this.f2114b.canScrollVertically(1) || this.f2114b.canScrollHorizontally(1)) {
            hVar.a(OtaConstants.DEFAULT_BLOCK_SIZE);
            hVar.o(true);
        }
        hVar.f9378a.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) d.a.a(G(j1Var, p1Var), x(j1Var, p1Var), 0).f8249a);
    }

    public final void R(View view, o0.h hVar) {
        s1 s1VarJ = RecyclerView.J(view);
        if (s1VarJ == null || s1VarJ.isRemoved()) {
            return;
        }
        androidx.appcompat.app.u0 u0Var = this.f2113a;
        if (((ArrayList) u0Var.f424d).contains(s1VarJ.itemView)) {
            return;
        }
        RecyclerView recyclerView = this.f2114b;
        S(recyclerView.f2002b, recyclerView.f2012g0, view, hVar);
    }

    public void S(j1 j1Var, p1 p1Var, View view, o0.h hVar) {
        hVar.i(a5.e.a(e() ? E(view) : 0, 1, d() ? E(view) : 0, 1, false, false));
    }

    public abstract void Y(j1 j1Var, p1 p1Var);

    public abstract void Z(p1 p1Var);

    public void a0(Parcelable parcelable) {
    }

    public final void b(View view, int i3, boolean z4) {
        s1 s1VarJ = RecyclerView.J(view);
        if (z4 || s1VarJ.isRemoved()) {
            p.k kVar = (p.k) this.f2114b.f.f2348a;
            d2 d2VarA = (d2) kVar.getOrDefault(s1VarJ, null);
            if (d2VarA == null) {
                d2VarA = d2.a();
                kVar.put(s1VarJ, d2VarA);
            }
            d2VarA.f2127a |= 1;
        } else {
            this.f2114b.f.j(s1VarJ);
        }
        e1 e1Var = (e1) view.getLayoutParams();
        if (s1VarJ.wasReturnedFromScrap() || s1VarJ.isScrap()) {
            if (s1VarJ.isScrap()) {
                s1VarJ.unScrap();
            } else {
                s1VarJ.clearReturnedFromScrapFlag();
            }
            this.f2113a.m(view, i3, view.getLayoutParams(), false);
        } else {
            if (view.getParent() == this.f2114b) {
                androidx.appcompat.app.u0 u0Var = this.f2113a;
                i iVar = (i) u0Var.f423c;
                int iIndexOfChild = ((s0) u0Var.f422b).f2287a.indexOfChild(view);
                int iB = (iIndexOfChild == -1 || iVar.d(iIndexOfChild)) ? -1 : iIndexOfChild - iVar.b(iIndexOfChild);
                if (i3 == -1) {
                    i3 = this.f2113a.w();
                }
                if (iB == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f2114b.indexOfChild(view) + this.f2114b.z());
                }
                if (iB != i3) {
                    d1 d1Var = this.f2114b.m;
                    View viewU = d1Var.u(iB);
                    if (viewU == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + d1Var.f2114b.toString());
                    }
                    d1Var.u(iB);
                    d1Var.f2113a.q(iB);
                    e1 e1Var2 = (e1) viewU.getLayoutParams();
                    s1 s1VarJ2 = RecyclerView.J(viewU);
                    if (s1VarJ2.isRemoved()) {
                        p.k kVar2 = (p.k) d1Var.f2114b.f.f2348a;
                        d2 d2VarA2 = (d2) kVar2.getOrDefault(s1VarJ2, null);
                        if (d2VarA2 == null) {
                            d2VarA2 = d2.a();
                            kVar2.put(s1VarJ2, d2VarA2);
                        }
                        d2VarA2.f2127a = 1 | d2VarA2.f2127a;
                    } else {
                        d1Var.f2114b.f.j(s1VarJ2);
                    }
                    d1Var.f2113a.m(viewU, i3, e1Var2, s1VarJ2.isRemoved());
                }
            } else {
                this.f2113a.l(view, i3, false);
                e1Var.f2140c = true;
                j0 j0Var = this.f2117e;
                if (j0Var != null && j0Var.f2190e) {
                    j0Var.f2187b.getClass();
                    s1 s1VarJ3 = RecyclerView.J(view);
                    if ((s1VarJ3 != null ? s1VarJ3.getLayoutPosition() : -1) == j0Var.f2186a) {
                        j0Var.f = view;
                    }
                }
            }
        }
        if (e1Var.f2141d) {
            s1VarJ.itemView.invalidate();
            e1Var.f2141d = false;
        }
    }

    public Parcelable b0() {
        return null;
    }

    public void c(String str) {
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView != null) {
            recyclerView.i(str);
        }
    }

    public void c0(int i3) {
    }

    public abstract boolean d();

    /* JADX WARN: Code duplicated, block: B:17:0x003f A[PHI: r2
  0x003f: PHI (r2v8 int) = (r2v4 int), (r2v12 int) binds: [B:23:0x005b, B:15:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean d0(j1 j1Var, p1 p1Var, int i3, Bundle bundle) {
        int iD;
        int iB;
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView != null) {
            if (i3 == 4096) {
                iD = recyclerView.canScrollVertically(1) ? (this.f2125o - D()) - A() : 0;
                if (this.f2114b.canScrollHorizontally(1)) {
                    iB = (this.f2124n - B()) - C();
                } else {
                    iB = 0;
                }
            } else if (i3 != 8192) {
                iD = 0;
                iB = 0;
            } else {
                iD = recyclerView.canScrollVertically(-1) ? -((this.f2125o - D()) - A()) : 0;
                if (this.f2114b.canScrollHorizontally(-1)) {
                    iB = -((this.f2124n - B()) - C());
                } else {
                    iB = 0;
                }
            }
            if (iD != 0 || iB != 0) {
                this.f2114b.c0(iB, iD, true);
                return true;
            }
        }
        return false;
    }

    public boolean e() {
        return false;
    }

    public final void e0(j1 j1Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            if (!RecyclerView.J(u(iV)).shouldIgnore()) {
                View viewU = u(iV);
                h0(iV);
                j1Var.f(viewU);
            }
        }
    }

    public boolean f(e1 e1Var) {
        return e1Var != null;
    }

    public final void f0(j1 j1Var) {
        ArrayList arrayList = j1Var.f2200a;
        int size = arrayList.size();
        for (int i3 = size - 1; i3 >= 0; i3--) {
            View view = ((s1) arrayList.get(i3)).itemView;
            s1 s1VarJ = RecyclerView.J(view);
            if (!s1VarJ.shouldIgnore()) {
                s1VarJ.setIsRecyclable(false);
                if (s1VarJ.isTmpDetached()) {
                    this.f2114b.removeDetachedView(view, false);
                }
                z0 z0Var = this.f2114b.K;
                if (z0Var != null) {
                    z0Var.d(s1VarJ);
                }
                s1VarJ.setIsRecyclable(true);
                s1 s1VarJ2 = RecyclerView.J(view);
                s1VarJ2.mScrapContainer = null;
                s1VarJ2.mInChangeScrap = false;
                s1VarJ2.clearReturnedFromScrapFlag();
                j1Var.g(s1VarJ2);
            }
        }
        arrayList.clear();
        ArrayList arrayList2 = j1Var.f2201b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f2114b.invalidate();
        }
    }

    public final void g0(View view, j1 j1Var) {
        androidx.appcompat.app.u0 u0Var = this.f2113a;
        s0 s0Var = (s0) u0Var.f422b;
        int iIndexOfChild = s0Var.f2287a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (((i) u0Var.f423c).f(iIndexOfChild)) {
                u0Var.N(view);
            }
            s0Var.h(iIndexOfChild);
        }
        j1Var.f(view);
    }

    public final void h0(int i3) {
        if (u(i3) != null) {
            androidx.appcompat.app.u0 u0Var = this.f2113a;
            int iB = u0Var.B(i3);
            s0 s0Var = (s0) u0Var.f422b;
            View childAt = s0Var.f2287a.getChildAt(iB);
            if (childAt == null) {
                return;
            }
            if (((i) u0Var.f423c).f(iB)) {
                u0Var.N(childAt);
            }
            s0Var.h(iB);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    public boolean i0(RecyclerView recyclerView, View view, Rect rect, boolean z4, boolean z6) {
        int iB = B();
        int iD = D();
        int iC = this.f2124n - C();
        int iA = this.f2125o - A();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i3 = left - iB;
        int iMin = Math.min(0, i3);
        int i6 = top - iD;
        int iMin2 = Math.min(0, i6);
        int i7 = iWidth - iC;
        int iMax = Math.max(0, i7);
        int iMax2 = Math.max(0, iHeight - iA);
        if (z() != 1) {
            if (iMin == 0) {
                iMin = Math.min(i3, iMax);
            }
            iMax = iMin;
        } else if (iMax == 0) {
            iMax = Math.max(iMin, i7);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i6, iMax2);
        }
        int[] iArr = {iMax, iMin2};
        int i8 = iArr[0];
        int i9 = iArr[1];
        if (z6) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild != null) {
                int iB2 = B();
                int iD2 = D();
                int iC2 = this.f2124n - C();
                int iA2 = this.f2125o - A();
                Rect rect2 = this.f2114b.f2015i;
                y(focusedChild, rect2);
                if (rect2.left - i8 < iC2 && rect2.right - i8 > iB2 && rect2.top - i9 < iA2 && rect2.bottom - i9 > iD2) {
                    if (i8 == 0) {
                    }
                    if (z4) {
                        recyclerView.scrollBy(i8, i9);
                        return true;
                    }
                    recyclerView.c0(i8, i9, false);
                    return true;
                }
            }
        } else if (i8 == 0 || i9 != 0) {
            if (z4) {
                recyclerView.scrollBy(i8, i9);
                return true;
            }
            recyclerView.c0(i8, i9, false);
            return true;
        }
        return false;
    }

    public abstract int j(p1 p1Var);

    public final void j0() {
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public abstract int k(p1 p1Var);

    public abstract int k0(int i3, j1 j1Var, p1 p1Var);

    public abstract int l(p1 p1Var);

    public abstract void l0(int i3);

    public int m(p1 p1Var) {
        return 0;
    }

    public int m0(int i3, j1 j1Var, p1 p1Var) {
        return 0;
    }

    public int n(p1 p1Var) {
        return 0;
    }

    public final void n0(RecyclerView recyclerView) {
        o0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    public int o(p1 p1Var) {
        return 0;
    }

    public final void o0(int i3, int i6) {
        this.f2124n = View.MeasureSpec.getSize(i3);
        int mode = View.MeasureSpec.getMode(i3);
        this.f2123l = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.f1997w0;
        }
        this.f2125o = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i6);
        this.m = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.f1997w0;
        }
    }

    public final void p(j1 j1Var) {
        for (int iV = v() - 1; iV >= 0; iV--) {
            View viewU = u(iV);
            s1 s1VarJ = RecyclerView.J(viewU);
            if (!s1VarJ.shouldIgnore()) {
                if (!s1VarJ.isInvalid() || s1VarJ.isRemoved() || this.f2114b.f2020l.hasStableIds()) {
                    u(iV);
                    this.f2113a.q(iV);
                    j1Var.h(viewU);
                    this.f2114b.f.j(s1VarJ);
                } else {
                    h0(iV);
                    j1Var.g(s1VarJ);
                }
            }
        }
    }

    public void p0(Rect rect, int i3, int i6) {
        int iC = C() + B() + rect.width();
        int iA = A() + D() + rect.height();
        RecyclerView recyclerView = this.f2114b;
        WeakHashMap weakHashMap = n0.a1.f9068a;
        this.f2114b.setMeasuredDimension(g(i3, iC, n0.i0.e(recyclerView)), g(i6, iA, n0.i0.d(this.f2114b)));
    }

    public View q(int i3) {
        int iV = v();
        for (int i6 = 0; i6 < iV; i6++) {
            View viewU = u(i6);
            s1 s1VarJ = RecyclerView.J(viewU);
            if (s1VarJ != null && s1VarJ.getLayoutPosition() == i3 && !s1VarJ.shouldIgnore() && (this.f2114b.f2012g0.f2265g || !s1VarJ.isRemoved())) {
                return viewU;
            }
        }
        return null;
    }

    public final void q0(int i3, int i6) {
        int iV = v();
        if (iV == 0) {
            this.f2114b.n(i3, i6);
            return;
        }
        int i7 = Integer.MIN_VALUE;
        int i8 = Integer.MAX_VALUE;
        int i9 = Integer.MIN_VALUE;
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < iV; i11++) {
            View viewU = u(i11);
            Rect rect = this.f2114b.f2015i;
            y(viewU, rect);
            int i12 = rect.left;
            if (i12 < i10) {
                i10 = i12;
            }
            int i13 = rect.right;
            if (i13 > i7) {
                i7 = i13;
            }
            int i14 = rect.top;
            if (i14 < i8) {
                i8 = i14;
            }
            int i15 = rect.bottom;
            if (i15 > i9) {
                i9 = i15;
            }
        }
        this.f2114b.f2015i.set(i10, i8, i7, i9);
        p0(this.f2114b.f2015i, i3, i6);
    }

    public abstract e1 r();

    public final void r0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f2114b = null;
            this.f2113a = null;
            this.f2124n = 0;
            this.f2125o = 0;
        } else {
            this.f2114b = recyclerView;
            this.f2113a = recyclerView.f2008e;
            this.f2124n = recyclerView.getWidth();
            this.f2125o = recyclerView.getHeight();
        }
        this.f2123l = 1073741824;
        this.m = 1073741824;
    }

    public e1 s(Context context, AttributeSet attributeSet) {
        return new e1(context, attributeSet);
    }

    public final boolean s0(View view, int i3, int i6, e1 e1Var) {
        return (!view.isLayoutRequested() && this.f2119h && J(view.getWidth(), i3, ((ViewGroup.MarginLayoutParams) e1Var).width) && J(view.getHeight(), i6, ((ViewGroup.MarginLayoutParams) e1Var).height)) ? false : true;
    }

    public e1 t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e1) {
            return new e1((e1) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e1((ViewGroup.MarginLayoutParams) layoutParams) : new e1(layoutParams);
    }

    public boolean t0() {
        return false;
    }

    public final View u(int i3) {
        androidx.appcompat.app.u0 u0Var = this.f2113a;
        if (u0Var != null) {
            return u0Var.v(i3);
        }
        return null;
    }

    public final boolean u0(View view, int i3, int i6, e1 e1Var) {
        return (this.f2119h && J(view.getMeasuredWidth(), i3, ((ViewGroup.MarginLayoutParams) e1Var).width) && J(view.getMeasuredHeight(), i6, ((ViewGroup.MarginLayoutParams) e1Var).height)) ? false : true;
    }

    public final int v() {
        androidx.appcompat.app.u0 u0Var = this.f2113a;
        if (u0Var != null) {
            return u0Var.w();
        }
        return 0;
    }

    public abstract void v0(RecyclerView recyclerView, int i3);

    public final void w0(j0 j0Var) {
        j0 j0Var2 = this.f2117e;
        if (j0Var2 != null && j0Var != j0Var2 && j0Var2.f2190e) {
            j0Var2.h();
        }
        this.f2117e = j0Var;
        RecyclerView recyclerView = this.f2114b;
        r1 r1Var = recyclerView.f2007d0;
        r1Var.f2286g.removeCallbacks(r1Var);
        r1Var.f2283c.abortAnimation();
        if (j0Var.f2192h) {
            Log.w("RecyclerView", "An instance of " + j0Var.getClass().getSimpleName() + " was started more than once. Each instance of" + j0Var.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        j0Var.f2187b = recyclerView;
        j0Var.f2188c = this;
        int i3 = j0Var.f2186a;
        if (i3 == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.f2012g0.f2260a = i3;
        j0Var.f2190e = true;
        j0Var.f2189d = true;
        j0Var.f = recyclerView.m.q(i3);
        j0Var.f2187b.f2007d0.a();
        j0Var.f2192h = true;
    }

    public int x(j1 j1Var, p1 p1Var) {
        RecyclerView recyclerView = this.f2114b;
        if (recyclerView == null || recyclerView.f2020l == null || !d()) {
            return 1;
        }
        return this.f2114b.f2020l.getItemCount();
    }

    public boolean x0() {
        return false;
    }

    public void y(View view, Rect rect) {
        int[] iArr = RecyclerView.f1997w0;
        e1 e1Var = (e1) view.getLayoutParams();
        Rect rect2 = e1Var.f2139b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) e1Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) e1Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) e1Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) e1Var).bottomMargin);
    }

    public final int z() {
        RecyclerView recyclerView = this.f2114b;
        WeakHashMap weakHashMap = n0.a1.f9068a;
        return n0.j0.d(recyclerView);
    }

    public void U() {
    }

    public void N(RecyclerView recyclerView) {
    }

    public void T(int i3, int i6) {
    }

    public void V(int i3, int i6) {
    }

    public void W(int i3, int i6) {
    }

    public void X(int i3, int i6) {
    }

    public void i(int i3, a0 a0Var) {
    }

    public void h(int i3, int i6, p1 p1Var, a0 a0Var) {
    }
}
