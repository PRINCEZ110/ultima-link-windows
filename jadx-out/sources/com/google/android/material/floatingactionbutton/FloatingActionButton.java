package com.google.android.material.floatingactionbutton;

import a0.u;
import a2.c;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.appcompat.widget.d0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomappbar.b;
import com.google.android.material.bottomappbar.d;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.stateful.ExtendableSavedState;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.l0;
import o4.a;
import p4.g;
import p4.h;
import p4.k;
import p4.o;
import p4.q;
import u3.f;
import y.e;
import y4.a0;
import y4.j;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements a, a0, y.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f4385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f4386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f4387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f4388e;
    public ColorStateList f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f4394l;
    public final Rect m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final d0 f4395n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final androidx.appcompat.widget.a f4396o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public q f4397p;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    private o getImpl() {
        if (this.f4397p == null) {
            this.f4397p = new q(this, new c(24, this));
        }
        return this.f4397p;
    }

    public final void c(b bVar) {
        o impl = getImpl();
        if (impl.f9871t == null) {
            impl.f9871t = new ArrayList();
        }
        impl.f9871t.add(bVar);
    }

    public final void d(b bVar) {
        o impl = getImpl();
        if (impl.f9870s == null) {
            impl.f9870s = new ArrayList();
        }
        impl.f9870s.add(bVar);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().j(getDrawableState());
    }

    public final void e(c cVar) {
        o impl = getImpl();
        g gVar = new g(this, cVar);
        if (impl.f9872u == null) {
            impl.f9872u = new ArrayList();
        }
        impl.f9872u.add(gVar);
    }

    public final int f(int i3) {
        int i6 = this.f4390h;
        if (i6 != 0) {
            return i6;
        }
        Resources resources = getResources();
        if (i3 != -1) {
            return i3 != 1 ? resources.getDimensionPixelSize(R.dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? f(1) : f(0);
    }

    public final void g(d dVar, boolean z4) {
        o impl = getImpl();
        u uVar = dVar == null ? null : new u(26, this, dVar);
        FloatingActionButton floatingActionButton = impl.f9873v;
        FloatingActionButton floatingActionButton2 = impl.f9873v;
        if (floatingActionButton.getVisibility() == 0) {
            if (impl.f9869r == 1) {
                return;
            }
        } else if (impl.f9869r != 2) {
            return;
        }
        Animator animator = impl.f9864l;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = a1.f9068a;
        if (!l0.c(floatingActionButton2) || floatingActionButton2.isInEditMode()) {
            floatingActionButton2.a(z4 ? 8 : 4, z4);
            if (uVar != null) {
                ((f) uVar.f38b).K((FloatingActionButton) uVar.f39c);
                return;
            }
            return;
        }
        a4.f fVar = impl.f9865n;
        AnimatorSet animatorSetB = fVar != null ? impl.b(fVar, 0.0f, 0.0f, 0.0f) : impl.c(0.0f, 0.4f, 0.4f, o.F, o.G);
        animatorSetB.addListener(new h(impl, z4, uVar));
        ArrayList arrayList = impl.f9871t;
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                animatorSetB.addListener((Animator.AnimatorListener) obj);
            }
        }
        animatorSetB.start();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f4385b;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f4386c;
    }

    @Override // y.a
    public y.b getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f9861i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f9862j;
    }

    public Drawable getContentBackground() {
        return getImpl().f9858e;
    }

    public int getCustomSize() {
        return this.f4390h;
    }

    public int getExpandedComponentIdHint() {
        return this.f4396o.f724b;
    }

    public a4.f getHideMotionSpec() {
        return getImpl().f9865n;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f;
    }

    public p getShapeAppearanceModel() {
        p pVar = getImpl().f9854a;
        pVar.getClass();
        return pVar;
    }

    public a4.f getShowMotionSpec() {
        return getImpl().m;
    }

    public int getSize() {
        return this.f4389g;
    }

    public int getSizeDimension() {
        return f(this.f4389g);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f4387d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f4388e;
    }

    public boolean getUseCompatPadding() {
        return this.f4393k;
    }

    public final boolean h() {
        o impl = getImpl();
        if (impl.f9873v.getVisibility() == 0) {
            if (impl.f9869r != 1) {
                return false;
            }
        } else if (impl.f9869r == 2) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        o impl = getImpl();
        if (impl.f9873v.getVisibility() != 0) {
            if (impl.f9869r != 2) {
                return false;
            }
        } else if (impl.f9869r == 1) {
            return false;
        }
        return true;
    }

    public final void j(Rect rect) {
        int i3 = rect.left;
        Rect rect2 = this.f4394l;
        rect.left = i3 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().h();
    }

    public final void k() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f4387d;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f4388e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(androidx.appcompat.widget.a0.c(colorForState, mode));
    }

    public final void l(com.google.android.material.bottomappbar.c cVar, boolean z4) {
        o impl = getImpl();
        u uVar = cVar == null ? null : new u(26, this, cVar);
        FloatingActionButton floatingActionButton = impl.f9873v;
        Matrix matrix = impl.A;
        FloatingActionButton floatingActionButton2 = impl.f9873v;
        if (floatingActionButton.getVisibility() != 0) {
            if (impl.f9869r == 2) {
                return;
            }
        } else if (impl.f9869r != 1) {
            return;
        }
        Animator animator = impl.f9864l;
        if (animator != null) {
            animator.cancel();
        }
        int i3 = 0;
        boolean z6 = impl.m == null;
        WeakHashMap weakHashMap = a1.f9068a;
        if (!l0.c(floatingActionButton2) || floatingActionButton2.isInEditMode()) {
            floatingActionButton.a(0, z4);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.f9867p = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton2.setImageMatrix(matrix);
            if (uVar != null) {
                ((f) uVar.f38b).L();
                return;
            }
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(0.0f);
            floatingActionButton.setScaleY(z6 ? 0.4f : 0.0f);
            floatingActionButton.setScaleX(z6 ? 0.4f : 0.0f);
            float f = z6 ? 0.4f : 0.0f;
            impl.f9867p = f;
            impl.a(f, matrix);
            floatingActionButton2.setImageMatrix(matrix);
        }
        a4.f fVar = impl.m;
        AnimatorSet animatorSetB = fVar != null ? impl.b(fVar, 1.0f, 1.0f, 1.0f) : impl.c(1.0f, 1.0f, 1.0f, o.D, o.E);
        animatorSetB.addListener(new f5.b(impl, z4, uVar));
        ArrayList arrayList = impl.f9870s;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                animatorSetB.addListener((Animator.AnimatorListener) obj);
            }
        }
        animatorSetB.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        o impl = getImpl();
        FloatingActionButton floatingActionButton = impl.f9873v;
        j jVar = impl.f9855b;
        if (jVar != null) {
            no.nordicsemi.android.support.v18.scanner.b.k0(floatingActionButton, jVar);
        }
        if (impl instanceof q) {
            return;
        }
        ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
        if (impl.B == null) {
            impl.B = new k(0, impl);
        }
        viewTreeObserver.addOnPreDrawListener(impl.B);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f9873v.getViewTreeObserver();
        k kVar = impl.B;
        if (kVar != null) {
            viewTreeObserver.removeOnPreDrawListener(kVar);
            impl.B = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i3, int i6) {
        int sizeDimension = getSizeDimension();
        this.f4391i = (sizeDimension - this.f4392j) / 2;
        getImpl().r();
        int iMin = Math.min(View.resolveSize(sizeDimension, i3), View.resolveSize(sizeDimension, i6));
        Rect rect = this.f4394l;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.f1527a);
        Bundle bundle = (Bundle) extendableSavedState.f4821c.getOrDefault("expandableWidgetHelper", null);
        bundle.getClass();
        androidx.appcompat.widget.a aVar = this.f4396o;
        aVar.getClass();
        aVar.f723a = bundle.getBoolean("expanded", false);
        aVar.f724b = bundle.getInt("expandedComponentIdHint", 0);
        if (aVar.f723a) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) aVar.f725c;
            ViewParent parent = floatingActionButton.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).m(floatingActionButton);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        androidx.appcompat.widget.a aVar = this.f4396o;
        aVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", aVar.f723a);
        bundle.putInt("expandedComponentIdHint", aVar.f724b);
        extendableSavedState.f4821c.put("expandableWidgetHelper", bundle);
        return extendableSavedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (l0.c(this)) {
                int width = getWidth();
                int height = getHeight();
                Rect rect = this.m;
                rect.set(0, 0, width, height);
                j(rect);
                if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return false;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f4385b != colorStateList) {
            this.f4385b = colorStateList;
            o impl = getImpl();
            j jVar = impl.f9855b;
            if (jVar != null) {
                jVar.setTintList(colorStateList);
            }
            p4.b bVar = impl.f9857d;
            if (bVar != null) {
                if (colorStateList != null) {
                    bVar.m = colorStateList.getColorForState(bVar.getState(), bVar.m);
                }
                bVar.f9822p = colorStateList;
                bVar.f9820n = true;
                bVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f4386c != mode) {
            this.f4386c = mode;
            j jVar = getImpl().f9855b;
            if (jVar != null) {
                jVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f) {
        o impl = getImpl();
        if (impl.f9860h != f) {
            impl.f9860h = f;
            impl.k(f, impl.f9861i, impl.f9862j);
        }
    }

    public void setCompatElevationResource(int i3) {
        setCompatElevation(getResources().getDimension(i3));
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        o impl = getImpl();
        if (impl.f9861i != f) {
            impl.f9861i = f;
            impl.k(impl.f9860h, f, impl.f9862j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i3) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i3));
    }

    public void setCompatPressedTranslationZ(float f) {
        o impl = getImpl();
        if (impl.f9862j != f) {
            impl.f9862j = f;
            impl.k(impl.f9860h, impl.f9861i, f);
        }
    }

    public void setCompatPressedTranslationZResource(int i3) {
        setCompatPressedTranslationZ(getResources().getDimension(i3));
    }

    public void setCustomSize(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i3 != this.f4390h) {
            this.f4390h = i3;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        j jVar = getImpl().f9855b;
        if (jVar != null) {
            jVar.l(f);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z4) {
        if (z4 != getImpl().f) {
            getImpl().f = z4;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i3) {
        this.f4396o.f724b = i3;
    }

    public void setHideMotionSpec(a4.f fVar) {
        getImpl().f9865n = fVar;
    }

    public void setHideMotionSpecResource(int i3) {
        setHideMotionSpec(a4.f.b(getContext(), i3));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            o impl = getImpl();
            float f = impl.f9867p;
            impl.f9867p = f;
            Matrix matrix = impl.A;
            impl.a(f, matrix);
            impl.f9873v.setImageMatrix(matrix);
            if (this.f4387d != null) {
                k();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i3) {
        this.f4395n.f(i3);
        k();
    }

    public void setMaxImageSize(int i3) {
        this.f4392j = i3;
        o impl = getImpl();
        if (impl.f9868q != i3) {
            impl.f9868q = i3;
            float f = impl.f9867p;
            impl.f9867p = f;
            Matrix matrix = impl.A;
            impl.a(f, matrix);
            impl.f9873v.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(int i3) {
        setRippleColor(ColorStateList.valueOf(i3));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().l();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().l();
    }

    public void setShadowPaddingEnabled(boolean z4) {
        o impl = getImpl();
        impl.f9859g = z4;
        impl.r();
    }

    @Override // y4.a0
    public void setShapeAppearanceModel(p pVar) {
        getImpl().o(pVar);
    }

    public void setShowMotionSpec(a4.f fVar) {
        getImpl().m = fVar;
    }

    public void setShowMotionSpecResource(int i3) {
        setShowMotionSpec(a4.f.b(getContext(), i3));
    }

    public void setSize(int i3) {
        this.f4390h = 0;
        if (i3 != this.f4389g) {
            this.f4389g = i3;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f4387d != colorStateList) {
            this.f4387d = colorStateList;
            k();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f4388e != mode) {
            this.f4388e = mode;
            k();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().m();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().m();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().m();
    }

    public void setUseCompatPadding(boolean z4) {
        if (this.f4393k != z4) {
            this.f4393k = z4;
            getImpl().i();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends y.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f4398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4399b;

        public BaseBehavior() {
            this.f4399b = true;
        }

        @Override // y.b
        public final boolean a(View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect2 = floatingActionButton.f4394l;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // y.b
        public final void c(e eVar) {
            if (eVar.f10792h == 0) {
                eVar.f10792h = 80;
            }
        }

        @Override // y.b
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                s(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof e ? ((e) layoutParams).f10786a instanceof BottomSheetBehavior : false) {
                    t(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // y.b
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList arrayListO = coordinatorLayout.o(floatingActionButton);
            int size = arrayListO.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                View view2 = (View) arrayListO.get(i7);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof e ? ((e) layoutParams).f10786a instanceof BottomSheetBehavior : false) && t(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (s(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.v(floatingActionButton, i3);
            Rect rect = floatingActionButton.f4394l;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                e eVar = (e) floatingActionButton.getLayoutParams();
                int i8 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) eVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) eVar).leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) {
                    i6 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) eVar).topMargin) {
                    i6 = -rect.top;
                }
                if (i6 != 0) {
                    WeakHashMap weakHashMap = a1.f9068a;
                    floatingActionButton.offsetTopAndBottom(i6);
                }
                if (i8 != 0) {
                    WeakHashMap weakHashMap2 = a1.f9068a;
                    floatingActionButton.offsetLeftAndRight(i8);
                }
            }
            return true;
        }

        public final boolean s(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            e eVar = (e) floatingActionButton.getLayoutParams();
            if (!this.f4399b || eVar.f != appBarLayout.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            if (this.f4398a == null) {
                this.f4398a = new Rect();
            }
            Rect rect = this.f4398a;
            com.google.android.material.internal.d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.g(null, false);
                return true;
            }
            floatingActionButton.l(null, false);
            return true;
        }

        public final boolean t(View view, FloatingActionButton floatingActionButton) {
            e eVar = (e) floatingActionButton.getLayoutParams();
            if (!this.f4399b || eVar.f != view.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((e) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.g(null, false);
                return true;
            }
            floatingActionButton.l(null, false);
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3.a.f11184s);
            this.f4399b = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingActionButtonStyle);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f != colorStateList) {
            this.f = colorStateList;
            getImpl().n(this.f);
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_Design_FloatingActionButton), attributeSet, i3);
        this.f4394l = new Rect();
        this.m = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM = com.google.android.material.internal.d0.m(context2, attributeSet, z3.a.f11183r, i3, R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.f4385b = f.q(context2, typedArrayM, 1);
        this.f4386c = com.google.android.material.internal.d0.o(typedArrayM.getInt(2, -1), null);
        this.f = f.q(context2, typedArrayM, 12);
        this.f4389g = typedArrayM.getInt(7, -1);
        this.f4390h = typedArrayM.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = typedArrayM.getDimensionPixelSize(3, 0);
        float dimension = typedArrayM.getDimension(4, 0.0f);
        float dimension2 = typedArrayM.getDimension(9, 0.0f);
        float dimension3 = typedArrayM.getDimension(11, 0.0f);
        this.f4393k = typedArrayM.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayM.getDimensionPixelSize(10, 0));
        a4.f fVarA = a4.f.a(context2, typedArrayM, 15);
        a4.f fVarA2 = a4.f.a(context2, typedArrayM, 8);
        p pVarA = p.c(context2, attributeSet, i3, R.style.Widget_Design_FloatingActionButton, p.m).a();
        boolean z4 = typedArrayM.getBoolean(5, false);
        setEnabled(typedArrayM.getBoolean(0, true));
        typedArrayM.recycle();
        d0 d0Var = new d0(this);
        this.f4395n = d0Var;
        d0Var.d(attributeSet, i3);
        this.f4396o = new androidx.appcompat.widget.a(this);
        getImpl().o(pVarA);
        getImpl().g(this.f4385b, this.f4386c, this.f, dimensionPixelSize);
        getImpl().f9863k = dimensionPixelSize2;
        o impl = getImpl();
        if (impl.f9860h != dimension) {
            impl.f9860h = dimension;
            impl.k(dimension, impl.f9861i, impl.f9862j);
        }
        o impl2 = getImpl();
        if (impl2.f9861i != dimension2) {
            impl2.f9861i = dimension2;
            impl2.k(impl2.f9860h, dimension2, impl2.f9862j);
        }
        o impl3 = getImpl();
        if (impl3.f9862j != dimension3) {
            impl3.f9862j = dimension3;
            impl3.k(impl3.f9860h, impl3.f9861i, dimension3);
        }
        getImpl().m = fVarA;
        getImpl().f9865n = fVarA2;
        getImpl().f = z4;
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
