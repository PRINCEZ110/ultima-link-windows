package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.u0;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.j0;
import n0.l0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f4964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f4965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f4966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f4967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f4968e;
    public View.OnLongClickListener f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CheckableImageButton f4969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f4970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4971i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f4972j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f4973k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PorterDuff.Mode f4974l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView.ScaleType f4975n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View.OnLongClickListener f4976o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f4977p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AppCompatTextView f4978q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4979r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public EditText f4980s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AccessibilityManager f4981t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public o0.d f4982u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final k f4983v;

    public n(TextInputLayout textInputLayout, u0 u0Var) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f4971i = 0;
        this.f4972j = new LinkedHashSet();
        this.f4983v = new k(this);
        l lVar = new l(this);
        this.f4981t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f4964a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f4965b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.f4966c = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.f4969g = checkableImageButtonA2;
        this.f4970h = new m(this, u0Var);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f4978q = appCompatTextView;
        TypedArray typedArray = (TypedArray) u0Var.f423c;
        if (typedArray.hasValue(36)) {
            this.f4967d = u3.f.r(getContext(), u0Var, 36);
        }
        if (typedArray.hasValue(37)) {
            this.f4968e = d0.o(typedArray.getInt(37, -1), null);
        }
        if (typedArray.hasValue(35)) {
            h(u0Var.y(35));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = a1.f9068a;
        i0.s(checkableImageButtonA, 2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!typedArray.hasValue(51)) {
            if (typedArray.hasValue(30)) {
                this.f4973k = u3.f.r(getContext(), u0Var, 30);
            }
            if (typedArray.hasValue(31)) {
                this.f4974l = d0.o(typedArray.getInt(31, -1), null);
            }
        }
        int i3 = 1;
        if (typedArray.hasValue(28)) {
            f(typedArray.getInt(28, 0));
            if (typedArray.hasValue(25) && checkableImageButtonA2.getContentDescription() != (text = typedArray.getText(25))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(typedArray.getBoolean(24, true));
        } else if (typedArray.hasValue(51)) {
            if (typedArray.hasValue(52)) {
                this.f4973k = u3.f.r(getContext(), u0Var, 52);
            }
            if (typedArray.hasValue(53)) {
                this.f4974l = d0.o(typedArray.getInt(53, -1), null);
            }
            f(typedArray.getBoolean(51, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(49);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(27, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.m) {
            this.m = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(29)) {
            ImageView.ScaleType scaleTypeH = u3.f.h(typedArray.getInt(29, -1));
            this.f4975n = scaleTypeH;
            checkableImageButtonA2.setScaleType(scaleTypeH);
            checkableImageButtonA.setScaleType(scaleTypeH);
        }
        appCompatTextView.setVisibility(8);
        appCompatTextView.setId(R.id.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        l0.f(appCompatTextView, 1);
        appCompatTextView.setTextAppearance(typedArray.getResourceId(70, 0));
        if (typedArray.hasValue(71)) {
            appCompatTextView.setTextColor(u0Var.x(71));
        }
        CharSequence text3 = typedArray.getText(69);
        this.f4977p = TextUtils.isEmpty(text3) ? null : text3;
        appCompatTextView.setText(text3);
        m();
        frameLayout.addView(checkableImageButtonA2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.f4886d0.add(lVar);
        if (textInputLayout.f4885d != null) {
            lVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new com.google.android.material.search.b(i3, this));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i3) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i3);
        if (u3.f.G(getContext())) {
            n0.o.h((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    public final o b() {
        o eVar;
        int i3 = this.f4971i;
        m mVar = this.f4970h;
        SparseArray sparseArray = mVar.f4960a;
        o oVar = (o) sparseArray.get(i3);
        if (oVar != null) {
            return oVar;
        }
        n nVar = mVar.f4961b;
        if (i3 == -1) {
            eVar = new e(nVar, 0);
        } else if (i3 == 0) {
            eVar = new e(nVar, 1);
        } else if (i3 == 1) {
            eVar = new t(nVar, mVar.f4963d);
        } else if (i3 == 2) {
            eVar = new d(nVar);
        } else {
            if (i3 != 3) {
                throw new IllegalArgumentException(a3.n.e(i3, "Invalid end icon mode: "));
            }
            eVar = new j(nVar);
        }
        sparseArray.append(i3, eVar);
        return eVar;
    }

    public final boolean c() {
        return this.f4965b.getVisibility() == 0 && this.f4969g.getVisibility() == 0;
    }

    public final boolean d() {
        return this.f4966c.getVisibility() == 0;
    }

    public final void e(boolean z4) {
        boolean z6;
        boolean zIsActivated;
        boolean z7;
        o oVarB = b();
        boolean zJ = oVarB.j();
        CheckableImageButton checkableImageButton = this.f4969g;
        boolean z8 = true;
        if (!zJ || (z7 = checkableImageButton.f4418d) == oVarB.k()) {
            z6 = false;
        } else {
            checkableImageButton.setChecked(!z7);
            z6 = true;
        }
        if (!(oVarB instanceof j) || (zIsActivated = checkableImageButton.isActivated()) == ((j) oVarB).f4952l) {
            z8 = z6;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z4 || z8) {
            u3.f.O(this.f4964a, checkableImageButton, this.f4973k);
        }
    }

    public final void f(int i3) {
        if (this.f4971i == i3) {
            return;
        }
        o oVarB = b();
        o0.d dVar = this.f4982u;
        AccessibilityManager accessibilityManager = this.f4981t;
        if (dVar != null && accessibilityManager != null) {
            o0.c.b(accessibilityManager, dVar);
        }
        this.f4982u = null;
        oVarB.r();
        this.f4971i = i3;
        Iterator it = this.f4972j.iterator();
        if (it.hasNext()) {
            throw a3.n.d(it);
        }
        g(i3 != 0);
        o oVarB2 = b();
        int iD = this.f4970h.f4962c;
        if (iD == 0) {
            iD = oVarB2.d();
        }
        Drawable drawableT = iD != 0 ? u3.f.t(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.f4969g;
        checkableImageButton.setImageDrawable(drawableT);
        TextInputLayout textInputLayout = this.f4964a;
        if (drawableT != null) {
            u3.f.d(textInputLayout, checkableImageButton, this.f4973k, this.f4974l);
            u3.f.O(textInputLayout, checkableImageButton, this.f4973k);
        }
        int iC = oVarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(oVarB2.j());
        if (!oVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i3);
        }
        oVarB2.q();
        o0.d dVarH = oVarB2.h();
        this.f4982u = dVarH;
        if (dVarH != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = a1.f9068a;
            if (l0.b(this)) {
                o0.c.a(accessibilityManager, this.f4982u);
            }
        }
        View.OnClickListener onClickListenerF = oVarB2.f();
        View.OnLongClickListener onLongClickListener = this.f4976o;
        checkableImageButton.setOnClickListener(onClickListenerF);
        u3.f.S(checkableImageButton, onLongClickListener);
        EditText editText = this.f4980s;
        if (editText != null) {
            oVarB2.l(editText);
            i(oVarB2);
        }
        u3.f.d(textInputLayout, checkableImageButton, this.f4973k, this.f4974l);
        e(true);
    }

    public final void g(boolean z4) {
        if (c() != z4) {
            this.f4969g.setVisibility(z4 ? 0 : 8);
            j();
            l();
            this.f4964a.p();
        }
    }

    public final void h(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f4966c;
        checkableImageButton.setImageDrawable(drawable);
        k();
        u3.f.d(this.f4964a, checkableImageButton, this.f4967d, this.f4968e);
    }

    public final void i(o oVar) {
        if (this.f4980s == null) {
            return;
        }
        if (oVar.e() != null) {
            this.f4980s.setOnFocusChangeListener(oVar.e());
        }
        if (oVar.g() != null) {
            this.f4969g.setOnFocusChangeListener(oVar.g());
        }
    }

    public final void j() {
        this.f4965b.setVisibility((this.f4969g.getVisibility() != 0 || d()) ? 8 : 0);
        setVisibility((c() || d() || ((this.f4977p == null || this.f4979r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void k() {
        CheckableImageButton checkableImageButton = this.f4966c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f4964a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f4895j.f5008q && textInputLayout.m()) ? 0 : 8);
        j();
        l();
        if (this.f4971i != 0) {
            return;
        }
        textInputLayout.p();
    }

    public final void l() {
        int iE;
        TextInputLayout textInputLayout = this.f4964a;
        if (textInputLayout.f4885d == null) {
            return;
        }
        if (c() || d()) {
            iE = 0;
        } else {
            EditText editText = textInputLayout.f4885d;
            WeakHashMap weakHashMap = a1.f9068a;
            iE = j0.e(editText);
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.f4885d.getPaddingTop();
        int paddingBottom = textInputLayout.f4885d.getPaddingBottom();
        WeakHashMap weakHashMap2 = a1.f9068a;
        j0.k(this.f4978q, dimensionPixelSize, paddingTop, iE, paddingBottom);
    }

    public final void m() {
        AppCompatTextView appCompatTextView = this.f4978q;
        int visibility = appCompatTextView.getVisibility();
        int i3 = (this.f4977p == null || this.f4979r) ? 8 : 0;
        if (visibility != i3) {
            b().o(i3 == 0);
        }
        j();
        appCompatTextView.setVisibility(i3);
        this.f4964a.p();
    }
}
