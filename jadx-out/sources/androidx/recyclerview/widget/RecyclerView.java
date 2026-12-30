package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.customview.view.AbsSavedState;
import com.yscoco.lib.util.LicenseUtil;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements n0.u {

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final int[] f1997w0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final Class[] f1998x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final r0 f1999y0;
    public ArrayList A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public x0 F;
    public EdgeEffect G;
    public EdgeEffect H;
    public EdgeEffect I;
    public EdgeEffect J;
    public z0 K;
    public int L;
    public int M;
    public VelocityTracker N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public f1 T;
    public final int U;
    public final int V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f2000a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final float f2001a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j1 f2002b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float f2003b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SavedState f2004c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f2005c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f2006d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final r1 f2007d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.appcompat.app.u0 f2008e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public c0 f2009e0;
    public final z1 f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final a0 f2010f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2011g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final p1 f2012g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f2013h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public g1 f2014h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f2015i;
    public ArrayList i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f2016j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f2017j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f2018k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f2019k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public t0 f2020l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final s0 f2021l0;
    public d1 m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f2022m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f2023n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public u1 f2024n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f2025o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int[] f2026o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public z f2027p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public n0.v f2028p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2029q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final int[] f2030q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2031r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final int[] f2032r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2033s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final int[] f2034s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f2035t;
    public final ArrayList t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2036u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final q0 f2037u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2038v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final s0 f2039v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f2040w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2041x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2042y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final AccessibilityManager f2043z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new m1();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Parcelable f2044c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2044c = parcel.readParcelable(classLoader == null ? d1.class.getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeParcelable(this.f2044c, 0);
        }
    }

    static {
        Class cls = Integer.TYPE;
        f1998x0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f1999y0 = new r0();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public static RecyclerView E(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            RecyclerView recyclerViewE = E(viewGroup.getChildAt(i3));
            if (recyclerViewE != null) {
                return recyclerViewE;
            }
        }
        return null;
    }

    public static s1 J(View view) {
        if (view == null) {
            return null;
        }
        return ((e1) view.getLayoutParams()).f2138a;
    }

    private n0.v getScrollingChildHelper() {
        if (this.f2028p0 == null) {
            this.f2028p0 = new n0.v(this);
        }
        return this.f2028p0;
    }

    public static void j(s1 s1Var) {
        WeakReference<RecyclerView> weakReference = s1Var.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == s1Var.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            s1Var.mNestedRecyclerView = null;
        }
    }

    public final void A(p1 p1Var) {
        if (getScrollState() != 2) {
            p1Var.getClass();
            return;
        }
        OverScroller overScroller = this.f2007d0.f2283c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        p1Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final View B(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[SYNTHETIC] */
    public final boolean C(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList arrayList = this.f2025o;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            z zVar = (z) arrayList.get(i3);
            int i6 = zVar.f2338v;
            if (i6 == 1) {
                boolean zD = zVar.d(motionEvent.getX(), motionEvent.getY());
                boolean zC = zVar.c(motionEvent.getX(), motionEvent.getY());
                if (motionEvent.getAction() == 0 && (zD || zC)) {
                    if (zC) {
                        zVar.f2339w = 1;
                        zVar.f2332p = (int) motionEvent.getX();
                    } else if (zD) {
                        zVar.f2339w = 2;
                        zVar.m = (int) motionEvent.getY();
                    }
                    zVar.f(2);
                    if (action != 3) {
                        this.f2027p = zVar;
                        return true;
                    }
                }
            } else if (i6 != 2) {
                continue;
            } else if (action != 3) {
                this.f2027p = zVar;
                return true;
            }
        }
        return false;
    }

    public final void D(int[] iArr) {
        int iW = this.f2008e.w();
        if (iW == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i3 = Integer.MAX_VALUE;
        int i6 = Integer.MIN_VALUE;
        for (int i7 = 0; i7 < iW; i7++) {
            s1 s1VarJ = J(this.f2008e.v(i7));
            if (!s1VarJ.shouldIgnore()) {
                int layoutPosition = s1VarJ.getLayoutPosition();
                if (layoutPosition < i3) {
                    i3 = layoutPosition;
                }
                if (layoutPosition > i6) {
                    i6 = layoutPosition;
                }
            }
        }
        iArr[0] = i3;
        iArr[1] = i6;
    }

    public final s1 F(int i3) {
        s1 s1Var = null;
        if (this.B) {
            return null;
        }
        int iE = this.f2008e.E();
        for (int i6 = 0; i6 < iE; i6++) {
            s1 s1VarJ = J(this.f2008e.D(i6));
            if (s1VarJ != null && !s1VarJ.isRemoved() && G(s1VarJ) == i3) {
                if (!((ArrayList) this.f2008e.f424d).contains(s1VarJ.itemView)) {
                    return s1VarJ;
                }
                s1Var = s1VarJ;
            }
        }
        return s1Var;
    }

    public final int G(s1 s1Var) {
        if (s1Var.hasAnyOfTheFlags(524) || !s1Var.isBound()) {
            return -1;
        }
        int i3 = s1Var.mPosition;
        ArrayList arrayList = (ArrayList) this.f2006d.f2079c;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            a aVar = (a) arrayList.get(i6);
            int i7 = aVar.f2069a;
            if (i7 != 1) {
                if (i7 == 2) {
                    int i8 = aVar.f2070b;
                    if (i8 <= i3) {
                        int i9 = aVar.f2072d;
                        if (i8 + i9 > i3) {
                            return -1;
                        }
                        i3 -= i9;
                    } else {
                        continue;
                    }
                } else if (i7 == 8) {
                    int i10 = aVar.f2070b;
                    if (i10 == i3) {
                        i3 = aVar.f2072d;
                    } else {
                        if (i10 < i3) {
                            i3--;
                        }
                        if (aVar.f2072d <= i3) {
                            i3++;
                        }
                    }
                }
            } else if (aVar.f2070b <= i3) {
                i3 += aVar.f2072d;
            }
        }
        return i3;
    }

    public final long H(s1 s1Var) {
        return this.f2020l.hasStableIds() ? s1Var.getItemId() : s1Var.mPosition;
    }

    public final s1 I(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return J(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final Rect K(View view) {
        e1 e1Var = (e1) view.getLayoutParams();
        boolean z4 = e1Var.f2140c;
        Rect rect = e1Var.f2139b;
        if (!z4 || (this.f2012g0.f2265g && (e1Var.f2138a.isUpdated() || e1Var.f2138a.isInvalid()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.f2023n;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            Rect rect2 = this.f2015i;
            rect2.set(0, 0, 0, 0);
            ((a1) arrayList.get(i3)).getClass();
            ((e1) view.getLayoutParams()).f2138a.getLayoutPosition();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        e1Var.f2140c = false;
        return rect;
    }

    public final boolean L() {
        return !this.f2033s || this.B || this.f2006d.h();
    }

    public final boolean M() {
        return this.D > 0;
    }

    public final void N(int i3) {
        if (this.m == null) {
            return;
        }
        setScrollState(2);
        this.m.l0(i3);
        awakenScrollBars();
    }

    public final void O() {
        int iE = this.f2008e.E();
        for (int i3 = 0; i3 < iE; i3++) {
            ((e1) this.f2008e.D(i3).getLayoutParams()).f2140c = true;
        }
        ArrayList arrayList = this.f2002b.f2202c;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            e1 e1Var = (e1) ((s1) arrayList.get(i6)).itemView.getLayoutParams();
            if (e1Var != null) {
                e1Var.f2140c = true;
            }
        }
    }

    public final void P(int i3, int i6, boolean z4) {
        int i7 = i3 + i6;
        int iE = this.f2008e.E();
        for (int i8 = 0; i8 < iE; i8++) {
            s1 s1VarJ = J(this.f2008e.D(i8));
            if (s1VarJ != null && !s1VarJ.shouldIgnore()) {
                int i9 = s1VarJ.mPosition;
                p1 p1Var = this.f2012g0;
                if (i9 >= i7) {
                    s1VarJ.offsetPosition(-i6, z4);
                    p1Var.f = true;
                } else if (i9 >= i3) {
                    s1VarJ.flagRemovedAndOffsetPosition(i3 - 1, -i6, z4);
                    p1Var.f = true;
                }
            }
        }
        j1 j1Var = this.f2002b;
        ArrayList arrayList = j1Var.f2202c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            s1 s1Var = (s1) arrayList.get(size);
            if (s1Var != null) {
                int i10 = s1Var.mPosition;
                if (i10 >= i7) {
                    s1Var.offsetPosition(-i6, z4);
                } else if (i10 >= i3) {
                    s1Var.addFlags(8);
                    j1Var.e(size);
                }
            }
        }
        requestLayout();
    }

    public final void Q() {
        this.D++;
    }

    public final void R(boolean z4) {
        int i3;
        AccessibilityManager accessibilityManager;
        int i6 = this.D - 1;
        this.D = i6;
        if (i6 < 1) {
            this.D = 0;
            if (z4) {
                int i7 = this.f2041x;
                this.f2041x = 0;
                if (i7 != 0 && (accessibilityManager = this.f2043z) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    o0.b.b(accessibilityEventObtain, i7);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.t0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    s1 s1Var = (s1) arrayList.get(size);
                    if (s1Var.itemView.getParent() == this && !s1Var.shouldIgnore() && (i3 = s1Var.mPendingAccessibilityState) != -1) {
                        View view = s1Var.itemView;
                        WeakHashMap weakHashMap = n0.a1.f9068a;
                        n0.i0.s(view, i3);
                        s1Var.mPendingAccessibilityState = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void S(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.M) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.M = motionEvent.getPointerId(i3);
            int x6 = (int) (motionEvent.getX(i3) + 0.5f);
            this.Q = x6;
            this.O = x6;
            int y6 = (int) (motionEvent.getY(i3) + 0.5f);
            this.R = y6;
            this.P = y6;
        }
    }

    public final void T() {
        if (this.f2022m0 || !this.f2029q) {
            return;
        }
        WeakHashMap weakHashMap = n0.a1.f9068a;
        n0.i0.m(this, this.f2037u0);
        this.f2022m0 = true;
    }

    public final void U() {
        boolean z4;
        boolean z6 = false;
        if (this.B) {
            b bVar = this.f2006d;
            bVar.l((ArrayList) bVar.f2079c);
            bVar.l((ArrayList) bVar.f2080d);
            bVar.f2077a = 0;
            if (this.C) {
                this.m.U();
            }
        }
        if (this.K == null || !this.m.x0()) {
            this.f2006d.c();
        } else {
            this.f2006d.k();
        }
        boolean z7 = this.f2017j0 || this.f2019k0;
        boolean z8 = this.f2033s && this.K != null && ((z4 = this.B) || z7 || this.m.f) && (!z4 || this.f2020l.hasStableIds());
        p1 p1Var = this.f2012g0;
        p1Var.f2268j = z8;
        if (z8 && z7 && !this.B && this.K != null && this.m.x0()) {
            z6 = true;
        }
        p1Var.f2269k = z6;
    }

    public final void V(boolean z4) {
        this.C = z4 | this.C;
        this.B = true;
        int iE = this.f2008e.E();
        for (int i3 = 0; i3 < iE; i3++) {
            s1 s1VarJ = J(this.f2008e.D(i3));
            if (s1VarJ != null && !s1VarJ.shouldIgnore()) {
                s1VarJ.addFlags(6);
            }
        }
        O();
        j1 j1Var = this.f2002b;
        ArrayList arrayList = j1Var.f2202c;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            s1 s1Var = (s1) arrayList.get(i6);
            if (s1Var != null) {
                s1Var.addFlags(6);
                s1Var.addChangePayload(null);
            }
        }
        t0 t0Var = j1Var.f2206h.f2020l;
        if (t0Var == null || !t0Var.hasStableIds()) {
            j1Var.d();
        }
    }

    public final void W(s1 s1Var, y0 y0Var) {
        s1Var.setFlags(0, 8192);
        boolean z4 = this.f2012g0.f2266h;
        z1 z1Var = this.f;
        if (z4 && s1Var.isUpdated() && !s1Var.isRemoved() && !s1Var.shouldIgnore()) {
            ((p.e) z1Var.f2349b).e(H(s1Var), s1Var);
        }
        p.k kVar = (p.k) z1Var.f2348a;
        d2 d2VarA = (d2) kVar.getOrDefault(s1Var, null);
        if (d2VarA == null) {
            d2VarA = d2.a();
            kVar.put(s1Var, d2VarA);
        }
        d2VarA.f2128b = y0Var;
        d2VarA.f2127a |= 4;
    }

    public final void X(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f2015i;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof e1) {
            e1 e1Var = (e1) layoutParams;
            if (!e1Var.f2140c) {
                Rect rect2 = e1Var.f2139b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.m.i0(this, view, this.f2015i, !this.f2033s, view2 == null);
    }

    public final void Y() {
        VelocityTracker velocityTracker = this.N;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        g0(0);
        EdgeEffect edgeEffect = this.G;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.G.isFinished();
        }
        EdgeEffect edgeEffect2 = this.H;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.H.isFinished();
        }
        EdgeEffect edgeEffect3 = this.I;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.I.isFinished();
        }
        EdgeEffect edgeEffect4 = this.J;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = n0.a1.f9068a;
            n0.i0.k(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f8 A[DONT_INVERT, PHI: r7
  0x00f8: PHI (r7v9 boolean) = (r7v7 boolean), (r7v10 boolean) binds: [B:33:0x00df, B:31:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:40:0x0102  */
    public final boolean Z(int i3, int i6, MotionEvent motionEvent) {
        int i7;
        int i8;
        int i9;
        int i10;
        float f;
        boolean z4;
        m();
        t0 t0Var = this.f2020l;
        int[] iArr = this.f2034s0;
        if (t0Var != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            a0(iArr, i3, i6);
            i7 = iArr[0];
            i8 = iArr[1];
            i9 = i3 - i7;
            i10 = i6 - i8;
        } else {
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
        }
        if (!this.f2023n.isEmpty()) {
            invalidate();
        }
        int[] iArr2 = this.f2034s0;
        iArr2[0] = 0;
        iArr2[1] = 0;
        t(i7, i8, i9, i10, this.f2030q0, 0, iArr2);
        int i11 = iArr[0];
        int i12 = i9 - i11;
        int i13 = iArr[1];
        int i14 = i10 - i13;
        boolean z6 = (i11 == 0 && i13 == 0) ? false : true;
        int i15 = this.Q;
        int[] iArr3 = this.f2030q0;
        int i16 = iArr3[0];
        this.Q = i15 - i16;
        int i17 = this.R;
        int i18 = iArr3[1];
        this.R = i17 - i18;
        int[] iArr4 = this.f2032r0;
        iArr4[0] = iArr4[0] + i16;
        iArr4[1] = iArr4[1] + i18;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !o3.e.r(motionEvent, 8194)) {
                float x6 = motionEvent.getX();
                float f3 = i12;
                float y6 = motionEvent.getY();
                float f7 = i14;
                if (f3 < 0.0f) {
                    w();
                    f = 0.0f;
                    androidx.core.widget.e.a(this.G, (-f3) / getWidth(), 1.0f - (y6 / getHeight()));
                } else {
                    f = 0.0f;
                    if (f3 > 0.0f) {
                        x();
                        androidx.core.widget.e.a(this.I, f3 / getWidth(), y6 / getHeight());
                    } else {
                        z4 = false;
                    }
                    if (f7 < f) {
                        y();
                        androidx.core.widget.e.a(this.H, (-f7) / getHeight(), x6 / getWidth());
                    } else if (f7 > f) {
                        v();
                        androidx.core.widget.e.a(this.J, f7 / getHeight(), 1.0f - (x6 / getWidth()));
                    } else if (z4 || f3 != f || f7 != f) {
                        WeakHashMap weakHashMap = n0.a1.f9068a;
                        n0.i0.k(this);
                    }
                    z4 = true;
                    if (z4) {
                        WeakHashMap weakHashMap2 = n0.a1.f9068a;
                        n0.i0.k(this);
                    } else {
                        WeakHashMap weakHashMap3 = n0.a1.f9068a;
                        n0.i0.k(this);
                    }
                }
                z4 = true;
                if (f7 < f) {
                    y();
                    androidx.core.widget.e.a(this.H, (-f7) / getHeight(), x6 / getWidth());
                } else if (f7 > f) {
                    v();
                    androidx.core.widget.e.a(this.J, f7 / getHeight(), 1.0f - (x6 / getWidth()));
                } else if (z4) {
                    WeakHashMap weakHashMap4 = n0.a1.f9068a;
                    n0.i0.k(this);
                } else {
                    WeakHashMap weakHashMap5 = n0.a1.f9068a;
                    n0.i0.k(this);
                }
                z4 = true;
                if (z4) {
                    WeakHashMap weakHashMap6 = n0.a1.f9068a;
                    n0.i0.k(this);
                } else {
                    WeakHashMap weakHashMap7 = n0.a1.f9068a;
                    n0.i0.k(this);
                }
            }
            l(i3, i6);
        }
        if (i7 != 0 || i8 != 0) {
            u(i7, i8);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z6 && i7 == 0 && i8 == 0) ? false : true;
    }

    public final void a0(int[] iArr, int i3, int i6) {
        s1 s1Var;
        e0();
        Q();
        int i7 = j0.l.f8841a;
        j0.k.a("RV Scroll");
        p1 p1Var = this.f2012g0;
        A(p1Var);
        j1 j1Var = this.f2002b;
        int iK0 = i3 != 0 ? this.m.k0(i3, j1Var, p1Var) : 0;
        int iM0 = i6 != 0 ? this.m.m0(i6, j1Var, p1Var) : 0;
        j0.k.b();
        androidx.appcompat.app.u0 u0Var = this.f2008e;
        int iW = u0Var.w();
        for (int i8 = 0; i8 < iW; i8++) {
            View viewV = u0Var.v(i8);
            s1 s1VarI = I(viewV);
            if (s1VarI != null && (s1Var = s1VarI.mShadowingHolder) != null) {
                View view = s1Var.itemView;
                int left = viewV.getLeft();
                int top = viewV.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        R(true);
        f0(false);
        if (iArr != null) {
            iArr[0] = iK0;
            iArr[1] = iM0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i3, int i6) {
        d1 d1Var = this.m;
        if (d1Var != null) {
            d1Var.getClass();
        }
        super.addFocusables(arrayList, i3, i6);
    }

    public final void b0(int i3) {
        j0 j0Var;
        if (this.f2038v) {
            return;
        }
        setScrollState(0);
        r1 r1Var = this.f2007d0;
        r1Var.f2286g.removeCallbacks(r1Var);
        r1Var.f2283c.abortAnimation();
        d1 d1Var = this.m;
        if (d1Var != null && (j0Var = d1Var.f2117e) != null) {
            j0Var.h();
        }
        d1 d1Var2 = this.m;
        if (d1Var2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            d1Var2.l0(i3);
            awakenScrollBars();
        }
    }

    public final void c0(int i3, int i6, boolean z4) {
        d1 d1Var = this.m;
        if (d1Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2038v) {
            return;
        }
        if (!d1Var.d()) {
            i3 = 0;
        }
        if (!this.m.e()) {
            i6 = 0;
        }
        if (i3 == 0 && i6 == 0) {
            return;
        }
        if (z4) {
            int i7 = i3 != 0 ? 1 : 0;
            if (i6 != 0) {
                i7 |= 2;
            }
            getScrollingChildHelper().g(i7, 1);
        }
        this.f2007d0.b(i3, i6, Integer.MIN_VALUE, null);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e1) && this.m.f((e1) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        d1 d1Var = this.m;
        if (d1Var != null && d1Var.d()) {
            return this.m.j(this.f2012g0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        d1 d1Var = this.m;
        if (d1Var != null && d1Var.d()) {
            return this.m.k(this.f2012g0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        d1 d1Var = this.m;
        if (d1Var != null && d1Var.d()) {
            return this.m.l(this.f2012g0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        d1 d1Var = this.m;
        if (d1Var != null && d1Var.e()) {
            return this.m.m(this.f2012g0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        d1 d1Var = this.m;
        if (d1Var != null && d1Var.e()) {
            return this.m.n(this.f2012g0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        d1 d1Var = this.m;
        if (d1Var != null && d1Var.e()) {
            return this.m.o(this.f2012g0);
        }
        return 0;
    }

    public final void d0(int i3) {
        if (this.f2038v) {
            return;
        }
        d1 d1Var = this.m;
        if (d1Var == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            d1Var.v0(this, i3);
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f3, boolean z4) {
        return getScrollingChildHelper().a(f, f3, z4);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f3) {
        return getScrollingChildHelper().b(f, f3);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i3, int i6, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i3, i6, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i3, int i6, int i7, int i8, int[] iArr) {
        return getScrollingChildHelper().d(i3, i6, i7, i8, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z4;
        super.draw(canvas);
        ArrayList arrayList = this.f2023n;
        int size = arrayList.size();
        boolean z6 = false;
        for (int i3 = 0; i3 < size; i3++) {
            ((a1) arrayList.get(i3)).b(canvas, this);
        }
        EdgeEffect edgeEffect = this.G;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z4 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f2011g ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.G;
            z4 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.H;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f2011g) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.H;
            z4 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.I;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f2011g ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.I;
            z4 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.J;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f2011g) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.J;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z6 = true;
            }
            z4 |= z6;
            canvas.restoreToCount(iSave4);
        }
        if ((z4 || this.K == null || arrayList.size() <= 0 || !this.K.f()) ? z4 : true) {
            WeakHashMap weakHashMap = n0.a1.f9068a;
            n0.i0.k(this);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public final void e0() {
        int i3 = this.f2035t + 1;
        this.f2035t = i3;
        if (i3 != 1 || this.f2038v) {
            return;
        }
        this.f2036u = false;
    }

    public final void f(s1 s1Var) {
        View view = s1Var.itemView;
        boolean z4 = view.getParent() == this;
        this.f2002b.j(I(view));
        if (s1Var.isTmpDetached()) {
            this.f2008e.m(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z4) {
            this.f2008e.l(view, -1, true);
            return;
        }
        androidx.appcompat.app.u0 u0Var = this.f2008e;
        int iIndexOfChild = ((s0) u0Var.f422b).f2287a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            ((i) u0Var.f423c).h(iIndexOfChild);
            u0Var.G(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void f0(boolean z4) {
        if (this.f2035t < 1) {
            this.f2035t = 1;
        }
        if (!z4 && !this.f2038v) {
            this.f2036u = false;
        }
        if (this.f2035t == 1) {
            if (z4 && this.f2036u && !this.f2038v && this.m != null && this.f2020l != null) {
                p();
            }
            if (!this.f2038v) {
                this.f2036u = false;
            }
        }
        this.f2035t--;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0161  */
    /* JADX WARN: Code duplicated, block: B:136:0x0198 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:137:0x0199  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i3) {
        View viewO;
        int i6;
        byte b3;
        boolean z4;
        this.m.getClass();
        boolean z6 = true;
        boolean z7 = (this.f2020l == null || this.m == null || M() || this.f2038v) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        p1 p1Var = this.f2012g0;
        j1 j1Var = this.f2002b;
        if (z7 && (i3 == 2 || i3 == 1)) {
            if (this.m.e()) {
                if (focusFinder.findNextFocus(this, view, i3 == 2 ? 130 : 33) == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            if (!z4 && this.m.d()) {
                z4 = focusFinder.findNextFocus(this, view, (this.m.z() == 1) ^ (i3 == 2) ? 66 : 17) == null;
            }
            if (z4) {
                m();
                if (B(view) != null) {
                    e0();
                    this.m.O(view, i3, j1Var, p1Var);
                    f0(false);
                }
                return null;
            }
            viewO = focusFinder.findNextFocus(this, view, i3);
            if (viewO == null) {
            }
            if (viewO != null) {
                z6 = false;
            } else {
                z6 = false;
            }
            if (z6) {
                return viewO;
            }
            return super.focusSearch(view, i3);
        }
        View viewFindNextFocus = focusFinder.findNextFocus(this, view, i3);
        if (viewFindNextFocus == null && z7) {
            m();
            if (B(view) != null) {
                e0();
                viewO = this.m.O(view, i3, j1Var, p1Var);
                f0(false);
            }
            return null;
        }
        viewO = viewFindNextFocus;
        if (viewO == null && !viewO.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i3);
            }
            X(viewO, null);
            return view;
        }
        if (viewO != null || viewO == this) {
            z6 = false;
        } else if (B(viewO) == null) {
            z6 = false;
        } else if (view != null && B(view) != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            Rect rect = this.f2015i;
            rect.set(0, 0, width, height);
            int width2 = viewO.getWidth();
            int height2 = viewO.getHeight();
            Rect rect2 = this.f2016j;
            rect2.set(0, 0, width2, height2);
            offsetDescendantRectToMyCoords(view, rect);
            offsetDescendantRectToMyCoords(viewO, rect2);
            int i7 = this.m.z() == 1 ? -1 : 1;
            int i8 = rect.left;
            int i9 = rect2.left;
            if ((i8 < i9 || rect.right <= i9) && rect.right < rect2.right) {
                i6 = 1;
            } else {
                int i10 = rect.right;
                int i11 = rect2.right;
                i6 = ((i10 > i11 || i8 >= i11) && i8 > i9) ? -1 : 0;
            }
            int i12 = rect.top;
            int i13 = rect2.top;
            if ((i12 < i13 || rect.bottom <= i13) && rect.bottom < rect2.bottom) {
                b3 = 1;
            } else {
                int i14 = rect.bottom;
                int i15 = rect2.bottom;
                b3 = ((i14 > i15 || i12 >= i15) && i12 > i13) ? (byte) -1 : (byte) 0;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 17) {
                        if (i3 != 33) {
                            if (i3 != 66) {
                                if (i3 != 130) {
                                    throw new IllegalArgumentException("Invalid direction: " + i3 + z());
                                }
                                if (b3 <= 0) {
                                    z6 = false;
                                }
                            } else if (i6 <= 0) {
                                z6 = false;
                            }
                        } else if (b3 >= 0) {
                            z6 = false;
                        }
                    } else if (i6 >= 0) {
                        z6 = false;
                    }
                } else if (b3 <= 0 && (b3 != 0 || i6 * i7 < 0)) {
                    z6 = false;
                }
            } else if (b3 >= 0 && (b3 != 0 || i6 * i7 > 0)) {
                z6 = false;
            }
        }
        if (z6) {
            return viewO;
        }
        return super.focusSearch(view, i3);
    }

    public final void g(a1 a1Var) {
        d1 d1Var = this.m;
        if (d1Var != null) {
            d1Var.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f2023n;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(a1Var);
        O();
        requestLayout();
    }

    public final void g0(int i3) {
        getScrollingChildHelper().h(i3);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        d1 d1Var = this.m;
        if (d1Var != null) {
            return d1Var.r();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + z());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        d1 d1Var = this.m;
        if (d1Var != null) {
            return d1Var.s(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + z());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public t0 getAdapter() {
        return this.f2020l;
    }

    @Override // android.view.View
    public int getBaseline() {
        d1 d1Var = this.m;
        if (d1Var == null) {
            return super.getBaseline();
        }
        d1Var.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i3, int i6) {
        return super.getChildDrawingOrder(i3, i6);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f2011g;
    }

    public u1 getCompatAccessibilityDelegate() {
        return this.f2024n0;
    }

    public x0 getEdgeEffectFactory() {
        return this.F;
    }

    public z0 getItemAnimator() {
        return this.K;
    }

    public int getItemDecorationCount() {
        return this.f2023n.size();
    }

    public d1 getLayoutManager() {
        return this.m;
    }

    public int getMaxFlingVelocity() {
        return this.V;
    }

    public int getMinFlingVelocity() {
        return this.U;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public f1 getOnFlingListener() {
        return this.T;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f2005c0;
    }

    public i1 getRecycledViewPool() {
        return this.f2002b.c();
    }

    public int getScrollState() {
        return this.L;
    }

    public final void h(g1 g1Var) {
        if (this.i0 == null) {
            this.i0 = new ArrayList();
        }
        this.i0.add(g1Var);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public final void i(String str) {
        if (M()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + z());
        }
        if (this.E > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + z()));
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f2029q;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f2038v;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f9149d;
    }

    public final void k() {
        int iE = this.f2008e.E();
        for (int i3 = 0; i3 < iE; i3++) {
            s1 s1VarJ = J(this.f2008e.D(i3));
            if (!s1VarJ.shouldIgnore()) {
                s1VarJ.clearOldPosition();
            }
        }
        j1 j1Var = this.f2002b;
        ArrayList arrayList = j1Var.f2200a;
        ArrayList arrayList2 = j1Var.f2202c;
        int size = arrayList2.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((s1) arrayList2.get(i6)).clearOldPosition();
        }
        int size2 = arrayList.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((s1) arrayList.get(i7)).clearOldPosition();
        }
        ArrayList arrayList3 = j1Var.f2201b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i8 = 0; i8 < size3; i8++) {
                ((s1) j1Var.f2201b.get(i8)).clearOldPosition();
            }
        }
    }

    public final void l(int i3, int i6) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.G;
        if (edgeEffect == null || edgeEffect.isFinished() || i3 <= 0) {
            zIsFinished = false;
        } else {
            this.G.onRelease();
            zIsFinished = this.G.isFinished();
        }
        EdgeEffect edgeEffect2 = this.I;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i3 < 0) {
            this.I.onRelease();
            zIsFinished |= this.I.isFinished();
        }
        EdgeEffect edgeEffect3 = this.H;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i6 > 0) {
            this.H.onRelease();
            zIsFinished |= this.H.isFinished();
        }
        EdgeEffect edgeEffect4 = this.J;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i6 < 0) {
            this.J.onRelease();
            zIsFinished |= this.J.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = n0.a1.f9068a;
            n0.i0.k(this);
        }
    }

    public final void m() {
        if (!this.f2033s || this.B) {
            int i3 = j0.l.f8841a;
            j0.k.a("RV FullInvalidate");
            p();
            j0.k.b();
            return;
        }
        b bVar = this.f2006d;
        if (bVar.h()) {
            int i6 = bVar.f2077a;
            if ((i6 & 4) == 0 || (i6 & 11) != 0) {
                if (bVar.h()) {
                    int i7 = j0.l.f8841a;
                    j0.k.a("RV FullInvalidate");
                    p();
                    j0.k.b();
                    return;
                }
                return;
            }
            int i8 = j0.l.f8841a;
            j0.k.a("RV PartialInvalidate");
            e0();
            Q();
            bVar.k();
            if (!this.f2036u) {
                androidx.appcompat.app.u0 u0Var = this.f2008e;
                int iW = u0Var.w();
                for (int i9 = 0; i9 < iW; i9++) {
                    s1 s1VarJ = J(u0Var.v(i9));
                    if (s1VarJ != null && !s1VarJ.shouldIgnore() && s1VarJ.isUpdated()) {
                        p();
                    }
                }
                bVar.b();
            }
            f0(true);
            R(true);
            j0.k.b();
        }
    }

    public final void n(int i3, int i6) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = n0.a1.f9068a;
        setMeasuredDimension(d1.g(i3, paddingRight, n0.i0.e(this)), d1.g(i6, getPaddingBottom() + getPaddingTop(), n0.i0.d(this)));
    }

    public final void o(View view) {
        s1 s1VarJ = J(view);
        t0 t0Var = this.f2020l;
        if (t0Var != null && s1VarJ != null) {
            t0Var.onViewDetachedFromWindow(s1VarJ);
        }
        ArrayList arrayList = this.A;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((androidx.viewpager2.widget.i) this.A.get(size)).getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.D = 0;
        this.f2029q = true;
        this.f2033s = this.f2033s && !isLayoutRequested();
        d1 d1Var = this.m;
        if (d1Var != null) {
            d1Var.f2118g = true;
        }
        this.f2022m0 = false;
        ThreadLocal threadLocal = c0.f2095e;
        c0 c0Var = (c0) threadLocal.get();
        this.f2009e0 = c0Var;
        if (c0Var == null) {
            c0 c0Var2 = new c0();
            c0Var2.f2096a = new ArrayList();
            c0Var2.f2099d = new ArrayList();
            this.f2009e0 = c0Var2;
            WeakHashMap weakHashMap = n0.a1.f9068a;
            Display displayB = n0.j0.b(this);
            if (isInEditMode() || displayB == null) {
                refreshRate = 60.0f;
            } else {
                refreshRate = displayB.getRefreshRate();
                if (refreshRate < 30.0f) {
                    refreshRate = 60.0f;
                }
            }
            c0 c0Var3 = this.f2009e0;
            c0Var3.f2098c = (long) (1.0E9f / refreshRate);
            threadLocal.set(c0Var3);
        }
        this.f2009e0.f2096a.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        j0 j0Var;
        super.onDetachedFromWindow();
        z0 z0Var = this.K;
        if (z0Var != null) {
            z0Var.e();
        }
        setScrollState(0);
        r1 r1Var = this.f2007d0;
        r1Var.f2286g.removeCallbacks(r1Var);
        r1Var.f2283c.abortAnimation();
        d1 d1Var = this.m;
        if (d1Var != null && (j0Var = d1Var.f2117e) != null) {
            j0Var.h();
        }
        this.f2029q = false;
        d1 d1Var2 = this.m;
        if (d1Var2 != null) {
            d1Var2.f2118g = false;
            d1Var2.N(this);
        }
        this.t0.clear();
        removeCallbacks(this.f2037u0);
        this.f.getClass();
        while (d2.f2126d.a() != null) {
        }
        c0 c0Var = this.f2009e0;
        if (c0Var != null) {
            c0Var.f2096a.remove(this);
            this.f2009e0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f2023n;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((a1) arrayList.get(i3)).a(canvas, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.m != null && !this.f2038v && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.m.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.m.d() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.m.e()) {
                    f = -axisValue2;
                } else if (this.m.d()) {
                    axisValue = axisValue2;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f = 0.0f;
                axisValue = 0.0f;
            }
            if (f != 0.0f || axisValue != 0.0f) {
                Z((int) (axisValue * this.f2001a0), (int) (f * this.f2003b0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        if (!this.f2038v) {
            this.f2027p = null;
            if (C(motionEvent)) {
                Y();
                setScrollState(0);
                return true;
            }
            d1 d1Var = this.m;
            if (d1Var != null) {
                boolean zD = d1Var.d();
                boolean zE = this.m.e();
                if (this.N == null) {
                    this.N = VelocityTracker.obtain();
                }
                this.N.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.f2040w) {
                        this.f2040w = false;
                    }
                    this.M = motionEvent.getPointerId(0);
                    int x6 = (int) (motionEvent.getX() + 0.5f);
                    this.Q = x6;
                    this.O = x6;
                    int y6 = (int) (motionEvent.getY() + 0.5f);
                    this.R = y6;
                    this.P = y6;
                    if (this.L == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        g0(1);
                    }
                    int[] iArr = this.f2032r0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i3 = zD;
                    if (zE) {
                        i3 = (zD ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().g(i3, 0);
                } else if (actionMasked == 1) {
                    this.N.clear();
                    g0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.M);
                    if (iFindPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.M + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x7 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y7 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.L != 1) {
                        int i6 = x7 - this.O;
                        int i7 = y7 - this.P;
                        if (!zD || Math.abs(i6) <= this.S) {
                            z4 = false;
                        } else {
                            this.Q = x7;
                            z4 = true;
                        }
                        if (zE && Math.abs(i7) > this.S) {
                            this.R = y7;
                            z4 = true;
                        }
                        if (z4) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    Y();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.M = motionEvent.getPointerId(actionIndex);
                    int x8 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.Q = x8;
                    this.O = x8;
                    int y8 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.R = y8;
                    this.P = y8;
                } else if (actionMasked == 6) {
                    S(motionEvent);
                }
                if (this.L == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        int i9 = j0.l.f8841a;
        j0.k.a("RV OnLayout");
        p();
        j0.k.b();
        this.f2033s = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        d1 d1Var = this.m;
        if (d1Var == null) {
            n(i3, i6);
            return;
        }
        boolean zI = d1Var.I();
        p1 p1Var = this.f2012g0;
        if (zI) {
            int mode = View.MeasureSpec.getMode(i3);
            int mode2 = View.MeasureSpec.getMode(i6);
            this.m.f2114b.n(i3, i6);
            if ((mode == 1073741824 && mode2 == 1073741824) || this.f2020l == null) {
                return;
            }
            if (p1Var.f2263d == 1) {
                q();
            }
            this.m.o0(i3, i6);
            p1Var.f2267i = true;
            r();
            this.m.q0(i3, i6);
            if (this.m.t0()) {
                this.m.o0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                p1Var.f2267i = true;
                r();
                this.m.q0(i3, i6);
                return;
            }
            return;
        }
        if (this.f2031r) {
            this.m.f2114b.n(i3, i6);
            return;
        }
        if (this.f2042y) {
            e0();
            Q();
            U();
            R(true);
            if (p1Var.f2269k) {
                p1Var.f2265g = true;
            } else {
                this.f2006d.c();
                p1Var.f2265g = false;
            }
            this.f2042y = false;
            f0(false);
        } else if (p1Var.f2269k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        t0 t0Var = this.f2020l;
        if (t0Var != null) {
            p1Var.f2264e = t0Var.getItemCount();
        } else {
            p1Var.f2264e = 0;
        }
        e0();
        this.m.f2114b.n(i3, i6);
        f0(false);
        p1Var.f2265g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (M()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i3, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f2004c = savedState;
        super.onRestoreInstanceState(savedState.f1527a);
        d1 d1Var = this.m;
        if (d1Var == null || (parcelable2 = this.f2004c.f2044c) == null) {
            return;
        }
        d1Var.a0(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f2004c;
        if (savedState2 != null) {
            savedState.f2044c = savedState2.f2044c;
            return savedState;
        }
        d1 d1Var = this.m;
        if (d1Var != null) {
            savedState.f2044c = d1Var.b0();
            return savedState;
        }
        savedState.f2044c = null;
        return savedState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i6, int i7, int i8) {
        super.onSizeChanged(i3, i6, i7, i8);
        if (i3 == i7 && i6 == i8) {
            return;
        }
        this.J = null;
        this.H = null;
        this.I = null;
        this.G = null;
    }

    /* JADX WARN: Code duplicated, block: B:197:0x035e  */
    /* JADX WARN: Code duplicated, block: B:266:0x0431  */
    /* JADX WARN: Code duplicated, block: B:268:0x0435 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:269:0x0437  */
    /* JADX WARN: Code duplicated, block: B:272:0x0466  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f8 A[PHI: r1
  0x01f8: PHI (r1v53 int) = (r1v38 int), (r1v57 int) binds: [B:90:0x01e1, B:94:0x01f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v26 */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zC;
        int i3;
        r1 r1Var;
        RecyclerView recyclerView;
        Interpolator interpolator;
        r0 r0Var;
        int minFlingVelocity;
        boolean z4;
        androidx.emoji2.text.g gVarF;
        int iE;
        PointF pointFA;
        int i6;
        int i7;
        boolean z6;
        if (!this.f2038v && !this.f2040w) {
            z zVar = this.f2027p;
            if (zVar == null) {
                zC = motionEvent.getAction() == 0 ? false : C(motionEvent);
            } else {
                int i8 = zVar.f2320b;
                if (zVar.f2338v != 0) {
                    if (motionEvent.getAction() == 0) {
                        boolean zD = zVar.d(motionEvent.getX(), motionEvent.getY());
                        boolean zC2 = zVar.c(motionEvent.getX(), motionEvent.getY());
                        if (zD || zC2) {
                            if (zC2) {
                                zVar.f2339w = 1;
                                zVar.f2332p = (int) motionEvent.getX();
                            } else if (zD) {
                                zVar.f2339w = 2;
                                zVar.m = (int) motionEvent.getY();
                            }
                            zVar.f(2);
                        }
                    } else if (motionEvent.getAction() == 1 && zVar.f2338v == 2) {
                        zVar.m = 0.0f;
                        zVar.f2332p = 0.0f;
                        zVar.f(1);
                        zVar.f2339w = 0;
                    } else if (motionEvent.getAction() == 2 && zVar.f2338v == 2) {
                        zVar.g();
                        if (zVar.f2339w == 1) {
                            float x6 = motionEvent.getX();
                            int[] iArr = zVar.f2341y;
                            iArr[0] = i8;
                            int i9 = zVar.f2333q - i8;
                            iArr[1] = i9;
                            float fMax = Math.max(i8, Math.min(i9, x6));
                            if (Math.abs(zVar.f2331o - fMax) >= 2.0f) {
                                int iE2 = z.e(zVar.f2332p, fMax, iArr, zVar.f2335s.computeHorizontalScrollRange(), zVar.f2335s.computeHorizontalScrollOffset(), zVar.f2333q);
                                if (iE2 != 0) {
                                    zVar.f2335s.scrollBy(iE2, 0);
                                }
                                zVar.f2332p = fMax;
                            }
                        }
                        if (zVar.f2339w == 2) {
                            float y6 = motionEvent.getY();
                            int[] iArr2 = zVar.f2340x;
                            iArr2[0] = i8;
                            int i10 = zVar.f2334r - i8;
                            iArr2[1] = i10;
                            float fMax2 = Math.max(i8, Math.min(i10, y6));
                            if (Math.abs(zVar.f2329l - fMax2) >= 2.0f) {
                                int iE3 = z.e(zVar.m, fMax2, iArr2, zVar.f2335s.computeVerticalScrollRange(), zVar.f2335s.computeVerticalScrollOffset(), zVar.f2334r);
                                if (iE3 != 0) {
                                    zVar.f2335s.scrollBy(0, iE3);
                                }
                                zVar.m = fMax2;
                            }
                        }
                    }
                }
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.f2027p = null;
                }
                zC = true;
            }
            if (zC) {
                Y();
                setScrollState(0);
                return true;
            }
            d1 d1Var = this.m;
            if (d1Var != null) {
                boolean zD2 = d1Var.d();
                boolean zE = this.m.e();
                if (this.N == null) {
                    this.N = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                int[] iArr3 = this.f2032r0;
                if (actionMasked == 0) {
                    iArr3[1] = 0;
                    iArr3[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(iArr3[0], iArr3[1]);
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        this.N.addMovement(motionEventObtain);
                        VelocityTracker velocityTracker = this.N;
                        int i11 = this.V;
                        velocityTracker.computeCurrentVelocity(LicenseUtil.VALIDATE_LINE, i11);
                        float f = zD2 ? -this.N.getXVelocity(this.M) : 0.0f;
                        float f3 = zE ? -this.N.getYVelocity(this.M) : 0.0f;
                        if (f == 0.0f && f3 == 0.0f) {
                            i7 = 0;
                        } else {
                            int i12 = (int) f;
                            int i13 = (int) f3;
                            d1 d1Var2 = this.m;
                            if (d1Var2 == null) {
                                Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                            } else if (!this.f2038v) {
                                int iD = d1Var2.d();
                                boolean zE2 = this.m.e();
                                int i14 = this.U;
                                if (iD == 0 || Math.abs(i12) < i14) {
                                    i12 = 0;
                                }
                                if (!zE2 || Math.abs(i13) < i14) {
                                    i13 = 0;
                                }
                                if (i12 != 0 || i13 != 0) {
                                    float f7 = i12;
                                    float f8 = i13;
                                    if (!dispatchNestedPreFling(f7, f8)) {
                                        boolean z7 = iD != 0 || zE2;
                                        dispatchNestedFling(f7, f8, z7);
                                        f1 f1Var = this.T;
                                        if (f1Var != null) {
                                            p0 p0Var = (p0) f1Var;
                                            d1 layoutManager = p0Var.f2256a.getLayoutManager();
                                            if (layoutManager == 0 || p0Var.f2256a.getAdapter() == null || ((Math.abs(i13) <= (minFlingVelocity = p0Var.f2256a.getMinFlingVelocity()) && Math.abs(i12) <= minFlingVelocity) || !((z4 = layoutManager instanceof o1)))) {
                                                i3 = 1;
                                                if (z7) {
                                                    if (zE2) {
                                                        iD = (iD == true ? 1 : 0) | 2;
                                                    }
                                                    getScrollingChildHelper().g(iD, i3);
                                                    int i15 = -i11;
                                                    int iMax = Math.max(i15, Math.min(i12, i11));
                                                    int iMax2 = Math.max(i15, Math.min(i13, i11));
                                                    r1Var = this.f2007d0;
                                                    recyclerView = r1Var.f2286g;
                                                    recyclerView.setScrollState(2);
                                                    r1Var.f2282b = 0;
                                                    r1Var.f2281a = 0;
                                                    interpolator = r1Var.f2284d;
                                                    r0Var = f1999y0;
                                                    if (interpolator != r0Var) {
                                                        r1Var.f2284d = r0Var;
                                                        r1Var.f2283c = new OverScroller(recyclerView.getContext(), r0Var);
                                                    }
                                                    r1Var.f2283c.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                    r1Var.a();
                                                }
                                            } else {
                                                o0 o0Var = !z4 ? null : new o0(p0Var, p0Var.f2256a.getContext(), 0);
                                                if (o0Var == null) {
                                                    i3 = 1;
                                                } else {
                                                    RecyclerView recyclerView2 = layoutManager.f2114b;
                                                    t0 adapter = recyclerView2 != null ? recyclerView2.getAdapter() : null;
                                                    int itemCount = adapter != null ? adapter.getItemCount() : 0;
                                                    if (itemCount != 0) {
                                                        if (layoutManager.e()) {
                                                            gVarF = p0Var.g(layoutManager);
                                                        } else {
                                                            gVarF = layoutManager.d() ? p0Var.f(layoutManager) : null;
                                                        }
                                                        if (gVarF == null) {
                                                            i3 = 1;
                                                        } else {
                                                            int iV = layoutManager.v();
                                                            i3 = 1;
                                                            int i16 = Integer.MIN_VALUE;
                                                            int i17 = 0;
                                                            View view = null;
                                                            int i18 = Integer.MAX_VALUE;
                                                            View view2 = null;
                                                            while (i17 < iV) {
                                                                int i19 = iV;
                                                                View viewU = layoutManager.u(i17);
                                                                if (viewU == null) {
                                                                    i6 = i17;
                                                                } else {
                                                                    i6 = i17;
                                                                    int iC = p0.c(viewU, gVarF);
                                                                    if (iC <= 0 && iC > i16) {
                                                                        view = viewU;
                                                                        i16 = iC;
                                                                    }
                                                                    if (iC >= 0 && iC < i18) {
                                                                        view2 = viewU;
                                                                        i18 = iC;
                                                                    }
                                                                }
                                                                i17 = i6 + 1;
                                                                iV = i19;
                                                            }
                                                            boolean z8 = !layoutManager.d() ? i13 <= 0 : i12 <= 0;
                                                            if (z8 && view2 != null) {
                                                                iE = d1.E(view2);
                                                            } else if (z8 || view == null) {
                                                                if (z8) {
                                                                    view2 = view;
                                                                }
                                                                if (view2 != null) {
                                                                    int iE4 = d1.E(view2);
                                                                    RecyclerView recyclerView3 = layoutManager.f2114b;
                                                                    t0 adapter2 = recyclerView3 != null ? recyclerView3.getAdapter() : null;
                                                                    iE = ((z4 && (pointFA = ((o1) layoutManager).a((adapter2 != null ? adapter2.getItemCount() : 0) + (-1))) != null && ((pointFA.x > r5 ? 1 : (pointFA.x == r5 ? 0 : -1)) < 0 || (pointFA.y > 0 ? 1 : (pointFA.y == 0 ? 0 : -1)) < 0)) == z8 ? -1 : 1) + iE4;
                                                                    if (iE < 0 || iE >= itemCount) {
                                                                    }
                                                                }
                                                            } else {
                                                                iE = d1.E(view);
                                                            }
                                                        }
                                                        iE = -1;
                                                    } else {
                                                        i3 = 1;
                                                        iE = -1;
                                                    }
                                                    if (iE != -1) {
                                                        o0Var.f2186a = iE;
                                                        layoutManager.w0(o0Var);
                                                    }
                                                }
                                                if (z7) {
                                                    if (zE2) {
                                                        iD = (iD == true ? 1 : 0) | 2;
                                                    }
                                                    getScrollingChildHelper().g(iD, i3);
                                                    int i110 = -i11;
                                                    int iMax3 = Math.max(i110, Math.min(i12, i11));
                                                    int iMax4 = Math.max(i110, Math.min(i13, i11));
                                                    r1Var = this.f2007d0;
                                                    recyclerView = r1Var.f2286g;
                                                    recyclerView.setScrollState(2);
                                                    r1Var.f2282b = 0;
                                                    r1Var.f2281a = 0;
                                                    interpolator = r1Var.f2284d;
                                                    r0Var = f1999y0;
                                                    if (interpolator != r0Var) {
                                                        r1Var.f2284d = r0Var;
                                                        r1Var.f2283c = new OverScroller(recyclerView.getContext(), r0Var);
                                                    }
                                                    r1Var.f2283c.fling(0, 0, iMax3, iMax4, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                    r1Var.a();
                                                }
                                            }
                                        } else {
                                            i3 = 1;
                                            if (z7) {
                                                if (zE2) {
                                                    iD = (iD == true ? 1 : 0) | 2;
                                                }
                                                getScrollingChildHelper().g(iD, i3);
                                                int i111 = -i11;
                                                int iMax5 = Math.max(i111, Math.min(i12, i11));
                                                int iMax6 = Math.max(i111, Math.min(i13, i11));
                                                r1Var = this.f2007d0;
                                                recyclerView = r1Var.f2286g;
                                                recyclerView.setScrollState(2);
                                                r1Var.f2282b = 0;
                                                r1Var.f2281a = 0;
                                                interpolator = r1Var.f2284d;
                                                r0Var = f1999y0;
                                                if (interpolator != r0Var) {
                                                    r1Var.f2284d = r0Var;
                                                    r1Var.f2283c = new OverScroller(recyclerView.getContext(), r0Var);
                                                }
                                                r1Var.f2283c.fling(0, 0, iMax5, iMax6, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                                r1Var.a();
                                            }
                                        }
                                        Y();
                                    }
                                }
                            }
                            i7 = 0;
                        }
                        setScrollState(i7);
                        Y();
                    } else if (actionMasked == 2) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.M);
                        if (iFindPointerIndex < 0) {
                            Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.M + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        int x7 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y7 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        int iMax7 = this.Q - x7;
                        int iMax8 = this.R - y7;
                        if (this.L != 1) {
                            if (zD2) {
                                iMax7 = iMax7 > 0 ? Math.max(0, iMax7 - this.S) : Math.min(0, iMax7 + this.S);
                                if (iMax7 != 0) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                            } else {
                                z6 = false;
                            }
                            if (zE) {
                                iMax8 = iMax8 > 0 ? Math.max(0, iMax8 - this.S) : Math.min(0, iMax8 + this.S);
                                if (iMax8 != 0) {
                                    z6 = true;
                                }
                            }
                            if (z6) {
                                setScrollState(1);
                            }
                        }
                        int i20 = iMax7;
                        int i21 = iMax8;
                        if (this.L == 1) {
                            int[] iArr4 = this.f2034s0;
                            iArr4[0] = 0;
                            iArr4[1] = 0;
                            boolean zS = s(zD2 ? i20 : 0, zE ? i21 : 0, iArr4, this.f2030q0, 0);
                            int[] iArr5 = this.f2030q0;
                            if (zS) {
                                i20 -= iArr4[0];
                                i21 -= iArr4[1];
                                iArr3[0] = iArr3[0] + iArr5[0];
                                iArr3[1] = iArr3[1] + iArr5[1];
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            int i22 = i21;
                            this.Q = x7 - iArr5[0];
                            this.R = y7 - iArr5[1];
                            if (Z(zD2 ? i20 : 0, zE ? i22 : 0, motionEvent)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            c0 c0Var = this.f2009e0;
                            if (c0Var != null && (i20 != 0 || i22 != 0)) {
                                c0Var.a(this, i20, i22);
                            }
                        }
                    } else if (actionMasked == 3) {
                        Y();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.M = motionEvent.getPointerId(actionIndex);
                        int x8 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.Q = x8;
                        this.O = x8;
                        int y8 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.R = y8;
                        this.P = y8;
                    } else if (actionMasked == 6) {
                        S(motionEvent);
                    }
                    motionEventObtain.recycle();
                    return true;
                }
                this.M = motionEvent.getPointerId(0);
                int x9 = (int) (motionEvent.getX() + 0.5f);
                this.Q = x9;
                this.O = x9;
                int y9 = (int) (motionEvent.getY() + 0.5f);
                this.R = y9;
                this.P = y9;
                int i23 = zD2;
                if (zE) {
                    i23 = (zD2 ? 1 : 0) | 2;
                }
                getScrollingChildHelper().g(i23, 0);
                this.N.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x033c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0390  */
    /* JADX WARN: Code duplicated, block: B:181:0x0393  */
    /* JADX WARN: Code duplicated, block: B:187:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:191:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:194:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:197:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:200:0x03d3 A[LOOP:4: B:193:0x03bf->B:200:0x03d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:203:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:206:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:209:0x03f2 A[LOOP:5: B:202:0x03de->B:209:0x03f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:211:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:241:0x03d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x03d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x03d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x03f5 A[EDGE_INSN: B:245:0x03f5->B:210:0x03f5 BREAK  A[LOOP:5: B:202:0x03de->B:209:0x03f2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x03ef A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [androidx.recyclerview.widget.s1] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [int] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void p() {
        boolean z4;
        ?? r11;
        int i3;
        int iB;
        int i6;
        int iMin;
        s1 s1VarF;
        s1 s1VarF2;
        int i7;
        View viewFindViewById;
        y0 y0Var;
        ?? r3;
        boolean zG;
        boolean z6;
        if (this.f2020l == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.m == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        p1 p1Var = this.f2012g0;
        boolean z7 = false;
        p1Var.f2267i = false;
        boolean z8 = true;
        if (p1Var.f2263d == 1) {
            q();
            this.m.n0(this);
            r();
        } else {
            b bVar = this.f2006d;
            if ((((ArrayList) bVar.f2080d).isEmpty() || ((ArrayList) bVar.f2079c).isEmpty()) && this.m.f2124n == getWidth() && this.m.f2125o == getHeight()) {
                this.m.n0(this);
            } else {
                this.m.n0(this);
                r();
            }
        }
        p1Var.a(4);
        e0();
        Q();
        p1Var.f2263d = 1;
        boolean z9 = p1Var.f2268j;
        View view = null;
        Long l6 = null;
        j1 j1Var = this.f2002b;
        z1 z1Var = this.f;
        if (z9) {
            int iW = this.f2008e.w() - 1;
            while (iW >= 0) {
                s1 s1VarJ = J(this.f2008e.v(iW));
                if (s1VarJ.shouldIgnore()) {
                    z6 = z8;
                } else {
                    long jH = H(s1VarJ);
                    this.K.getClass();
                    y0 y0Var2 = new y0();
                    y0Var2.a(s1VarJ);
                    p.e eVar = (p.e) z1Var.f2349b;
                    p.k kVar = (p.k) z1Var.f2348a;
                    s1 s1Var = (s1) eVar.c(jH, l6);
                    if (s1Var == null || s1Var.shouldIgnore()) {
                        z6 = z8;
                        z1Var.a(s1VarJ, y0Var2);
                    } else {
                        z6 = z8;
                        d2 d2Var = (d2) kVar.getOrDefault(s1Var, l6);
                        boolean z10 = (d2Var == null || (d2Var.f2127a & 1) == 0) ? false : z6;
                        d2 d2Var2 = (d2) kVar.getOrDefault(s1VarJ, l6);
                        boolean z11 = (d2Var2 == null || (d2Var2.f2127a & 1) == 0) ? false : z6;
                        if (z10 && s1Var == s1VarJ) {
                            z1Var.a(s1VarJ, y0Var2);
                        } else {
                            y0 y0VarI = z1Var.i(s1Var, 4);
                            z1Var.a(s1VarJ, y0Var2);
                            y0 y0VarI2 = z1Var.i(s1VarJ, 8);
                            if (y0VarI == null) {
                                int iW2 = this.f2008e.w();
                                for (int i8 = 0; i8 < iW2; i8++) {
                                    s1 s1VarJ2 = J(this.f2008e.v(i8));
                                    if (s1VarJ2 != s1VarJ && H(s1VarJ2) == jH) {
                                        t0 t0Var = this.f2020l;
                                        if (t0Var == null || !t0Var.hasStableIds()) {
                                            throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + s1VarJ2 + " \n View Holder 2:" + s1VarJ + z());
                                        }
                                        throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + s1VarJ2 + " \n View Holder 2:" + s1VarJ + z());
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + s1Var + " cannot be found but it is necessary for " + s1VarJ + z());
                            } else {
                                s1Var.setIsRecyclable(false);
                                if (z10) {
                                    f(s1Var);
                                }
                                if (s1Var != s1VarJ) {
                                    if (z11) {
                                        f(s1VarJ);
                                    }
                                    s1Var.mShadowedHolder = s1VarJ;
                                    f(s1Var);
                                    j1Var.j(s1Var);
                                    s1VarJ.setIsRecyclable(false);
                                    s1VarJ.mShadowingHolder = s1Var;
                                }
                                if (this.K.a(s1Var, s1VarJ, y0VarI, y0VarI2)) {
                                    T();
                                }
                            }
                        }
                    }
                }
                iW--;
                z8 = z6;
                l6 = null;
            }
            z4 = z8;
            p.k kVar2 = (p.k) z1Var.f2348a;
            int i9 = kVar2.f9790c - 1;
            while (i9 >= 0) {
                s1 s1Var2 = (s1) kVar2.h(i9);
                d2 d2Var3 = (d2) kVar2.i(i9);
                int i10 = d2Var3.f2127a;
                int i11 = i10 & 3;
                s0 s0Var = this.f2039v0;
                if (i11 == 3) {
                    RecyclerView recyclerView = s0Var.f2287a;
                    recyclerView.m.g0(s1Var2.itemView, recyclerView.f2002b);
                    r3 = z7;
                } else if ((i10 & 1) != 0) {
                    y0 y0Var3 = d2Var3.f2128b;
                    if (y0Var3 == null) {
                        RecyclerView recyclerView2 = s0Var.f2287a;
                        recyclerView2.m.g0(s1Var2.itemView, recyclerView2.f2002b);
                        r3 = z7;
                    } else {
                        s0Var.g(s1Var2, y0Var3, d2Var3.f2129c);
                        r3 = z7;
                    }
                } else if ((i10 & 14) == 14) {
                    s0Var.f(s1Var2, d2Var3.f2128b, d2Var3.f2129c);
                    r3 = z7;
                } else {
                    if ((i10 & 12) == 12) {
                        y0 y0Var4 = d2Var3.f2128b;
                        y0 y0Var5 = d2Var3.f2129c;
                        s0Var.getClass();
                        s1Var2.setIsRecyclable(z7);
                        RecyclerView recyclerView3 = s0Var.f2287a;
                        if (!recyclerView3.B) {
                            p pVar = (p) recyclerView3.K;
                            pVar.getClass();
                            int i12 = y0Var4.f2317a;
                            int i13 = y0Var5.f2317a;
                            if (i12 == i13 && y0Var4.f2318b == y0Var5.f2318b) {
                                pVar.c(s1Var2);
                                zG = false;
                            } else {
                                zG = pVar.g(s1Var2, i12, y0Var4.f2318b, i13, y0Var5.f2318b);
                            }
                            if (zG) {
                                recyclerView3.T();
                            }
                        } else if (recyclerView3.K.a(s1Var2, s1Var2, y0Var4, y0Var5)) {
                            recyclerView3.T();
                        }
                        r3 = 0;
                    } else {
                        if ((i10 & 4) != 0) {
                            y0Var = null;
                            s0Var.g(s1Var2, d2Var3.f2128b, null);
                        } else {
                            y0Var = null;
                            if ((i10 & 8) != 0) {
                                s0Var.f(s1Var2, d2Var3.f2128b, d2Var3.f2129c);
                            }
                        }
                        r3 = 0;
                    }
                    d2Var3.f2127a = r3;
                    d2Var3.f2128b = y0Var;
                    d2Var3.f2129c = y0Var;
                    d2.f2126d.c(d2Var3);
                    i9--;
                    z7 = false;
                }
                y0Var = null;
                d2Var3.f2127a = r3;
                d2Var3.f2128b = y0Var;
                d2Var3.f2129c = y0Var;
                d2.f2126d.c(d2Var3);
                i9--;
                z7 = false;
            }
            view = null;
        } else {
            z4 = true;
        }
        this.m.f0(j1Var);
        p1Var.f2261b = p1Var.f2264e;
        this.B = false;
        this.C = false;
        p1Var.f2268j = false;
        p1Var.f2269k = false;
        this.m.f = false;
        ArrayList arrayList = j1Var.f2201b;
        if (arrayList != null) {
            arrayList.clear();
        }
        d1 d1Var = this.m;
        if (d1Var.f2122k) {
            d1Var.f2121j = 0;
            d1Var.f2122k = false;
            j1Var.k();
        }
        this.m.Z(p1Var);
        boolean z12 = z4;
        R(z12);
        f0(false);
        ((p.k) z1Var.f2348a).clear();
        ((p.e) z1Var.f2349b).a();
        int[] iArr = this.f2026o0;
        int i14 = iArr[0];
        int i15 = iArr[z12 ? 1 : 0];
        D(iArr);
        if ((iArr[0] == i14 && iArr[z12 ? 1 : 0] == i15) ? false : true) {
            u(0, 0);
        }
        if (this.f2005c0 && this.f2020l != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                if (p1Var.m == -1) {
                    r11 = view;
                } else {
                    r11 = view;
                }
                if (r11 != 0) {
                    if (this.f2008e.w() > 0) {
                        int i16 = p1Var.f2270l;
                        if (i16 != -1) {
                        }
                        iB = p1Var.b();
                        i6 = i3;
                        while (true) {
                            if (i6 < iB) {
                                s1VarF2 = F(i6);
                                if (s1VarF2 != null) {
                                    if (s1VarF2.itemView.hasFocusable()) {
                                        view = s1VarF2.itemView;
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            for (iMin = Math.min(iB, i3) - 1; iMin >= 0; iMin--) {
                                s1VarF = F(iMin);
                                if (s1VarF == null) {
                                    break;
                                    break;
                                } else {
                                    if (s1VarF.itemView.hasFocusable()) {
                                        view = s1VarF.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (((ArrayList) this.f2008e.f424d).contains(r11.itemView)) {
                    if (this.f2008e.w() > 0) {
                        int i17 = p1Var.f2270l;
                        if (i17 != -1) {
                        }
                        iB = p1Var.b();
                        i6 = i3;
                        while (true) {
                            if (i6 < iB) {
                                s1VarF2 = F(i6);
                                if (s1VarF2 != null) {
                                    if (s1VarF2.itemView.hasFocusable()) {
                                        view = s1VarF2.itemView;
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                s1VarF = F(iMin);
                                if (s1VarF == null) {
                                    break;
                                    break;
                                } else {
                                    if (s1VarF.itemView.hasFocusable()) {
                                        view = s1VarF.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (this.f2008e.w() > 0) {
                    int i18 = p1Var.f2270l;
                    if (i18 != -1) {
                    }
                    iB = p1Var.b();
                    i6 = i3;
                    while (true) {
                        if (i6 < iB) {
                            s1VarF2 = F(i6);
                            if (s1VarF2 != null) {
                                if (s1VarF2.itemView.hasFocusable()) {
                                    view = s1VarF2.itemView;
                                } else {
                                    i6++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            s1VarF = F(iMin);
                            if (s1VarF == null) {
                                break;
                                break;
                            } else {
                                if (s1VarF.itemView.hasFocusable()) {
                                    view = s1VarF.itemView;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (view != null) {
                    i7 = p1Var.f2271n;
                    if (i7 != -1) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            } else if (((ArrayList) this.f2008e.f424d).contains(getFocusedChild())) {
                if (p1Var.m == -1 && this.f2020l.hasStableIds()) {
                    long j2 = p1Var.m;
                    t0 t0Var2 = this.f2020l;
                    if (t0Var2 == null || !t0Var2.hasStableIds()) {
                        r11 = view;
                    } else {
                        int iE = this.f2008e.E();
                        int i19 = 0;
                        r11 = view;
                        while (i19 < iE) {
                            s1 s1VarJ3 = J(this.f2008e.D(i19));
                            if (s1VarJ3 != null && !s1VarJ3.isRemoved() && s1VarJ3.getItemId() == j2) {
                                if (!((ArrayList) this.f2008e.f424d).contains(s1VarJ3.itemView)) {
                                    r11 = s1VarJ3;
                                    break;
                                }
                                r11 = s1VarJ3;
                            }
                            i19++;
                            r11 = r11;
                        }
                    }
                } else {
                    r11 = view;
                }
                if (r11 != 0) {
                    if (this.f2008e.w() > 0) {
                        int i110 = p1Var.f2270l;
                        if (i110 != -1) {
                        }
                        iB = p1Var.b();
                        i6 = i3;
                        while (true) {
                            if (i6 < iB) {
                                s1VarF2 = F(i6);
                                if (s1VarF2 != null) {
                                    if (s1VarF2.itemView.hasFocusable()) {
                                        view = s1VarF2.itemView;
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                s1VarF = F(iMin);
                                if (s1VarF == null) {
                                    break;
                                    break;
                                } else {
                                    if (s1VarF.itemView.hasFocusable()) {
                                        view = s1VarF.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (((ArrayList) this.f2008e.f424d).contains(r11.itemView) && r11.itemView.hasFocusable()) {
                    view = r11.itemView;
                } else if (this.f2008e.w() > 0) {
                    int i111 = p1Var.f2270l;
                    i3 = i111 != -1 ? i111 : 0;
                    iB = p1Var.b();
                    i6 = i3;
                    while (true) {
                        if (i6 < iB) {
                            s1VarF2 = F(i6);
                            if (s1VarF2 != null) {
                                if (s1VarF2.itemView.hasFocusable()) {
                                    view = s1VarF2.itemView;
                                } else {
                                    i6++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            s1VarF = F(iMin);
                            if (s1VarF == null) {
                                break;
                            }
                            if (s1VarF.itemView.hasFocusable()) {
                                view = s1VarF.itemView;
                                break;
                            }
                        }
                    }
                }
                if (view != null) {
                    i7 = p1Var.f2271n;
                    if (i7 != -1 && (viewFindViewById = view.findViewById(i7)) != null && viewFindViewById.isFocusable()) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            }
        }
        p1Var.m = -1L;
        p1Var.f2270l = -1;
        p1Var.f2271n = -1;
    }

    public final void q() {
        View viewB;
        d2 d2Var;
        p1 p1Var = this.f2012g0;
        p1Var.a(1);
        A(p1Var);
        p1Var.f2267i = false;
        e0();
        z1 z1Var = this.f;
        p.k kVar = (p.k) z1Var.f2348a;
        p.k kVar2 = (p.k) z1Var.f2348a;
        kVar.clear();
        p.e eVar = (p.e) z1Var.f2349b;
        eVar.a();
        Q();
        U();
        View focusedChild = (this.f2005c0 && hasFocus() && this.f2020l != null) ? getFocusedChild() : null;
        s1 s1VarI = (focusedChild == null || (viewB = B(focusedChild)) == null) ? null : I(viewB);
        if (s1VarI == null) {
            p1Var.m = -1L;
            p1Var.f2270l = -1;
            p1Var.f2271n = -1;
        } else {
            p1Var.m = this.f2020l.hasStableIds() ? s1VarI.getItemId() : -1L;
            p1Var.f2270l = this.B ? -1 : s1VarI.isRemoved() ? s1VarI.mOldPosition : s1VarI.getAdapterPosition();
            View focusedChild2 = s1VarI.itemView;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            p1Var.f2271n = id;
        }
        p1Var.f2266h = p1Var.f2268j && this.f2019k0;
        this.f2019k0 = false;
        this.f2017j0 = false;
        p1Var.f2265g = p1Var.f2269k;
        p1Var.f2264e = this.f2020l.getItemCount();
        D(this.f2026o0);
        if (p1Var.f2268j) {
            int iW = this.f2008e.w();
            for (int i3 = 0; i3 < iW; i3++) {
                s1 s1VarJ = J(this.f2008e.v(i3));
                if (!s1VarJ.shouldIgnore() && (!s1VarJ.isInvalid() || this.f2020l.hasStableIds())) {
                    z0 z0Var = this.K;
                    z0.b(s1VarJ);
                    s1VarJ.getUnmodifiedPayloads();
                    z0Var.getClass();
                    y0 y0Var = new y0();
                    y0Var.a(s1VarJ);
                    d2 d2VarA = (d2) kVar2.getOrDefault(s1VarJ, null);
                    if (d2VarA == null) {
                        d2VarA = d2.a();
                        kVar2.put(s1VarJ, d2VarA);
                    }
                    d2VarA.f2128b = y0Var;
                    d2VarA.f2127a |= 4;
                    if (p1Var.f2266h && s1VarJ.isUpdated() && !s1VarJ.isRemoved() && !s1VarJ.shouldIgnore() && !s1VarJ.isInvalid()) {
                        eVar.e(H(s1VarJ), s1VarJ);
                    }
                }
            }
        }
        if (p1Var.f2269k) {
            int iE = this.f2008e.E();
            for (int i6 = 0; i6 < iE; i6++) {
                s1 s1VarJ2 = J(this.f2008e.D(i6));
                if (!s1VarJ2.shouldIgnore()) {
                    s1VarJ2.saveOldPosition();
                }
            }
            boolean z4 = p1Var.f;
            p1Var.f = false;
            this.m.Y(this.f2002b, p1Var);
            p1Var.f = z4;
            for (int i7 = 0; i7 < this.f2008e.w(); i7++) {
                s1 s1VarJ3 = J(this.f2008e.v(i7));
                if (!s1VarJ3.shouldIgnore() && ((d2Var = (d2) kVar2.getOrDefault(s1VarJ3, null)) == null || (d2Var.f2127a & 4) == 0)) {
                    z0.b(s1VarJ3);
                    boolean zHasAnyOfTheFlags = s1VarJ3.hasAnyOfTheFlags(8192);
                    z0 z0Var2 = this.K;
                    s1VarJ3.getUnmodifiedPayloads();
                    z0Var2.getClass();
                    y0 y0Var2 = new y0();
                    y0Var2.a(s1VarJ3);
                    if (zHasAnyOfTheFlags) {
                        W(s1VarJ3, y0Var2);
                    } else {
                        d2 d2VarA2 = (d2) kVar2.getOrDefault(s1VarJ3, null);
                        if (d2VarA2 == null) {
                            d2VarA2 = d2.a();
                            kVar2.put(s1VarJ3, d2VarA2);
                        }
                        d2VarA2.f2127a |= 2;
                        d2VarA2.f2128b = y0Var2;
                    }
                }
            }
            k();
        } else {
            k();
        }
        R(true);
        f0(false);
        p1Var.f2263d = 2;
    }

    public final void r() {
        e0();
        Q();
        p1 p1Var = this.f2012g0;
        p1Var.a(6);
        this.f2006d.c();
        p1Var.f2264e = this.f2020l.getItemCount();
        p1Var.f2262c = 0;
        p1Var.f2265g = false;
        this.m.Y(this.f2002b, p1Var);
        p1Var.f = false;
        this.f2004c = null;
        p1Var.f2268j = p1Var.f2268j && this.K != null;
        p1Var.f2263d = 4;
        R(true);
        f0(false);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z4) {
        s1 s1VarJ = J(view);
        if (s1VarJ != null) {
            if (s1VarJ.isTmpDetached()) {
                s1VarJ.clearTmpDetachFlag();
            } else if (!s1VarJ.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + s1VarJ + z());
            }
        }
        view.clearAnimation();
        o(view);
        super.removeDetachedView(view, z4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        j0 j0Var = this.m.f2117e;
        if ((j0Var == null || !j0Var.f2190e) && !M() && view2 != null) {
            X(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z4) {
        return this.m.i0(this, view, rect, z4, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z4) {
        ArrayList arrayList = this.f2025o;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((z) arrayList.get(i3)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z4);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f2035t != 0 || this.f2038v) {
            this.f2036u = true;
        } else {
            super.requestLayout();
        }
    }

    public final boolean s(int i3, int i6, int[] iArr, int[] iArr2, int i7) {
        return getScrollingChildHelper().c(i3, i6, iArr, iArr2, i7);
    }

    @Override // android.view.View
    public final void scrollBy(int i3, int i6) {
        d1 d1Var = this.m;
        if (d1Var == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f2038v) {
            return;
        }
        boolean zD = d1Var.d();
        boolean zE = this.m.e();
        if (zD || zE) {
            if (!zD) {
                i3 = 0;
            }
            if (!zE) {
                i6 = 0;
            }
            Z(i3, i6, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i3, int i6) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!M()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int iA = accessibilityEvent != null ? o0.b.a(accessibilityEvent) : 0;
            this.f2041x |= iA != 0 ? iA : 0;
        }
    }

    public void setAccessibilityDelegateCompat(u1 u1Var) {
        this.f2024n0 = u1Var;
        n0.a1.p(this, u1Var);
    }

    public void setAdapter(t0 t0Var) {
        setLayoutFrozen(false);
        t0 t0Var2 = this.f2020l;
        l1 l1Var = this.f2000a;
        if (t0Var2 != null) {
            t0Var2.unregisterAdapterDataObserver(l1Var);
            this.f2020l.onDetachedFromRecyclerView(this);
        }
        z0 z0Var = this.K;
        if (z0Var != null) {
            z0Var.e();
        }
        d1 d1Var = this.m;
        j1 j1Var = this.f2002b;
        if (d1Var != null) {
            d1Var.e0(j1Var);
            this.m.f0(j1Var);
        }
        j1Var.f2200a.clear();
        j1Var.d();
        b bVar = this.f2006d;
        bVar.l((ArrayList) bVar.f2079c);
        bVar.l((ArrayList) bVar.f2080d);
        bVar.f2077a = 0;
        t0 t0Var3 = this.f2020l;
        this.f2020l = t0Var;
        if (t0Var != null) {
            t0Var.registerAdapterDataObserver(l1Var);
            t0Var.onAttachedToRecyclerView(this);
        }
        t0 t0Var4 = this.f2020l;
        j1Var.f2200a.clear();
        j1Var.d();
        i1 i1VarC = j1Var.c();
        if (t0Var3 != null) {
            i1VarC.f2182b--;
        }
        if (i1VarC.f2182b == 0) {
            SparseArray sparseArray = i1VarC.f2181a;
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                ((h1) sparseArray.valueAt(i3)).f2175a.clear();
            }
        }
        if (t0Var4 != null) {
            i1VarC.f2182b++;
        }
        this.f2012g0.f = true;
        V(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(w0 w0Var) {
        if (w0Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z4) {
        if (z4 != this.f2011g) {
            this.J = null;
            this.H = null;
            this.I = null;
            this.G = null;
        }
        this.f2011g = z4;
        super.setClipToPadding(z4);
        if (this.f2033s) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(x0 x0Var) {
        x0Var.getClass();
        this.F = x0Var;
        this.J = null;
        this.H = null;
        this.I = null;
        this.G = null;
    }

    public void setHasFixedSize(boolean z4) {
        this.f2031r = z4;
    }

    public void setItemAnimator(z0 z0Var) {
        z0 z0Var2 = this.K;
        if (z0Var2 != null) {
            z0Var2.e();
            this.K.f2343a = null;
        }
        this.K = z0Var;
        if (z0Var != null) {
            z0Var.f2343a = this.f2021l0;
        }
    }

    public void setItemViewCacheSize(int i3) {
        j1 j1Var = this.f2002b;
        j1Var.f2204e = i3;
        j1Var.k();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z4) {
        suppressLayout(z4);
    }

    public void setLayoutManager(d1 d1Var) {
        j0 j0Var;
        if (d1Var == this.m) {
            return;
        }
        setScrollState(0);
        r1 r1Var = this.f2007d0;
        r1Var.f2286g.removeCallbacks(r1Var);
        r1Var.f2283c.abortAnimation();
        d1 d1Var2 = this.m;
        if (d1Var2 != null && (j0Var = d1Var2.f2117e) != null) {
            j0Var.h();
        }
        d1 d1Var3 = this.m;
        j1 j1Var = this.f2002b;
        if (d1Var3 != null) {
            z0 z0Var = this.K;
            if (z0Var != null) {
                z0Var.e();
            }
            this.m.e0(j1Var);
            this.m.f0(j1Var);
            j1Var.f2200a.clear();
            j1Var.d();
            if (this.f2029q) {
                d1 d1Var4 = this.m;
                d1Var4.f2118g = false;
                d1Var4.N(this);
            }
            this.m.r0(null);
            this.m = null;
        } else {
            j1Var.f2200a.clear();
            j1Var.d();
        }
        androidx.appcompat.app.u0 u0Var = this.f2008e;
        RecyclerView recyclerView = ((s0) u0Var.f422b).f2287a;
        ((i) u0Var.f423c).g();
        ArrayList arrayList = (ArrayList) u0Var.f424d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            s1 s1VarJ = J((View) arrayList.get(size));
            if (s1VarJ != null) {
                s1VarJ.onLeftHiddenState(recyclerView);
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            recyclerView.o(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.m = d1Var;
        if (d1Var != null) {
            if (d1Var.f2114b != null) {
                throw new IllegalArgumentException("LayoutManager " + d1Var + " is already attached to a RecyclerView:" + d1Var.f2114b.z());
            }
            d1Var.r0(this);
            if (this.f2029q) {
                this.m.f2118g = true;
            }
        }
        j1Var.k();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z4) {
        n0.v scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f9149d) {
            ViewGroup viewGroup = scrollingChildHelper.f9148c;
            WeakHashMap weakHashMap = n0.a1.f9068a;
            n0.o0.z(viewGroup);
        }
        scrollingChildHelper.f9149d = z4;
    }

    public void setOnFlingListener(f1 f1Var) {
        this.T = f1Var;
    }

    @Deprecated
    public void setOnScrollListener(g1 g1Var) {
        this.f2014h0 = g1Var;
    }

    public void setPreserveFocusAfterLayout(boolean z4) {
        this.f2005c0 = z4;
    }

    public void setRecycledViewPool(i1 i1Var) {
        j1 j1Var = this.f2002b;
        i1 i1Var2 = j1Var.f2205g;
        if (i1Var2 != null) {
            i1Var2.f2182b--;
        }
        j1Var.f2205g = i1Var;
        if (i1Var == null || j1Var.f2206h.getAdapter() == null) {
            return;
        }
        j1Var.f2205g.f2182b++;
    }

    public void setRecyclerListener(k1 k1Var) {
    }

    public void setScrollState(int i3) {
        j0 j0Var;
        if (i3 == this.L) {
            return;
        }
        this.L = i3;
        if (i3 != 2) {
            r1 r1Var = this.f2007d0;
            r1Var.f2286g.removeCallbacks(r1Var);
            r1Var.f2283c.abortAnimation();
            d1 d1Var = this.m;
            if (d1Var != null && (j0Var = d1Var.f2117e) != null) {
                j0Var.h();
            }
        }
        d1 d1Var2 = this.m;
        if (d1Var2 != null) {
            d1Var2.c0(i3);
        }
        g1 g1Var = this.f2014h0;
        if (g1Var != null) {
            g1Var.a(this, i3);
        }
        ArrayList arrayList = this.i0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((g1) this.i0.get(size)).a(this, i3);
            }
        }
    }

    public void setScrollingTouchSlop(int i3) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i3 != 0) {
            if (i3 == 1) {
                this.S = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i3 + "; using default value");
        }
        this.S = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(q1 q1Var) {
        this.f2002b.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i3) {
        return getScrollingChildHelper().g(i3, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z4) {
        j0 j0Var;
        if (z4 != this.f2038v) {
            i("Do not suppressLayout in layout or scroll");
            if (!z4) {
                this.f2038v = false;
                if (this.f2036u && this.m != null && this.f2020l != null) {
                    requestLayout();
                }
                this.f2036u = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f2038v = true;
            this.f2040w = true;
            setScrollState(0);
            r1 r1Var = this.f2007d0;
            r1Var.f2286g.removeCallbacks(r1Var);
            r1Var.f2283c.abortAnimation();
            d1 d1Var = this.m;
            if (d1Var == null || (j0Var = d1Var.f2117e) == null) {
                return;
            }
            j0Var.h();
        }
    }

    public final void t(int i3, int i6, int i7, int i8, int[] iArr, int i9, int[] iArr2) {
        getScrollingChildHelper().d(i3, i6, i7, i8, iArr, i9, iArr2);
    }

    public final void u(int i3, int i6) {
        this.E++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i3, scrollY - i6);
        g1 g1Var = this.f2014h0;
        if (g1Var != null) {
            g1Var.b(this, i3, i6);
        }
        ArrayList arrayList = this.i0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((g1) this.i0.get(size)).b(this, i3, i6);
            }
        }
        this.E--;
    }

    public final void v() {
        if (this.J != null) {
            return;
        }
        this.F.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.J = edgeEffect;
        if (this.f2011g) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void w() {
        if (this.G != null) {
            return;
        }
        this.F.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.G = edgeEffect;
        if (this.f2011g) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void x() {
        if (this.I != null) {
            return;
        }
        this.F.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.I = edgeEffect;
        if (this.f2011g) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void y() {
        if (this.H != null) {
            return;
        }
        this.F.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.H = edgeEffect;
        if (this.f2011g) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final String z() {
        return " " + super.toString() + ", adapter:" + this.f2020l + ", layout:" + this.m + ", context:" + getContext();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.recyclerViewStyle);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i3) {
        float fA;
        float fA2;
        char c2;
        ClassLoader classLoader;
        Constructor constructor;
        super(context, attributeSet, i3);
        int i6 = 0;
        this.f2000a = new l1(i6, this);
        this.f2002b = new j1(this);
        this.f = new z1(4);
        this.f2013h = new q0(this, i6);
        this.f2015i = new Rect();
        this.f2016j = new Rect();
        this.f2018k = new RectF();
        this.f2023n = new ArrayList();
        this.f2025o = new ArrayList();
        this.f2035t = 0;
        this.B = false;
        this.C = false;
        this.D = 0;
        this.E = 0;
        this.F = new x0();
        p pVar = new p();
        Object[] objArr = null;
        pVar.f2343a = null;
        pVar.f2344b = new ArrayList();
        pVar.f2345c = 120L;
        pVar.f2346d = 120L;
        pVar.f2347e = 250L;
        pVar.f = 250L;
        pVar.f2245g = true;
        pVar.f2246h = new ArrayList();
        pVar.f2247i = new ArrayList();
        pVar.f2248j = new ArrayList();
        pVar.f2249k = new ArrayList();
        pVar.f2250l = new ArrayList();
        pVar.m = new ArrayList();
        pVar.f2251n = new ArrayList();
        pVar.f2252o = new ArrayList();
        pVar.f2253p = new ArrayList();
        pVar.f2254q = new ArrayList();
        pVar.f2255r = new ArrayList();
        this.K = pVar;
        this.L = 0;
        this.M = -1;
        this.f2001a0 = Float.MIN_VALUE;
        this.f2003b0 = Float.MIN_VALUE;
        this.f2005c0 = true;
        this.f2007d0 = new r1(this);
        this.f2010f0 = new a0();
        p1 p1Var = new p1();
        p1Var.f2260a = -1;
        p1Var.f2261b = 0;
        p1Var.f2262c = 0;
        p1Var.f2263d = 1;
        p1Var.f2264e = 0;
        p1Var.f = false;
        p1Var.f2265g = false;
        p1Var.f2266h = false;
        p1Var.f2267i = false;
        p1Var.f2268j = false;
        p1Var.f2269k = false;
        this.f2012g0 = p1Var;
        this.f2017j0 = false;
        this.f2019k0 = false;
        s0 s0Var = new s0(this);
        this.f2021l0 = s0Var;
        this.f2022m0 = false;
        this.f2026o0 = new int[2];
        this.f2030q0 = new int[2];
        this.f2032r0 = new int[2];
        this.f2034s0 = new int[2];
        this.t0 = new ArrayList();
        this.f2037u0 = new q0(this, 1);
        this.f2039v0 = new s0(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.S = viewConfiguration.getScaledTouchSlop();
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            Method method = n0.d1.f9083a;
            fA = n0.b1.a(viewConfiguration);
        } else {
            fA = n0.d1.a(viewConfiguration, context);
        }
        this.f2001a0 = fA;
        if (i7 >= 26) {
            fA2 = n0.b1.b(viewConfiguration);
        } else {
            fA2 = n0.d1.a(viewConfiguration, context);
        }
        this.f2003b0 = fA2;
        this.U = viewConfiguration.getScaledMinimumFlingVelocity();
        this.V = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.K.f2343a = s0Var;
        this.f2006d = new b(new s0(this));
        this.f2008e = new androidx.appcompat.app.u0(new s0(this));
        WeakHashMap weakHashMap = n0.a1.f9068a;
        if ((i7 >= 26 ? n0.r0.b(this) : 0) == 0 && i7 >= 26) {
            n0.r0.l(this, 8);
        }
        if (n0.i0.c(this) == 0) {
            n0.i0.s(this, 1);
        }
        this.f2043z = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new u1(this));
        int[] iArr = e1.a.f8397a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, 0);
        if (i7 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i3, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f2011g = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
                Resources resources = getContext().getResources();
                c2 = 3;
                new z(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.yscoco.kanha.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.yscoco.kanha.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.yscoco.kanha.R.dimen.fastscroll_margin));
            } else {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + z());
            }
        } else {
            c2 = 3;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(d1.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(f1998x0);
                        Object[] objArr2 = new Object[4];
                        objArr2[0] = context;
                        objArr2[1] = attributeSet;
                        objArr2[2] = Integer.valueOf(i3);
                        objArr2[c2] = 0;
                        objArr = objArr2;
                    } catch (NoSuchMethodException e7) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e8) {
                            e8.initCause(e7);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e8);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((d1) constructor.newInstance(objArr));
                } catch (ClassCastException e9) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e9);
                } catch (ClassNotFoundException e10) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e10);
                } catch (IllegalAccessException e11) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e11);
                } catch (InstantiationException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e12);
                } catch (InvocationTargetException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e13);
                }
            }
        }
        int i8 = Build.VERSION.SDK_INT;
        int[] iArr2 = f1997w0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i3, 0);
        if (i8 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i3, 0);
        }
        boolean z4 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z4);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        d1 d1Var = this.m;
        if (d1Var != null) {
            return d1Var.t(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + z());
    }
}
