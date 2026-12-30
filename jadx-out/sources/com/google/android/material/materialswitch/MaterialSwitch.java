package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.u0;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import e0.a;
import f0.b;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public class MaterialSwitch extends SwitchCompat {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final int[] f4565j0 = {R.attr.state_with_icon};
    public Drawable T;
    public Drawable U;
    public Drawable V;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Drawable f4566a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ColorStateList f4567b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ColorStateList f4568c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public PorterDuff.Mode f4569d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ColorStateList f4570e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ColorStateList f4571f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public PorterDuff.Mode f4572g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int[] f4573h0;
    public int[] i0;

    public MaterialSwitch(Context context) {
        this(context, null);
    }

    public static void g(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        b.g(drawable, a.b(colorStateList.getColorForState(iArr, 0), f, colorStateList.getColorForState(iArr2, 0)));
    }

    public final void e() {
        this.T = m4.a.b(this.T, this.f4567b0, getThumbTintMode());
        this.U = m4.a.b(this.U, this.f4568c0, this.f4569d0);
        h();
        super.setThumbDrawable(m4.a.a(this.T, this.U));
        refreshDrawableState();
    }

    public final void f() {
        this.V = m4.a.b(this.V, this.f4570e0, getTrackTintMode());
        this.f4566a0 = m4.a.b(this.f4566a0, this.f4571f0, this.f4572g0);
        h();
        Drawable layerDrawable = this.V;
        if (layerDrawable != null && this.f4566a0 != null) {
            layerDrawable = new LayerDrawable(new Drawable[]{this.V, this.f4566a0});
        } else if (layerDrawable == null) {
            layerDrawable = this.f4566a0;
        }
        if (layerDrawable != null) {
            setSwitchMinWidth(layerDrawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(layerDrawable);
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getThumbDrawable() {
        return this.T;
    }

    public Drawable getThumbIconDrawable() {
        return this.U;
    }

    public ColorStateList getThumbIconTintList() {
        return this.f4568c0;
    }

    public PorterDuff.Mode getThumbIconTintMode() {
        return this.f4569d0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getThumbTintList() {
        return this.f4567b0;
    }

    public Drawable getTrackDecorationDrawable() {
        return this.f4566a0;
    }

    public ColorStateList getTrackDecorationTintList() {
        return this.f4571f0;
    }

    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.f4572g0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getTrackDrawable() {
        return this.V;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getTrackTintList() {
        return this.f4570e0;
    }

    public final void h() {
        if (this.f4567b0 == null && this.f4568c0 == null && this.f4570e0 == null && this.f4571f0 == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.f4567b0;
        if (colorStateList != null) {
            g(this.T, colorStateList, this.f4573h0, this.i0, thumbPosition);
        }
        ColorStateList colorStateList2 = this.f4568c0;
        if (colorStateList2 != null) {
            g(this.U, colorStateList2, this.f4573h0, this.i0, thumbPosition);
        }
        ColorStateList colorStateList3 = this.f4570e0;
        if (colorStateList3 != null) {
            g(this.V, colorStateList3, this.f4573h0, this.i0, thumbPosition);
        }
        ColorStateList colorStateList4 = this.f4571f0;
        if (colorStateList4 != null) {
            g(this.f4566a0, colorStateList4, this.f4573h0, this.i0, thumbPosition);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        h();
        super.invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        if (this.U != null) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4565j0);
        }
        int[] iArr = new int[iArrOnCreateDrawableState.length];
        int i6 = 0;
        for (int i7 : iArrOnCreateDrawableState) {
            if (i7 != 16842912) {
                iArr[i6] = i7;
                i6++;
            }
        }
        this.f4573h0 = iArr;
        this.i0 = m4.a.c(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(Drawable drawable) {
        this.T = drawable;
        e();
    }

    public void setThumbIconDrawable(Drawable drawable) {
        this.U = drawable;
        e();
    }

    public void setThumbIconResource(int i3) {
        setThumbIconDrawable(f.t(getContext(), i3));
    }

    public void setThumbIconTintList(ColorStateList colorStateList) {
        this.f4568c0 = colorStateList;
        e();
    }

    public void setThumbIconTintMode(PorterDuff.Mode mode) {
        this.f4569d0 = mode;
        e();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(ColorStateList colorStateList) {
        this.f4567b0 = colorStateList;
        e();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintMode(PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        e();
    }

    public void setTrackDecorationDrawable(Drawable drawable) {
        this.f4566a0 = drawable;
        f();
    }

    public void setTrackDecorationResource(int i3) {
        setTrackDecorationDrawable(f.t(getContext(), i3));
    }

    public void setTrackDecorationTintList(ColorStateList colorStateList) {
        this.f4571f0 = colorStateList;
        f();
    }

    public void setTrackDecorationTintMode(PorterDuff.Mode mode) {
        this.f4572g0 = mode;
        f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(Drawable drawable) {
        this.V = drawable;
        f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(ColorStateList colorStateList) {
        this.f4570e0 = colorStateList;
        f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintMode(PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        f();
    }

    public MaterialSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSwitchStyle);
    }

    public MaterialSwitch(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_Material3_CompoundButton_MaterialSwitch), attributeSet, i3);
        Context context2 = getContext();
        this.T = super.getThumbDrawable();
        this.f4567b0 = super.getThumbTintList();
        super.setThumbTintList(null);
        this.V = super.getTrackDrawable();
        this.f4570e0 = super.getTrackTintList();
        super.setTrackTintList(null);
        u0 u0VarN = d0.n(context2, attributeSet, z3.a.H, i3, R.style.Widget_Material3_CompoundButton_MaterialSwitch, new int[0]);
        this.U = u0VarN.y(0);
        this.f4568c0 = u0VarN.x(1);
        TypedArray typedArray = (TypedArray) u0VarN.f423c;
        int i6 = typedArray.getInt(2, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f4569d0 = d0.o(i6, mode);
        this.f4566a0 = u0VarN.y(3);
        this.f4571f0 = u0VarN.x(4);
        this.f4572g0 = d0.o(typedArray.getInt(5, -1), mode);
        u0VarN.L();
        setEnforceSwitchWidth(false);
        e();
        f();
    }
}
