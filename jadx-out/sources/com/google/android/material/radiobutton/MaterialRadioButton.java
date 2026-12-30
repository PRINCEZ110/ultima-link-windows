package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.b;
import com.google.android.material.internal.d0;
import d5.a;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[][] f4665g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f4666e;
    public boolean f;

    public MaterialRadioButton(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f4666e == null) {
            int iP = f.p(this, com.yscoco.kanha.R.attr.colorControlActivated);
            int iP2 = f.p(this, com.yscoco.kanha.R.attr.colorOnSurface);
            int iP3 = f.p(this, com.yscoco.kanha.R.attr.colorSurface);
            this.f4666e = new ColorStateList(f4665g, new int[]{f.H(iP3, 1.0f, iP), f.H(iP3, 0.54f, iP2), f.H(iP3, 0.38f, iP2), f.H(iP3, 0.38f, iP2)});
        }
        return this.f4666e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f && b.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z4) {
        this.f = z4;
        if (z4) {
            b.c(this, getMaterialThemeColorsTintList());
        } else {
            b.c(this, null);
        }
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.radioButtonStyle);
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet, int i3) {
        super(a.a(context, attributeSet, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet, i3);
        Context context2 = getContext();
        TypedArray typedArrayM = d0.m(context2, attributeSet, z3.a.F, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayM.hasValue(0)) {
            b.c(this, f.q(context2, typedArrayM, 0));
        }
        this.f = typedArrayM.getBoolean(1, false);
        typedArrayM.recycle();
    }
}
