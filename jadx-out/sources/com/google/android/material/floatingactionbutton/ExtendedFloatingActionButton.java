package com.google.android.material.floatingactionbutton;

import a0.u;
import a3.n;
import a4.f;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.u0;
import androidx.appcompat.widget.k3;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;
import n0.l0;
import p4.c;
import p4.d;
import p4.e;
import y.a;
import y.b;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements a {
    public static final k3 F;
    public static final k3 G;
    public static final k3 H;
    public static final k3 I;
    public boolean A;
    public boolean B;
    public ColorStateList C;
    public int D;
    public int E;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4372q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final c f4373r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f4374s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e f4375t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final d f4376u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f4377v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4378w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4379x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ExtendedFloatingActionButtonBehavior f4380y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4381z;

    static {
        Class<Float> cls = Float.class;
        F = new k3(cls, "width", 8);
        G = new k3(cls, "height", 9);
        H = new k3(cls, "paddingStart", 10);
        I = new k3(cls, "paddingEnd", 11);
    }

    public ExtendedFloatingActionButton(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0045  */
    /* JADX WARN: Code duplicated, block: B:31:0x004b  */
    /* JADX WARN: Code duplicated, block: B:32:0x004d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0053  */
    /* JADX WARN: Code duplicated, block: B:35:0x005c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082 A[LOOP:0: B:37:0x0080->B:38:0x0082, LOOP_END] */
    public static void e(ExtendedFloatingActionButton extendedFloatingActionButton, int i3) {
        p4.a aVar;
        int i6;
        AnimatorSet animatorSetA;
        ArrayList arrayList;
        int size;
        ViewGroup.LayoutParams layoutParams;
        if (i3 == 0) {
            aVar = extendedFloatingActionButton.f4375t;
        } else if (i3 == 1) {
            aVar = extendedFloatingActionButton.f4376u;
        } else if (i3 == 2) {
            aVar = extendedFloatingActionButton.f4373r;
        } else {
            if (i3 != 3) {
                throw new IllegalStateException(n.e(i3, "Unknown strategy type: "));
            }
            aVar = extendedFloatingActionButton.f4374s;
        }
        if (aVar.h()) {
            return;
        }
        WeakHashMap weakHashMap = a1.f9068a;
        if (l0.c(extendedFloatingActionButton)) {
            if (!extendedFloatingActionButton.isInEditMode()) {
                if (i3 == 2) {
                    layoutParams = extendedFloatingActionButton.getLayoutParams();
                    if (layoutParams != null) {
                        extendedFloatingActionButton.D = layoutParams.width;
                        extendedFloatingActionButton.E = layoutParams.height;
                    } else {
                        extendedFloatingActionButton.D = extendedFloatingActionButton.getWidth();
                        extendedFloatingActionButton.E = extendedFloatingActionButton.getHeight();
                    }
                }
                i6 = 0;
                extendedFloatingActionButton.measure(0, 0);
                animatorSetA = aVar.a();
                animatorSetA.addListener(new androidx.appcompat.widget.c(8, aVar));
                arrayList = aVar.f9806c;
                size = arrayList.size();
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    animatorSetA.addListener((Animator.AnimatorListener) obj);
                }
                animatorSetA.start();
                return;
            }
        } else if (extendedFloatingActionButton.getVisibility() != 0) {
            if (extendedFloatingActionButton.B) {
                if (!extendedFloatingActionButton.isInEditMode()) {
                    if (i3 == 2) {
                        layoutParams = extendedFloatingActionButton.getLayoutParams();
                        if (layoutParams != null) {
                            extendedFloatingActionButton.D = layoutParams.width;
                            extendedFloatingActionButton.E = layoutParams.height;
                        } else {
                            extendedFloatingActionButton.D = extendedFloatingActionButton.getWidth();
                            extendedFloatingActionButton.E = extendedFloatingActionButton.getHeight();
                        }
                    }
                    i6 = 0;
                    extendedFloatingActionButton.measure(0, 0);
                    animatorSetA = aVar.a();
                    animatorSetA.addListener(new androidx.appcompat.widget.c(8, aVar));
                    arrayList = aVar.f9806c;
                    size = arrayList.size();
                    while (i6 < size) {
                        Object obj2 = arrayList.get(i6);
                        i6++;
                        animatorSetA.addListener((Animator.AnimatorListener) obj2);
                    }
                    animatorSetA.start();
                    return;
                }
            }
        } else if (extendedFloatingActionButton.B) {
            if (!extendedFloatingActionButton.isInEditMode()) {
                if (i3 == 2) {
                    layoutParams = extendedFloatingActionButton.getLayoutParams();
                    if (layoutParams != null) {
                        extendedFloatingActionButton.D = layoutParams.width;
                        extendedFloatingActionButton.E = layoutParams.height;
                    } else {
                        extendedFloatingActionButton.D = extendedFloatingActionButton.getWidth();
                        extendedFloatingActionButton.E = extendedFloatingActionButton.getHeight();
                    }
                }
                i6 = 0;
                extendedFloatingActionButton.measure(0, 0);
                animatorSetA = aVar.a();
                animatorSetA.addListener(new androidx.appcompat.widget.c(8, aVar));
                arrayList = aVar.f9806c;
                size = arrayList.size();
                while (i6 < size) {
                    Object obj3 = arrayList.get(i6);
                    i6++;
                    animatorSetA.addListener((Animator.AnimatorListener) obj3);
                }
                animatorSetA.start();
                return;
            }
        }
        aVar.g();
    }

    public final void f(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // y.a
    public b getBehavior() {
        return this.f4380y;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i3 = this.f4377v;
        if (i3 >= 0) {
            return i3;
        }
        WeakHashMap weakHashMap = a1.f9068a;
        return getIconSize() + (Math.min(j0.f(this), j0.e(this)) * 2);
    }

    public f getExtendMotionSpec() {
        return this.f4374s.f;
    }

    public f getHideMotionSpec() {
        return this.f4376u.f;
    }

    public f getShowMotionSpec() {
        return this.f4375t.f;
    }

    public f getShrinkMotionSpec() {
        return this.f4373r.f;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4381z && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f4381z = false;
            this.f4373r.g();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z4) {
        this.B = z4;
    }

    public void setExtendMotionSpec(f fVar) {
        this.f4374s.f = fVar;
    }

    public void setExtendMotionSpecResource(int i3) {
        setExtendMotionSpec(f.b(getContext(), i3));
    }

    public void setExtended(boolean z4) {
        if (this.f4381z == z4) {
            return;
        }
        c cVar = z4 ? this.f4374s : this.f4373r;
        if (cVar.h()) {
            return;
        }
        cVar.g();
    }

    public void setHideMotionSpec(f fVar) {
        this.f4376u.f = fVar;
    }

    public void setHideMotionSpecResource(int i3) {
        setHideMotionSpec(f.b(getContext(), i3));
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i3, int i6, int i7, int i8) {
        super.setPadding(i3, i6, i7, i8);
        if (!this.f4381z || this.A) {
            return;
        }
        WeakHashMap weakHashMap = a1.f9068a;
        this.f4378w = j0.f(this);
        this.f4379x = j0.e(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPaddingRelative(int i3, int i6, int i7, int i8) {
        super.setPaddingRelative(i3, i6, i7, i8);
        if (!this.f4381z || this.A) {
            return;
        }
        this.f4378w = i3;
        this.f4379x = i7;
    }

    public void setShowMotionSpec(f fVar) {
        this.f4375t.f = fVar;
    }

    public void setShowMotionSpecResource(int i3) {
        setShowMotionSpec(f.b(getContext(), i3));
    }

    public void setShrinkMotionSpec(f fVar) {
        this.f4373r.f = fVar;
    }

    public void setShrinkMotionSpecResource(int i3) {
        setShrinkMotionSpec(f.b(getContext(), i3));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i3) {
        super.setTextColor(i3);
        this.C = getTextColors();
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.extendedFloatingActionButtonStyle);
    }

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f4382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4384c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f4383b = false;
            this.f4384c = true;
        }

        @Override // y.b
        public final /* bridge */ /* synthetic */ boolean a(View view, Rect rect) {
            return false;
        }

        @Override // y.b
        public final void c(y.e eVar) {
            if (eVar.f10792h == 0) {
                eVar.f10792h = 80;
            }
        }

        @Override // y.b
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                s(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof y.e ? ((y.e) layoutParams).f10786a instanceof BottomSheetBehavior : false) {
                    t(view2, extendedFloatingActionButton);
                }
            }
            return false;
        }

        @Override // y.b
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i3) {
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) view;
            ArrayList arrayListO = coordinatorLayout.o(extendedFloatingActionButton);
            int size = arrayListO.size();
            for (int i6 = 0; i6 < size; i6++) {
                View view2 = (View) arrayListO.get(i6);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof y.e ? ((y.e) layoutParams).f10786a instanceof BottomSheetBehavior : false) && t(view2, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (s(coordinatorLayout, (AppBarLayout) view2, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.v(extendedFloatingActionButton, i3);
            return true;
        }

        public final boolean s(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            y.e eVar = (y.e) extendedFloatingActionButton.getLayoutParams();
            boolean z4 = this.f4383b;
            boolean z6 = this.f4384c;
            if ((!z4 && !z6) || eVar.f != appBarLayout.getId()) {
                return false;
            }
            if (this.f4382a == null) {
                this.f4382a = new Rect();
            }
            Rect rect = this.f4382a;
            com.google.android.material.internal.d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, z6 ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, z6 ? 3 : 0);
            }
            return true;
        }

        public final boolean t(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            y.e eVar = (y.e) extendedFloatingActionButton.getLayoutParams();
            boolean z4 = this.f4383b;
            boolean z6 = this.f4384c;
            if ((!z4 && !z6) || eVar.f != view.getId()) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((y.e) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, z6 ? 2 : 1);
            } else {
                ExtendedFloatingActionButton.e(extendedFloatingActionButton, z6 ? 3 : 0);
            }
            return true;
        }

        public ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3.a.f11182q);
            this.f4383b = typedArrayObtainStyledAttributes.getBoolean(0, false);
            this.f4384c = typedArrayObtainStyledAttributes.getBoolean(1, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon), attributeSet, i3);
        boolean z4 = false;
        this.f4372q = 0;
        int i6 = 25;
        a2.b bVar = new a2.b(i6, z4);
        e eVar = new e(this, bVar);
        this.f4375t = eVar;
        d dVar = new d(this, bVar);
        this.f4376u = dVar;
        this.f4381z = true;
        this.A = false;
        this.B = false;
        Context context2 = getContext();
        this.f4380y = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayM = d0.m(context2, attributeSet, z3.a.f11181p, i3, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, new int[0]);
        f fVarA = f.a(context2, typedArrayM, 5);
        f fVarA2 = f.a(context2, typedArrayM, 4);
        f fVarA3 = f.a(context2, typedArrayM, 2);
        f fVarA4 = f.a(context2, typedArrayM, 6);
        this.f4377v = typedArrayM.getDimensionPixelSize(0, -1);
        int i7 = typedArrayM.getInt(3, 1);
        WeakHashMap weakHashMap = a1.f9068a;
        this.f4378w = j0.f(this);
        this.f4379x = j0.e(this);
        a2.b bVar2 = new a2.b(i6, z4);
        p4.f bVar3 = new a2.b(26, this);
        u uVar = new u(25, this, bVar3);
        u0 u0Var = new u0(this, uVar, bVar3, 12);
        boolean z6 = true;
        if (i7 != 1) {
            bVar3 = i7 != 2 ? u0Var : uVar;
            z6 = true;
        }
        c cVar = new c(this, bVar2, bVar3, z6);
        this.f4374s = cVar;
        c cVar2 = new c(this, bVar2, new a2.c(23, this), false);
        this.f4373r = cVar2;
        eVar.f = fVarA;
        dVar.f = fVarA2;
        cVar.f = fVarA3;
        cVar2.f = fVarA4;
        typedArrayM.recycle();
        setShapeAppearanceModel(p.c(context2, attributeSet, i3, R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon, p.m).a());
        this.C = getTextColors();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        this.C = getTextColors();
    }
}
