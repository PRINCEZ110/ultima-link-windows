package com.google.android.material.bottomappbar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.u3;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.d0;
import com.google.android.material.internal.e0;
import com.yscoco.kanha.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.l0;
import n0.o0;
import p.k;
import y4.j;
import y4.m;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements y.a {

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f4022v0 = 0;
    public Integer U;
    public final j V;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public AnimatorSet f4023a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public AnimatorSet f4024b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4025c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f4026d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f4027e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final int f4028f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f4029g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f4030h0;
    public final boolean i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f4031j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final boolean f4032k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final boolean f4033l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final boolean f4034m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f4035n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f4036o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Behavior f4037p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f4038q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f4039r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f4040s0;
    public final b t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final a2.c f4041u0;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4046d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4045c = parcel.readInt();
            this.f4046d = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f4045c);
            parcel.writeInt(this.f4046d ? 1 : 0);
        }
    }

    public BottomAppBar(Context context) {
        this(context, null);
    }

    public static void L(BottomAppBar bottomAppBar, View view) {
        y.e eVar = (y.e) view.getLayoutParams();
        eVar.f10789d = 17;
        int i3 = bottomAppBar.f4027e0;
        if (i3 == 1) {
            eVar.f10789d = 49;
        }
        if (i3 == 0) {
            eVar.f10789d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f4038q0;
    }

    private int getFabAlignmentAnimationDuration() {
        return no.nordicsemi.android.support.v18.scanner.b.f0(getContext(), R.attr.motionDurationLong2, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return E(this.f4025c0);
    }

    private float getFabTranslationY() {
        if (this.f4027e0 == 1) {
            return -getTopEdgeTreatment().f;
        }
        View viewC = C();
        return viewC != null ? (-((getMeasuredHeight() + getBottomInset()) - viewC.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f4040s0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f4039r0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public i getTopEdgeTreatment() {
        return (i) this.V.f10934a.f10917a.f10975i;
    }

    public final View C() {
        if (getParent() instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) getParent();
            List list = (List) ((k) coordinatorLayout.f1424b.f1626b).getOrDefault(this, null);
            ArrayList arrayList = coordinatorLayout.f1426d;
            arrayList.clear();
            if (list != null) {
                arrayList.addAll(list);
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                View view = (View) obj;
                if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                    return view;
                }
            }
        }
        return null;
    }

    public final int D(ActionMenuView actionMenuView, int i3, boolean z4) {
        int dimensionPixelOffset = 0;
        if (this.f4030h0 != 1 && (i3 != 1 || !z4)) {
            return 0;
        }
        boolean zL = d0.l(this);
        int measuredWidth = zL ? getMeasuredWidth() : 0;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if ((childAt.getLayoutParams() instanceof u3) && (((u3) childAt.getLayoutParams()).f968a & 8388615) == 8388611) {
                measuredWidth = zL ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zL ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i7 = zL ? this.f4039r0 : -this.f4040s0;
        if (getNavigationIcon() == null) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.m3_bottomappbar_horizontal_padding);
            if (!zL) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
        }
        return measuredWidth - ((right + i7) + dimensionPixelOffset);
    }

    public final float E(int i3) {
        boolean zL = d0.l(this);
        if (i3 != 1) {
            return 0.0f;
        }
        View viewC = C();
        int i6 = zL ? this.f4040s0 : this.f4039r0;
        return ((getMeasuredWidth() / 2) - ((this.f4029g0 == -1 || viewC == null) ? this.f4028f0 + i6 : ((viewC.getMeasuredWidth() / 2) + this.f4029g0) + i6)) * (zL ? -1 : 1);
    }

    public final boolean F() {
        View viewC = C();
        FloatingActionButton floatingActionButton = viewC instanceof FloatingActionButton ? (FloatingActionButton) viewC : null;
        return floatingActionButton != null && floatingActionButton.i();
    }

    public final void G(int i3, boolean z4) {
        WeakHashMap weakHashMap = a1.f9068a;
        if (!l0.c(this)) {
            this.f4035n0 = false;
            return;
        }
        AnimatorSet animatorSet = this.f4024b0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!F()) {
            i3 = 0;
            z4 = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        int i6 = 2;
        if (actionMenuView != null) {
            float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            objectAnimatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
            if (Math.abs(actionMenuView.getTranslationX() - D(actionMenuView, i3, z4)) > 1.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                objectAnimatorOfFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
                objectAnimatorOfFloat2.addListener(new e(this, actionMenuView, i3, z4));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                arrayList.add(animatorSet2);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(objectAnimatorOfFloat);
            }
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(arrayList);
        this.f4024b0 = animatorSet3;
        animatorSet3.addListener(new b(this, i6));
        this.f4024b0.start();
    }

    public final void H() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f4024b0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (F()) {
            K(actionMenuView, this.f4025c0, this.f4036o0, false);
        } else {
            K(actionMenuView, 0, false, false);
        }
    }

    public final void I() {
        getTopEdgeTreatment().f4066g = getFabTranslationX();
        this.V.n((this.f4036o0 && F() && this.f4027e0 == 1) ? 1.0f : 0.0f);
        View viewC = C();
        if (viewC != null) {
            viewC.setTranslationY(getFabTranslationY());
            viewC.setTranslationX(getFabTranslationX());
        }
    }

    public final void J(int i3) {
        float f = i3;
        if (f != getTopEdgeTreatment().f4065e) {
            getTopEdgeTreatment().f4065e = f;
            this.V.invalidateSelf();
        }
    }

    public final void K(ActionMenuView actionMenuView, int i3, boolean z4, boolean z6) {
        f fVar = new f(this, actionMenuView, i3, z4);
        if (z6) {
            actionMenuView.post(fVar);
        } else {
            fVar.run();
        }
    }

    public ColorStateList getBackgroundTint() {
        return this.V.f10934a.f10921e;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f;
    }

    public int getFabAlignmentMode() {
        return this.f4025c0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f4029g0;
    }

    public int getFabAnchorMode() {
        return this.f4027e0;
    }

    public int getFabAnimationMode() {
        return this.f4026d0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f4064d;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f4063c;
    }

    public boolean getHideOnScroll() {
        return this.f4031j0;
    }

    public int getMenuAlignmentMode() {
        return this.f4030h0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        no.nordicsemi.android.support.v18.scanner.b.k0(this, this.V);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        if (z4) {
            AnimatorSet animatorSet = this.f4024b0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.f4023a0;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            I();
            View viewC = C();
            if (viewC != null) {
                WeakHashMap weakHashMap = a1.f9068a;
                if (l0.c(viewC)) {
                    viewC.post(new a(viewC, 0));
                }
            }
        }
        H();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f1527a);
        this.f4025c0 = savedState.f4045c;
        this.f4036o0 = savedState.f4046d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4045c = this.f4025c0;
        savedState.f4046d = this.f4036o0;
        return savedState;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        f0.b.h(this.V, colorStateList);
    }

    public void setCradleVerticalOffset(float f) {
        if (f != getCradleVerticalOffset()) {
            getTopEdgeTreatment().v(f);
            this.V.invalidateSelf();
            I();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        j jVar = this.V;
        jVar.l(f);
        int iH = jVar.f10934a.f10929o - jVar.h();
        Behavior behavior = getBehavior();
        behavior.f4014h = iH;
        if (behavior.f4013g == 1) {
            setTranslationY(behavior.f + iH);
        }
    }

    public void setFabAlignmentMode(int i3) {
        int i6 = 1;
        this.f4035n0 = true;
        G(i3, this.f4036o0);
        if (this.f4025c0 != i3) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (l0.c(this)) {
                AnimatorSet animatorSet = this.f4023a0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                if (this.f4026d0 == 1) {
                    View viewC = C();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewC instanceof FloatingActionButton ? (FloatingActionButton) viewC : null, "translationX", E(i3));
                    objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
                    arrayList.add(objectAnimatorOfFloat);
                } else {
                    View viewC2 = C();
                    FloatingActionButton floatingActionButton = viewC2 instanceof FloatingActionButton ? (FloatingActionButton) viewC2 : null;
                    if (floatingActionButton != null && !floatingActionButton.h()) {
                        floatingActionButton.g(new d(this, i3), true);
                    }
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(arrayList);
                animatorSet2.setInterpolator(no.nordicsemi.android.support.v18.scanner.b.g0(getContext(), R.attr.motionEasingEmphasizedInterpolator, a4.a.f172a));
                this.f4023a0 = animatorSet2;
                animatorSet2.addListener(new b(this, i6));
                this.f4023a0.start();
            }
        }
        this.f4025c0 = i3;
    }

    public void setFabAlignmentModeEndMargin(int i3) {
        if (this.f4029g0 != i3) {
            this.f4029g0 = i3;
            I();
        }
    }

    public void setFabAnchorMode(int i3) {
        this.f4027e0 = i3;
        I();
        View viewC = C();
        if (viewC != null) {
            L(this, viewC);
            viewC.requestLayout();
            this.V.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i3) {
        this.f4026d0 = i3;
    }

    public void setFabCornerSize(float f) {
        if (f != getTopEdgeTreatment().f4067h) {
            getTopEdgeTreatment().f4067h = f;
            this.V.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f) {
        if (f != getFabCradleMargin()) {
            getTopEdgeTreatment().f4064d = f;
            this.V.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f) {
        if (f != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().f4063c = f;
            this.V.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z4) {
        this.f4031j0 = z4;
    }

    public void setMenuAlignmentMode(int i3) {
        if (this.f4030h0 != i3) {
            this.f4030h0 = i3;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                K(actionMenuView, this.f4025c0, F(), false);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.U != null) {
            drawable = drawable.mutate();
            f0.b.g(drawable, this.U.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i3) {
        this.U = Integer.valueOf(i3);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomAppBarStyle);
    }

    @Override // y.a
    public Behavior getBehavior() {
        if (this.f4037p0 == null) {
            this.f4037p0 = new Behavior();
        }
        return this.f4037p0;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Rect f4042j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public WeakReference f4043k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f4044l;
        public final g m;

        public Behavior() {
            this.m = new g(this);
            this.f4042j = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, y.b
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f4043k = new WeakReference(bottomAppBar);
            int i6 = BottomAppBar.f4022v0;
            View viewC = bottomAppBar.C();
            if (viewC != null) {
                WeakHashMap weakHashMap = a1.f9068a;
                if (!l0.c(viewC)) {
                    BottomAppBar.L(bottomAppBar, viewC);
                    this.f4044l = ((ViewGroup.MarginLayoutParams) ((y.e) viewC.getLayoutParams())).bottomMargin;
                    if (viewC instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) viewC;
                        if (bottomAppBar.f4027e0 == 0 && bottomAppBar.i0) {
                            o0.s(floatingActionButton, 0.0f);
                            floatingActionButton.setCompatElevation(0.0f);
                        }
                        if (floatingActionButton.getShowMotionSpec() == null) {
                            floatingActionButton.setShowMotionSpecResource(R.animator.mtrl_fab_show_motion_spec);
                        }
                        if (floatingActionButton.getHideMotionSpec() == null) {
                            floatingActionButton.setHideMotionSpecResource(R.animator.mtrl_fab_hide_motion_spec);
                        }
                        floatingActionButton.c(bottomAppBar.t0);
                        floatingActionButton.d(new b(bottomAppBar, 3));
                        floatingActionButton.e(bottomAppBar.f4041u0);
                    }
                    viewC.addOnLayoutChangeListener(this.m);
                    bottomAppBar.I();
                }
            }
            coordinatorLayout.v(bottomAppBar, i3);
            super.h(coordinatorLayout, bottomAppBar, i3);
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, y.b
        public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i3, int i6) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.p(coordinatorLayout, bottomAppBar, view2, view3, i3, i6);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.m = new g(this);
            this.f4042j = new Rect();
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_MaterialComponents_BottomAppBar), attributeSet, i3);
        j jVar = new j();
        this.V = jVar;
        int i6 = 0;
        this.f4035n0 = false;
        this.f4036o0 = true;
        this.t0 = new b(this, i6);
        this.f4041u0 = new a2.c(11, this);
        Context context2 = getContext();
        TypedArray typedArrayM = d0.m(context2, attributeSet, z3.a.f11168e, i3, R.style.Widget_MaterialComponents_BottomAppBar, new int[0]);
        ColorStateList colorStateListQ = u3.f.q(context2, typedArrayM, 1);
        if (typedArrayM.hasValue(12)) {
            setNavigationIconTint(typedArrayM.getColor(12, -1));
        }
        int dimensionPixelSize = typedArrayM.getDimensionPixelSize(2, 0);
        float dimensionPixelOffset = typedArrayM.getDimensionPixelOffset(7, 0);
        float dimensionPixelOffset2 = typedArrayM.getDimensionPixelOffset(8, 0);
        float dimensionPixelOffset3 = typedArrayM.getDimensionPixelOffset(9, 0);
        this.f4025c0 = typedArrayM.getInt(3, 0);
        this.f4026d0 = typedArrayM.getInt(6, 0);
        this.f4027e0 = typedArrayM.getInt(5, 1);
        this.i0 = typedArrayM.getBoolean(16, true);
        this.f4030h0 = typedArrayM.getInt(11, 0);
        this.f4031j0 = typedArrayM.getBoolean(10, false);
        this.f4032k0 = typedArrayM.getBoolean(13, false);
        this.f4033l0 = typedArrayM.getBoolean(14, false);
        this.f4034m0 = typedArrayM.getBoolean(15, false);
        this.f4029g0 = typedArrayM.getDimensionPixelOffset(4, -1);
        boolean z4 = typedArrayM.getBoolean(0, true);
        typedArrayM.recycle();
        this.f4028f0 = getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        i iVar = new i(i6);
        iVar.f4067h = -1.0f;
        iVar.f4064d = dimensionPixelOffset;
        iVar.f4063c = dimensionPixelOffset2;
        iVar.v(dimensionPixelOffset3);
        iVar.f4066g = 0.0f;
        m mVar = new m();
        m mVar2 = new m();
        m mVar3 = new m();
        m mVar4 = new m();
        y4.a aVar = new y4.a(0.0f);
        y4.a aVar2 = new y4.a(0.0f);
        y4.a aVar3 = new y4.a(0.0f);
        y4.a aVar4 = new y4.a(0.0f);
        int i7 = 0;
        y4.f fVar = new y4.f(i7);
        y4.f fVar2 = new y4.f(i7);
        y4.f fVar3 = new y4.f(i7);
        p pVar = new p();
        pVar.f10968a = mVar;
        pVar.f10969b = mVar2;
        pVar.f10970c = mVar3;
        pVar.f10971d = mVar4;
        pVar.f10972e = aVar;
        pVar.f = aVar2;
        pVar.f10973g = aVar3;
        pVar.f10974h = aVar4;
        pVar.f10975i = iVar;
        pVar.f10976j = fVar;
        pVar.f10977k = fVar2;
        pVar.f10978l = fVar3;
        jVar.setShapeAppearanceModel(pVar);
        if (z4) {
            jVar.q(2);
        } else {
            jVar.q(1);
            if (Build.VERSION.SDK_INT >= 28) {
                setOutlineAmbientShadowColor(0);
                setOutlineSpotShadowColor(0);
            }
        }
        Paint.Style style = Paint.Style.FILL;
        jVar.o();
        jVar.k(context2);
        setElevation(dimensionPixelSize);
        f0.b.h(jVar, colorStateListQ);
        WeakHashMap weakHashMap = a1.f9068a;
        i0.q(this, jVar);
        a2.b bVar = new a2.b(12, this);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, z3.a.f11187v, i3, R.style.Widget_MaterialComponents_BottomAppBar);
        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        boolean z8 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        typedArrayObtainStyledAttributes.recycle();
        d0.e(this, new e0(z6, z7, z8, bVar));
    }
}
