package com.google.android.material.sidesheet;

import a3.n;
import a3.x;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.yscoco.kanha.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.l0;
import n0.o0;
import o0.g;
import s0.d;
import u3.f;
import y.b;
import y.e;
import y0.h;
import y4.j;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f4746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f4747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f4748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f4749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f4750e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f4753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4754j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f4755k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4756l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4757n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public WeakReference f4758o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public WeakReference f4759p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4760q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public VelocityTracker f4761r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4762s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final LinkedHashSet f4763t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final f4.a f4764u;

    public SideSheetBehavior() {
        this.f4750e = new x(this);
        this.f4751g = true;
        this.f4752h = 5;
        this.f4755k = 0.1f;
        this.f4760q = -1;
        this.f4763t = new LinkedHashSet();
        this.f4764u = new f4.a(this, 1);
    }

    @Override // y.b
    public final void c(e eVar) {
        this.f4758o = null;
        this.f4753i = null;
    }

    @Override // y.b
    public final void f() {
        this.f4758o = null;
        this.f4753i = null;
    }

    @Override // y.b
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        d dVar;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && a1.e(view) == null) || !this.f4751g) {
            this.f4754j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.f4761r) != null) {
            velocityTracker.recycle();
            this.f4761r = null;
        }
        if (this.f4761r == null) {
            this.f4761r = VelocityTracker.obtain();
        }
        this.f4761r.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f4762s = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f4754j) {
            this.f4754j = false;
            return false;
        }
        return (this.f4754j || (dVar = this.f4753i) == null || !dVar.r(motionEvent)) ? false : true;
    }

    @Override // y.b
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
        int i6;
        int i7;
        View viewFindViewById;
        WeakHashMap weakHashMap = a1.f9068a;
        if (i0.b(coordinatorLayout) && !i0.b(view)) {
            view.setFitsSystemWindows(true);
        }
        int left = 0;
        if (this.f4758o == null) {
            this.f4758o = new WeakReference(view);
            j jVar = this.f4747b;
            if (jVar != null) {
                i0.q(view, jVar);
                float fI = this.f;
                if (fI == -1.0f) {
                    fI = o0.i(view);
                }
                jVar.l(fI);
            } else {
                ColorStateList colorStateList = this.f4748c;
                if (colorStateList != null) {
                    o0.q(view, colorStateList);
                }
            }
            int i8 = this.f4752h == 5 ? 4 : 0;
            if (view.getVisibility() != i8) {
                view.setVisibility(i8);
            }
            v();
            if (i0.c(view) == 0) {
                i0.s(view, 1);
            }
            if (a1.e(view) == null) {
                a1.q(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        if (this.f4753i == null) {
            this.f4753i = new d(coordinatorLayout.getContext(), coordinatorLayout, this.f4764u);
        }
        h hVar = this.f4746a;
        hVar.getClass();
        int left2 = view.getLeft() - ((SideSheetBehavior) hVar.f10817a).f4757n;
        coordinatorLayout.v(view, i3);
        this.m = coordinatorLayout.getWidth();
        this.f4756l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            hVar.getClass();
            i6 = marginLayoutParams.rightMargin;
        } else {
            i6 = 0;
        }
        this.f4757n = i6;
        int i9 = this.f4752h;
        if (i9 == 1 || i9 == 2) {
            hVar.getClass();
            left = left2 - (view.getLeft() - ((SideSheetBehavior) hVar.f10817a).f4757n);
        } else if (i9 != 3) {
            if (i9 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f4752h);
            }
            left = ((SideSheetBehavior) hVar.f10817a).m;
        }
        view.offsetLeftAndRight(left);
        if (this.f4759p == null && (i7 = this.f4760q) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i7)) != null) {
            this.f4759p = new WeakReference(viewFindViewById);
        }
        Iterator it = this.f4763t.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // y.b
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i3, int i6, int i7) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i7, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // y.b
    public final void n(View view, Parcelable parcelable) {
        int i3 = ((SavedState) parcelable).f4765c;
        if (i3 == 1 || i3 == 2) {
            i3 = 5;
        }
        this.f4752h = i3;
    }

    @Override // y.b
    public final Parcelable o(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new SavedState(this);
    }

    @Override // y.b
    public final boolean r(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f4752h == 1 && actionMasked == 0) {
            return true;
        }
        if (t()) {
            this.f4753i.k(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f4761r) != null) {
            velocityTracker.recycle();
            this.f4761r = null;
        }
        if (this.f4761r == null) {
            this.f4761r = VelocityTracker.obtain();
        }
        this.f4761r.addMovement(motionEvent);
        if (t() && actionMasked == 2 && !this.f4754j && t()) {
            float fAbs = Math.abs(this.f4762s - motionEvent.getX());
            d dVar = this.f4753i;
            if (fAbs > dVar.f10107b) {
                dVar.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f4754j;
    }

    public final void s(int i3) {
        View view;
        if (this.f4752h == i3) {
            return;
        }
        this.f4752h = i3;
        WeakReference weakReference = this.f4758o;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i6 = this.f4752h == 5 ? 4 : 0;
        if (view.getVisibility() != i6) {
            view.setVisibility(i6);
        }
        Iterator it = this.f4763t.iterator();
        if (it.hasNext()) {
            throw n.d(it);
        }
        v();
    }

    public final boolean t() {
        if (this.f4753i != null) {
            return this.f4751g || this.f4752h == 1;
        }
        return false;
    }

    public final void u(View view, int i3, boolean z4) {
        int iA;
        SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f4746a.f10817a;
        if (i3 == 3) {
            iA = sideSheetBehavior.f4746a.a();
        } else {
            if (i3 != 5) {
                throw new IllegalArgumentException(n.e(i3, "Invalid state to get outer edge offset: "));
            }
            iA = ((SideSheetBehavior) sideSheetBehavior.f4746a.f10817a).m;
        }
        d dVar = sideSheetBehavior.f4753i;
        if (dVar == null || (!z4 ? dVar.s(view, iA, view.getTop()) : dVar.q(iA, view.getTop()))) {
            s(i3);
        } else {
            s(2);
            this.f4750e.a(i3);
        }
    }

    public final void v() {
        View view;
        WeakReference weakReference = this.f4758o;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        a1.m(view, 262144);
        a1.i(view, 0);
        a1.m(view, 1048576);
        a1.i(view, 0);
        int i3 = 5;
        if (this.f4752h != 5) {
            a1.n(view, g.f9370l, null, new com.jieli.bluetooth.impl.callback.e(i3, 2, this));
        }
        int i6 = 3;
        if (this.f4752h != 3) {
            a1.n(view, g.f9368j, null, new com.jieli.bluetooth.impl.callback.e(i6, 2, this));
        }
    }

    public static class SavedState extends androidx.customview.view.AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4765c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4765c = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f4765c);
        }

        public SavedState(SideSheetBehavior sideSheetBehavior) {
            super(AbsSavedState.EMPTY_STATE);
            this.f4765c = sideSheetBehavior.f4752h;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.f4750e = new x(this);
        this.f4751g = true;
        this.f4752h = 5;
        this.f4755k = 0.1f;
        this.f4760q = -1;
        this.f4763t = new LinkedHashSet();
        this.f4764u = new f4.a(this, 1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3.a.X);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f4748c = f.q(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f4749d = p.d(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.f4760q = resourceId;
            WeakReference weakReference = this.f4759p;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f4759p = null;
            WeakReference weakReference2 = this.f4758o;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = a1.f9068a;
                    if (l0.c(view)) {
                        view.requestLayout();
                    }
                }
            }
        }
        p pVar = this.f4749d;
        if (pVar != null) {
            j jVar = new j(pVar);
            this.f4747b = jVar;
            jVar.k(context);
            ColorStateList colorStateList = this.f4748c;
            if (colorStateList != null) {
                this.f4747b.m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f4747b.setTint(typedValue.data);
            }
        }
        this.f = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.f4751g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        if (this.f4746a == null) {
            this.f4746a = new h(this);
        }
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
