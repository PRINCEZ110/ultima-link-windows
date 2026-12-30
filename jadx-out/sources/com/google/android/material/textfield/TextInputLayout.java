package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.q0;
import androidx.appcompat.app.u0;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.a0;
import androidx.appcompat.widget.o1;
import androidx.appcompat.widget.t2;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.d0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.j0;
import n0.l0;
import n0.r0;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final int[][] f4878z0 = {new int[]{R.attr.state_pressed}, new int[0]};
    public boolean A;
    public CharSequence B;
    public boolean C;
    public y4.j D;
    public y4.j E;
    public StateListDrawable F;
    public boolean G;
    public y4.j H;
    public y4.j I;
    public y4.p J;
    public boolean K;
    public final int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public final Rect T;
    public final Rect U;
    public final RectF V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f4879a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Typeface f4880a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f4881b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ColorDrawable f4882b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f4883c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f4884c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EditText f4885d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final LinkedHashSet f4886d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f4887e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ColorDrawable f4888e0;
    public int f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f4889f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4890g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Drawable f4891g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4892h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ColorStateList f4893h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4894i;
    public ColorStateList i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f4895j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f4896j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4897k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f4898k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4899l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f4900l0;
    public boolean m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public ColorStateList f4901m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public x f4902n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f4903n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AppCompatTextView f4904o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f4905o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4906p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f4907p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4908q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f4909q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f4910r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f4911r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4912s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f4913s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public AppCompatTextView f4914t;
    public final com.google.android.material.internal.c t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f4915u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f4916u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4917v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f4918v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public m1.g f4919w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ValueAnimator f4920w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public m1.g f4921x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f4922x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f4923y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f4924y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f4925z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new y();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f4926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4927d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4926c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f4927d = parcel.readInt() == 1;
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f4926c) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            TextUtils.writeToParcel(this.f4926c, parcel, i3);
            parcel.writeInt(this.f4927d ? 1 : 0);
        }
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f4885d;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.D;
        }
        int iP = u3.f.p(this.f4885d, com.yscoco.kanha.R.attr.colorControlHighlight);
        int i3 = this.M;
        int[][] iArr = f4878z0;
        if (i3 != 2) {
            if (i3 != 1) {
                return null;
            }
            y4.j jVar = this.D;
            int i6 = this.S;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{u3.f.H(iP, 0.1f, i6), i6}), jVar, jVar);
        }
        Context context = getContext();
        y4.j jVar2 = this.D;
        TypedValue typedValueE = o3.e.E(context, com.yscoco.kanha.R.attr.colorSurface, "TextInputLayout");
        int i7 = typedValueE.resourceId;
        int iA = i7 != 0 ? c0.d.a(context, i7) : typedValueE.data;
        y4.j jVar3 = new y4.j(jVar2.f10934a.f10917a);
        int iH = u3.f.H(iP, 0.1f, iA);
        jVar3.m(new ColorStateList(iArr, new int[]{iH, 0}));
        jVar3.setTint(iA);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iH, iA});
        y4.j jVar4 = new y4.j(jVar2.f10934a.f10917a);
        jVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, jVar3, jVar4), jVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.F == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.F = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.F.addState(new int[0], f(false));
        }
        return this.F;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.E == null) {
            this.E = f(true);
        }
        return this.E;
    }

    public static void k(ViewGroup viewGroup, boolean z4) {
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            childAt.setEnabled(z4);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z4);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f4885d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f4885d = editText;
        int i3 = this.f;
        if (i3 != -1) {
            setMinEms(i3);
        } else {
            setMinWidth(this.f4892h);
        }
        int i6 = this.f4890g;
        if (i6 != -1) {
            setMaxEms(i6);
        } else {
            setMaxWidth(this.f4894i);
        }
        this.G = false;
        i();
        setTextInputAccessibilityDelegate(new w(this));
        Typeface typeface = this.f4885d.getTypeface();
        com.google.android.material.internal.c cVar = this.t0;
        boolean zM = cVar.m(typeface);
        boolean zO = cVar.o(typeface);
        if (zM || zO) {
            cVar.i(false);
        }
        float textSize = this.f4885d.getTextSize();
        if (cVar.f4475l != textSize) {
            cVar.f4475l = textSize;
            cVar.i(false);
        }
        float letterSpacing = this.f4885d.getLetterSpacing();
        if (cVar.f4467g0 != letterSpacing) {
            cVar.f4467g0 = letterSpacing;
            cVar.i(false);
        }
        int gravity = this.f4885d.getGravity();
        cVar.l((gravity & (-113)) | 48);
        if (cVar.f4471j != gravity) {
            cVar.f4471j = gravity;
            cVar.i(false);
        }
        this.f4885d.addTextChangedListener(new t2(this, 2));
        if (this.f4893h0 == null) {
            this.f4893h0 = this.f4885d.getHintTextColors();
        }
        if (this.A) {
            if (TextUtils.isEmpty(this.B)) {
                CharSequence hint = this.f4885d.getHint();
                this.f4887e = hint;
                setHint(hint);
                this.f4885d.setHint((CharSequence) null);
            }
            this.C = true;
        }
        if (this.f4904o != null) {
            n(this.f4885d.getText());
        }
        q();
        this.f4895j.b();
        this.f4881b.bringToFront();
        n nVar = this.f4883c;
        nVar.bringToFront();
        Iterator it = this.f4886d0.iterator();
        while (it.hasNext()) {
            ((l) it.next()).a(this);
        }
        nVar.l();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        t(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.B)) {
            return;
        }
        this.B = charSequence;
        com.google.android.material.internal.c cVar = this.t0;
        if (charSequence == null || !TextUtils.equals(cVar.G, charSequence)) {
            cVar.G = charSequence;
            cVar.H = null;
            Bitmap bitmap = cVar.K;
            if (bitmap != null) {
                bitmap.recycle();
                cVar.K = null;
            }
            cVar.i(false);
        }
        if (this.f4913s0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z4) {
        if (this.f4912s == z4) {
            return;
        }
        if (z4) {
            AppCompatTextView appCompatTextView = this.f4914t;
            if (appCompatTextView != null) {
                this.f4879a.addView(appCompatTextView);
                this.f4914t.setVisibility(0);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.f4914t;
            if (appCompatTextView2 != null) {
                appCompatTextView2.setVisibility(8);
            }
            this.f4914t = null;
        }
        this.f4912s = z4;
    }

    public final void a(float f) {
        com.google.android.material.internal.c cVar = this.t0;
        if (cVar.f4457b == f) {
            return;
        }
        if (this.f4920w0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f4920w0 = valueAnimator;
            valueAnimator.setInterpolator(no.nordicsemi.android.support.v18.scanner.b.g0(getContext(), com.yscoco.kanha.R.attr.motionEasingEmphasizedInterpolator, a4.a.f173b));
            this.f4920w0.setDuration(no.nordicsemi.android.support.v18.scanner.b.f0(getContext(), com.yscoco.kanha.R.attr.motionDurationMedium4, 167));
            this.f4920w0.addUpdateListener(new b4.e(5, this));
        }
        this.f4920w0.setFloatValues(cVar.f4457b, f);
        this.f4920w0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i3, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f4879a;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        s();
        setEditText((EditText) view);
    }

    public final void b() {
        int i3;
        int i6;
        y4.j jVar = this.D;
        if (jVar == null) {
            return;
        }
        y4.p pVar = jVar.f10934a.f10917a;
        y4.p pVar2 = this.J;
        if (pVar != pVar2) {
            jVar.setShapeAppearanceModel(pVar2);
        }
        if (this.M == 2 && (i3 = this.O) > -1 && (i6 = this.R) != 0) {
            y4.j jVar2 = this.D;
            jVar2.s(i3);
            jVar2.r(ColorStateList.valueOf(i6));
        }
        int iC = this.S;
        if (this.M == 1) {
            iC = e0.a.c(this.S, u3.f.o(getContext(), com.yscoco.kanha.R.attr.colorSurface, 0));
        }
        this.S = iC;
        this.D.m(ColorStateList.valueOf(iC));
        y4.j jVar3 = this.H;
        if (jVar3 != null && this.I != null) {
            if (this.O > -1 && this.R != 0) {
                jVar3.m(this.f4885d.isFocused() ? ColorStateList.valueOf(this.f4896j0) : ColorStateList.valueOf(this.R));
                this.I.m(ColorStateList.valueOf(this.R));
            }
            invalidate();
        }
        r();
    }

    public final int c() {
        float fE;
        if (!this.A) {
            return 0;
        }
        int i3 = this.M;
        com.google.android.material.internal.c cVar = this.t0;
        if (i3 == 0) {
            fE = cVar.e();
        } else {
            if (i3 != 2) {
                return 0;
            }
            fE = cVar.e() / 2.0f;
        }
        return (int) fE;
    }

    public final m1.g d() {
        m1.g gVar = new m1.g();
        gVar.f9000c = no.nordicsemi.android.support.v18.scanner.b.f0(getContext(), com.yscoco.kanha.R.attr.motionDurationShort2, 87);
        gVar.f9001d = no.nordicsemi.android.support.v18.scanner.b.g0(getContext(), com.yscoco.kanha.R.attr.motionEasingLinearInterpolator, a4.a.f172a);
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i3) {
        EditText editText = this.f4885d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i3);
            return;
        }
        if (this.f4887e != null) {
            boolean z4 = this.C;
            this.C = false;
            CharSequence hint = editText.getHint();
            this.f4885d.setHint(this.f4887e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i3);
                return;
            } finally {
                this.f4885d.setHint(hint);
                this.C = z4;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i3);
        onProvideAutofillVirtualStructure(viewStructure, i3);
        FrameLayout frameLayout = this.f4879a;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i6 = 0; i6 < frameLayout.getChildCount(); i6++) {
            View childAt = frameLayout.getChildAt(i6);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i6);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i3);
            if (childAt == this.f4885d) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f4924y0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f4924y0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        y4.j jVar;
        super.draw(canvas);
        boolean z4 = this.A;
        com.google.android.material.internal.c cVar = this.t0;
        if (z4) {
            cVar.d(canvas);
        }
        if (this.I == null || (jVar = this.H) == null) {
            return;
        }
        jVar.draw(canvas);
        if (this.f4885d.isFocused()) {
            Rect bounds = this.I.getBounds();
            Rect bounds2 = this.H.getBounds();
            float f = cVar.f4457b;
            int iCenterX = bounds2.centerX();
            bounds.left = a4.a.c(iCenterX, f, bounds2.left);
            bounds.right = a4.a.c(iCenterX, f, bounds2.right);
            this.I.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z4;
        ColorStateList colorStateList;
        if (this.f4922x0) {
            return;
        }
        this.f4922x0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.c cVar = this.t0;
        if (cVar != null) {
            cVar.R = drawableState;
            ColorStateList colorStateList2 = cVar.f4480o;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = cVar.f4478n) == null || !colorStateList.isStateful())) {
                z4 = false;
            } else {
                cVar.i(false);
                z4 = true;
            }
        } else {
            z4 = false;
        }
        if (this.f4885d != null) {
            WeakHashMap weakHashMap = a1.f9068a;
            t(l0.c(this) && isEnabled(), false);
        }
        q();
        w();
        if (z4) {
            invalidate();
        }
        this.f4922x0 = false;
    }

    public final boolean e() {
        return this.A && !TextUtils.isEmpty(this.B) && (this.D instanceof h);
    }

    public final y4.j f(boolean z4) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.yscoco.kanha.R.dimen.mtrl_shape_corner_size_small_component);
        float f = z4 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f4885d;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.yscoco.kanha.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.yscoco.kanha.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        y4.m mVar = new y4.m();
        y4.m mVar2 = new y4.m();
        y4.m mVar3 = new y4.m();
        y4.m mVar4 = new y4.m();
        int i3 = 0;
        y4.f fVar = new y4.f(i3);
        y4.f fVar2 = new y4.f(i3);
        y4.f fVar3 = new y4.f(i3);
        y4.f fVar4 = new y4.f(i3);
        y4.a aVar = new y4.a(f);
        y4.a aVar2 = new y4.a(f);
        y4.a aVar3 = new y4.a(dimensionPixelOffset);
        y4.a aVar4 = new y4.a(dimensionPixelOffset);
        y4.p pVar = new y4.p();
        pVar.f10968a = mVar;
        pVar.f10969b = mVar2;
        pVar.f10970c = mVar3;
        pVar.f10971d = mVar4;
        pVar.f10972e = aVar;
        pVar.f = aVar2;
        pVar.f10973g = aVar4;
        pVar.f10974h = aVar3;
        pVar.f10975i = fVar;
        pVar.f10976j = fVar2;
        pVar.f10977k = fVar3;
        pVar.f10978l = fVar4;
        Context context = getContext();
        Paint paint = y4.j.f10933w;
        TypedValue typedValueE = o3.e.E(context, com.yscoco.kanha.R.attr.colorSurface, y4.j.class.getSimpleName());
        int i6 = typedValueE.resourceId;
        int iA = i6 != 0 ? c0.d.a(context, i6) : typedValueE.data;
        y4.j jVar = new y4.j();
        jVar.k(context);
        jVar.m(ColorStateList.valueOf(iA));
        jVar.l(popupElevation);
        jVar.setShapeAppearanceModel(pVar);
        y4.i iVar = jVar.f10934a;
        if (iVar.f10922g == null) {
            iVar.f10922g = new Rect();
        }
        jVar.f10934a.f10922g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        jVar.invalidateSelf();
        return jVar;
    }

    public final int g(int i3, boolean z4) {
        int compoundPaddingLeft = this.f4885d.getCompoundPaddingLeft() + i3;
        if (getPrefixText() == null || z4) {
            return compoundPaddingLeft;
        }
        return getPrefixTextView().getPaddingLeft() + (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth());
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f4885d;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public y4.j getBoxBackground() {
        int i3 = this.M;
        if (i3 == 1 || i3 == 2) {
            return this.D;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.S;
    }

    public int getBoxBackgroundMode() {
        return this.M;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.N;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zL = d0.l(this);
        RectF rectF = this.V;
        return zL ? this.J.f10974h.a(rectF) : this.J.f10973g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zL = d0.l(this);
        RectF rectF = this.V;
        return zL ? this.J.f10973g.a(rectF) : this.J.f10974h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zL = d0.l(this);
        RectF rectF = this.V;
        return zL ? this.J.f10972e.a(rectF) : this.J.f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zL = d0.l(this);
        RectF rectF = this.V;
        return zL ? this.J.f.a(rectF) : this.J.f10972e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.f4900l0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f4901m0;
    }

    public int getBoxStrokeWidth() {
        return this.P;
    }

    public int getBoxStrokeWidthFocused() {
        return this.Q;
    }

    public int getCounterMaxLength() {
        return this.f4899l;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.f4897k && this.m && (appCompatTextView = this.f4904o) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f4925z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f4923y;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f4893h0;
    }

    public EditText getEditText() {
        return this.f4885d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f4883c.f4969g.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f4883c.f4969g.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.f4883c.m;
    }

    public int getEndIconMode() {
        return this.f4883c.f4971i;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f4883c.f4975n;
    }

    public CheckableImageButton getEndIconView() {
        return this.f4883c.f4969g;
    }

    public CharSequence getError() {
        r rVar = this.f4895j;
        if (rVar.f5008q) {
            return rVar.f5007p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f4895j.f5011t;
    }

    public CharSequence getErrorContentDescription() {
        return this.f4895j.f5010s;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.f4895j.f5009r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.f4883c.f4966c.getDrawable();
    }

    public CharSequence getHelperText() {
        r rVar = this.f4895j;
        if (rVar.f5015x) {
            return rVar.f5014w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.f4895j.f5016y;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.A) {
            return this.B;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.t0.e();
    }

    public final int getHintCurrentCollapsedTextColor() {
        com.google.android.material.internal.c cVar = this.t0;
        return cVar.f(cVar.f4480o);
    }

    public ColorStateList getHintTextColor() {
        return this.i0;
    }

    public x getLengthCounter() {
        return this.f4902n;
    }

    public int getMaxEms() {
        return this.f4890g;
    }

    public int getMaxWidth() {
        return this.f4894i;
    }

    public int getMinEms() {
        return this.f;
    }

    public int getMinWidth() {
        return this.f4892h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f4883c.f4969g.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f4883c.f4969g.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f4912s) {
            return this.f4910r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f4917v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f4915u;
    }

    public CharSequence getPrefixText() {
        return this.f4881b.f5025c;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f4881b.f5024b.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f4881b.f5024b;
    }

    public y4.p getShapeAppearanceModel() {
        return this.J;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f4881b.f5026d.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.f4881b.f5026d.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.f4881b.f5028g;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f4881b.f5029h;
    }

    public CharSequence getSuffixText() {
        return this.f4883c.f4977p;
    }

    public ColorStateList getSuffixTextColor() {
        return this.f4883c.f4978q.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.f4883c.f4978q;
    }

    public Typeface getTypeface() {
        return this.f4880a0;
    }

    public final int h(int i3, boolean z4) {
        int compoundPaddingRight = i3 - this.f4885d.getCompoundPaddingRight();
        return (getPrefixText() == null || !z4) ? compoundPaddingRight : (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight()) + compoundPaddingRight;
    }

    public final void i() {
        int i3 = this.M;
        if (i3 == 0) {
            this.D = null;
            this.H = null;
            this.I = null;
        } else if (i3 == 1) {
            this.D = new y4.j(this.J);
            this.H = new y4.j();
            this.I = new y4.j();
        } else {
            if (i3 != 2) {
                throw new IllegalArgumentException(a3.n.l(new StringBuilder(), this.M, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.A || (this.D instanceof h)) {
                this.D = new y4.j(this.J);
            } else {
                y4.p pVar = this.J;
                int i6 = h.f4943y;
                if (pVar == null) {
                    pVar = new y4.p();
                }
                f fVar = new f(pVar, new RectF());
                g gVar = new g(fVar);
                gVar.f4944x = fVar;
                this.D = gVar;
            }
            this.H = null;
            this.I = null;
        }
        r();
        w();
        if (this.M == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.N = getResources().getDimensionPixelSize(com.yscoco.kanha.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (u3.f.G(getContext())) {
                this.N = getResources().getDimensionPixelSize(com.yscoco.kanha.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f4885d != null && this.M == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f4885d;
                WeakHashMap weakHashMap = a1.f9068a;
                j0.k(editText, j0.f(editText), getResources().getDimensionPixelSize(com.yscoco.kanha.R.dimen.material_filled_edittext_font_2_0_padding_top), j0.e(this.f4885d), getResources().getDimensionPixelSize(com.yscoco.kanha.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (u3.f.G(getContext())) {
                EditText editText2 = this.f4885d;
                WeakHashMap weakHashMap2 = a1.f9068a;
                j0.k(editText2, j0.f(editText2), getResources().getDimensionPixelSize(com.yscoco.kanha.R.dimen.material_filled_edittext_font_1_3_padding_top), j0.e(this.f4885d), getResources().getDimensionPixelSize(com.yscoco.kanha.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.M != 0) {
            s();
        }
        EditText editText3 = this.f4885d;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i7 = this.M;
                if (i7 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i7 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    public final void j() {
        float f;
        float f3;
        float f7;
        RectF rectF;
        float f8;
        int i3;
        float f9;
        int i6;
        if (e()) {
            int width = this.f4885d.getWidth();
            int gravity = this.f4885d.getGravity();
            com.google.android.material.internal.c cVar = this.t0;
            boolean zB = cVar.b(cVar.G);
            cVar.I = zB;
            Rect rect = cVar.f4468h;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zB) {
                        i6 = rect.left;
                        f7 = i6;
                    } else {
                        f = rect.right;
                        f3 = cVar.f4472j0;
                    }
                } else if (zB) {
                    f = rect.right;
                    f3 = cVar.f4472j0;
                } else {
                    i6 = rect.left;
                    f7 = i6;
                }
                float fMax = Math.max(f7, rect.left);
                rectF = this.V;
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f8 = (width / 2.0f) + (cVar.f4472j0 / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (cVar.I) {
                        f9 = cVar.f4472j0;
                        f8 = f9 + fMax;
                    } else {
                        i3 = rect.right;
                        f8 = i3;
                    }
                } else if (cVar.I) {
                    i3 = rect.right;
                    f8 = i3;
                } else {
                    f9 = cVar.f4472j0;
                    f8 = f9 + fMax;
                }
                rectF.right = Math.min(f8, rect.right);
                rectF.bottom = cVar.e() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f10 = rectF.left;
                float f11 = this.L;
                rectF.left = f10 - f11;
                rectF.right += f11;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.O);
                h hVar = (h) this.D;
                hVar.getClass();
                hVar.w(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f = width / 2.0f;
            f3 = cVar.f4472j0 / 2.0f;
            f7 = f - f3;
            float fMax2 = Math.max(f7, rect.left);
            rectF = this.V;
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f8 = (width / 2.0f) + (cVar.f4472j0 / 2.0f);
            } else {
                f8 = (width / 2.0f) + (cVar.f4472j0 / 2.0f);
            }
            rectF.right = Math.min(f8, rect.right);
            rectF.bottom = cVar.e() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    public final void l(AppCompatTextView appCompatTextView, int i3) {
        try {
            appCompatTextView.setTextAppearance(i3);
            if (appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        appCompatTextView.setTextAppearance(com.yscoco.kanha.R.style.TextAppearance_AppCompat_Caption);
        appCompatTextView.setTextColor(c0.d.a(getContext(), com.yscoco.kanha.R.color.design_error));
    }

    public final boolean m() {
        r rVar = this.f4895j;
        return (rVar.f5006o != 1 || rVar.f5009r == null || TextUtils.isEmpty(rVar.f5007p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((androidx.appcompat.app.x) this.f4902n).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z4 = this.m;
        int i3 = this.f4899l;
        if (i3 == -1) {
            this.f4904o.setText(String.valueOf(length));
            this.f4904o.setContentDescription(null);
            this.m = false;
        } else {
            this.m = length > i3;
            Context context = getContext();
            this.f4904o.setContentDescription(context.getString(this.m ? com.yscoco.kanha.R.string.character_counter_overflowed_content_description : com.yscoco.kanha.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f4899l)));
            if (z4 != this.m) {
                o();
            }
            String str = l0.b.f8914b;
            Locale locale = Locale.getDefault();
            int i6 = l0.i.f8928a;
            l0.b bVar = l0.h.a(locale) == 1 ? l0.b.f8917e : l0.b.f8916d;
            AppCompatTextView appCompatTextView = this.f4904o;
            String string = getContext().getString(com.yscoco.kanha.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f4899l));
            bVar.getClass();
            q0 q0Var = l0.g.f8924a;
            appCompatTextView.setText(string != null ? bVar.c(string).toString() : null);
        }
        if (this.f4885d == null || z4 == this.m) {
            return;
        }
        t(false, false);
        w();
        q();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.f4904o;
        if (appCompatTextView != null) {
            l(appCompatTextView, this.m ? this.f4906p : this.f4908q);
            if (!this.m && (colorStateList2 = this.f4923y) != null) {
                this.f4904o.setTextColor(colorStateList2);
            }
            if (!this.m || (colorStateList = this.f4925z) == null) {
                return;
            }
            this.f4904o.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.t0.h(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        EditText editText = this.f4885d;
        if (editText != null) {
            Rect rect = this.T;
            com.google.android.material.internal.d.a(this, editText, rect);
            y4.j jVar = this.H;
            if (jVar != null) {
                int i9 = rect.bottom;
                jVar.setBounds(rect.left, i9 - this.P, rect.right, i9);
            }
            y4.j jVar2 = this.I;
            if (jVar2 != null) {
                int i10 = rect.bottom;
                jVar2.setBounds(rect.left, i10 - this.Q, rect.right, i10);
            }
            if (this.A) {
                float textSize = this.f4885d.getTextSize();
                com.google.android.material.internal.c cVar = this.t0;
                if (cVar.f4475l != textSize) {
                    cVar.f4475l = textSize;
                    cVar.i(false);
                }
                int gravity = this.f4885d.getGravity();
                cVar.l((gravity & (-113)) | 48);
                if (cVar.f4471j != gravity) {
                    cVar.f4471j = gravity;
                    cVar.i(false);
                }
                if (this.f4885d == null) {
                    throw new IllegalStateException();
                }
                boolean zL = d0.l(this);
                int i11 = rect.bottom;
                Rect rect2 = this.U;
                rect2.bottom = i11;
                int i12 = this.M;
                if (i12 == 1) {
                    rect2.left = g(rect.left, zL);
                    rect2.top = rect.top + this.N;
                    rect2.right = h(rect.right, zL);
                } else if (i12 != 2) {
                    rect2.left = g(rect.left, zL);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, zL);
                } else {
                    rect2.left = this.f4885d.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.f4885d.getPaddingRight();
                }
                int i13 = rect2.left;
                int i14 = rect2.top;
                int i15 = rect2.right;
                int i16 = rect2.bottom;
                Rect rect3 = cVar.f4468h;
                if (rect3.left != i13 || rect3.top != i14 || rect3.right != i15 || rect3.bottom != i16) {
                    rect3.set(i13, i14, i15, i16);
                    cVar.S = true;
                }
                if (this.f4885d == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = cVar.U;
                textPaint.setTextSize(cVar.f4475l);
                textPaint.setTypeface(cVar.f4494z);
                textPaint.setLetterSpacing(cVar.f4467g0);
                float f = -textPaint.ascent();
                rect2.left = this.f4885d.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.M != 1 || this.f4885d.getMinLines() > 1) ? rect.top + this.f4885d.getCompoundPaddingTop() : (int) (rect.centerY() - (f / 2.0f));
                rect2.right = rect.right - this.f4885d.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.M != 1 || this.f4885d.getMinLines() > 1) ? rect.bottom - this.f4885d.getCompoundPaddingBottom() : (int) (rect2.top + f);
                rect2.bottom = compoundPaddingBottom;
                int i17 = rect2.left;
                int i18 = rect2.top;
                int i19 = rect2.right;
                Rect rect4 = cVar.f4466g;
                if (rect4.left != i17 || rect4.top != i18 || rect4.right != i19 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i17, i18, i19, compoundPaddingBottom);
                    cVar.S = true;
                }
                cVar.i(false);
                if (!e() || this.f4913s0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        EditText editText;
        int iMax;
        super.onMeasure(i3, i6);
        EditText editText2 = this.f4885d;
        n nVar = this.f4883c;
        boolean z4 = false;
        if (editText2 != null && this.f4885d.getMeasuredHeight() < (iMax = Math.max(nVar.getMeasuredHeight(), this.f4881b.getMeasuredHeight()))) {
            this.f4885d.setMinimumHeight(iMax);
            z4 = true;
        }
        boolean zP = p();
        if (z4 || zP) {
            this.f4885d.post(new v(this, 1));
        }
        if (this.f4914t != null && (editText = this.f4885d) != null) {
            this.f4914t.setGravity(editText.getGravity());
            this.f4914t.setPadding(this.f4885d.getCompoundPaddingLeft(), this.f4885d.getCompoundPaddingTop(), this.f4885d.getCompoundPaddingRight(), this.f4885d.getCompoundPaddingBottom());
        }
        nVar.l();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f1527a);
        setError(savedState.f4926c);
        if (savedState.f4927d) {
            post(new v(this, 0));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        boolean z4 = i3 == 1;
        if (z4 != this.K) {
            y4.d dVar = this.J.f10972e;
            RectF rectF = this.V;
            float fA = dVar.a(rectF);
            float fA2 = this.J.f.a(rectF);
            float fA3 = this.J.f10974h.a(rectF);
            float fA4 = this.J.f10973g.a(rectF);
            y4.p pVar = this.J;
            m2.a aVar = pVar.f10968a;
            m2.a aVar2 = pVar.f10969b;
            m2.a aVar3 = pVar.f10971d;
            m2.a aVar4 = pVar.f10970c;
            y4.f fVar = new y4.f(0);
            y4.f fVar2 = new y4.f(0);
            y4.f fVar3 = new y4.f(0);
            y4.f fVar4 = new y4.f(0);
            y4.a aVar5 = new y4.a(fA2);
            y4.a aVar6 = new y4.a(fA);
            y4.a aVar7 = new y4.a(fA4);
            y4.a aVar8 = new y4.a(fA3);
            y4.p pVar2 = new y4.p();
            pVar2.f10968a = aVar2;
            pVar2.f10969b = aVar;
            pVar2.f10970c = aVar3;
            pVar2.f10971d = aVar4;
            pVar2.f10972e = aVar5;
            pVar2.f = aVar6;
            pVar2.f10973g = aVar8;
            pVar2.f10974h = aVar7;
            pVar2.f10975i = fVar;
            pVar2.f10976j = fVar2;
            pVar2.f10977k = fVar3;
            pVar2.f10978l = fVar4;
            this.K = z4;
            setShapeAppearanceModel(pVar2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (m()) {
            savedState.f4926c = getError();
        }
        n nVar = this.f4883c;
        savedState.f4927d = nVar.f4971i != 0 && nVar.f4969g.f4418d;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean p() {
        boolean z4;
        if (this.f4885d == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z6 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            u uVar = this.f4881b;
            if (uVar.getMeasuredWidth() > 0) {
                int measuredWidth = uVar.getMeasuredWidth() - this.f4885d.getPaddingLeft();
                if (this.f4882b0 == null || this.f4884c0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.f4882b0 = colorDrawable;
                    this.f4884c0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] drawableArrA = androidx.core.widget.q.a(this.f4885d);
                Drawable drawable = drawableArrA[0];
                ColorDrawable colorDrawable2 = this.f4882b0;
                if (drawable != colorDrawable2) {
                    androidx.core.widget.q.e(this.f4885d, colorDrawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else if (this.f4882b0 != null) {
                Drawable[] drawableArrA2 = androidx.core.widget.q.a(this.f4885d);
                androidx.core.widget.q.e(this.f4885d, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
                this.f4882b0 = null;
                z4 = true;
            } else {
                z4 = false;
            }
        } else if (this.f4882b0 != null) {
            Drawable[] drawableArrA3 = androidx.core.widget.q.a(this.f4885d);
            androidx.core.widget.q.e(this.f4885d, null, drawableArrA3[1], drawableArrA3[2], drawableArrA3[3]);
            this.f4882b0 = null;
            z4 = true;
        } else {
            z4 = false;
        }
        n nVar = this.f4883c;
        if ((nVar.d() || ((nVar.f4971i != 0 && nVar.c()) || nVar.f4977p != null)) && nVar.getMeasuredWidth() > 0) {
            int measuredWidth2 = nVar.f4978q.getMeasuredWidth() - this.f4885d.getPaddingRight();
            if (nVar.d()) {
                checkableImageButton = nVar.f4966c;
            } else if (nVar.f4971i != 0 && nVar.c()) {
                checkableImageButton = nVar.f4969g;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = n0.o.c((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] drawableArrA4 = androidx.core.widget.q.a(this.f4885d);
            ColorDrawable colorDrawable3 = this.f4888e0;
            if (colorDrawable3 != null && this.f4889f0 != measuredWidth2) {
                this.f4889f0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.q.e(this.f4885d, drawableArrA4[0], drawableArrA4[1], this.f4888e0, drawableArrA4[3]);
                return true;
            }
            if (colorDrawable3 == null) {
                ColorDrawable colorDrawable4 = new ColorDrawable();
                this.f4888e0 = colorDrawable4;
                this.f4889f0 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable2 = drawableArrA4[2];
            ColorDrawable colorDrawable5 = this.f4888e0;
            if (drawable2 != colorDrawable5) {
                this.f4891g0 = drawable2;
                androidx.core.widget.q.e(this.f4885d, drawableArrA4[0], drawableArrA4[1], colorDrawable5, drawableArrA4[3]);
                return true;
            }
        } else if (this.f4888e0 != null) {
            Drawable[] drawableArrA5 = androidx.core.widget.q.a(this.f4885d);
            if (drawableArrA5[2] == this.f4888e0) {
                androidx.core.widget.q.e(this.f4885d, drawableArrA5[0], drawableArrA5[1], this.f4891g0, drawableArrA5[3]);
            } else {
                z6 = z4;
            }
            this.f4888e0 = null;
            return z6;
        }
        return z4;
    }

    public final void q() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.f4885d;
        if (editText == null || this.M != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = o1.f906a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            drawableMutate.setColorFilter(a0.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.m && (appCompatTextView = this.f4904o) != null) {
            drawableMutate.setColorFilter(a0.c(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.f4885d.refreshDrawableState();
        }
    }

    public final void r() {
        EditText editText = this.f4885d;
        if (editText == null || this.D == null) {
            return;
        }
        if ((this.G || editText.getBackground() == null) && this.M != 0) {
            EditText editText2 = this.f4885d;
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            WeakHashMap weakHashMap = a1.f9068a;
            i0.q(editText2, editTextBoxBackground);
            this.G = true;
        }
    }

    public final void s() {
        if (this.M != 1) {
            FrameLayout frameLayout = this.f4879a;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public void setBoxBackgroundColor(int i3) {
        if (this.S != i3) {
            this.S = i3;
            this.f4903n0 = i3;
            this.f4907p0 = i3;
            this.f4909q0 = i3;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i3) {
        setBoxBackgroundColor(c0.d.a(getContext(), i3));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f4903n0 = defaultColor;
        this.S = defaultColor;
        this.f4905o0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f4907p0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f4909q0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i3) {
        if (i3 == this.M) {
            return;
        }
        this.M = i3;
        if (this.f4885d != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i3) {
        this.N = i3;
    }

    public void setBoxCornerFamily(int i3) {
        y4.n nVarG = this.J.g();
        y4.d dVar = this.J.f10972e;
        nVarG.f10957a = no.nordicsemi.android.support.v18.scanner.b.q(i3);
        nVarG.f10961e = dVar;
        y4.d dVar2 = this.J.f;
        nVarG.f10958b = no.nordicsemi.android.support.v18.scanner.b.q(i3);
        nVarG.f = dVar2;
        y4.d dVar3 = this.J.f10974h;
        nVarG.f10960d = no.nordicsemi.android.support.v18.scanner.b.q(i3);
        nVarG.f10963h = dVar3;
        y4.d dVar4 = this.J.f10973g;
        nVarG.f10959c = no.nordicsemi.android.support.v18.scanner.b.q(i3);
        nVarG.f10962g = dVar4;
        this.J = nVarG.a();
        b();
    }

    public void setBoxStrokeColor(int i3) {
        if (this.f4900l0 != i3) {
            this.f4900l0 = i3;
            w();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f4896j0 = colorStateList.getDefaultColor();
            this.f4911r0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f4898k0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f4900l0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f4900l0 != colorStateList.getDefaultColor()) {
            this.f4900l0 = colorStateList.getDefaultColor();
        }
        w();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f4901m0 != colorStateList) {
            this.f4901m0 = colorStateList;
            w();
        }
    }

    public void setBoxStrokeWidth(int i3) {
        this.P = i3;
        w();
    }

    public void setBoxStrokeWidthFocused(int i3) {
        this.Q = i3;
        w();
    }

    public void setBoxStrokeWidthFocusedResource(int i3) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i3));
    }

    public void setBoxStrokeWidthResource(int i3) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i3));
    }

    public void setCounterEnabled(boolean z4) {
        if (this.f4897k != z4) {
            r rVar = this.f4895j;
            if (z4) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f4904o = appCompatTextView;
                appCompatTextView.setId(com.yscoco.kanha.R.id.textinput_counter);
                Typeface typeface = this.f4880a0;
                if (typeface != null) {
                    this.f4904o.setTypeface(typeface);
                }
                this.f4904o.setMaxLines(1);
                rVar.a(this.f4904o, 2);
                n0.o.h((ViewGroup.MarginLayoutParams) this.f4904o.getLayoutParams(), getResources().getDimensionPixelOffset(com.yscoco.kanha.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.f4904o != null) {
                    EditText editText = this.f4885d;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                rVar.g(this.f4904o, 2);
                this.f4904o = null;
            }
            this.f4897k = z4;
        }
    }

    public void setCounterMaxLength(int i3) {
        if (this.f4899l != i3) {
            if (i3 > 0) {
                this.f4899l = i3;
            } else {
                this.f4899l = -1;
            }
            if (!this.f4897k || this.f4904o == null) {
                return;
            }
            EditText editText = this.f4885d;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i3) {
        if (this.f4906p != i3) {
            this.f4906p = i3;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f4925z != colorStateList) {
            this.f4925z = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i3) {
        if (this.f4908q != i3) {
            this.f4908q = i3;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f4923y != colorStateList) {
            this.f4923y = colorStateList;
            o();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f4893h0 = colorStateList;
        this.i0 = colorStateList;
        if (this.f4885d != null) {
            t(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        k(this, z4);
        super.setEnabled(z4);
    }

    public void setEndIconActivated(boolean z4) {
        this.f4883c.f4969g.setActivated(z4);
    }

    public void setEndIconCheckable(boolean z4) {
        this.f4883c.f4969g.setCheckable(z4);
    }

    public void setEndIconContentDescription(int i3) {
        n nVar = this.f4883c;
        CharSequence text = i3 != 0 ? nVar.getResources().getText(i3) : null;
        CheckableImageButton checkableImageButton = nVar.f4969g;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i3) {
        n nVar = this.f4883c;
        Drawable drawableT = i3 != 0 ? u3.f.t(nVar.getContext(), i3) : null;
        TextInputLayout textInputLayout = nVar.f4964a;
        CheckableImageButton checkableImageButton = nVar.f4969g;
        checkableImageButton.setImageDrawable(drawableT);
        if (drawableT != null) {
            u3.f.d(textInputLayout, checkableImageButton, nVar.f4973k, nVar.f4974l);
            u3.f.O(textInputLayout, checkableImageButton, nVar.f4973k);
        }
    }

    public void setEndIconMinSize(int i3) {
        n nVar = this.f4883c;
        if (i3 < 0) {
            nVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i3 != nVar.m) {
            nVar.m = i3;
            CheckableImageButton checkableImageButton = nVar.f4969g;
            checkableImageButton.setMinimumWidth(i3);
            checkableImageButton.setMinimumHeight(i3);
            CheckableImageButton checkableImageButton2 = nVar.f4966c;
            checkableImageButton2.setMinimumWidth(i3);
            checkableImageButton2.setMinimumHeight(i3);
        }
    }

    public void setEndIconMode(int i3) {
        this.f4883c.f(i3);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        n nVar = this.f4883c;
        CheckableImageButton checkableImageButton = nVar.f4969g;
        View.OnLongClickListener onLongClickListener = nVar.f4976o;
        checkableImageButton.setOnClickListener(onClickListener);
        u3.f.S(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        n nVar = this.f4883c;
        nVar.f4976o = onLongClickListener;
        CheckableImageButton checkableImageButton = nVar.f4969g;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        u3.f.S(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        n nVar = this.f4883c;
        nVar.f4975n = scaleType;
        nVar.f4969g.setScaleType(scaleType);
        nVar.f4966c.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        n nVar = this.f4883c;
        if (nVar.f4973k != colorStateList) {
            nVar.f4973k = colorStateList;
            u3.f.d(nVar.f4964a, nVar.f4969g, colorStateList, nVar.f4974l);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        n nVar = this.f4883c;
        if (nVar.f4974l != mode) {
            nVar.f4974l = mode;
            u3.f.d(nVar.f4964a, nVar.f4969g, nVar.f4973k, mode);
        }
    }

    public void setEndIconVisible(boolean z4) {
        this.f4883c.g(z4);
    }

    public void setError(CharSequence charSequence) {
        r rVar = this.f4895j;
        if (!rVar.f5008q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            rVar.f();
            return;
        }
        rVar.c();
        rVar.f5007p = charSequence;
        rVar.f5009r.setText(charSequence);
        int i3 = rVar.f5005n;
        if (i3 != 1) {
            rVar.f5006o = 1;
        }
        rVar.i(i3, rVar.f5006o, rVar.h(rVar.f5009r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i3) {
        r rVar = this.f4895j;
        rVar.f5011t = i3;
        AppCompatTextView appCompatTextView = rVar.f5009r;
        if (appCompatTextView != null) {
            WeakHashMap weakHashMap = a1.f9068a;
            l0.f(appCompatTextView, i3);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        r rVar = this.f4895j;
        rVar.f5010s = charSequence;
        AppCompatTextView appCompatTextView = rVar.f5009r;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z4) {
        r rVar = this.f4895j;
        TextInputLayout textInputLayout = rVar.f5000h;
        if (rVar.f5008q == z4) {
            return;
        }
        rVar.c();
        if (z4) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(rVar.f4999g);
            rVar.f5009r = appCompatTextView;
            appCompatTextView.setId(com.yscoco.kanha.R.id.textinput_error);
            rVar.f5009r.setTextAlignment(5);
            Typeface typeface = rVar.B;
            if (typeface != null) {
                rVar.f5009r.setTypeface(typeface);
            }
            int i3 = rVar.f5012u;
            rVar.f5012u = i3;
            AppCompatTextView appCompatTextView2 = rVar.f5009r;
            if (appCompatTextView2 != null) {
                rVar.f5000h.l(appCompatTextView2, i3);
            }
            ColorStateList colorStateList = rVar.f5013v;
            rVar.f5013v = colorStateList;
            AppCompatTextView appCompatTextView3 = rVar.f5009r;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = rVar.f5010s;
            rVar.f5010s = charSequence;
            AppCompatTextView appCompatTextView4 = rVar.f5009r;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            int i6 = rVar.f5011t;
            rVar.f5011t = i6;
            AppCompatTextView appCompatTextView5 = rVar.f5009r;
            if (appCompatTextView5 != null) {
                WeakHashMap weakHashMap = a1.f9068a;
                l0.f(appCompatTextView5, i6);
            }
            rVar.f5009r.setVisibility(4);
            rVar.a(rVar.f5009r, 0);
        } else {
            rVar.f();
            rVar.g(rVar.f5009r, 0);
            rVar.f5009r = null;
            textInputLayout.q();
            textInputLayout.w();
        }
        rVar.f5008q = z4;
    }

    public void setErrorIconDrawable(int i3) {
        n nVar = this.f4883c;
        nVar.h(i3 != 0 ? u3.f.t(nVar.getContext(), i3) : null);
        u3.f.O(nVar.f4964a, nVar.f4966c, nVar.f4967d);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        n nVar = this.f4883c;
        CheckableImageButton checkableImageButton = nVar.f4966c;
        View.OnLongClickListener onLongClickListener = nVar.f;
        checkableImageButton.setOnClickListener(onClickListener);
        u3.f.S(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        n nVar = this.f4883c;
        nVar.f = onLongClickListener;
        CheckableImageButton checkableImageButton = nVar.f4966c;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        u3.f.S(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        n nVar = this.f4883c;
        if (nVar.f4967d != colorStateList) {
            nVar.f4967d = colorStateList;
            u3.f.d(nVar.f4964a, nVar.f4966c, colorStateList, nVar.f4968e);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        n nVar = this.f4883c;
        if (nVar.f4968e != mode) {
            nVar.f4968e = mode;
            u3.f.d(nVar.f4964a, nVar.f4966c, nVar.f4967d, mode);
        }
    }

    public void setErrorTextAppearance(int i3) {
        r rVar = this.f4895j;
        rVar.f5012u = i3;
        AppCompatTextView appCompatTextView = rVar.f5009r;
        if (appCompatTextView != null) {
            rVar.f5000h.l(appCompatTextView, i3);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        r rVar = this.f4895j;
        rVar.f5013v = colorStateList;
        AppCompatTextView appCompatTextView = rVar.f5009r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z4) {
        if (this.f4916u0 != z4) {
            this.f4916u0 = z4;
            t(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        r rVar = this.f4895j;
        if (zIsEmpty) {
            if (rVar.f5015x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!rVar.f5015x) {
            setHelperTextEnabled(true);
        }
        rVar.c();
        rVar.f5014w = charSequence;
        rVar.f5016y.setText(charSequence);
        int i3 = rVar.f5005n;
        if (i3 != 2) {
            rVar.f5006o = 2;
        }
        rVar.i(i3, rVar.f5006o, rVar.h(rVar.f5016y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        r rVar = this.f4895j;
        rVar.A = colorStateList;
        AppCompatTextView appCompatTextView = rVar.f5016y;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z4) {
        r rVar = this.f4895j;
        TextInputLayout textInputLayout = rVar.f5000h;
        if (rVar.f5015x == z4) {
            return;
        }
        rVar.c();
        if (z4) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(rVar.f4999g);
            rVar.f5016y = appCompatTextView;
            appCompatTextView.setId(com.yscoco.kanha.R.id.textinput_helper_text);
            rVar.f5016y.setTextAlignment(5);
            Typeface typeface = rVar.B;
            if (typeface != null) {
                rVar.f5016y.setTypeface(typeface);
            }
            rVar.f5016y.setVisibility(4);
            AppCompatTextView appCompatTextView2 = rVar.f5016y;
            WeakHashMap weakHashMap = a1.f9068a;
            l0.f(appCompatTextView2, 1);
            int i3 = rVar.f5017z;
            rVar.f5017z = i3;
            AppCompatTextView appCompatTextView3 = rVar.f5016y;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextAppearance(i3);
            }
            ColorStateList colorStateList = rVar.A;
            rVar.A = colorStateList;
            AppCompatTextView appCompatTextView4 = rVar.f5016y;
            if (appCompatTextView4 != null && colorStateList != null) {
                appCompatTextView4.setTextColor(colorStateList);
            }
            rVar.a(rVar.f5016y, 1);
            rVar.f5016y.setAccessibilityDelegate(new q(rVar));
        } else {
            rVar.c();
            int i6 = rVar.f5005n;
            if (i6 == 2) {
                rVar.f5006o = 0;
            }
            rVar.i(i6, rVar.f5006o, rVar.h(rVar.f5016y, ""));
            rVar.g(rVar.f5016y, 1);
            rVar.f5016y = null;
            textInputLayout.q();
            textInputLayout.w();
        }
        rVar.f5015x = z4;
    }

    public void setHelperTextTextAppearance(int i3) {
        r rVar = this.f4895j;
        rVar.f5017z = i3;
        AppCompatTextView appCompatTextView = rVar.f5016y;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i3);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.A) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z4) {
        this.f4918v0 = z4;
    }

    public void setHintEnabled(boolean z4) {
        if (z4 != this.A) {
            this.A = z4;
            if (z4) {
                CharSequence hint = this.f4885d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.B)) {
                        setHint(hint);
                    }
                    this.f4885d.setHint((CharSequence) null);
                }
                this.C = true;
            } else {
                this.C = false;
                if (!TextUtils.isEmpty(this.B) && TextUtils.isEmpty(this.f4885d.getHint())) {
                    this.f4885d.setHint(this.B);
                }
                setHintInternal(null);
            }
            if (this.f4885d != null) {
                s();
            }
        }
    }

    public void setHintTextAppearance(int i3) {
        com.google.android.material.internal.c cVar = this.t0;
        cVar.k(i3);
        this.i0 = cVar.f4480o;
        if (this.f4885d != null) {
            t(false, false);
            s();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.i0 != colorStateList) {
            if (this.f4893h0 == null) {
                com.google.android.material.internal.c cVar = this.t0;
                if (cVar.f4480o != colorStateList) {
                    cVar.f4480o = colorStateList;
                    cVar.i(false);
                }
            }
            this.i0 = colorStateList;
            if (this.f4885d != null) {
                t(false, false);
            }
        }
    }

    public void setLengthCounter(x xVar) {
        this.f4902n = xVar;
    }

    public void setMaxEms(int i3) {
        this.f4890g = i3;
        EditText editText = this.f4885d;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMaxEms(i3);
    }

    public void setMaxWidth(int i3) {
        this.f4894i = i3;
        EditText editText = this.f4885d;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMaxWidth(i3);
    }

    public void setMaxWidthResource(int i3) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i3));
    }

    public void setMinEms(int i3) {
        this.f = i3;
        EditText editText = this.f4885d;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMinEms(i3);
    }

    public void setMinWidth(int i3) {
        this.f4892h = i3;
        EditText editText = this.f4885d;
        if (editText == null || i3 == -1) {
            return;
        }
        editText.setMinWidth(i3);
    }

    public void setMinWidthResource(int i3) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i3));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i3) {
        n nVar = this.f4883c;
        nVar.f4969g.setContentDescription(i3 != 0 ? nVar.getResources().getText(i3) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i3) {
        n nVar = this.f4883c;
        nVar.f4969g.setImageDrawable(i3 != 0 ? u3.f.t(nVar.getContext(), i3) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z4) {
        n nVar = this.f4883c;
        if (z4 && nVar.f4971i != 1) {
            nVar.f(1);
        } else if (z4) {
            nVar.getClass();
        } else {
            nVar.f(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        n nVar = this.f4883c;
        nVar.f4973k = colorStateList;
        u3.f.d(nVar.f4964a, nVar.f4969g, colorStateList, nVar.f4974l);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        n nVar = this.f4883c;
        nVar.f4974l = mode;
        u3.f.d(nVar.f4964a, nVar.f4969g, nVar.f4973k, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f4914t == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f4914t = appCompatTextView;
            appCompatTextView.setId(com.yscoco.kanha.R.id.textinput_placeholder);
            AppCompatTextView appCompatTextView2 = this.f4914t;
            WeakHashMap weakHashMap = a1.f9068a;
            i0.s(appCompatTextView2, 2);
            m1.g gVarD = d();
            this.f4919w = gVarD;
            gVarD.f8999b = 67L;
            this.f4921x = d();
            setPlaceholderTextAppearance(this.f4917v);
            setPlaceholderTextColor(this.f4915u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f4912s) {
                setPlaceholderTextEnabled(true);
            }
            this.f4910r = charSequence;
        }
        EditText editText = this.f4885d;
        u(editText == null ? null : editText.getText());
    }

    public void setPlaceholderTextAppearance(int i3) {
        this.f4917v = i3;
        AppCompatTextView appCompatTextView = this.f4914t;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i3);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f4915u != colorStateList) {
            this.f4915u = colorStateList;
            AppCompatTextView appCompatTextView = this.f4914t;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        u uVar = this.f4881b;
        uVar.getClass();
        uVar.f5025c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        uVar.f5024b.setText(charSequence);
        uVar.d();
    }

    public void setPrefixTextAppearance(int i3) {
        this.f4881b.f5024b.setTextAppearance(i3);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f4881b.f5024b.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(y4.p pVar) {
        y4.j jVar = this.D;
        if (jVar == null || jVar.f10934a.f10917a == pVar) {
            return;
        }
        this.J = pVar;
        b();
    }

    public void setStartIconCheckable(boolean z4) {
        this.f4881b.f5026d.setCheckable(z4);
    }

    public void setStartIconContentDescription(int i3) {
        setStartIconContentDescription(i3 != 0 ? getResources().getText(i3) : null);
    }

    public void setStartIconDrawable(int i3) {
        setStartIconDrawable(i3 != 0 ? u3.f.t(getContext(), i3) : null);
    }

    public void setStartIconMinSize(int i3) {
        u uVar = this.f4881b;
        if (i3 < 0) {
            uVar.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i3 != uVar.f5028g) {
            uVar.f5028g = i3;
            CheckableImageButton checkableImageButton = uVar.f5026d;
            checkableImageButton.setMinimumWidth(i3);
            checkableImageButton.setMinimumHeight(i3);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        u uVar = this.f4881b;
        CheckableImageButton checkableImageButton = uVar.f5026d;
        View.OnLongClickListener onLongClickListener = uVar.f5030i;
        checkableImageButton.setOnClickListener(onClickListener);
        u3.f.S(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        u uVar = this.f4881b;
        uVar.f5030i = onLongClickListener;
        CheckableImageButton checkableImageButton = uVar.f5026d;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        u3.f.S(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        u uVar = this.f4881b;
        uVar.f5029h = scaleType;
        uVar.f5026d.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        u uVar = this.f4881b;
        if (uVar.f5027e != colorStateList) {
            uVar.f5027e = colorStateList;
            u3.f.d(uVar.f5023a, uVar.f5026d, colorStateList, uVar.f);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        u uVar = this.f4881b;
        if (uVar.f != mode) {
            uVar.f = mode;
            u3.f.d(uVar.f5023a, uVar.f5026d, uVar.f5027e, mode);
        }
    }

    public void setStartIconVisible(boolean z4) {
        this.f4881b.b(z4);
    }

    public void setSuffixText(CharSequence charSequence) {
        n nVar = this.f4883c;
        nVar.getClass();
        nVar.f4977p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        nVar.f4978q.setText(charSequence);
        nVar.m();
    }

    public void setSuffixTextAppearance(int i3) {
        this.f4883c.f4978q.setTextAppearance(i3);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f4883c.f4978q.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(w wVar) {
        EditText editText = this.f4885d;
        if (editText != null) {
            a1.p(editText, wVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f4880a0) {
            this.f4880a0 = typeface;
            com.google.android.material.internal.c cVar = this.t0;
            boolean zM = cVar.m(typeface);
            boolean zO = cVar.o(typeface);
            if (zM || zO) {
                cVar.i(false);
            }
            r rVar = this.f4895j;
            if (typeface != rVar.B) {
                rVar.B = typeface;
                AppCompatTextView appCompatTextView = rVar.f5009r;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = rVar.f5016y;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.f4904o;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t(boolean z4, boolean z6) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f4885d;
        boolean z7 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f4885d;
        boolean z8 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.f4893h0;
        com.google.android.material.internal.c cVar = this.t0;
        if (colorStateList2 != null) {
            cVar.j(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f4893h0;
            cVar.j(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f4911r0) : this.f4911r0));
        } else if (m()) {
            AppCompatTextView appCompatTextView2 = this.f4895j.f5009r;
            cVar.j(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.m && (appCompatTextView = this.f4904o) != null) {
            cVar.j(appCompatTextView.getTextColors());
        } else if (z8 && (colorStateList = this.i0) != null && cVar.f4480o != colorStateList) {
            cVar.f4480o = colorStateList;
            cVar.i(false);
        }
        n nVar = this.f4883c;
        u uVar = this.f4881b;
        if (z7 || !this.f4916u0 || (isEnabled() && z8)) {
            if (z6 || this.f4913s0) {
                ValueAnimator valueAnimator = this.f4920w0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f4920w0.cancel();
                }
                if (z4 && this.f4918v0) {
                    a(1.0f);
                } else {
                    cVar.p(1.0f);
                }
                this.f4913s0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.f4885d;
                u(editText3 != null ? editText3.getText() : null);
                uVar.f5031j = false;
                uVar.d();
                nVar.f4979r = false;
                nVar.m();
                return;
            }
            return;
        }
        if (z6 || !this.f4913s0) {
            ValueAnimator valueAnimator2 = this.f4920w0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f4920w0.cancel();
            }
            if (z4 && this.f4918v0) {
                a(0.0f);
            } else {
                cVar.p(0.0f);
            }
            if (e() && !((h) this.D).f4944x.f4942s.isEmpty() && e()) {
                ((h) this.D).w(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.f4913s0 = true;
            AppCompatTextView appCompatTextView3 = this.f4914t;
            if (appCompatTextView3 != null && this.f4912s) {
                appCompatTextView3.setText((CharSequence) null);
                m1.r.a(this.f4879a, this.f4921x);
                this.f4914t.setVisibility(4);
            }
            uVar.f5031j = true;
            uVar.d();
            nVar.f4979r = true;
            nVar.m();
        }
    }

    public final void u(Editable editable) {
        ((androidx.appcompat.app.x) this.f4902n).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.f4879a;
        if (length != 0 || this.f4913s0) {
            AppCompatTextView appCompatTextView = this.f4914t;
            if (appCompatTextView == null || !this.f4912s) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            m1.r.a(frameLayout, this.f4921x);
            this.f4914t.setVisibility(4);
            return;
        }
        if (this.f4914t == null || !this.f4912s || TextUtils.isEmpty(this.f4910r)) {
            return;
        }
        this.f4914t.setText(this.f4910r);
        m1.r.a(frameLayout, this.f4919w);
        this.f4914t.setVisibility(0);
        this.f4914t.bringToFront();
        announceForAccessibility(this.f4910r);
    }

    public final void v(boolean z4, boolean z6) {
        int defaultColor = this.f4901m0.getDefaultColor();
        int colorForState = this.f4901m0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f4901m0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z4) {
            this.R = colorForState2;
        } else if (z6) {
            this.R = colorForState;
        } else {
            this.R = defaultColor;
        }
    }

    public final void w() {
        AppCompatTextView appCompatTextView;
        EditText editText;
        EditText editText2;
        if (this.D == null || this.M == 0) {
            return;
        }
        boolean z4 = false;
        boolean z6 = isFocused() || ((editText2 = this.f4885d) != null && editText2.hasFocus());
        boolean z7 = isHovered() || ((editText = this.f4885d) != null && editText.isHovered());
        if (m() || (this.f4904o != null && this.m)) {
            z4 = true;
        }
        if (!isEnabled()) {
            this.R = this.f4911r0;
        } else if (m()) {
            if (this.f4901m0 != null) {
                v(z6, z7);
            } else {
                this.R = getErrorCurrentTextColors();
            }
        } else if (!this.m || (appCompatTextView = this.f4904o) == null) {
            if (z6) {
                this.R = this.f4900l0;
            } else if (z7) {
                this.R = this.f4898k0;
            } else {
                this.R = this.f4896j0;
            }
        } else if (this.f4901m0 != null) {
            v(z6, z7);
        } else {
            this.R = appCompatTextView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Context context = getContext();
            TypedValue typedValueC = o3.e.C(context, com.yscoco.kanha.R.attr.colorControlActivated);
            ColorStateList colorStateListValueOf = null;
            if (typedValueC != null) {
                int i3 = typedValueC.resourceId;
                if (i3 != 0) {
                    colorStateListValueOf = c0.e.c(context, i3);
                } else {
                    int i6 = typedValueC.data;
                    if (i6 != 0) {
                        colorStateListValueOf = ColorStateList.valueOf(i6);
                    }
                }
            }
            EditText editText3 = this.f4885d;
            if (editText3 != null && editText3.getTextCursorDrawable() != null && colorStateListValueOf != null) {
                Drawable textCursorDrawable = this.f4885d.getTextCursorDrawable();
                if (z4) {
                    ColorStateList colorStateListValueOf2 = this.f4901m0;
                    if (colorStateListValueOf2 == null) {
                        colorStateListValueOf2 = ColorStateList.valueOf(this.R);
                    }
                    colorStateListValueOf = colorStateListValueOf2;
                }
                f0.b.h(textCursorDrawable, colorStateListValueOf);
            }
        }
        n nVar = this.f4883c;
        TextInputLayout textInputLayout = nVar.f4964a;
        CheckableImageButton checkableImageButton = nVar.f4969g;
        TextInputLayout textInputLayout2 = nVar.f4964a;
        nVar.k();
        u3.f.O(textInputLayout2, nVar.f4966c, nVar.f4967d);
        u3.f.O(textInputLayout2, checkableImageButton, nVar.f4973k);
        if (nVar.b() instanceof j) {
            if (!textInputLayout.m() || checkableImageButton.getDrawable() == null) {
                u3.f.d(textInputLayout, checkableImageButton, nVar.f4973k, nVar.f4974l);
            } else {
                Drawable drawableMutate = checkableImageButton.getDrawable().mutate();
                f0.b.g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        u uVar = this.f4881b;
        u3.f.O(uVar.f5023a, uVar.f5026d, uVar.f5027e);
        if (this.M == 2) {
            int i7 = this.O;
            if (z6 && isEnabled()) {
                this.O = this.Q;
            } else {
                this.O = this.P;
            }
            if (this.O != i7 && e() && !this.f4913s0) {
                if (e()) {
                    ((h) this.D).w(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.M == 1) {
            if (!isEnabled()) {
                this.S = this.f4905o0;
            } else if (z7 && !z6) {
                this.S = this.f4909q0;
            } else if (z6) {
                this.S = this.f4907p0;
            } else {
                this.S = this.f4903n0;
            }
        }
        b();
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.textInputStyle);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f4881b.f5026d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f4881b.a(drawable);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, com.yscoco.kanha.R.style.Widget_Design_TextInputLayout), attributeSet, i3);
        this.f = -1;
        this.f4890g = -1;
        this.f4892h = -1;
        this.f4894i = -1;
        this.f4895j = new r(this);
        this.f4902n = new androidx.appcompat.app.x(15);
        this.T = new Rect();
        this.U = new Rect();
        this.V = new RectF();
        this.f4886d0 = new LinkedHashSet();
        com.google.android.material.internal.c cVar = new com.google.android.material.internal.c(this);
        this.t0 = cVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f4879a = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = a4.a.f172a;
        cVar.W = linearInterpolator;
        cVar.i(false);
        cVar.V = linearInterpolator;
        cVar.i(false);
        cVar.l(8388659);
        u0 u0VarN = d0.n(context2, attributeSet, z3.a.f11170f0, i3, com.yscoco.kanha.R.style.Widget_Design_TextInputLayout, 22, 20, 38, 43, 47);
        u uVar = new u(this, u0VarN);
        this.f4881b = uVar;
        TypedArray typedArray = (TypedArray) u0VarN.f423c;
        this.A = typedArray.getBoolean(46, true);
        setHint(typedArray.getText(4));
        this.f4918v0 = typedArray.getBoolean(45, true);
        this.f4916u0 = typedArray.getBoolean(40, true);
        if (typedArray.hasValue(6)) {
            setMinEms(typedArray.getInt(6, -1));
        } else if (typedArray.hasValue(3)) {
            setMinWidth(typedArray.getDimensionPixelSize(3, -1));
        }
        if (typedArray.hasValue(5)) {
            setMaxEms(typedArray.getInt(5, -1));
        } else if (typedArray.hasValue(2)) {
            setMaxWidth(typedArray.getDimensionPixelSize(2, -1));
        }
        this.J = y4.p.d(context2, attributeSet, i3, com.yscoco.kanha.R.style.Widget_Design_TextInputLayout).a();
        this.L = context2.getResources().getDimensionPixelOffset(com.yscoco.kanha.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.N = typedArray.getDimensionPixelOffset(9, 0);
        this.P = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(com.yscoco.kanha.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.Q = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(com.yscoco.kanha.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.O = this.P;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        y4.n nVarG = this.J.g();
        if (dimension >= 0.0f) {
            nVarG.f10961e = new y4.a(dimension);
        }
        if (dimension2 >= 0.0f) {
            nVarG.f = new y4.a(dimension2);
        }
        if (dimension3 >= 0.0f) {
            nVarG.f10962g = new y4.a(dimension3);
        }
        if (dimension4 >= 0.0f) {
            nVarG.f10963h = new y4.a(dimension4);
        }
        this.J = nVarG.a();
        ColorStateList colorStateListR = u3.f.r(context2, u0VarN, 7);
        if (colorStateListR != null) {
            int defaultColor = colorStateListR.getDefaultColor();
            this.f4903n0 = defaultColor;
            this.S = defaultColor;
            if (colorStateListR.isStateful()) {
                this.f4905o0 = colorStateListR.getColorForState(new int[]{-16842910}, -1);
                this.f4907p0 = colorStateListR.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f4909q0 = colorStateListR.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f4907p0 = this.f4903n0;
                ColorStateList colorStateListC = c0.e.c(context2, com.yscoco.kanha.R.color.mtrl_filled_background_color);
                this.f4905o0 = colorStateListC.getColorForState(new int[]{-16842910}, -1);
                this.f4909q0 = colorStateListC.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.S = 0;
            this.f4903n0 = 0;
            this.f4905o0 = 0;
            this.f4907p0 = 0;
            this.f4909q0 = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList colorStateListX = u0VarN.x(1);
            this.i0 = colorStateListX;
            this.f4893h0 = colorStateListX;
        }
        ColorStateList colorStateListR2 = u3.f.r(context2, u0VarN, 14);
        this.f4900l0 = typedArray.getColor(14, 0);
        this.f4896j0 = c0.d.a(context2, com.yscoco.kanha.R.color.mtrl_textinput_default_box_stroke_color);
        this.f4911r0 = c0.d.a(context2, com.yscoco.kanha.R.color.mtrl_textinput_disabled_color);
        this.f4898k0 = c0.d.a(context2, com.yscoco.kanha.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListR2 != null) {
            setBoxStrokeColorStateList(colorStateListR2);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(u3.f.r(context2, u0VarN, 15));
        }
        if (typedArray.getResourceId(47, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(47, 0));
        }
        int resourceId = typedArray.getResourceId(38, 0);
        CharSequence text = typedArray.getText(33);
        int i6 = typedArray.getInt(32, 1);
        boolean z4 = typedArray.getBoolean(34, false);
        int resourceId2 = typedArray.getResourceId(43, 0);
        boolean z6 = typedArray.getBoolean(42, false);
        CharSequence text2 = typedArray.getText(41);
        int resourceId3 = typedArray.getResourceId(55, 0);
        CharSequence text3 = typedArray.getText(54);
        boolean z7 = typedArray.getBoolean(18, false);
        setCounterMaxLength(typedArray.getInt(19, -1));
        this.f4908q = typedArray.getResourceId(22, 0);
        this.f4906p = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i6);
        setCounterOverflowTextAppearance(this.f4906p);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.f4908q);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArray.hasValue(39)) {
            setErrorTextColor(u0VarN.x(39));
        }
        if (typedArray.hasValue(44)) {
            setHelperTextColor(u0VarN.x(44));
        }
        if (typedArray.hasValue(48)) {
            setHintTextColor(u0VarN.x(48));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(u0VarN.x(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(u0VarN.x(21));
        }
        if (typedArray.hasValue(56)) {
            setPlaceholderTextColor(u0VarN.x(56));
        }
        n nVar = new n(this, u0VarN);
        this.f4883c = nVar;
        boolean z8 = typedArray.getBoolean(0, true);
        u0VarN.L();
        WeakHashMap weakHashMap = a1.f9068a;
        i0.s(this, 2);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26 && i7 >= 26) {
            r0.l(this, 1);
        }
        frameLayout.addView(uVar);
        frameLayout.addView(nVar);
        addView(frameLayout);
        setEnabled(z8);
        setHelperTextEnabled(z6);
        setErrorEnabled(z4);
        setCounterEnabled(z7);
        setHelperText(text2);
    }

    public void setHint(int i3) {
        setHint(i3 != 0 ? getResources().getText(i3) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f4883c.f4969g.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f4883c.f4969g.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f4883c.h(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f4883c.f4969g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        n nVar = this.f4883c;
        TextInputLayout textInputLayout = nVar.f4964a;
        CheckableImageButton checkableImageButton = nVar.f4969g;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            u3.f.d(textInputLayout, checkableImageButton, nVar.f4973k, nVar.f4974l);
            u3.f.O(textInputLayout, checkableImageButton, nVar.f4973k);
        }
    }
}
