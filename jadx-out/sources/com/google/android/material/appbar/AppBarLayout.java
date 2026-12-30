package com.google.android.material.appbar;

import a0.u;
import a3.n;
import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import b4.f;
import b4.i;
import b4.j;
import b4.l;
import b4.m;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import n0.a1;
import n0.g2;
import n0.i0;
import n0.j0;
import n0.k0;
import n0.l0;
import n0.o0;
import o0.g;
import p.k;

/* JADX INFO: loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements y.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f3916y = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3921e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g2 f3922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f3923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3925j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3926k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3927l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public WeakReference f3928n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ColorStateList f3929o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f3930p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f3931q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList f3932r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f3933s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TimeInterpolator f3934t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f3935u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f3936v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f3937w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Behavior f3938x;

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends j {
        public ScrollingViewBehavior() {
        }

        public static AppBarLayout v(ArrayList arrayList) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                View view = (View) arrayList.get(i3);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // y.b
        public final boolean b(View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // y.b
        public boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            y.b bVar = ((y.e) view2.getLayoutParams()).f10786a;
            if (bVar instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) bVar).f3939j) + this.f2669e) - u(view2);
                WeakHashMap weakHashMap = a1.f9068a;
                view.offsetTopAndBottom(bottom);
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.f3927l) {
                return false;
            }
            appBarLayout.f(appBarLayout.g(view));
            return false;
        }

        @Override // y.b
        public final void e(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                a1.m(coordinatorLayout, g.f9366h.a());
                a1.i(coordinatorLayout, 0);
                a1.m(coordinatorLayout, g.f9367i.a());
                a1.i(coordinatorLayout, 0);
                a1.p(coordinatorLayout, null);
            }
        }

        @Override // y.b
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z4) {
            AppBarLayout appBarLayoutV = v(coordinatorLayout.o(view));
            if (appBarLayoutV != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.f2667c;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    appBarLayoutV.e(false, !z4, true);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3.a.S);
            this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    public static b4.d b(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            b4.d dVar = new b4.d((LinearLayout.LayoutParams) layoutParams);
            dVar.f2653a = 1;
            return dVar;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            b4.d dVar2 = new b4.d((ViewGroup.MarginLayoutParams) layoutParams);
            dVar2.f2653a = 1;
            return dVar2;
        }
        b4.d dVar3 = new b4.d(layoutParams);
        dVar3.f2653a = 1;
        return dVar3;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final b4.d generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        b4.d dVar = new b4.d(context, attributeSet);
        dVar.f2653a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3.a.f11162b);
        dVar.f2653a = typedArrayObtainStyledAttributes.getInt(1, 0);
        dVar.f2654b = typedArrayObtainStyledAttributes.getInt(0, 0) != 1 ? null : new u(9);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            dVar.f2655c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return dVar;
    }

    public final void c() {
        Behavior behavior = this.f3938x;
        BaseBehavior.SavedState savedStateB = (behavior == null || this.f3918b == -1 || this.f != 0) ? null : behavior.B(AbsSavedState.f1526b, this);
        this.f3918b = -1;
        this.f3919c = -1;
        this.f3920d = -1;
        if (savedStateB != null) {
            Behavior behavior2 = this.f3938x;
            if (behavior2.m != null) {
                return;
            }
            behavior2.m = savedStateB;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b4.d;
    }

    public final void d(int i3) {
        this.f3917a = i3;
        if (!willNotDraw()) {
            WeakHashMap weakHashMap = a1.f9068a;
            i0.k(this);
        }
        ArrayList arrayList = this.f3923h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                b4.g gVar = (b4.g) this.f3923h.get(i6);
                if (gVar != null) {
                    CollapsingToolbarLayout collapsingToolbarLayout = gVar.f2660a;
                    collapsingToolbarLayout.f3970y = i3;
                    com.google.android.material.internal.c cVar = collapsingToolbarLayout.f3957k;
                    g2 g2Var = collapsingToolbarLayout.A;
                    int iD = g2Var != null ? g2Var.d() : 0;
                    int childCount = collapsingToolbarLayout.getChildCount();
                    for (int i7 = 0; i7 < childCount; i7++) {
                        View childAt = collapsingToolbarLayout.getChildAt(i7);
                        f fVar = (f) childAt.getLayoutParams();
                        l lVarB = CollapsingToolbarLayout.b(childAt);
                        int i8 = fVar.f2658a;
                        if (i8 == 1) {
                            lVarB.b(m2.a.d(-i3, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.b(childAt).f2673b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((f) childAt.getLayoutParams())).bottomMargin));
                        } else if (i8 == 2) {
                            lVarB.b(Math.round((-i3) * fVar.f2659b));
                        }
                    }
                    collapsingToolbarLayout.d();
                    if (collapsingToolbarLayout.f3961p != null && iD > 0) {
                        WeakHashMap weakHashMap2 = a1.f9068a;
                        i0.k(collapsingToolbarLayout);
                    }
                    int height = collapsingToolbarLayout.getHeight();
                    WeakHashMap weakHashMap3 = a1.f9068a;
                    int iD2 = (height - i0.d(collapsingToolbarLayout)) - iD;
                    float scrimVisibleHeightTrigger = height - collapsingToolbarLayout.getScrimVisibleHeightTrigger();
                    float f = iD2;
                    float fMin = Math.min(1.0f, scrimVisibleHeightTrigger / f);
                    cVar.f4461d = fMin;
                    cVar.f4463e = n.a(1.0f, fMin, 0.5f, fMin);
                    cVar.f = collapsingToolbarLayout.f3970y + iD2;
                    cVar.p(Math.abs(i3) / f);
                }
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f3936v == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(0.0f, -this.f3917a);
        this.f3936v.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3936v;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final void e(boolean z4, boolean z6, boolean z7) {
        this.f = (z4 ? 1 : 2) | (z6 ? 4 : 0) | (z7 ? 8 : 0);
        requestLayout();
    }

    public final boolean f(boolean z4) {
        if (this.f3924i || this.f3926k == z4) {
            return false;
        }
        this.f3926k = z4;
        refreshDrawableState();
        if (!this.f3927l || !(getBackground() instanceof y4.j)) {
            return true;
        }
        if (this.f3929o != null) {
            h(z4 ? 0.0f : 255.0f, z4 ? 255.0f : 0.0f);
            return true;
        }
        float f = this.f3937w;
        h(z4 ? 0.0f : f, z4 ? f : 0.0f);
        return true;
    }

    public final boolean g(View view) {
        int i3;
        if (this.f3928n == null && (i3 = this.m) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i3) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.m);
            }
            if (viewFindViewById != null) {
                this.f3928n = new WeakReference(viewFindViewById);
            }
        }
        WeakReference weakReference = this.f3928n;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        b4.d dVar = new b4.d(-1, -2);
        dVar.f2653a = 1;
        return dVar;
    }

    @Override // y.a
    public y.b getBehavior() {
        Behavior behavior = new Behavior();
        this.f3938x = behavior;
        return behavior;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    public int getDownNestedPreScrollRange() {
        int iMin;
        int iD;
        int i3 = this.f3919c;
        if (i3 != -1) {
            return i3;
        }
        int i6 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                b4.d dVar = (b4.d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i7 = dVar.f2653a;
                if ((i7 & 5) != 5) {
                    if (i6 > 0) {
                        break;
                    }
                } else {
                    int i8 = ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                    if ((i7 & 8) != 0) {
                        WeakHashMap weakHashMap = a1.f9068a;
                        iD = i0.d(childAt);
                    } else {
                        if ((i7 & 2) != 0) {
                            WeakHashMap weakHashMap2 = a1.f9068a;
                            iD = measuredHeight - i0.d(childAt);
                        } else {
                            iMin = i8 + measuredHeight;
                        }
                        if (childCount == 0) {
                            WeakHashMap weakHashMap3 = a1.f9068a;
                            if (i0.b(childAt)) {
                                iMin = Math.min(iMin, measuredHeight - getTopInset());
                            }
                        }
                        i6 += iMin;
                    }
                    iMin = iD + i8;
                    if (childCount == 0) {
                        WeakHashMap weakHashMap4 = a1.f9068a;
                        if (i0.b(childAt)) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                    }
                    i6 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i6);
        this.f3919c = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i3 = this.f3920d;
        if (i3 != -1) {
            return i3;
        }
        int childCount = getChildCount();
        int iD = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                b4.d dVar = (b4.d) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin + childAt.getMeasuredHeight();
                int i7 = dVar.f2653a;
                if ((i7 & 1) == 0) {
                    break;
                }
                iD += measuredHeight;
                if ((i7 & 2) != 0) {
                    WeakHashMap weakHashMap = a1.f9068a;
                    iD -= i0.d(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iD);
        this.f3920d = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.m;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = a1.f9068a;
        int iD = i0.d(this);
        if (iD == 0) {
            int childCount = getChildCount();
            iD = childCount >= 1 ? i0.d(getChildAt(childCount - 1)) : 0;
            if (iD == 0) {
                return getHeight() / 3;
            }
        }
        return (iD * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f;
    }

    public Drawable getStatusBarForeground() {
        return this.f3936v;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        g2 g2Var = this.f3922g;
        if (g2Var != null) {
            return g2Var.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i3 = this.f3918b;
        if (i3 != -1) {
            return i3;
        }
        int childCount = getChildCount();
        int iD = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                b4.d dVar = (b4.d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i7 = dVar.f2653a;
                if ((i7 & 1) == 0) {
                    break;
                }
                int topInset = measuredHeight + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin + iD;
                if (i6 == 0) {
                    WeakHashMap weakHashMap = a1.f9068a;
                    if (i0.b(childAt)) {
                        topInset -= getTopInset();
                    }
                }
                iD = topInset;
                if ((i7 & 2) != 0) {
                    WeakHashMap weakHashMap2 = a1.f9068a;
                    iD -= i0.d(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iD);
        this.f3918b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public final void h(float f, float f3) {
        ValueAnimator valueAnimator = this.f3930p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f3);
        this.f3930p = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f3933s);
        this.f3930p.setInterpolator(this.f3934t);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f3931q;
        if (animatorUpdateListener != null) {
            this.f3930p.addUpdateListener(animatorUpdateListener);
        }
        this.f3930p.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        no.nordicsemi.android.support.v18.scanner.b.l0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        if (this.f3935u == null) {
            this.f3935u = new int[4];
        }
        int[] iArr = this.f3935u;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + iArr.length);
        boolean z4 = this.f3925j;
        iArr[0] = z4 ? R.attr.state_liftable : -2130904020;
        iArr[1] = (z4 && this.f3926k) ? R.attr.state_lifted : -2130904021;
        iArr[2] = z4 ? R.attr.state_collapsible : -2130904016;
        iArr[3] = (z4 && this.f3926k) ? R.attr.state_collapsed : -2130904015;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.f3928n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f3928n = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        WeakHashMap weakHashMap = a1.f9068a;
        boolean z6 = true;
        if (i0.b(this) && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !i0.b(childAt)) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    getChildAt(childCount).offsetTopAndBottom(topInset);
                }
            }
        }
        c();
        this.f3921e = false;
        int childCount2 = getChildCount();
        for (int i9 = 0; i9 < childCount2; i9++) {
            if (((b4.d) getChildAt(i9).getLayoutParams()).f2655c != null) {
                this.f3921e = true;
                break;
            }
        }
        Drawable drawable = this.f3936v;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f3924i) {
            return;
        }
        if (!this.f3927l) {
            int childCount3 = getChildCount();
            int i10 = 0;
            while (true) {
                if (i10 >= childCount3) {
                    z6 = false;
                    break;
                }
                int i11 = ((b4.d) getChildAt(i10).getLayoutParams()).f2653a;
                if ((i11 & 1) == 1 && (i11 & 10) != 0) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        if (this.f3925j != z6) {
            this.f3925j = z6;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        super.onMeasure(i3, i6);
        int mode = View.MeasureSpec.getMode(i6);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (i0.b(this) && getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (childAt.getVisibility() != 8 && !i0.b(childAt)) {
                    int measuredHeight = getMeasuredHeight();
                    if (mode == Integer.MIN_VALUE) {
                        measuredHeight = m2.a.d(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i6));
                    } else if (mode == 0) {
                        measuredHeight += getTopInset();
                    }
                    setMeasuredDimension(getMeasuredWidth(), measuredHeight);
                }
            }
        }
        c();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        no.nordicsemi.android.support.v18.scanner.b.j0(this, f);
    }

    public void setExpanded(boolean z4) {
        WeakHashMap weakHashMap = a1.f9068a;
        e(z4, l0.c(this), true);
    }

    public void setLiftOnScroll(boolean z4) {
        this.f3927l = z4;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.m = -1;
        if (view != null) {
            this.f3928n = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.f3928n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f3928n = null;
    }

    public void setLiftOnScrollTargetViewId(int i3) {
        this.m = i3;
        WeakReference weakReference = this.f3928n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f3928n = null;
    }

    public void setLiftableOverrideEnabled(boolean z4) {
        this.f3924i = z4;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i3) {
        if (i3 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i3);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f3936v;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f3936v = drawableMutate;
            boolean z4 = false;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f3936v.setState(getDrawableState());
                }
                Drawable drawable3 = this.f3936v;
                WeakHashMap weakHashMap = a1.f9068a;
                f0.c.b(drawable3, j0.d(this));
                this.f3936v.setVisible(getVisibility() == 0, false);
                this.f3936v.setCallback(this);
            }
            if (this.f3936v != null && getTopInset() > 0) {
                z4 = true;
            }
            setWillNotDraw(true ^ z4);
            WeakHashMap weakHashMap2 = a1.f9068a;
            i0.k(this);
        }
    }

    public void setStatusBarForegroundColor(int i3) {
        setStatusBarForeground(new ColorDrawable(i3));
    }

    public void setStatusBarForegroundResource(int i3) {
        setStatusBarForeground(u3.f.t(getContext(), i3));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        m.a(this, f);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z4 = i3 == 0;
        Drawable drawable = this.f3936v;
        if (drawable != null) {
            drawable.setVisible(z4, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3936v;
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.appBarLayoutStyle);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return b(layoutParams);
    }

    public static class BaseBehavior<T extends AppBarLayout> extends i {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3939j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3940k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public ValueAnimator f3941l;
        public SavedState m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public WeakReference f3942n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f3943o;

        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new e();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f3944c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f3945d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f3946e;
            public float f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public boolean f3947g;

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f3944c = parcel.readByte() != 0;
                this.f3945d = parcel.readByte() != 0;
                this.f3946e = parcel.readInt();
                this.f = parcel.readFloat();
                this.f3947g = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i3) {
                super.writeToParcel(parcel, i3);
                parcel.writeByte(this.f3944c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f3945d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f3946e);
                parcel.writeFloat(this.f);
                parcel.writeByte(this.f3947g ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
            this.f = -1;
            this.f2665h = -1;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x005d  */
        public static void E(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i3, int i6, boolean z4) {
            View childAt;
            boolean zG;
            int iAbs = Math.abs(i3);
            int childCount = appBarLayout.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 >= childCount) {
                    childAt = null;
                    break;
                }
                childAt = appBarLayout.getChildAt(i7);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    break;
                } else {
                    i7++;
                }
            }
            if (childAt != null) {
                int i8 = ((b4.d) childAt.getLayoutParams()).f2653a;
                if ((i8 & 1) != 0) {
                    WeakHashMap weakHashMap = a1.f9068a;
                    int iD = i0.d(childAt);
                    zG = true;
                    if (i6 <= 0 || (i8 & 12) == 0 ? (i8 & 2) == 0 || (-i3) < (childAt.getBottom() - iD) - appBarLayout.getTopInset() : (-i3) < (childAt.getBottom() - iD) - appBarLayout.getTopInset()) {
                        zG = false;
                    }
                } else {
                    zG = false;
                }
            } else {
                zG = false;
            }
            if (appBarLayout.f3927l) {
                zG = appBarLayout.g(z(coordinatorLayout));
            }
            boolean zF = appBarLayout.f(zG);
            if (!z4) {
                if (zF) {
                    List list = (List) ((k) coordinatorLayout.f1424b.f1626b).getOrDefault(appBarLayout, null);
                    ArrayList arrayList = coordinatorLayout.f1426d;
                    arrayList.clear();
                    if (list != null) {
                        arrayList.addAll(list);
                    }
                    int size = arrayList.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        y.b bVar = ((y.e) ((View) arrayList.get(i9)).getLayoutParams()).f10786a;
                        if (bVar instanceof ScrollingViewBehavior) {
                            if (((ScrollingViewBehavior) bVar).f == 0) {
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            appBarLayout.jumpDrawablesToCurrentState();
        }

        public static void y(KeyEvent keyEvent, View view, AppBarLayout appBarLayout) {
            if (keyEvent.getAction() == 0 || keyEvent.getAction() == 1) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19 || keyCode == 280 || keyCode == 92) {
                    if (view.getScrollY() < ((double) view.getMeasuredHeight()) * 0.1d) {
                        appBarLayout.setExpanded(true);
                    }
                } else if ((keyCode == 20 || keyCode == 281 || keyCode == 93) && view.getScrollY() > 0) {
                    appBarLayout.setExpanded(false);
                }
            }
        }

        public static View z(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                if ((childAt instanceof n0.u) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x002b  */
        public final void A(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i3, int[] iArr) {
            AppBarLayout appBarLayout2;
            int i6;
            int downNestedPreScrollRange;
            if (i3 == 0) {
                appBarLayout2 = appBarLayout;
            } else {
                if (i3 < 0) {
                    i6 = -appBarLayout.getTotalScrollRange();
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i6;
                } else {
                    i6 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i7 = i6;
                int i8 = downNestedPreScrollRange;
                if (i7 != i8) {
                    appBarLayout2 = appBarLayout;
                    iArr[1] = v(coordinatorLayout, appBarLayout2, u() - i3, i7, i8);
                } else {
                    appBarLayout2 = appBarLayout;
                }
            }
            if (appBarLayout2.f3927l) {
                appBarLayout2.f(appBarLayout2.g(view));
            }
        }

        public final SavedState B(Parcelable parcelable, AppBarLayout appBarLayout) {
            int iS = s();
            int childCount = appBarLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = appBarLayout.getChildAt(i3);
                int bottom = childAt.getBottom() + iS;
                if (childAt.getTop() + iS <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.f1526b;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z4 = iS == 0;
                    savedState.f3945d = z4;
                    savedState.f3944c = !z4 && (-iS) >= appBarLayout.getTotalScrollRange();
                    savedState.f3946e = i3;
                    WeakHashMap weakHashMap = a1.f9068a;
                    savedState.f3947g = bottom == appBarLayout.getTopInset() + i0.d(childAt);
                    savedState.f = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        public final void C(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int paddingTop = appBarLayout.getPaddingTop() + appBarLayout.getTopInset();
            int iU = u() - paddingTop;
            int childCount = appBarLayout.getChildCount();
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    i3 = -1;
                    break;
                }
                View childAt = appBarLayout.getChildAt(i3);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                b4.d dVar = (b4.d) childAt.getLayoutParams();
                if ((dVar.f2653a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) dVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) dVar).bottomMargin;
                }
                int i6 = -iU;
                if (top <= i6 && bottom >= i6) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 >= 0) {
                View childAt2 = appBarLayout.getChildAt(i3);
                b4.d dVar2 = (b4.d) childAt2.getLayoutParams();
                int i7 = dVar2.f2653a;
                if ((i7 & 17) == 17) {
                    int topInset = -childAt2.getTop();
                    int iD = -childAt2.getBottom();
                    if (i3 == 0) {
                        WeakHashMap weakHashMap = a1.f9068a;
                        if (i0.b(appBarLayout) && i0.b(childAt2)) {
                            topInset -= appBarLayout.getTopInset();
                        }
                    }
                    if ((i7 & 2) == 2) {
                        WeakHashMap weakHashMap2 = a1.f9068a;
                        iD += i0.d(childAt2);
                    } else if ((i7 & 5) == 5) {
                        WeakHashMap weakHashMap3 = a1.f9068a;
                        int iD2 = i0.d(childAt2) + iD;
                        if (iU < iD2) {
                            topInset = iD2;
                        } else {
                            iD = iD2;
                        }
                    }
                    if ((i7 & 32) == 32) {
                        topInset += ((LinearLayout.LayoutParams) dVar2).topMargin;
                        iD -= ((LinearLayout.LayoutParams) dVar2).bottomMargin;
                    }
                    if (iU < (iD + topInset) / 2) {
                        topInset = iD;
                    }
                    x(coordinatorLayout, appBarLayout, m2.a.d(topInset + paddingTop, -appBarLayout.getTotalScrollRange(), 0));
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
        public final void D(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            View view;
            BaseBehavior<T> baseBehavior;
            a1.m(coordinatorLayout, g.f9366h.a());
            boolean z4 = false;
            a1.i(coordinatorLayout, 0);
            a1.m(coordinatorLayout, g.f9367i.a());
            a1.i(coordinatorLayout, 0);
            if (appBarLayout.getTotalScrollRange() != 0) {
                int childCount = coordinatorLayout.getChildCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= childCount) {
                        view = null;
                        break;
                    }
                    View childAt = coordinatorLayout.getChildAt(i3);
                    if (((y.e) childAt.getLayoutParams()).f10786a instanceof ScrollingViewBehavior) {
                        view = childAt;
                        break;
                    }
                    i3++;
                }
                if (view != null) {
                    int childCount2 = appBarLayout.getChildCount();
                    for (int i6 = 0; i6 < childCount2; i6++) {
                        if (((b4.d) appBarLayout.getChildAt(i6).getLayoutParams()).f2653a != 0) {
                            if (a1.d(coordinatorLayout) == null) {
                                a1.p(coordinatorLayout, new b(this));
                            }
                            boolean z6 = true;
                            if (u() != (-appBarLayout.getTotalScrollRange())) {
                                a1.n(coordinatorLayout, g.f9366h, null, new d(appBarLayout, false));
                                z4 = true;
                            }
                            if (u() == 0) {
                                baseBehavior = this;
                                z6 = z4;
                            } else if (view.canScrollVertically(-1)) {
                                int i7 = -appBarLayout.getDownNestedPreScrollRange();
                                if (i7 != 0) {
                                    baseBehavior = this;
                                    a1.n(coordinatorLayout, g.f9367i, null, new c(baseBehavior, coordinatorLayout, appBarLayout, view, i7));
                                } else {
                                    baseBehavior = this;
                                    z6 = z4;
                                }
                            } else {
                                baseBehavior = this;
                                a1.n(coordinatorLayout, g.f9367i, null, new d(appBarLayout, true));
                            }
                            baseBehavior.f3943o = z6;
                            return;
                        }
                    }
                }
            }
        }

        @Override // b4.k, y.b
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
            int iRound;
            final AppBarLayout appBarLayout = (AppBarLayout) view;
            super.h(coordinatorLayout, appBarLayout, i3);
            int pendingAction = appBarLayout.getPendingAction();
            SavedState savedState = this.m;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z4 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i6 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z4) {
                            x(coordinatorLayout, appBarLayout, i6);
                        } else {
                            w(coordinatorLayout, appBarLayout, i6);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z4) {
                            x(coordinatorLayout, appBarLayout, 0);
                        } else {
                            w(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (savedState.f3944c) {
                w(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (savedState.f3945d) {
                w(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(savedState.f3946e);
                int i7 = -childAt.getBottom();
                if (this.m.f3947g) {
                    WeakHashMap weakHashMap = a1.f9068a;
                    iRound = appBarLayout.getTopInset() + i0.d(childAt) + i7;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.m.f) + i7;
                }
                w(coordinatorLayout, appBarLayout, iRound);
            }
            appBarLayout.f = 0;
            this.m = null;
            int iD = m2.a.d(s(), -appBarLayout.getTotalScrollRange(), 0);
            l lVar = this.f2670a;
            if (lVar != null) {
                lVar.b(iD);
            } else {
                this.f2671b = iD;
            }
            E(coordinatorLayout, appBarLayout, s(), 0, true);
            appBarLayout.d(s());
            D(coordinatorLayout, appBarLayout);
            final View viewZ = z(coordinatorLayout);
            if (viewZ != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    viewZ.addOnUnhandledKeyEventListener(new View.OnUnhandledKeyEventListener(this) { // from class: b4.b
                        @Override // android.view.View.OnUnhandledKeyEventListener
                        public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                            AppBarLayout.BaseBehavior.y(keyEvent, viewZ, appBarLayout);
                            return false;
                        }
                    });
                    return true;
                }
                viewZ.setOnKeyListener(new View.OnKeyListener(this) { // from class: b4.c
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view2, int i8, KeyEvent keyEvent) {
                        AppBarLayout.BaseBehavior.y(keyEvent, viewZ, appBarLayout);
                        return false;
                    }
                });
            }
            return true;
        }

        @Override // y.b
        public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i3, int i6, int i7) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((y.e) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.w(i3, i6, View.MeasureSpec.makeMeasureSpec(0, 0), appBarLayout);
            return true;
        }

        @Override // y.b
        public final /* bridge */ /* synthetic */ void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i6, int[] iArr, int i7) {
            A(coordinatorLayout, (AppBarLayout) view, view2, i6, iArr);
        }

        @Override // y.b
        public final void l(CoordinatorLayout coordinatorLayout, View view, int i3, int i6, int i7, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i7 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                iArr[1] = v(coordinatorLayout2, appBarLayout, u() - i7, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
            }
            if (i7 == 0) {
                D(coordinatorLayout2, appBarLayout);
            }
        }

        @Override // y.b
        public final void n(View view, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                this.m = (SavedState) parcelable;
            } else {
                this.m = null;
            }
        }

        @Override // y.b
        public final Parcelable o(View view) {
            android.view.AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            SavedState savedStateB = B(absSavedState, (AppBarLayout) view);
            return savedStateB == null ? absSavedState : savedStateB;
        }

        @Override // y.b
        public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i3, int i6) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            boolean z4 = (i3 & 2) != 0 && (appBarLayout.f3927l || (appBarLayout.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()));
            if (z4 && (valueAnimator = this.f3941l) != null) {
                valueAnimator.cancel();
            }
            this.f3942n = null;
            this.f3940k = i6;
            return z4;
        }

        @Override // y.b
        public final void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i3) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f3940k == 0 || i3 == 1) {
                C(coordinatorLayout, appBarLayout);
                if (appBarLayout.f3927l) {
                    appBarLayout.f(appBarLayout.g(view2));
                }
            }
            this.f3942n = new WeakReference(view2);
        }

        @Override // b4.i
        public final int u() {
            return s() + this.f3939j;
        }

        @Override // b4.i
        public final int v(CoordinatorLayout coordinatorLayout, View view, int i3, int i6, int i7) {
            int top;
            boolean zB;
            int topInset;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iU = u();
            int i8 = 0;
            if (i6 == 0 || iU < i6 || iU > i7) {
                this.f3939j = 0;
            } else {
                int iD = m2.a.d(i3, i6, i7);
                if (iU != iD) {
                    if (!appBarLayout.f3921e) {
                        top = iD;
                        break;
                    }
                    int iAbs = Math.abs(iD);
                    int childCount = appBarLayout.getChildCount();
                    int i9 = 0;
                    while (true) {
                        if (i9 < childCount) {
                            View childAt = appBarLayout.getChildAt(i9);
                            b4.d dVar = (b4.d) childAt.getLayoutParams();
                            Interpolator interpolator = dVar.f2655c;
                            if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                                if (interpolator != null) {
                                    int i10 = dVar.f2653a;
                                    if ((i10 & 1) != 0) {
                                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                                        if ((i10 & 2) != 0) {
                                            WeakHashMap weakHashMap = a1.f9068a;
                                            topInset -= i0.d(childAt);
                                        }
                                    } else {
                                        topInset = 0;
                                    }
                                    WeakHashMap weakHashMap2 = a1.f9068a;
                                    if (i0.b(childAt)) {
                                        topInset -= appBarLayout.getTopInset();
                                    }
                                    if (topInset > 0) {
                                        float f = topInset;
                                        top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f) * f)) * Integer.signum(iD);
                                        break;
                                    }
                                }
                            } else {
                                i9++;
                            }
                        }
                        top = iD;
                        break;
                    }
                    l lVar = this.f2670a;
                    if (lVar != null) {
                        zB = lVar.b(top);
                    } else {
                        this.f2671b = top;
                        zB = false;
                    }
                    int i11 = iU - iD;
                    this.f3939j = iD - top;
                    int i12 = 1;
                    if (zB) {
                        int i13 = 0;
                        while (i13 < appBarLayout.getChildCount()) {
                            b4.d dVar2 = (b4.d) appBarLayout.getChildAt(i13).getLayoutParams();
                            u uVar = dVar2.f2654b;
                            if (uVar != null && (dVar2.f2653a & i12) != 0) {
                                View childAt2 = appBarLayout.getChildAt(i13);
                                float fS = s();
                                Rect rect = (Rect) uVar.f39c;
                                Rect rect2 = (Rect) uVar.f38b;
                                childAt2.getDrawingRect(rect2);
                                appBarLayout.offsetDescendantRectToMyCoords(childAt2, rect2);
                                rect2.offset(0, -appBarLayout.getTopInset());
                                float fAbs = rect2.top - Math.abs(fS);
                                if (fAbs <= 0.0f) {
                                    float fC = 1.0f - m2.a.c(Math.abs(fAbs / rect2.height()), 0.0f, 1.0f);
                                    float fHeight = (-fAbs) - ((rect2.height() * 0.3f) * (1.0f - (fC * fC)));
                                    childAt2.setTranslationY(fHeight);
                                    childAt2.getDrawingRect(rect);
                                    rect.offset(0, (int) (-fHeight));
                                    WeakHashMap weakHashMap3 = a1.f9068a;
                                    k0.c(childAt2, rect);
                                } else {
                                    WeakHashMap weakHashMap4 = a1.f9068a;
                                    k0.c(childAt2, null);
                                    childAt2.setTranslationY(0.0f);
                                }
                            }
                            i13++;
                            i12 = 1;
                        }
                    }
                    if (!zB && appBarLayout.f3921e) {
                        coordinatorLayout.m(appBarLayout);
                    }
                    appBarLayout.d(s());
                    E(coordinatorLayout, appBarLayout, iD, iD < iU ? -1 : 1, false);
                    i8 = i11;
                }
            }
            D(coordinatorLayout, appBarLayout);
            return i8;
        }

        public final void x(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i3) {
            int iAbs = Math.abs(u() - i3);
            float fAbs = Math.abs(0.0f);
            int iRound = fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int iU = u();
            if (iU == i3) {
                ValueAnimator valueAnimator = this.f3941l;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f3941l.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f3941l;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f3941l = valueAnimator3;
                valueAnimator3.setInterpolator(a4.a.f176e);
                this.f3941l.addUpdateListener(new a(this, coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f3941l.setDuration(Math.min(iRound, 600));
            this.f3941l.setIntValues(iU, i3);
            this.f3941l.start();
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            this.f = -1;
            this.f2665h = -1;
        }
    }

    public AppBarLayout(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_Design_AppBarLayout), attributeSet, i3);
        this.f3918b = -1;
        this.f3919c = -1;
        this.f3920d = -1;
        int i6 = 0;
        this.f = 0;
        this.f3932r = new ArrayList();
        Context context2 = getContext();
        int i7 = 1;
        setOrientation(1);
        int i8 = Build.VERSION.SDK_INT;
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray typedArrayM = d0.m(context3, attributeSet, m.f2676a, i3, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (typedArrayM.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayM.getResourceId(0, 0)));
            }
            typedArrayM.recycle();
            TypedArray typedArrayM2 = d0.m(context2, attributeSet, z3.a.f11160a, i3, R.style.Widget_Design_AppBarLayout, new int[0]);
            Drawable drawable = typedArrayM2.getDrawable(0);
            WeakHashMap weakHashMap = a1.f9068a;
            i0.q(this, drawable);
            ColorStateList colorStateListQ = u3.f.q(context2, typedArrayM2, 6);
            this.f3929o = colorStateListQ;
            if (getBackground() instanceof ColorDrawable) {
                ColorDrawable colorDrawable = (ColorDrawable) getBackground();
                y4.j jVar = new y4.j();
                jVar.m(ColorStateList.valueOf(colorDrawable.getColor()));
                if (colorStateListQ != null) {
                    jVar.setAlpha(this.f3926k ? 255 : 0);
                    jVar.m(colorStateListQ);
                    this.f3931q = new b4.a(i7, this, jVar);
                } else {
                    jVar.k(context2);
                    this.f3931q = new b4.a(i6, this, jVar);
                }
                i0.q(this, jVar);
            }
            this.f3933s = no.nordicsemi.android.support.v18.scanner.b.f0(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.f3934t = no.nordicsemi.android.support.v18.scanner.b.g0(context2, R.attr.motionEasingStandardInterpolator, a4.a.f172a);
            if (typedArrayM2.hasValue(4)) {
                e(typedArrayM2.getBoolean(4, false), false, false);
            }
            if (typedArrayM2.hasValue(3)) {
                m.a(this, typedArrayM2.getDimensionPixelSize(3, 0));
            }
            if (i8 >= 26) {
                if (typedArrayM2.hasValue(2)) {
                    setKeyboardNavigationCluster(typedArrayM2.getBoolean(2, false));
                }
                if (typedArrayM2.hasValue(1)) {
                    setTouchscreenBlocksFocus(typedArrayM2.getBoolean(1, false));
                }
            }
            this.f3937w = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.f3927l = typedArrayM2.getBoolean(5, false);
            this.m = typedArrayM2.getResourceId(7, -1);
            setStatusBarForeground(typedArrayM2.getDrawable(8));
            typedArrayM2.recycle();
            o0.u(this, new a2.c(10, this));
        } catch (Throwable th) {
            typedArrayM.recycle();
            throw th;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        b4.d dVar = new b4.d(-1, -2);
        dVar.f2653a = 1;
        return dVar;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return b(layoutParams);
    }
}
