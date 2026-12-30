package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z0 f605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0 f606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c0 f607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f608e;
    public a2.c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Future f609g;

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    private c0 getEmojiTextViewHelper() {
        if (this.f607d == null) {
            this.f607d = new c0(this);
        }
        return this.f607d;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        x xVar = this.f604a;
        if (xVar != null) {
            xVar.a();
        }
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            z0Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (g4.f802b) {
            return super.getAutoSizeMaxTextSize();
        }
        z0 z0Var = this.f605b;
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
        z0 z0Var = this.f605b;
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
        z0 z0Var = this.f605b;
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
        z0 z0Var = this.f605b;
        return z0Var != null ? z0Var.f1015i.f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (g4.f802b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            return z0Var.f1015i.f820a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return u3.f.W(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public a1 getSuperCaller() {
        if (this.f == null) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                this.f = new b1(this);
            } else if (i3 >= 26) {
                this.f = new a2.c(4, this);
            }
        }
        return this.f;
    }

    public ColorStateList getSupportBackgroundTintList() {
        x xVar = this.f604a;
        if (xVar != null) {
            return xVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        x xVar = this.f604a;
        if (xVar != null) {
            return xVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f605b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f605b.e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.f609g;
        if (future != null) {
            try {
                this.f609g = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                u3.f.B(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        f0 f0Var;
        if (Build.VERSION.SDK_INT >= 28 || (f0Var = this.f606c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) f0Var.f773c;
        return textClassifier == null ? t0.a((TextView) f0Var.f772b) : textClassifier;
    }

    public l0.d getTextMetricsParamsCompat() {
        return u3.f.B(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f605b.getClass();
        z0.h(editorInfo, inputConnectionOnCreateInputConnection, this);
        m2.a.E(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        z0 z0Var = this.f605b;
        if (z0Var == null || g4.f802b) {
            return;
        }
        z0Var.f1015i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i3, int i6) {
        Future future = this.f609g;
        if (future != null) {
            try {
                this.f609g = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                u3.f.B(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i3, i6);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i3, int i6, int i7) {
        super.onTextChanged(charSequence, i3, i6, i7);
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            i1 i1Var = z0Var.f1015i;
            if (g4.f802b || !i1Var.f()) {
                return;
            }
            i1Var.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z4) {
        super.setAllCaps(z4);
        getEmojiTextViewHelper().c(z4);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i3, int i6, int i7, int i8) {
        if (g4.f802b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i3, i6, i7, i8);
            return;
        }
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            z0Var.i(i3, i6, i7, i8);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i3) {
        if (g4.f802b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i3);
            return;
        }
        z0 z0Var = this.f605b;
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
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            z0Var.k(i3);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        x xVar = this.f604a;
        if (xVar != null) {
            xVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        x xVar = this.f604a;
        if (xVar != null) {
            xVar.f(i3);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            z0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            z0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            z0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            z0Var.b();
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

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().l(i3);
        } else {
            u3.f.R(this, i3);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i3) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().d(i3);
        } else {
            u3.f.T(this, i3);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i3) {
        no.nordicsemi.android.support.v18.scanner.b.g(i3);
        int fontMetricsInt = getPaint().getFontMetricsInt(null);
        if (i3 != fontMetricsInt) {
            setLineSpacing(i3 - fontMetricsInt, 1.0f);
        }
    }

    public void setPrecomputedText(l0.e eVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        u3.f.B(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        x xVar = this.f604a;
        if (xVar != null) {
            xVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        x xVar = this.f604a;
        if (xVar != null) {
            xVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        z0 z0Var = this.f605b;
        z0Var.l(colorStateList);
        z0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        z0 z0Var = this.f605b;
        z0Var.m(mode);
        z0Var.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            z0Var.g(context, i3);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        f0 f0Var;
        if (Build.VERSION.SDK_INT >= 28 || (f0Var = this.f606c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            f0Var.f773c = textClassifier;
        }
    }

    public void setTextFuture(Future<l0.e> future) {
        this.f609g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(l0.d dVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = dVar.f8920b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i3 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i3 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i3 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i3 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i3 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i3 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i3 = 7;
            }
        }
        androidx.core.widget.q.h(this, i3);
        getPaint().set(dVar.f8919a);
        androidx.core.widget.r.e(this, dVar.f8921c);
        androidx.core.widget.r.h(this, dVar.f8922d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i3, float f) {
        boolean z4 = g4.f802b;
        if (z4) {
            super.setTextSize(i3, f);
            return;
        }
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            i1 i1Var = z0Var.f1015i;
            if (z4 || i1Var.f()) {
                return;
            }
            i1Var.g(i3, f);
        }
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i3) {
        Typeface typefaceCreate;
        if (this.f608e) {
            return;
        }
        if (typeface == null || i3 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            m2.a aVar = e0.g.f8380a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i3);
        }
        this.f608e = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i3);
        } finally {
            this.f608e = false;
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        o3.a(context);
        this.f608e = false;
        this.f = null;
        n3.a(this, getContext());
        x xVar = new x(this);
        this.f604a = xVar;
        xVar.d(attributeSet, i3);
        z0 z0Var = new z0(this);
        this.f605b = z0Var;
        z0Var.f(attributeSet, i3);
        z0Var.b();
        f0 f0Var = new f0();
        f0Var.f772b = this;
        this.f606c = f0Var;
        getEmojiTextViewHelper().b(attributeSet, i3);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i3, int i6, int i7, int i8) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i3 != 0 ? u3.f.t(context, i3) : null, i6 != 0 ? u3.f.t(context, i6) : null, i7 != 0 ? u3.f.t(context, i7) : null, i8 != 0 ? u3.f.t(context, i8) : null);
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            z0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i3, int i6, int i7, int i8) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i3 != 0 ? u3.f.t(context, i3) : null, i6 != 0 ? u3.f.t(context, i6) : null, i7 != 0 ? u3.f.t(context, i7) : null, i8 != 0 ? u3.f.t(context, i8) : null);
        z0 z0Var = this.f605b;
        if (z0Var != null) {
            z0Var.b();
        }
    }
}
