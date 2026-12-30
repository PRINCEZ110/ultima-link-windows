package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import c0.e;
import com.google.android.material.internal.d0;
import g4.c;
import no.nordicsemi.android.support.v18.scanner.b;
import u3.f;
import w4.a;
import y4.a0;
import y4.j;
import y4.n;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, a0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f4160l = {R.attr.state_checkable};
    public static final int[] m = {R.attr.state_checked};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f4161n = {com.yscoco.kanha.R.attr.state_dragged};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f4162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4165k;

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f4162h.f8487c.getBounds());
        return rectF;
    }

    public final void b() {
        c cVar;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (cVar = this.f4162h).f8497o) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i3 = bounds.bottom;
        cVar.f8497o.setBounds(bounds.left, bounds.top, bounds.right, i3 - 1);
        cVar.f8497o.setBounds(bounds.left, bounds.top, bounds.right, i3);
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f4162h.f8487c.f10934a.f10919c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.f4162h.f8488d.f10934a.f10919c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f4162h.f8493j;
    }

    public int getCheckedIconGravity() {
        return this.f4162h.f8490g;
    }

    public int getCheckedIconMargin() {
        return this.f4162h.f8489e;
    }

    public int getCheckedIconSize() {
        return this.f4162h.f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f4162h.f8495l;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f4162h.f8486b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f4162h.f8486b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f4162h.f8486b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f4162h.f8486b.top;
    }

    public float getProgress() {
        return this.f4162h.f8487c.f10934a.f10924i;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f4162h.f8487c.i();
    }

    public ColorStateList getRippleColor() {
        return this.f4162h.f8494k;
    }

    public p getShapeAppearanceModel() {
        return this.f4162h.m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f4162h.f8496n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f4162h.f8496n;
    }

    public int getStrokeWidth() {
        return this.f4162h.f8491h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f4164j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b.k0(this, this.f4162h.f8487c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 3);
        c cVar = this.f4162h;
        if (cVar != null && cVar.f8501s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4160l);
        }
        if (this.f4164j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, m);
        }
        if (this.f4165k) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4161n);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.f4164j);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        c cVar = this.f4162h;
        accessibilityNodeInfo.setCheckable(cVar != null && cVar.f8501s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.f4164j);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        super.onMeasure(i3, i6);
        this.f4162h.e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f4163i) {
            c cVar = this.f4162h;
            if (!cVar.f8500r) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                cVar.f8500r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i3) {
        this.f4162h.f8487c.m(ColorStateList.valueOf(i3));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f) {
        super.setCardElevation(f);
        c cVar = this.f4162h;
        cVar.f8487c.l(cVar.f8485a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        j jVar = this.f4162h.f8488d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        jVar.m(colorStateList);
    }

    public void setCheckable(boolean z4) {
        this.f4162h.f8501s = z4;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z4) {
        if (this.f4164j != z4) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f4162h.g(drawable);
    }

    public void setCheckedIconGravity(int i3) {
        c cVar = this.f4162h;
        if (cVar.f8490g != i3) {
            cVar.f8490g = i3;
            MaterialCardView materialCardView = cVar.f8485a;
            cVar.e(materialCardView.getMeasuredWidth(), materialCardView.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i3) {
        this.f4162h.f8489e = i3;
    }

    public void setCheckedIconMarginResource(int i3) {
        if (i3 != -1) {
            this.f4162h.f8489e = getResources().getDimensionPixelSize(i3);
        }
    }

    public void setCheckedIconResource(int i3) {
        this.f4162h.g(f.t(getContext(), i3));
    }

    public void setCheckedIconSize(int i3) {
        this.f4162h.f = i3;
    }

    public void setCheckedIconSizeResource(int i3) {
        if (i3 != 0) {
            this.f4162h.f = getResources().getDimensionPixelSize(i3);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        c cVar = this.f4162h;
        cVar.f8495l = colorStateList;
        Drawable drawable = cVar.f8493j;
        if (drawable != null) {
            f0.b.h(drawable, colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z4) {
        super.setClickable(z4);
        c cVar = this.f4162h;
        if (cVar != null) {
            Drawable drawable = cVar.f8492i;
            MaterialCardView materialCardView = cVar.f8485a;
            Drawable drawableC = materialCardView.isClickable() ? cVar.c() : cVar.f8488d;
            cVar.f8492i = drawableC;
            if (drawable != drawableC) {
                if (materialCardView.getForeground() instanceof InsetDrawable) {
                    ((InsetDrawable) materialCardView.getForeground()).setDrawable(drawableC);
                } else {
                    materialCardView.setForeground(cVar.d(drawableC));
                }
            }
        }
    }

    public void setDragged(boolean z4) {
        if (this.f4165k != z4) {
            this.f4165k = z4;
            refreshDrawableState();
            b();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f) {
        super.setMaxCardElevation(f);
        this.f4162h.k();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z4) {
        super.setPreventCornerOverlap(z4);
        c cVar = this.f4162h;
        cVar.k();
        cVar.j();
    }

    public void setProgress(float f) {
        c cVar = this.f4162h;
        cVar.f8487c.n(f);
        j jVar = cVar.f8488d;
        if (jVar != null) {
            jVar.n(f);
        }
        j jVar2 = cVar.f8499q;
        if (jVar2 != null) {
            jVar2.n(f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0038  */
    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f) {
        super.setRadius(f);
        c cVar = this.f4162h;
        n nVarG = cVar.m.g();
        nVarG.b(f);
        cVar.h(nVarG.a());
        cVar.f8492i.invalidateSelf();
        if (cVar.i()) {
            cVar.j();
        } else if (cVar.f8485a.getPreventCornerOverlap()) {
            j jVar = cVar.f8487c;
            if (!jVar.f10934a.f10917a.f(jVar.g())) {
                cVar.j();
            }
        }
        if (cVar.i()) {
            cVar.k();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        c cVar = this.f4162h;
        cVar.f8494k = colorStateList;
        int[] iArr = a.f10735a;
        RippleDrawable rippleDrawable = cVar.f8497o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i3) {
        ColorStateList colorStateListC = e.c(getContext(), i3);
        c cVar = this.f4162h;
        cVar.f8494k = colorStateListC;
        int[] iArr = a.f10735a;
        RippleDrawable rippleDrawable = cVar.f8497o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListC);
        }
    }

    @Override // y4.a0
    public void setShapeAppearanceModel(p pVar) {
        setClipToOutline(pVar.f(getBoundsAsRectF()));
        this.f4162h.h(pVar);
    }

    public void setStrokeColor(int i3) {
        setStrokeColor(ColorStateList.valueOf(i3));
    }

    public void setStrokeWidth(int i3) {
        c cVar = this.f4162h;
        if (i3 != cVar.f8491h) {
            cVar.f8491h = i3;
            j jVar = cVar.f8488d;
            ColorStateList colorStateList = cVar.f8496n;
            jVar.s(i3);
            jVar.r(colorStateList);
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z4) {
        super.setUseCompatPadding(z4);
        c cVar = this.f4162h;
        cVar.k();
        cVar.j();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        c cVar = this.f4162h;
        if (cVar != null && cVar.f8501s && isEnabled()) {
            this.f4164j = !this.f4164j;
            refreshDrawableState();
            b();
            cVar.f(this.f4164j, true);
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.materialCardViewStyle);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        c cVar = this.f4162h;
        if (cVar.f8496n != colorStateList) {
            cVar.f8496n = colorStateList;
            j jVar = cVar.f8488d;
            jVar.s(cVar.f8491h);
            jVar.r(colorStateList);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_CardView), attributeSet, i3);
        this.f4164j = false;
        this.f4165k = false;
        this.f4163i = true;
        TypedArray typedArrayM = d0.m(getContext(), attributeSet, z3.a.C, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_CardView, new int[0]);
        c cVar = new c(this, attributeSet, i3);
        this.f4162h = cVar;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        j jVar = cVar.f8487c;
        jVar.m(cardBackgroundColor);
        cVar.f8486b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        cVar.j();
        MaterialCardView materialCardView = cVar.f8485a;
        ColorStateList colorStateListQ = f.q(materialCardView.getContext(), typedArrayM, 11);
        cVar.f8496n = colorStateListQ;
        if (colorStateListQ == null) {
            cVar.f8496n = ColorStateList.valueOf(-1);
        }
        cVar.f8491h = typedArrayM.getDimensionPixelSize(12, 0);
        boolean z4 = typedArrayM.getBoolean(0, false);
        cVar.f8501s = z4;
        materialCardView.setLongClickable(z4);
        cVar.f8495l = f.q(materialCardView.getContext(), typedArrayM, 6);
        cVar.g(f.u(materialCardView.getContext(), typedArrayM, 2));
        cVar.f = typedArrayM.getDimensionPixelSize(5, 0);
        cVar.f8489e = typedArrayM.getDimensionPixelSize(4, 0);
        cVar.f8490g = typedArrayM.getInteger(3, 8388661);
        ColorStateList colorStateListQ2 = f.q(materialCardView.getContext(), typedArrayM, 7);
        cVar.f8494k = colorStateListQ2;
        if (colorStateListQ2 == null) {
            cVar.f8494k = ColorStateList.valueOf(f.p(materialCardView, com.yscoco.kanha.R.attr.colorControlHighlight));
        }
        ColorStateList colorStateListQ3 = f.q(materialCardView.getContext(), typedArrayM, 1);
        colorStateListQ3 = colorStateListQ3 == null ? ColorStateList.valueOf(0) : colorStateListQ3;
        j jVar2 = cVar.f8488d;
        jVar2.m(colorStateListQ3);
        int[] iArr = a.f10735a;
        RippleDrawable rippleDrawable = cVar.f8497o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(cVar.f8494k);
        }
        jVar.l(materialCardView.getCardElevation());
        float f = cVar.f8491h;
        ColorStateList colorStateList = cVar.f8496n;
        jVar2.s(f);
        jVar2.r(colorStateList);
        materialCardView.setBackgroundInternal(cVar.d(jVar));
        Drawable drawableC = materialCardView.isClickable() ? cVar.c() : jVar2;
        cVar.f8492i = drawableC;
        materialCardView.setForeground(cVar.d(drawableC));
        typedArrayM.recycle();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f4162h.f8487c.m(colorStateList);
    }

    public void setOnCheckedChangeListener(g4.a aVar) {
    }
}
