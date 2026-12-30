package com.google.android.material.checkbox;

import a3.n;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.app.u0;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.widget.b;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import d0.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import n1.d;
import n1.e;
import n1.f;
import u4.c;

/* JADX INFO: loaded from: classes.dex */
public class MaterialCheckBox extends AppCompatCheckBox {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f4181e;
    public final LinkedHashSet f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f4182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4184i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4185j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f4186k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f4187l;
    public Drawable m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4188n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f4189o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f4190p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public PorterDuff.Mode f4191q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4192r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f4193s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4194t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f4195u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f4196v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final f f4197w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c f4198x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f4179y = {R.attr.state_indeterminate};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f4180z = {R.attr.state_error};
    public static final int[][] A = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public static final int B = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4199a;

        public final String toString() {
            String str;
            StringBuilder sb = new StringBuilder("MaterialCheckBox.SavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" CheckedState=");
            int i3 = this.f4199a;
            if (i3 != 1) {
                str = i3 != 2 ? "unchecked" : "indeterminate";
            } else {
                str = "checked";
            }
            return n.m(sb, str, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeValue(Integer.valueOf(this.f4199a));
        }
    }

    public MaterialCheckBox(Context context) {
        this(context, null);
    }

    private String getButtonStateDescription() {
        int i3 = this.f4192r;
        if (i3 == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        return i3 == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f4182g == null) {
            int iP = u3.f.p(this, R.attr.colorControlActivated);
            int iP2 = u3.f.p(this, R.attr.colorError);
            int iP3 = u3.f.p(this, R.attr.colorSurface);
            int iP4 = u3.f.p(this, R.attr.colorOnSurface);
            this.f4182g = new ColorStateList(A, new int[]{u3.f.H(iP3, 1.0f, iP2), u3.f.H(iP3, 1.0f, iP), u3.f.H(iP3, 0.54f, iP4), u3.f.H(iP3, 0.38f, iP4), u3.f.H(iP3, 0.38f, iP4)});
        }
        return this.f4182g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f4189o;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        androidx.appcompat.widget.c cVar;
        this.f4187l = m4.a.b(this.f4187l, this.f4189o, b.b(this));
        this.m = m4.a.b(this.m, this.f4190p, this.f4191q);
        if (this.f4188n) {
            f fVar = this.f4197w;
            if (fVar != null) {
                d dVar = fVar.f9181b;
                Drawable drawable = fVar.f9185a;
                c cVar2 = this.f4198x;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (cVar2.f10535a == null) {
                        cVar2.f10535a = new n1.b(cVar2);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(cVar2.f10535a);
                }
                ArrayList arrayList = fVar.f9184e;
                if (arrayList != null && cVar2 != null) {
                    arrayList.remove(cVar2);
                    if (fVar.f9184e.size() == 0 && (cVar = fVar.f9183d) != null) {
                        dVar.f9176b.removeListener(cVar);
                        fVar.f9183d = null;
                    }
                }
                Drawable drawable2 = fVar.f9185a;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (cVar2.f10535a == null) {
                        cVar2.f10535a = new n1.b(cVar2);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(cVar2.f10535a);
                } else if (cVar2 != null) {
                    if (fVar.f9184e == null) {
                        fVar.f9184e = new ArrayList();
                    }
                    if (!fVar.f9184e.contains(cVar2)) {
                        fVar.f9184e.add(cVar2);
                        if (fVar.f9183d == null) {
                            fVar.f9183d = new androidx.appcompat.widget.c(7, fVar);
                        }
                        dVar.f9176b.addListener(fVar.f9183d);
                    }
                }
            }
            Drawable drawable3 = this.f4187l;
            if ((drawable3 instanceof AnimatedStateListDrawable) && fVar != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, fVar, false);
                ((AnimatedStateListDrawable) this.f4187l).addTransition(R.id.indeterminate, R.id.unchecked, fVar, false);
            }
        }
        Drawable drawable4 = this.f4187l;
        if (drawable4 != null && (colorStateList2 = this.f4189o) != null) {
            f0.b.h(drawable4, colorStateList2);
        }
        Drawable drawable5 = this.m;
        if (drawable5 != null && (colorStateList = this.f4190p) != null) {
            f0.b.h(drawable5, colorStateList);
        }
        super.setButtonDrawable(m4.a.a(this.f4187l, this.m));
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f4187l;
    }

    public Drawable getButtonIconDrawable() {
        return this.m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f4190p;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f4191q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f4189o;
    }

    public int getCheckedState() {
        return this.f4192r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f4186k;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f4192r == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4183h && this.f4189o == null && this.f4190p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4179y);
        }
        if (this.f4185j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4180z);
        }
        this.f4193s = m4.a.c(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.f4184i || !TextUtils.isEmpty(getText()) || (drawableA = androidx.core.widget.c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (d0.l(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            f0.b.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f4185j) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f4186k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.f4199a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f4199a = getCheckedState();
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i3) {
        setButtonDrawable(u3.f.t(getContext(), i3));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.m = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i3) {
        setButtonIconDrawable(u3.f.t(getContext(), i3));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f4190p == colorStateList) {
            return;
        }
        this.f4190p = colorStateList;
        a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f4191q == mode) {
            return;
        }
        this.f4191q = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f4189o == colorStateList) {
            return;
        }
        this.f4189o = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z4) {
        this.f4184i = z4;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z4) {
        setCheckedState(z4 ? 1 : 0);
    }

    public void setCheckedState(int i3) {
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f4192r != i3) {
            this.f4192r = i3;
            super.setChecked(i3 == 1);
            refreshDrawableState();
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30 && this.f4195u == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f4194t) {
                return;
            }
            this.f4194t = true;
            LinkedHashSet linkedHashSet = this.f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw n.d(it);
                }
            }
            if (this.f4192r != 2 && (onCheckedChangeListener = this.f4196v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (i6 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f4194t = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f4186k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i3) {
        setErrorAccessibilityLabel(i3 != 0 ? getResources().getText(i3) : null);
    }

    public void setErrorShown(boolean z4) {
        if (this.f4185j == z4) {
            return;
        }
        this.f4185j = z4;
        refreshDrawableState();
        Iterator it = this.f4181e.iterator();
        if (it.hasNext()) {
            throw n.d(it);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f4196v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f4195u = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z4) {
        this.f4183h = z4;
        if (z4) {
            b.c(this, getMaterialThemeColorsTintList());
        } else {
            b.c(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.checkboxStyle);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f4187l = drawable;
        this.f4188n = false;
        a();
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, i3);
        this.f4181e = new LinkedHashSet();
        this.f = new LinkedHashSet();
        Context context2 = getContext();
        f fVar = new f(context2, 0);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = d0.n.f8277a;
        Drawable drawableA = i.a(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        fVar.f9185a = drawableA;
        drawableA.setCallback(fVar.f);
        new e(fVar.f9185a.getConstantState());
        this.f4197w = fVar;
        this.f4198x = new c(this, 2);
        Context context3 = getContext();
        this.f4187l = androidx.core.widget.c.a(this);
        this.f4189o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        u0 u0VarN = d0.n(context3, attributeSet, z3.a.D, i3, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray typedArray = (TypedArray) u0VarN.f423c;
        this.m = u0VarN.y(2);
        if (this.f4187l != null && o3.e.D(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId = typedArray.getResourceId(0, 0);
            int resourceId2 = typedArray.getResourceId(1, 0);
            if (resourceId == B && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f4187l = u3.f.t(context3, R.drawable.mtrl_checkbox_button);
                this.f4188n = true;
                if (this.m == null) {
                    this.m = u3.f.t(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f4190p = u3.f.r(context3, u0VarN, 3);
        this.f4191q = d0.o(typedArray.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f4183h = typedArray.getBoolean(10, false);
        this.f4184i = typedArray.getBoolean(6, true);
        this.f4185j = typedArray.getBoolean(9, false);
        this.f4186k = typedArray.getText(8);
        if (typedArray.hasValue(7)) {
            setCheckedState(typedArray.getInt(7, 0));
        }
        u0VarN.L();
        a();
    }
}
