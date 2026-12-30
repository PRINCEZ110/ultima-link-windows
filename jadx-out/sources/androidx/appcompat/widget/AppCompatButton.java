package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatButton extends Button {
    private c0 mAppCompatEmojiTextHelper;
    private final x mBackgroundTintHelper;
    private final z0 mTextHelper;

    public AppCompatButton(Context context) {
        this(context, null);
    }

    private c0 getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new c0(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        x xVar = this.mBackgroundTintHelper;
        if (xVar != null) {
            xVar.a();
        }
        z0 z0Var = this.mTextHelper;
        if (z0Var != null) {
            z0Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (g4.f802b) {
            return super.getAutoSizeMaxTextSize();
        }
        z0 z0Var = this.mTextHelper;
        if (z0Var != null) {
            return Math.round(z0Var.f1015i.f824e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (g4.f802b) {
            return super.getAutoSizeMinTextSize();
        }
        z0 z0Var = this.mTextHelper;
        if (z0Var != null) {
            return Math.round(z0Var.f1015i.f823d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (g4.f802b) {
            return super.getAutoSizeStepGranularity();
        }
        z0 z0Var = this.mTextHelper;
        if (z0Var != null) {
            return Math.round(z0Var.f1015i.f822c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (g4.f802b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        z0 z0Var = this.mTextHelper;
        return z0Var != null ? z0Var.f1015i.f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (g4.f802b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        z0 z0Var = this.mTextHelper;
        if (z0Var != null) {
            return z0Var.f1015i.f820a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return u3.f.W(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        x xVar = this.mBackgroundTintHelper;
        if (xVar != null) {
            return xVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        x xVar = this.mBackgroundTintHelper;
        if (xVar != null) {
            return xVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.e();
    }

    public boolean isEmojiCompatEnabled() {
        return ((u3.f) getEmojiTextViewHelper().f737b.f10817a).F();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        z0 z0Var = this.mTextHelper;
        if (z0Var == null || g4.f802b) {
            return;
        }
        z0Var.f1015i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i3, int i6, int i7) {
        super.onTextChanged(charSequence, i3, i6, i7);
        z0 z0Var = this.mTextHelper;
        if (z0Var == null || g4.f802b || !z0Var.f1015i.f()) {
            return;
        }
        this.mTextHelper.f1015i.a();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z4) {
        super.setAllCaps(z4);
        getEmojiTextViewHelper().c(z4);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i3, int i6, int i7, int i8) throws IllegalArgumentException {
        if (g4.f802b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i3, i6, i7, i8);
            return;
        }
        z0 z0Var = this.mTextHelper;
        if (z0Var != null) {
            z0Var.i(i3, i6, i7, i8);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i3) throws IllegalArgumentException {
        if (g4.f802b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i3);
            return;
        }
        z0 z0Var = this.mTextHelper;
        if (z0Var != null) {
            z0Var.j(iArr, i3);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i3) {
        if (g4.f802b) {
            super.setAutoSizeTextTypeWithDefaults(i3);
            return;
        }
        z0 z0Var = this.mTextHelper;
        if (z0Var != null) {
            z0Var.k(i3);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        x xVar = this.mBackgroundTintHelper;
        if (xVar != null) {
            xVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        x xVar = this.mBackgroundTintHelper;
        if (xVar != null) {
            xVar.f(i3);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(u3.f.X(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z4) {
        getEmojiTextViewHelper().d(z4);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z4) {
        z0 z0Var = this.mTextHelper;
        if (z0Var != null) {
            z0Var.f1008a.setAllCaps(z4);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        x xVar = this.mBackgroundTintHelper;
        if (xVar != null) {
            xVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        x xVar = this.mBackgroundTintHelper;
        if (xVar != null) {
            xVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.l(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.m(mode);
        this.mTextHelper.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        z0 z0Var = this.mTextHelper;
        if (z0Var != null) {
            z0Var.g(context, i3);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i3, float f) {
        boolean z4 = g4.f802b;
        if (z4) {
            super.setTextSize(i3, f);
            return;
        }
        z0 z0Var = this.mTextHelper;
        if (z0Var != null) {
            i1 i1Var = z0Var.f1015i;
            if (z4 || i1Var.f()) {
                return;
            }
            i1Var.g(i3, f);
        }
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatButton(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        o3.a(context);
        n3.a(this, getContext());
        x xVar = new x(this);
        this.mBackgroundTintHelper = xVar;
        xVar.d(attributeSet, i3);
        z0 z0Var = new z0(this);
        this.mTextHelper = z0Var;
        z0Var.f(attributeSet, i3);
        z0Var.b();
        getEmojiTextViewHelper().b(attributeSet, i3);
    }
}
