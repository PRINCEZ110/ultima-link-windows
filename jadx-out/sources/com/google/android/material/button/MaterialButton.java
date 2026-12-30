package com.google.android.material.button;

import a3.n;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.widget.q;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.d0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;
import y4.a0;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, a0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f4109o = {R.attr.state_checkable};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f4110p = {R.attr.state_checked};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f4111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f4112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f4113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f4114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f4115e;
    public Drawable f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f4116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4118i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4119j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4120k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4121l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4122n;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4123c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            this.f4123c = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f4123c ? 1 : 0);
        }
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i3 = 0; i3 < lineCount; i3++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i3));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        c cVar = this.f4111a;
        return (cVar == null || cVar.f4146o) ? false : true;
    }

    public final void b() {
        int i3 = this.f4122n;
        if (i3 == 1 || i3 == 2) {
            q.e(this, this.f, null, null, null);
            return;
        }
        if (i3 == 3 || i3 == 4) {
            q.e(this, null, null, this.f, null);
        } else if (i3 == 16 || i3 == 32) {
            q.e(this, null, this.f, null, null);
        }
    }

    public final void c(boolean z4) {
        Drawable drawable = this.f;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f = drawableMutate;
            f0.b.h(drawableMutate, this.f4115e);
            PorterDuff.Mode mode = this.f4114d;
            if (mode != null) {
                f0.b.i(this.f, mode);
            }
            int intrinsicWidth = this.f4117h;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f4117h;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f;
            int i3 = this.f4118i;
            int i6 = this.f4119j;
            drawable2.setBounds(i3, i6, intrinsicWidth + i3, intrinsicHeight + i6);
            this.f.setVisible(true, z4);
        }
        if (z4) {
            b();
            return;
        }
        Drawable[] drawableArrA = q.a(this);
        Drawable drawable3 = drawableArrA[0];
        Drawable drawable4 = drawableArrA[1];
        Drawable drawable5 = drawableArrA[2];
        int i7 = this.f4122n;
        if (((i7 == 1 || i7 == 2) && drawable3 != this.f) || (((i7 == 3 || i7 == 4) && drawable5 != this.f) || ((i7 == 16 || i7 == 32) && drawable4 != this.f))) {
            b();
        }
    }

    public final void d(int i3, int i6) {
        if (this.f == null || getLayout() == null) {
            return;
        }
        int i7 = this.f4122n;
        if (i7 != 1 && i7 != 2 && i7 != 3 && i7 != 4) {
            if (i7 == 16 || i7 == 32) {
                this.f4118i = 0;
                if (i7 == 16) {
                    this.f4119j = 0;
                    c(false);
                    return;
                }
                int intrinsicHeight = this.f4117h;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i6 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f4120k) - getPaddingBottom()) / 2);
                if (this.f4119j != iMax) {
                    this.f4119j = iMax;
                    c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f4119j = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i8 = this.f4122n;
        if (i8 == 1 || i8 == 3 || ((i8 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i8 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f4118i = 0;
            c(false);
            return;
        }
        int intrinsicWidth = this.f4117h;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f.getIntrinsicWidth();
        }
        int textLayoutWidth = i3 - getTextLayoutWidth();
        WeakHashMap weakHashMap = a1.f9068a;
        int iE = (((textLayoutWidth - j0.e(this)) - intrinsicWidth) - this.f4120k) - j0.f(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            iE /= 2;
        }
        if ((j0.d(this) == 1) != (this.f4122n == 4)) {
            iE = -iE;
        }
        if (this.f4118i != iE) {
            this.f4118i = iE;
            c(false);
        }
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.f4116g)) {
            return this.f4116g;
        }
        c cVar = this.f4111a;
        return ((cVar == null || !cVar.f4148q) ? Button.class : CompoundButton.class).getName();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (a()) {
            return this.f4111a.f4139g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f;
    }

    public int getIconGravity() {
        return this.f4122n;
    }

    public int getIconPadding() {
        return this.f4120k;
    }

    public int getIconSize() {
        return this.f4117h;
    }

    public ColorStateList getIconTint() {
        return this.f4115e;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f4114d;
    }

    public int getInsetBottom() {
        return this.f4111a.f;
    }

    public int getInsetTop() {
        return this.f4111a.f4138e;
    }

    public ColorStateList getRippleColor() {
        if (a()) {
            return this.f4111a.f4144l;
        }
        return null;
    }

    public p getShapeAppearanceModel() {
        if (a()) {
            return this.f4111a.f4135b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (a()) {
            return this.f4111a.f4143k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (a()) {
            return this.f4111a.f4140h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return a() ? this.f4111a.f4142j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return a() ? this.f4111a.f4141i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f4121l;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (a()) {
            no.nordicsemi.android.support.v18.scanner.b.k0(this, this.f4111a.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        c cVar = this.f4111a;
        if (cVar != null && cVar.f4148q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4109o);
        }
        if (this.f4121l) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4110p);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f4121l);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        c cVar = this.f4111a;
        accessibilityNodeInfo.setCheckable(cVar != null && cVar.f4148q);
        accessibilityNodeInfo.setChecked(this.f4121l);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f1527a);
        setChecked(savedState.f4123c);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4123c = this.f4121l;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i3, int i6, int i7) {
        super.onTextChanged(charSequence, i3, i6, i7);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f4111a.f4149r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f != null) {
            if (this.f.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f4116g = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        if (!a()) {
            super.setBackgroundColor(i3);
            return;
        }
        c cVar = this.f4111a;
        if (cVar.b(false) != null) {
            cVar.b(false).setTint(i3);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        c cVar = this.f4111a;
        cVar.f4146o = true;
        MaterialButton materialButton = cVar.f4134a;
        materialButton.setSupportBackgroundTintList(cVar.f4142j);
        materialButton.setSupportBackgroundTintMode(cVar.f4141i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i3) {
        setBackgroundDrawable(i3 != 0 ? u3.f.t(getContext(), i3) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z4) {
        if (a()) {
            this.f4111a.f4148q = z4;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z4) {
        c cVar = this.f4111a;
        if (cVar == null || !cVar.f4148q || !isEnabled() || this.f4121l == z4) {
            return;
        }
        this.f4121l = z4;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z6 = this.f4121l;
            if (!materialButtonToggleGroup.f) {
                materialButtonToggleGroup.b(getId(), z6);
            }
        }
        if (this.m) {
            return;
        }
        this.m = true;
        Iterator it = this.f4112b.iterator();
        if (it.hasNext()) {
            throw n.d(it);
        }
        this.m = false;
    }

    public void setCornerRadius(int i3) {
        if (a()) {
            c cVar = this.f4111a;
            if (cVar.f4147p && cVar.f4139g == i3) {
                return;
            }
            cVar.f4139g = i3;
            cVar.f4147p = true;
            y4.n nVarG = cVar.f4135b.g();
            nVarG.b(i3);
            cVar.c(nVarG.a());
        }
    }

    public void setCornerRadiusResource(int i3) {
        if (a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i3));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (a()) {
            this.f4111a.b(false).l(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f != drawable) {
            this.f = drawable;
            c(true);
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i3) {
        if (this.f4122n != i3) {
            this.f4122n = i3;
            d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i3) {
        if (this.f4120k != i3) {
            this.f4120k = i3;
            setCompoundDrawablePadding(i3);
        }
    }

    public void setIconResource(int i3) {
        setIcon(i3 != 0 ? u3.f.t(getContext(), i3) : null);
    }

    public void setIconSize(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f4117h != i3) {
            this.f4117h = i3;
            c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f4115e != colorStateList) {
            this.f4115e = colorStateList;
            c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f4114d != mode) {
            this.f4114d = mode;
            c(false);
        }
    }

    public void setIconTintResource(int i3) {
        setIconTint(c0.e.c(getContext(), i3));
    }

    public void setInsetBottom(int i3) {
        c cVar = this.f4111a;
        cVar.d(cVar.f4138e, i3);
    }

    public void setInsetTop(int i3) {
        c cVar = this.f4111a;
        cVar.d(i3, cVar.f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(a aVar) {
        this.f4113c = aVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z4) {
        a aVar = this.f4113c;
        if (aVar != null) {
            ((MaterialButtonToggleGroup) ((a2.c) aVar).f68b).invalidate();
        }
        super.setPressed(z4);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.f4111a;
            MaterialButton materialButton = cVar.f4134a;
            if (cVar.f4144l != colorStateList) {
                cVar.f4144l = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(w4.a.c(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i3) {
        if (a()) {
            setRippleColor(c0.e.c(getContext(), i3));
        }
    }

    @Override // y4.a0
    public void setShapeAppearanceModel(p pVar) {
        if (!a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f4111a.c(pVar);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z4) {
        if (a()) {
            c cVar = this.f4111a;
            cVar.f4145n = z4;
            cVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (a()) {
            c cVar = this.f4111a;
            if (cVar.f4143k != colorStateList) {
                cVar.f4143k = colorStateList;
                cVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i3) {
        if (a()) {
            setStrokeColor(c0.e.c(getContext(), i3));
        }
    }

    public void setStrokeWidth(int i3) {
        if (a()) {
            c cVar = this.f4111a;
            if (cVar.f4140h != i3) {
                cVar.f4140h = i3;
                cVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i3) {
        if (a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i3));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        c cVar = this.f4111a;
        if (cVar.f4142j != colorStateList) {
            cVar.f4142j = colorStateList;
            if (cVar.b(false) != null) {
                f0.b.h(cVar.b(false), cVar.f4142j);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        c cVar = this.f4111a;
        if (cVar.f4141i != mode) {
            cVar.f4141i = mode;
            if (cVar.b(false) == null || cVar.f4141i == null) {
                return;
            }
            f0.b.i(cVar.b(false), cVar.f4141i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i3) {
        super.setTextAlignment(i3);
        d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z4) {
        this.f4111a.f4149r = z4;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f4121l);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_Button), attributeSet, i3);
        this.f4112b = new LinkedHashSet();
        this.f4121l = false;
        this.m = false;
        Context context2 = getContext();
        TypedArray typedArrayM = d0.m(context2, attributeSet, z3.a.f11190y, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f4120k = typedArrayM.getDimensionPixelSize(12, 0);
        int i6 = typedArrayM.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f4114d = d0.o(i6, mode);
        this.f4115e = u3.f.q(getContext(), typedArrayM, 14);
        this.f = u3.f.u(getContext(), typedArrayM, 10);
        this.f4122n = typedArrayM.getInteger(11, 1);
        this.f4117h = typedArrayM.getDimensionPixelSize(13, 0);
        c cVar = new c(this, p.d(context2, attributeSet, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_Button).a());
        this.f4111a = cVar;
        cVar.f4136c = typedArrayM.getDimensionPixelOffset(1, 0);
        cVar.f4137d = typedArrayM.getDimensionPixelOffset(2, 0);
        cVar.f4138e = typedArrayM.getDimensionPixelOffset(3, 0);
        cVar.f = typedArrayM.getDimensionPixelOffset(4, 0);
        if (typedArrayM.hasValue(8)) {
            int dimensionPixelSize = typedArrayM.getDimensionPixelSize(8, -1);
            cVar.f4139g = dimensionPixelSize;
            y4.n nVarG = cVar.f4135b.g();
            nVarG.b(dimensionPixelSize);
            cVar.c(nVarG.a());
            cVar.f4147p = true;
        }
        cVar.f4140h = typedArrayM.getDimensionPixelSize(20, 0);
        cVar.f4141i = d0.o(typedArrayM.getInt(7, -1), mode);
        cVar.f4142j = u3.f.q(getContext(), typedArrayM, 6);
        cVar.f4143k = u3.f.q(getContext(), typedArrayM, 19);
        cVar.f4144l = u3.f.q(getContext(), typedArrayM, 16);
        cVar.f4148q = typedArrayM.getBoolean(5, false);
        cVar.f4151t = typedArrayM.getDimensionPixelSize(9, 0);
        cVar.f4149r = typedArrayM.getBoolean(21, true);
        WeakHashMap weakHashMap = a1.f9068a;
        int iF = j0.f(this);
        int paddingTop = getPaddingTop();
        int iE = j0.e(this);
        int paddingBottom = getPaddingBottom();
        if (typedArrayM.hasValue(0)) {
            cVar.f4146o = true;
            setSupportBackgroundTintList(cVar.f4142j);
            setSupportBackgroundTintMode(cVar.f4141i);
        } else {
            cVar.e();
        }
        j0.k(this, iF + cVar.f4136c, paddingTop + cVar.f4138e, iE + cVar.f4137d, paddingBottom + cVar.f);
        typedArrayM.recycle();
        setCompoundDrawablePadding(this.f4120k);
        c(this.f != null);
    }
}
