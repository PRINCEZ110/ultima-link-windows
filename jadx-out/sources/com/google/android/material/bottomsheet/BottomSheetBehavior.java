package com.google.android.material.bottomsheet;

import a3.n;
import a3.x;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.app.i;
import androidx.appcompat.app.q0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import com.yscoco.lib.util.LicenseUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import n0.a1;
import n0.c;
import n0.h;
import n0.i0;
import n0.l0;
import n0.m1;
import n0.o0;
import n0.q1;
import o0.g;
import s0.d;
import u3.f;
import y.b;
import y.e;
import y4.j;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends b {
    public final x A;
    public final ValueAnimator B;
    public final int C;
    public int D;
    public int E;
    public final float F;
    public int G;
    public final float H;
    public boolean I;
    public boolean J;
    public final boolean K;
    public int L;
    public d M;
    public boolean N;
    public int O;
    public boolean P;
    public final float Q;
    public int R;
    public int S;
    public int T;
    public WeakReference U;
    public WeakReference V;
    public WeakReference W;
    public final ArrayList X;
    public VelocityTracker Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4068a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f4069a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4070b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f4071b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4072c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public HashMap f4073c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4074d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final SparseIntArray f4075d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4076e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final f4.a f4077e0;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f4080i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ColorStateList f4081j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4082k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4083l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f4084n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f4085o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f4086p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f4087q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f4088r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f4089s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f4090t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f4091u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4092v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4093w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f4094x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p f4095y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4096z;

    public BottomSheetBehavior() {
        this.f4068a = 0;
        this.f4070b = true;
        this.f4082k = -1;
        this.f4083l = -1;
        this.A = new x(this);
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = 4;
        this.Q = 0.1f;
        this.X = new ArrayList();
        this.f4075d0 = new SparseIntArray();
        this.f4077e0 = new f4.a(this, 0);
    }

    public static View w(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = a1.f9068a;
        if (o0.p(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewW = w(viewGroup.getChildAt(i3));
            if (viewW != null) {
                return viewW;
            }
        }
        return null;
    }

    public static int x(int i3, int i6, int i7, int i8) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, i6, i8);
        if (i7 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i7), 1073741824);
        }
        if (size != 0) {
            i7 = Math.min(size, i7);
        }
        return View.MeasureSpec.makeMeasureSpec(i7, Integer.MIN_VALUE);
    }

    public final void A(BottomSheetDragHandleView bottomSheetDragHandleView) {
        WeakReference weakReference;
        if (bottomSheetDragHandleView != null || (weakReference = this.V) == null) {
            this.V = new WeakReference(bottomSheetDragHandleView);
            H(bottomSheetDragHandleView, 1);
        } else {
            u((View) weakReference.get(), 1);
            this.V = null;
        }
    }

    public final void B(int i3) {
        if (i3 == -1) {
            if (this.f) {
                return;
            } else {
                this.f = true;
            }
        } else {
            if (!this.f && this.f4076e == i3) {
                return;
            }
            this.f = false;
            this.f4076e = Math.max(0, i3);
        }
        K();
    }

    public final void C(int i3) {
        if (i3 == 1 || i3 == 2) {
            throw new IllegalArgumentException(n.m(new StringBuilder("STATE_"), i3 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.I && i3 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i3);
            return;
        }
        int i6 = (i3 == 6 && this.f4070b && z(i3) <= this.D) ? 3 : i3;
        WeakReference weakReference = this.U;
        if (weakReference == null || weakReference.get() == null) {
            D(i3);
            return;
        }
        View view = (View) this.U.get();
        androidx.activity.d dVar = new androidx.activity.d(this, view, i6);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (l0.b(view)) {
                view.post(dVar);
                return;
            }
        }
        dVar.run();
    }

    public final void D(int i3) {
        if (this.L == i3) {
            return;
        }
        this.L = i3;
        if (i3 != 4 && i3 != 3 && i3 != 6) {
            boolean z4 = this.I;
        }
        WeakReference weakReference = this.U;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        int i6 = 0;
        if (i3 == 3) {
            J(true);
        } else if (i3 == 6 || i3 == 5 || i3 == 4) {
            J(false);
        }
        I(i3, true);
        while (true) {
            ArrayList arrayList = this.X;
            if (i6 >= arrayList.size()) {
                G();
                return;
            }
            BottomSheetDragHandleView bottomSheetDragHandleView = ((f4.b) arrayList.get(i6)).f8429a;
            int i7 = BottomSheetDragHandleView.m;
            bottomSheetDragHandleView.d(i3);
            i6++;
        }
    }

    public final boolean E(View view, float f) {
        if (this.J) {
            return true;
        }
        if (view.getTop() < this.G) {
            return false;
        }
        return Math.abs(((f * this.Q) + ((float) view.getTop())) - ((float) this.G)) / ((float) t()) > 0.5f;
    }

    public final void F(View view, int i3, boolean z4) {
        int iZ = z(i3);
        d dVar = this.M;
        if (dVar == null || (!z4 ? dVar.s(view, view.getLeft(), iZ) : dVar.q(view.getLeft(), iZ))) {
            D(i3);
            return;
        }
        D(2);
        I(i3, true);
        this.A.a(i3);
    }

    public final void G() {
        WeakReference weakReference = this.U;
        if (weakReference != null) {
            H((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.V;
        if (weakReference2 != null) {
            H((View) weakReference2.get(), 1);
        }
    }

    public final void H(View view, int i3) {
        int iA;
        int i6;
        if (view == null) {
            return;
        }
        u(view, i3);
        if (!this.f4070b && this.L != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            i iVar = new i(this, 6);
            ArrayList arrayListF = a1.f(view);
            int i7 = 0;
            while (true) {
                if (i7 >= arrayListF.size()) {
                    int i8 = 0;
                    int i9 = -1;
                    while (true) {
                        int[] iArr = a1.f9071d;
                        if (i8 >= iArr.length || i9 != -1) {
                            break;
                        }
                        int i10 = iArr[i8];
                        boolean z4 = true;
                        for (int i11 = 0; i11 < arrayListF.size(); i11++) {
                            z4 &= ((g) arrayListF.get(i11)).a() != i10;
                        }
                        if (z4) {
                            i9 = i10;
                        }
                        i8++;
                    }
                    iA = i9;
                    break;
                }
                if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((g) arrayListF.get(i7)).f9373a).getLabel())) {
                    iA = ((g) arrayListF.get(i7)).a();
                    break;
                }
                i7++;
            }
            if (iA != -1) {
                i6 = iA;
                g gVar = new g(null, i6, string, iVar, null);
                View.AccessibilityDelegate accessibilityDelegateD = a1.d(view);
                c cVar = accessibilityDelegateD == null ? null : accessibilityDelegateD instanceof n0.a ? ((n0.a) accessibilityDelegateD).f9067a : new c(accessibilityDelegateD);
                if (cVar == null) {
                    cVar = new c();
                }
                a1.p(view, cVar);
                a1.m(view, gVar.a());
                a1.f(view).add(gVar);
                a1.i(view, 0);
            } else {
                i6 = iA;
            }
            this.f4075d0.put(i3, i6);
        }
        if (this.I && this.L != 5) {
            a1.n(view, g.f9370l, null, new i(this, 5));
        }
        int i12 = this.L;
        if (i12 == 3) {
            a1.n(view, g.f9369k, null, new i(this, this.f4070b ? 4 : 6));
            return;
        }
        if (i12 == 4) {
            a1.n(view, g.f9368j, null, new i(this, this.f4070b ? 3 : 6));
        } else {
            if (i12 != 6) {
                return;
            }
            a1.n(view, g.f9369k, null, new i(this, 4));
            a1.n(view, g.f9368j, null, new i(this, 3));
        }
    }

    public final void I(int i3, boolean z4) {
        j jVar;
        if (i3 == 2) {
            return;
        }
        boolean z6 = this.L == 3 && (this.f4094x || y() == 0);
        if (this.f4096z == z6 || (jVar = this.f4080i) == null) {
            return;
        }
        this.f4096z = z6;
        ValueAnimator valueAnimator = this.B;
        if (!z4 || valueAnimator == null) {
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            jVar.n(this.f4096z ? 0.0f : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.reverse();
            return;
        }
        float f = z6 ? 0.0f : 1.0f;
        valueAnimator.setFloatValues(1.0f - f, f);
        valueAnimator.start();
    }

    public final void J(boolean z4) {
        WeakReference weakReference = this.U;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z4) {
                if (this.f4073c0 != null) {
                    return;
                } else {
                    this.f4073c0 = new HashMap(childCount);
                }
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                if (childAt != this.U.get() && z4) {
                    this.f4073c0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z4) {
                return;
            }
            this.f4073c0 = null;
        }
    }

    public final void K() {
        View view;
        if (this.U != null) {
            s();
            if (this.L != 4 || (view = (View) this.U.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // y.b
    public final void c(e eVar) {
        this.U = null;
        this.M = null;
    }

    @Override // y.b
    public final void f() {
        this.U = null;
        this.M = null;
    }

    @Override // y.b
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        d dVar;
        if (!view.isShown() || !this.K) {
            this.N = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.Z = -1;
            VelocityTracker velocityTracker = this.Y;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.Y = null;
            }
        }
        if (this.Y == null) {
            this.Y = VelocityTracker.obtain();
        }
        this.Y.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x6 = (int) motionEvent.getX();
            this.f4069a0 = (int) motionEvent.getY();
            if (this.L != 2) {
                WeakReference weakReference = this.W;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.t(view2, x6, this.f4069a0)) {
                    this.Z = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f4071b0 = true;
                }
            }
            this.N = this.Z == -1 && !coordinatorLayout.t(view, x6, this.f4069a0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f4071b0 = false;
            this.Z = -1;
            if (this.N) {
                this.N = false;
                return false;
            }
        }
        if (this.N || (dVar = this.M) == null || !dVar.r(motionEvent)) {
            WeakReference weakReference2 = this.W;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.N || this.L == 1 || coordinatorLayout.t(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.M == null || Math.abs(this.f4069a0 - motionEvent.getY()) <= this.M.f10107b) {
                return false;
            }
        }
        return true;
    }

    @Override // y.b
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
        WeakHashMap weakHashMap = a1.f9068a;
        if (i0.b(coordinatorLayout) && !i0.b(view)) {
            view.setFitsSystemWindows(true);
        }
        int i6 = 0;
        if (this.U == null) {
            this.f4078g = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            int i7 = Build.VERSION.SDK_INT;
            boolean z4 = (i7 < 29 || this.f4084n || this.f) ? false : true;
            if (this.f4085o || this.f4086p || this.f4087q || this.f4089s || this.f4090t || this.f4091u || z4) {
                d0.e(view, new q0(this, z4));
            }
            h hVar = new h(view);
            if (i7 >= 30) {
                q1.g(view, hVar);
            } else {
                Object tag = view.getTag(R.id.tag_on_apply_window_listener);
                View.OnApplyWindowInsetsListener m1Var = new m1(view, hVar);
                view.setTag(R.id.tag_window_insets_animation_callback, m1Var);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(m1Var);
                }
            }
            this.U = new WeakReference(view);
            j jVar = this.f4080i;
            if (jVar != null) {
                i0.q(view, jVar);
                float fI = this.H;
                if (fI == -1.0f) {
                    fI = o0.i(view);
                }
                jVar.l(fI);
            } else {
                ColorStateList colorStateList = this.f4081j;
                if (colorStateList != null) {
                    o0.q(view, colorStateList);
                }
            }
            G();
            if (i0.c(view) == 0) {
                i0.s(view, 1);
            }
        }
        if (this.M == null) {
            this.M = new d(coordinatorLayout.getContext(), coordinatorLayout, this.f4077e0);
        }
        int top = view.getTop();
        coordinatorLayout.v(view, i3);
        this.S = coordinatorLayout.getWidth();
        this.T = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.R = height;
        int i8 = this.T;
        int i9 = i8 - height;
        int i10 = this.f4093w;
        if (i9 < i10) {
            if (this.f4088r) {
                this.R = i8;
            } else {
                this.R = i8 - i10;
            }
        }
        this.D = Math.max(0, i8 - this.R);
        this.E = (int) ((1.0f - this.F) * this.T);
        s();
        int i11 = this.L;
        if (i11 == 3) {
            view.offsetTopAndBottom(y());
        } else if (i11 == 6) {
            view.offsetTopAndBottom(this.E);
        } else if (this.I && i11 == 5) {
            view.offsetTopAndBottom(this.T);
        } else if (i11 == 4) {
            view.offsetTopAndBottom(this.G);
        } else if (i11 == 1 || i11 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        I(this.L, false);
        this.W = new WeakReference(w(view));
        while (true) {
            ArrayList arrayList = this.X;
            if (i6 >= arrayList.size()) {
                return true;
            }
            ((f4.b) arrayList.get(i6)).getClass();
            i6++;
        }
    }

    @Override // y.b
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i3, int i6, int i7) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(x(i3, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, this.f4082k, marginLayoutParams.width), x(i7, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f4083l, marginLayoutParams.height));
        return true;
    }

    @Override // y.b
    public final boolean j(View view) {
        WeakReference weakReference = this.W;
        return (weakReference == null || view != weakReference.get() || this.L == 3) ? false : true;
    }

    @Override // y.b
    public final void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i6, int[] iArr, int i7) {
        if (i7 == 1) {
            return;
        }
        WeakReference weakReference = this.W;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i8 = top - i6;
        boolean z4 = this.K;
        if (i6 > 0) {
            if (i8 < y()) {
                int iY = top - y();
                iArr[1] = iY;
                int i9 = -iY;
                WeakHashMap weakHashMap = a1.f9068a;
                view.offsetTopAndBottom(i9);
                D(3);
            } else {
                if (!z4) {
                    return;
                }
                iArr[1] = i6;
                WeakHashMap weakHashMap2 = a1.f9068a;
                view.offsetTopAndBottom(-i6);
                D(1);
            }
        } else if (i6 < 0 && !view2.canScrollVertically(-1)) {
            int i10 = this.G;
            if (i8 > i10 && !this.I) {
                int i11 = top - i10;
                iArr[1] = i11;
                int i12 = -i11;
                WeakHashMap weakHashMap3 = a1.f9068a;
                view.offsetTopAndBottom(i12);
                D(4);
            } else {
                if (!z4) {
                    return;
                }
                iArr[1] = i6;
                WeakHashMap weakHashMap4 = a1.f9068a;
                view.offsetTopAndBottom(-i6);
                D(1);
            }
        }
        v(view.getTop());
        this.O = i6;
        this.P = true;
    }

    @Override // y.b
    public final void n(View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        int i3 = this.f4068a;
        if (i3 != 0) {
            if (i3 == -1 || (i3 & 1) == 1) {
                this.f4076e = savedState.f4098d;
            }
            if (i3 == -1 || (i3 & 2) == 2) {
                this.f4070b = savedState.f4099e;
            }
            if (i3 == -1 || (i3 & 4) == 4) {
                this.I = savedState.f;
            }
            if (i3 == -1 || (i3 & 8) == 8) {
                this.J = savedState.f4100g;
            }
        }
        int i6 = savedState.f4097c;
        if (i6 == 1 || i6 == 2) {
            this.L = 4;
        } else {
            this.L = i6;
        }
    }

    @Override // y.b
    public final Parcelable o(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new SavedState(this);
    }

    @Override // y.b
    public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i3, int i6) {
        this.O = 0;
        this.P = false;
        return (i3 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    @Override // y.b
    public final void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i3) {
        int top;
        int top2;
        int i6;
        float yVelocity;
        int i7 = 3;
        if (view.getTop() == y()) {
            D(3);
            return;
        }
        WeakReference weakReference = this.W;
        if (weakReference != null && view2 == weakReference.get() && this.P) {
            if (this.O > 0) {
                if (!this.f4070b && view.getTop() > this.E) {
                    i7 = 6;
                }
            } else if (this.I) {
                VelocityTracker velocityTracker = this.Y;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(LicenseUtil.VALIDATE_LINE, this.f4072c);
                    yVelocity = this.Y.getYVelocity(this.Z);
                }
                if (E(view, yVelocity)) {
                    i7 = 5;
                } else if (this.O == 0) {
                    top2 = view.getTop();
                    if (this.f4070b) {
                        i6 = this.E;
                        if (top2 < i6) {
                            if (top2 >= Math.abs(top2 - this.G)) {
                            }
                        } else if (Math.abs(top2 - i6) < Math.abs(top2 - this.G)) {
                            i7 = 4;
                        }
                        i7 = 6;
                    } else if (Math.abs(top2 - this.D) >= Math.abs(top2 - this.G)) {
                        i7 = 4;
                    }
                } else {
                    if (!this.f4070b) {
                        top = view.getTop();
                        if (Math.abs(top - this.E) < Math.abs(top - this.G)) {
                            i7 = 6;
                        }
                    }
                    i7 = 4;
                }
            } else if (this.O == 0) {
                top2 = view.getTop();
                if (this.f4070b) {
                    i6 = this.E;
                    if (top2 < i6) {
                        if (top2 >= Math.abs(top2 - this.G)) {
                        }
                    } else if (Math.abs(top2 - i6) < Math.abs(top2 - this.G)) {
                        i7 = 4;
                    }
                    i7 = 6;
                } else if (Math.abs(top2 - this.D) >= Math.abs(top2 - this.G)) {
                    i7 = 4;
                }
            } else {
                if (!this.f4070b) {
                    top = view.getTop();
                    if (Math.abs(top - this.E) < Math.abs(top - this.G)) {
                        i7 = 6;
                    }
                }
                i7 = 4;
            }
            F(view, i7, false);
            this.P = false;
        }
    }

    @Override // y.b
    public final boolean r(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i3 = this.L;
        if (i3 == 1 && actionMasked == 0) {
            return true;
        }
        d dVar = this.M;
        if (dVar != null && (this.K || i3 == 1)) {
            dVar.k(motionEvent);
        }
        if (actionMasked == 0) {
            this.Z = -1;
            VelocityTracker velocityTracker = this.Y;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.Y = null;
            }
        }
        if (this.Y == null) {
            this.Y = VelocityTracker.obtain();
        }
        this.Y.addMovement(motionEvent);
        if (this.M != null && ((this.K || this.L == 1) && actionMasked == 2 && !this.N)) {
            float fAbs = Math.abs(this.f4069a0 - motionEvent.getY());
            d dVar2 = this.M;
            if (fAbs > dVar2.f10107b) {
                dVar2.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.N;
    }

    public final void s() {
        int iT = t();
        if (this.f4070b) {
            this.G = Math.max(this.T - iT, this.D);
        } else {
            this.G = this.T - iT;
        }
    }

    public final int t() {
        int i3;
        if (this.f) {
            return Math.min(Math.max(this.f4078g, this.T - ((this.S * 9) / 16)), this.R) + this.f4092v;
        }
        return (this.f4084n || this.f4085o || (i3 = this.m) <= 0) ? this.f4076e + this.f4092v : Math.max(this.f4076e, i3 + this.f4079h);
    }

    public final void u(View view, int i3) {
        if (view == null) {
            return;
        }
        a1.m(view, 524288);
        a1.i(view, 0);
        a1.m(view, 262144);
        a1.i(view, 0);
        a1.m(view, 1048576);
        a1.i(view, 0);
        SparseIntArray sparseIntArray = this.f4075d0;
        int i6 = sparseIntArray.get(i3, -1);
        if (i6 != -1) {
            a1.m(view, i6);
            a1.i(view, 0);
            sparseIntArray.delete(i3);
        }
    }

    public final void v(int i3) {
        if (((View) this.U.get()) != null) {
            ArrayList arrayList = this.X;
            if (arrayList.isEmpty()) {
                return;
            }
            int i6 = this.G;
            if (i3 <= i6 && i6 != y()) {
                y();
            }
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                ((f4.b) arrayList.get(i7)).getClass();
            }
        }
    }

    public final int y() {
        if (this.f4070b) {
            return this.D;
        }
        return Math.max(this.C, this.f4088r ? 0 : this.f4093w);
    }

    public final int z(int i3) {
        if (i3 == 3) {
            return y();
        }
        if (i3 == 4) {
            return this.G;
        }
        if (i3 == 5) {
            return this.T;
        }
        if (i3 == 6) {
            return this.E;
        }
        throw new IllegalArgumentException(n.e(i3, "Invalid state to get top offset: "));
    }

    public static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4097c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4098d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f4099e;
        public final boolean f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f4100g;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4097c = parcel.readInt();
            this.f4098d = parcel.readInt();
            this.f4099e = parcel.readInt() == 1;
            this.f = parcel.readInt() == 1;
            this.f4100g = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f4097c);
            parcel.writeInt(this.f4098d);
            parcel.writeInt(this.f4099e ? 1 : 0);
            parcel.writeInt(this.f ? 1 : 0);
            parcel.writeInt(this.f4100g ? 1 : 0);
        }

        public SavedState(BottomSheetBehavior bottomSheetBehavior) {
            super(AbsSavedState.EMPTY_STATE);
            this.f4097c = bottomSheetBehavior.L;
            this.f4098d = bottomSheetBehavior.f4076e;
            this.f4099e = bottomSheetBehavior.f4070b;
            this.f = bottomSheetBehavior.I;
            this.f4100g = bottomSheetBehavior.J;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i3;
        this.f4068a = 0;
        this.f4070b = true;
        this.f4082k = -1;
        this.f4083l = -1;
        this.A = new x(this);
        this.F = 0.5f;
        this.H = -1.0f;
        this.K = true;
        this.L = 4;
        this.Q = 0.1f;
        this.X = new ArrayList();
        this.f4075d0 = new SparseIntArray();
        this.f4077e0 = new f4.a(this, 0);
        this.f4079h = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3.a.f11171g);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f4081j = f.q(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.f4095y = p.d(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        p pVar = this.f4095y;
        if (pVar != null) {
            j jVar = new j(pVar);
            this.f4080i = jVar;
            jVar.k(context);
            ColorStateList colorStateList = this.f4081j;
            if (colorStateList != null) {
                this.f4080i.m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f4080i.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.B = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.B.addUpdateListener(new b4.e(6, this));
        this.H = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f4082k = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f4083l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null && (i3 = typedValuePeekValue.data) == -1) {
            B(i3);
        } else {
            B(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(8, false);
        if (this.I != z4) {
            this.I = z4;
            if (!z4 && this.L == 5) {
                C(4);
            }
            G();
        }
        this.f4084n = typedArrayObtainStyledAttributes.getBoolean(13, false);
        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f4070b != z6) {
            this.f4070b = z6;
            if (this.U != null) {
                s();
            }
            D((this.f4070b && this.L == 6) ? 3 : this.L);
            I(this.L, true);
            G();
        }
        this.J = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.K = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f4068a = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f > 0.0f && f < 1.0f) {
            this.F = f;
            if (this.U != null) {
                this.E = (int) ((1.0f - f) * this.T);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i6 = typedValuePeekValue2.data;
                if (i6 >= 0) {
                    this.C = i6;
                    I(this.L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.C = dimensionPixelOffset;
                    I(this.L, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f4074d = typedArrayObtainStyledAttributes.getInt(11, 500);
            this.f4085o = typedArrayObtainStyledAttributes.getBoolean(17, false);
            this.f4086p = typedArrayObtainStyledAttributes.getBoolean(18, false);
            this.f4087q = typedArrayObtainStyledAttributes.getBoolean(19, false);
            this.f4088r = typedArrayObtainStyledAttributes.getBoolean(20, true);
            this.f4089s = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f4090t = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.f4091u = typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.f4094x = typedArrayObtainStyledAttributes.getBoolean(23, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f4072c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    @Override // y.b
    public final void l(CoordinatorLayout coordinatorLayout, View view, int i3, int i6, int i7, int[] iArr) {
    }
}
