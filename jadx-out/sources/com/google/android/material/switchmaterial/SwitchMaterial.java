package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.d0;
import java.util.WeakHashMap;
import n0.a1;
import n0.o0;
import n4.a;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int[][] f4822b0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public final a T;
    public ColorStateList U;
    public ColorStateList V;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f4823a0;

    public SwitchMaterial(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.U == null) {
            int iP = f.p(this, com.yscoco.kanha.R.attr.colorSurface);
            int iP2 = f.p(this, com.yscoco.kanha.R.attr.colorControlActivated);
            float dimension = getResources().getDimension(com.yscoco.kanha.R.dimen.mtrl_switch_thumb_elevation);
            a aVar = this.T;
            if (aVar.f9266a) {
                float fI = 0.0f;
                for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
                    WeakHashMap weakHashMap = a1.f9068a;
                    fI += o0.i((View) parent);
                }
                dimension += fI;
            }
            int iA = aVar.a(iP, dimension);
            this.U = new ColorStateList(f4822b0, new int[]{f.H(iP, 1.0f, iP2), iA, f.H(iP, 0.38f, iP2), iA});
        }
        return this.U;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.V == null) {
            int iP = f.p(this, com.yscoco.kanha.R.attr.colorSurface);
            int iP2 = f.p(this, com.yscoco.kanha.R.attr.colorControlActivated);
            int iP3 = f.p(this, com.yscoco.kanha.R.attr.colorOnSurface);
            this.V = new ColorStateList(f4822b0, new int[]{f.H(iP, 0.54f, iP2), f.H(iP, 0.32f, iP3), f.H(iP, 0.12f, iP2), f.H(iP, 0.12f, iP3)});
        }
        return this.V;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4823a0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.f4823a0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z4) {
        this.f4823a0 = z4;
        if (z4) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.switchStyle);
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_CompoundButton_Switch), attributeSet, i3);
        Context context2 = getContext();
        this.T = new a(context2);
        d0.b(context2, attributeSet, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_CompoundButton_Switch);
        int[] iArr = z3.a.f11161a0;
        d0.c(context2, attributeSet, iArr, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_CompoundButton_Switch, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_CompoundButton_Switch);
        this.f4823a0 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}
