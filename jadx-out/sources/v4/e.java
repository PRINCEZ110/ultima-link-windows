package v4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import d0.n;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f10647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f10651e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f10652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f10653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f10654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f10655j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f10656k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f10657l;
    public boolean m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f10658n;

    public e(Context context, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, z3.a.f11167d0);
        this.f10656k = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f10655j = u3.f.q(context, typedArrayObtainStyledAttributes, 3);
        u3.f.q(context, typedArrayObtainStyledAttributes, 4);
        u3.f.q(context, typedArrayObtainStyledAttributes, 5);
        this.f10649c = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f10650d = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i6 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f10657l = typedArrayObtainStyledAttributes.getResourceId(i6, 0);
        this.f10648b = typedArrayObtainStyledAttributes.getString(i6);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f10647a = u3.f.q(context, typedArrayObtainStyledAttributes, 6);
        this.f10651e = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f10652g = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i3, z3.a.I);
        this.f10653h = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f10654i = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f10658n;
        int i3 = this.f10649c;
        if (typeface == null && (str = this.f10648b) != null) {
            this.f10658n = Typeface.create(str, i3);
        }
        if (this.f10658n == null) {
            int i6 = this.f10650d;
            if (i6 == 1) {
                this.f10658n = Typeface.SANS_SERIF;
            } else if (i6 == 2) {
                this.f10658n = Typeface.SERIF;
            } else if (i6 != 3) {
                this.f10658n = Typeface.DEFAULT;
            } else {
                this.f10658n = Typeface.MONOSPACE;
            }
            this.f10658n = Typeface.create(this.f10658n, i3);
        }
    }

    public final Typeface b(Context context) {
        if (this.m) {
            return this.f10658n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = n.a(context, this.f10657l);
                this.f10658n = typefaceA;
                if (typefaceA != null) {
                    this.f10658n = Typeface.create(typefaceA, this.f10649c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e7) {
                Log.d("TextAppearance", "Error loading font " + this.f10648b, e7);
            }
        }
        a();
        this.m = true;
        return this.f10658n;
    }

    public final void c(Context context, m2.a aVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i3 = this.f10657l;
        if (i3 == 0) {
            this.m = true;
        }
        if (this.m) {
            aVar.I(this.f10658n, true);
            return;
        }
        try {
            c cVar = new c(this, aVar);
            ThreadLocal threadLocal = n.f8277a;
            if (context.isRestricted()) {
                cVar.a(-4);
            } else {
                n.b(context, i3, new TypedValue(), 0, cVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.m = true;
            aVar.H(1);
        } catch (Exception e7) {
            Log.d("TextAppearance", "Error loading font " + this.f10648b, e7);
            this.m = true;
            aVar.H(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typefaceB = null;
        int i3 = this.f10657l;
        if (i3 != 0) {
            ThreadLocal threadLocal = n.f8277a;
            if (!context.isRestricted()) {
                typefaceB = n.b(context, i3, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceB != null;
    }

    public final void e(Context context, TextPaint textPaint, m2.a aVar) {
        f(context, textPaint, aVar);
        ColorStateList colorStateList = this.f10655j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f10647a;
        textPaint.setShadowLayer(this.f10652g, this.f10651e, this.f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, m2.a aVar) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f10658n);
        c(context, new d(this, context, textPaint, aVar));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceA = f.a(context.getResources().getConfiguration(), typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i3 = (~typeface.getStyle()) & this.f10649c;
        textPaint.setFakeBoldText((i3 & 1) != 0);
        textPaint.setTextSkewX((i3 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f10656k);
        if (this.f10653h) {
            textPaint.setLetterSpacing(this.f10654i);
        }
    }
}
