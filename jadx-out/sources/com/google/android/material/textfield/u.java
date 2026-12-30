package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.u0;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;
import n0.l0;

/* JADX INFO: loaded from: classes.dex */
public final class u extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f5023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AppCompatTextView f5024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f5025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f5026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f5027e;
    public PorterDuff.Mode f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView.ScaleType f5029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View.OnLongClickListener f5030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5031j;

    public u(TextInputLayout textInputLayout, u0 u0Var) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f5023a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f5026d = checkableImageButton;
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f5024b = appCompatTextView;
        if (u3.f.G(getContext())) {
            n0.o.g((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        View.OnLongClickListener onLongClickListener = this.f5030i;
        checkableImageButton.setOnClickListener(null);
        u3.f.S(checkableImageButton, onLongClickListener);
        this.f5030i = null;
        checkableImageButton.setOnLongClickListener(null);
        u3.f.S(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) u0Var.f423c;
        if (typedArray.hasValue(67)) {
            this.f5027e = u3.f.r(getContext(), u0Var, 67);
        }
        if (typedArray.hasValue(68)) {
            this.f = d0.o(typedArray.getInt(68, -1), null);
        }
        if (typedArray.hasValue(64)) {
            a(u0Var.y(64));
            if (typedArray.hasValue(63) && checkableImageButton.getContentDescription() != (text = typedArray.getText(63))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(62, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(65, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f5028g) {
            this.f5028g = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(66)) {
            ImageView.ScaleType scaleTypeH = u3.f.h(typedArray.getInt(66, -1));
            this.f5029h = scaleTypeH;
            checkableImageButton.setScaleType(scaleTypeH);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_prefix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = a1.f9068a;
        l0.f(appCompatTextView, 1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(58, 0));
        if (typedArray.hasValue(59)) {
            appCompatTextView.setTextColor(u0Var.x(59));
        }
        CharSequence text2 = typedArray.getText(57);
        this.f5025c = TextUtils.isEmpty(text2) ? null : text2;
        appCompatTextView.setText(text2);
        d();
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    public final void a(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f5026d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f5027e;
            PorterDuff.Mode mode = this.f;
            TextInputLayout textInputLayout = this.f5023a;
            u3.f.d(textInputLayout, checkableImageButton, colorStateList, mode);
            b(true);
            u3.f.O(textInputLayout, checkableImageButton, this.f5027e);
            return;
        }
        b(false);
        View.OnLongClickListener onLongClickListener = this.f5030i;
        checkableImageButton.setOnClickListener(null);
        u3.f.S(checkableImageButton, onLongClickListener);
        this.f5030i = null;
        checkableImageButton.setOnLongClickListener(null);
        u3.f.S(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void b(boolean z4) {
        CheckableImageButton checkableImageButton = this.f5026d;
        if ((checkableImageButton.getVisibility() == 0) != z4) {
            checkableImageButton.setVisibility(z4 ? 0 : 8);
            c();
            d();
        }
    }

    public final void c() {
        int iF;
        EditText editText = this.f5023a.f4885d;
        if (editText == null) {
            return;
        }
        if (this.f5026d.getVisibility() == 0) {
            iF = 0;
        } else {
            WeakHashMap weakHashMap = a1.f9068a;
            iF = j0.f(editText);
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = a1.f9068a;
        j0.k(this.f5024b, iF, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void d() {
        int i3 = (this.f5025c == null || this.f5031j) ? 8 : 0;
        setVisibility((this.f5026d.getVisibility() == 0 || i3 == 0) ? 0 : 8);
        this.f5024b.setVisibility(i3);
        this.f5023a.p();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        super.onMeasure(i3, i6);
        c();
    }
}
