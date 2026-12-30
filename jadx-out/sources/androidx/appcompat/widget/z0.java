package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f1008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p3 f1009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p3 f1010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p3 f1011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p3 f1012e;
    public p3 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p3 f1013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p3 f1014h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i1 f1015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1016j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1017k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f1018l;
    public boolean m;

    public z0(TextView textView) {
        this.f1008a = textView;
        this.f1015i = new i1(textView);
    }

    public static p3 c(Context context, a0 a0Var, int i3) {
        ColorStateList colorStateListF;
        synchronized (a0Var) {
            colorStateListF = a0Var.f728a.f(context, i3);
        }
        if (colorStateListF == null) {
            return null;
        }
        p3 p3Var = new p3();
        p3Var.f927d = true;
        p3Var.f924a = colorStateListF;
        return p3Var;
    }

    public static void h(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i3 >= 30) {
            q0.a.a(editorInfo, text);
            return;
        }
        text.getClass();
        if (i3 >= 30) {
            q0.a.a(editorInfo, text);
            return;
        }
        int i6 = editorInfo.initialSelStart;
        int i7 = editorInfo.initialSelEnd;
        int i8 = i6 > i7 ? i7 : i6;
        if (i6 <= i7) {
            i6 = i7;
        }
        int length = text.length();
        if (i8 < 0 || i6 > length) {
            q0.b.d(editorInfo, null, 0, 0);
            return;
        }
        int i9 = editorInfo.inputType & 4095;
        if (i9 == 129 || i9 == 225 || i9 == 18) {
            q0.b.d(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            q0.b.d(editorInfo, text, i8, i6);
            return;
        }
        int i10 = i6 - i8;
        int i11 = i10 > 1024 ? 0 : i10;
        int i12 = 2048 - i11;
        int iMin = Math.min(text.length() - i6, i12 - Math.min(i8, (int) (((double) i12) * 0.8d)));
        int iMin2 = Math.min(i8, i12 - iMin);
        int i13 = i8 - iMin2;
        if (Character.isLowSurrogate(text.charAt(i13))) {
            i13++;
            iMin2--;
        }
        if (Character.isHighSurrogate(text.charAt((i6 + iMin) - 1))) {
            iMin--;
        }
        int i14 = iMin2 + i11;
        q0.b.d(editorInfo, i11 != i10 ? TextUtils.concat(text.subSequence(i13, i13 + iMin2), text.subSequence(i6, iMin + i6)) : text.subSequence(i13, i14 + iMin + i13), iMin2, i14);
    }

    public final void a(Drawable drawable, p3 p3Var) {
        if (drawable == null || p3Var == null) {
            return;
        }
        a0.e(drawable, p3Var, this.f1008a.getDrawableState());
    }

    public final void b() {
        p3 p3Var = this.f1009b;
        TextView textView = this.f1008a;
        if (p3Var != null || this.f1010c != null || this.f1011d != null || this.f1012e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f1009b);
            a(compoundDrawables[1], this.f1010c);
            a(compoundDrawables[2], this.f1011d);
            a(compoundDrawables[3], this.f1012e);
        }
        if (this.f == null && this.f1013g == null) {
            return;
        }
        Drawable[] drawableArrA = v0.a(textView);
        a(drawableArrA[0], this.f);
        a(drawableArrA[2], this.f1013g);
    }

    public final ColorStateList d() {
        p3 p3Var = this.f1014h;
        if (p3Var != null) {
            return p3Var.f924a;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        p3 p3Var = this.f1014h;
        if (p3Var != null) {
            return p3Var.f925b;
        }
        return null;
    }

    public final void f(AttributeSet attributeSet, int i3) {
        boolean z4;
        boolean z6;
        String string;
        String string2;
        ColorStateList colorStateList;
        int resourceId;
        int i6;
        int resourceId2;
        TextView textView = this.f1008a;
        Context context = textView.getContext();
        a0 a0VarA = a0.a();
        int[] iArr = e.a.f8354i;
        androidx.appcompat.app.u0 u0VarJ = androidx.appcompat.app.u0.J(context, attributeSet, iArr, i3);
        n0.a1.o(textView, textView.getContext(), iArr, attributeSet, (TypedArray) u0VarJ.f423c, i3);
        TypedArray typedArray = (TypedArray) u0VarJ.f423c;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f1009b = c(context, a0VarA, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f1010c = c(context, a0VarA, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f1011d = c(context, a0VarA, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f1012e = c(context, a0VarA, typedArray.getResourceId(2, 0));
        }
        int i7 = Build.VERSION.SDK_INT;
        if (typedArray.hasValue(5)) {
            this.f = c(context, a0VarA, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f1013g = c(context, a0VarA, typedArray.getResourceId(6, 0));
        }
        u0VarJ.L();
        boolean z7 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = e.a.f8370z;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            androidx.appcompat.app.u0 u0Var = new androidx.appcompat.app.u0(context, typedArrayObtainStyledAttributes);
            if (z7 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z4 = false;
                z6 = false;
            } else {
                z6 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z4 = true;
            }
            n(context, u0Var);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = (i7 < 26 || !typedArrayObtainStyledAttributes.hasValue(13)) ? null : typedArrayObtainStyledAttributes.getString(13);
            u0Var.L();
        } else {
            z4 = false;
            z6 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i3, 0);
        androidx.appcompat.app.u0 u0Var2 = new androidx.appcompat.app.u0(context, typedArrayObtainStyledAttributes2);
        if (!z7 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z6 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z4 = true;
        }
        boolean z8 = z6;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (i7 >= 26 && typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (i7 >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, u0Var2);
        u0Var2.L();
        if (!z7 && z4) {
            textView.setAllCaps(z8);
        }
        Typeface typeface = this.f1018l;
        if (typeface != null) {
            if (this.f1017k == -1) {
                textView.setTypeface(typeface, this.f1016j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            x0.d(textView, string);
        }
        if (string2 != null) {
            w0.b(textView, w0.a(string2));
        }
        i1 i1Var = this.f1015i;
        Context context2 = i1Var.f828j;
        int[] iArr3 = e.a.f8355j;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i3, 0);
        TextView textView2 = i1Var.f827i;
        n0.a1.o(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i3);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            i1Var.f820a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i8 = 0; i8 < length; i8++) {
                    iArr4[i8] = typedArrayObtainTypedArray.getDimensionPixelSize(i8, -1);
                }
                i1Var.f = i1.b(iArr4);
                i1Var.i();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!i1Var.j()) {
            i1Var.f820a = 0;
        } else if (i1Var.f820a == 1) {
            if (!i1Var.f825g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i6 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i6 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i6, 112.0f, displayMetrics);
                }
                float f = dimension3;
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                i1Var.k(dimension2, f, dimension);
            }
            i1Var.h();
        }
        if (g4.f802b && i1Var.f820a != 0) {
            int[] iArr5 = i1Var.f;
            if (iArr5.length > 0) {
                if (x0.a(textView) != -1.0f) {
                    x0.b(textView, Math.round(i1Var.f823d), Math.round(i1Var.f824e), Math.round(i1Var.f822c), 0);
                } else {
                    x0.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableB = resourceId4 != -1 ? a0VarA.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableB2 = resourceId5 != -1 ? a0VarA.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableB3 = resourceId6 != -1 ? a0VarA.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableB4 = resourceId7 != -1 ? a0VarA.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableB5 = resourceId8 != -1 ? a0VarA.b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableB6 = resourceId9 != -1 ? a0VarA.b(context, resourceId9) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] drawableArrA = v0.a(textView);
            if (drawableB5 == null) {
                drawableB5 = drawableArrA[0];
            }
            if (drawableB2 == null) {
                drawableB2 = drawableArrA[1];
            }
            if (drawableB6 == null) {
                drawableB6 = drawableArrA[2];
            }
            if (drawableB4 == null) {
                drawableB4 = drawableArrA[3];
            }
            v0.b(textView, drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] drawableArrA2 = v0.a(textView);
            Drawable drawable = drawableArrA2[0];
            if (drawable == null && drawableArrA2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = drawableArrA2[1];
                }
                Drawable drawable2 = drawableArrA2[2];
                if (drawableB4 == null) {
                    drawableB4 = drawableArrA2[3];
                }
                v0.b(textView, drawable, drawableB2, drawable2, drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = c0.e.c(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            androidx.core.widget.r.f(textView, colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            androidx.core.widget.r.g(textView, o1.c(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize != -1) {
            u3.f.R(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != -1) {
            u3.f.T(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            no.nordicsemi.android.support.v18.scanner.b.g(dimensionPixelSize3);
            int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
            if (dimensionPixelSize3 != fontMetricsInt) {
                textView.setLineSpacing(dimensionPixelSize3 - fontMetricsInt, 1.0f);
            }
        }
    }

    public final void g(Context context, int i3) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, e.a.f8370z);
        androidx.appcompat.app.u0 u0Var = new androidx.appcompat.app.u0(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f1008a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        int i6 = Build.VERSION.SDK_INT;
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, u0Var);
        if (i6 >= 26 && typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            x0.d(textView, string);
        }
        u0Var.L();
        Typeface typeface = this.f1018l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f1016j);
        }
    }

    public final void i(int i3, int i6, int i7, int i8) {
        i1 i1Var = this.f1015i;
        if (i1Var.j()) {
            DisplayMetrics displayMetrics = i1Var.f828j.getResources().getDisplayMetrics();
            i1Var.k(TypedValue.applyDimension(i8, i3, displayMetrics), TypedValue.applyDimension(i8, i6, displayMetrics), TypedValue.applyDimension(i8, i7, displayMetrics));
            if (i1Var.h()) {
                i1Var.a();
            }
        }
    }

    public final void j(int[] iArr, int i3) {
        i1 i1Var = this.f1015i;
        if (i1Var.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i3 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = i1Var.f828j.getResources().getDisplayMetrics();
                    for (int i6 = 0; i6 < length; i6++) {
                        iArrCopyOf[i6] = Math.round(TypedValue.applyDimension(i3, iArr[i6], displayMetrics));
                    }
                }
                i1Var.f = i1.b(iArrCopyOf);
                if (!i1Var.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                i1Var.f825g = false;
            }
            if (i1Var.h()) {
                i1Var.a();
            }
        }
    }

    public final void k(int i3) {
        i1 i1Var = this.f1015i;
        if (i1Var.j()) {
            if (i3 == 0) {
                i1Var.f820a = 0;
                i1Var.f823d = -1.0f;
                i1Var.f824e = -1.0f;
                i1Var.f822c = -1.0f;
                i1Var.f = new int[0];
                i1Var.f821b = false;
                return;
            }
            if (i3 != 1) {
                throw new IllegalArgumentException(a3.n.e(i3, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = i1Var.f828j.getResources().getDisplayMetrics();
            i1Var.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (i1Var.h()) {
                i1Var.a();
            }
        }
    }

    public final void l(ColorStateList colorStateList) {
        if (this.f1014h == null) {
            this.f1014h = new p3();
        }
        p3 p3Var = this.f1014h;
        p3Var.f924a = colorStateList;
        p3Var.f927d = colorStateList != null;
        this.f1009b = p3Var;
        this.f1010c = p3Var;
        this.f1011d = p3Var;
        this.f1012e = p3Var;
        this.f = p3Var;
        this.f1013g = p3Var;
    }

    public final void m(PorterDuff.Mode mode) {
        if (this.f1014h == null) {
            this.f1014h = new p3();
        }
        p3 p3Var = this.f1014h;
        p3Var.f925b = mode;
        p3Var.f926c = mode != null;
        this.f1009b = p3Var;
        this.f1010c = p3Var;
        this.f1011d = p3Var;
        this.f1012e = p3Var;
        this.f = p3Var;
        this.f1013g = p3Var;
    }

    public final void n(Context context, androidx.appcompat.app.u0 u0Var) {
        String string;
        int i3 = this.f1016j;
        TypedArray typedArray = (TypedArray) u0Var.f423c;
        this.f1016j = typedArray.getInt(2, i3);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            int i7 = typedArray.getInt(11, -1);
            this.f1017k = i7;
            if (i7 != -1) {
                this.f1016j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i8 = typedArray.getInt(1, 1);
                if (i8 == 1) {
                    this.f1018l = Typeface.SANS_SERIF;
                    return;
                } else if (i8 == 2) {
                    this.f1018l = Typeface.SERIF;
                    return;
                } else {
                    if (i8 != 3) {
                        return;
                    }
                    this.f1018l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f1018l = null;
        int i9 = typedArray.hasValue(12) ? 12 : 10;
        int i10 = this.f1017k;
        int i11 = this.f1016j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = u0Var.A(i9, this.f1016j, new u0(this, i10, i11, new WeakReference(this.f1008a)));
                if (typefaceA != null) {
                    if (i6 < 28 || this.f1017k == -1) {
                        this.f1018l = typefaceA;
                    } else {
                        this.f1018l = y0.a(Typeface.create(typefaceA, 0), this.f1017k, (this.f1016j & 2) != 0);
                    }
                }
                this.m = this.f1018l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1018l != null || (string = typedArray.getString(i9)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1017k == -1) {
            this.f1018l = Typeface.create(string, this.f1016j);
        } else {
            this.f1018l = y0.a(Typeface.create(string, 0), this.f1017k, (this.f1016j & 2) != 0);
        }
    }
}
