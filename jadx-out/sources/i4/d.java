package i4;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.a0;
import com.google.android.material.internal.d0;
import com.google.android.material.internal.z;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import y4.i;
import y4.j;
import y4.n;
import y4.p;
import y4.r;

/* JADX INFO: loaded from: classes.dex */
public final class d extends j implements Drawable.Callback, z {
    public static final int[] G0 = {R.attr.state_enabled};
    public static final ShapeDrawable H0 = new ShapeDrawable(new OvalShape());
    public float A;
    public ColorStateList A0;
    public ColorStateList B;
    public WeakReference B0;
    public float C;
    public TextUtils.TruncateAt C0;
    public ColorStateList D;
    public boolean D0;
    public CharSequence E;
    public int E0;
    public boolean F;
    public boolean F0;
    public Drawable G;
    public ColorStateList H;
    public float I;
    public boolean J;
    public boolean K;
    public Drawable L;
    public RippleDrawable M;
    public ColorStateList N;
    public float O;
    public SpannableStringBuilder P;
    public boolean Q;
    public boolean R;
    public Drawable S;
    public ColorStateList T;
    public a4.f U;
    public a4.f V;
    public float X;
    public float Y;
    public float Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f8650a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f8651b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f8652c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f8653d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f8654e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Context f8655f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Paint f8656g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Paint.FontMetrics f8657h0;
    public final RectF i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final PointF f8658j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Path f8659k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final a0 f8660l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f8661m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f8662n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f8663o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f8664p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f8665q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f8666r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f8667s0;
    public int t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f8668u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ColorFilter f8669v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public PorterDuffColorFilter f8670w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ColorStateList f8671x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ColorStateList f8672x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f8673y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public PorterDuff.Mode f8674y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f8675z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int[] f8676z0;

    public d(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_Chip_Action);
        this.A = -1.0f;
        this.f8656g0 = new Paint(1);
        this.f8657h0 = new Paint.FontMetrics();
        this.i0 = new RectF();
        this.f8658j0 = new PointF();
        this.f8659k0 = new Path();
        this.f8668u0 = 255;
        this.f8674y0 = PorterDuff.Mode.SRC_IN;
        this.B0 = new WeakReference(null);
        k(context);
        this.f8655f0 = context;
        a0 a0Var = new a0(this);
        this.f8660l0 = a0Var;
        this.E = "";
        a0Var.f4450a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = G0;
        setState(iArr);
        if (!Arrays.equals(this.f8676z0, iArr)) {
            this.f8676z0 = iArr;
            if (b0()) {
                E(getState(), iArr);
            }
        }
        this.D0 = true;
        int[] iArr2 = w4.a.f10735a;
        H0.setTint(-1);
    }

    public static boolean B(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean C(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static void c0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public final float A() {
        return this.F0 ? i() : this.A;
    }

    public final void D() {
        c cVar = (c) this.B0.get();
        if (cVar != null) {
            Chip chip = (Chip) cVar;
            chip.c(chip.f4213q);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    public final boolean E(int[] iArr, int[] iArr2) {
        boolean z4;
        boolean z6;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f8671x;
        int iC = c(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f8661m0) : 0);
        boolean state = true;
        if (this.f8661m0 != iC) {
            this.f8661m0 = iC;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f8673y;
        int iC2 = c(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f8662n0) : 0);
        if (this.f8662n0 != iC2) {
            this.f8662n0 = iC2;
            zOnStateChange = true;
        }
        int iC3 = e0.a.c(iC2, iC);
        if ((this.f8663o0 != iC3) | (this.f10934a.f10919c == null)) {
            this.f8663o0 = iC3;
            m(ColorStateList.valueOf(iC3));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.B;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f8664p0) : 0;
        if (this.f8664p0 != colorForState) {
            this.f8664p0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.A0 == null || !w4.a.d(iArr)) ? 0 : this.A0.getColorForState(iArr, this.f8665q0);
        if (this.f8665q0 != colorForState2) {
            this.f8665q0 = colorForState2;
        }
        v4.e eVar = this.f8660l0.f;
        int colorForState3 = (eVar == null || (colorStateList = eVar.f10655j) == null) ? 0 : colorStateList.getColorForState(iArr, this.f8666r0);
        if (this.f8666r0 != colorForState3) {
            this.f8666r0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    if (state2[i3] != 16842912) {
                        i3++;
                    } else if (this.Q) {
                        z4 = true;
                        break;
                    }
                }
                z4 = false;
                break;
            }
        } else {
            z4 = false;
            break;
        }
        if (this.f8667s0 == z4 || this.S == null) {
            z6 = false;
        } else {
            float fY = y();
            this.f8667s0 = z4;
            if (fY != y()) {
                zOnStateChange = true;
                z6 = true;
            } else {
                z6 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.f8672x0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.t0) : 0;
        if (this.t0 != colorForState4) {
            this.t0 = colorForState4;
            ColorStateList colorStateList6 = this.f8672x0;
            PorterDuff.Mode mode = this.f8674y0;
            this.f8670w0 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (C(this.G)) {
            state |= this.G.setState(iArr);
        }
        if (C(this.S)) {
            state |= this.S.setState(iArr);
        }
        if (C(this.L)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.L.setState(iArr3);
        }
        int[] iArr4 = w4.a.f10735a;
        if (C(this.M)) {
            state |= this.M.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z6) {
            D();
        }
        return state;
    }

    public final void F(boolean z4) {
        if (this.Q != z4) {
            this.Q = z4;
            float fY = y();
            if (!z4 && this.f8667s0) {
                this.f8667s0 = false;
            }
            float fY2 = y();
            invalidateSelf();
            if (fY != fY2) {
                D();
            }
        }
    }

    public final void G(Drawable drawable) {
        if (this.S != drawable) {
            float fY = y();
            this.S = drawable;
            float fY2 = y();
            c0(this.S);
            w(this.S);
            invalidateSelf();
            if (fY != fY2) {
                D();
            }
        }
    }

    public final void H(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.T != colorStateList) {
            this.T = colorStateList;
            if (this.R && (drawable = this.S) != null && this.Q) {
                f0.b.h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void I(boolean z4) {
        if (this.R != z4) {
            boolean Z = Z();
            this.R = z4;
            boolean Z2 = Z();
            if (Z != Z2) {
                if (Z2) {
                    w(this.S);
                } else {
                    c0(this.S);
                }
                invalidateSelf();
                D();
            }
        }
    }

    public final void J(float f) {
        if (this.A != f) {
            this.A = f;
            n nVarG = this.f10934a.f10917a.g();
            nVarG.b(f);
            setShapeAppearanceModel(nVarG.a());
        }
    }

    public final void K(Drawable drawable) {
        Drawable drawable2 = this.G;
        Drawable drawableR = drawable2 != null ? m2.a.R(drawable2) : null;
        if (drawableR != drawable) {
            float fY = y();
            this.G = drawable != null ? drawable.mutate() : null;
            float fY2 = y();
            c0(drawableR);
            if (a0()) {
                w(this.G);
            }
            invalidateSelf();
            if (fY != fY2) {
                D();
            }
        }
    }

    public final void L(float f) {
        if (this.I != f) {
            float fY = y();
            this.I = f;
            float fY2 = y();
            invalidateSelf();
            if (fY != fY2) {
                D();
            }
        }
    }

    public final void M(ColorStateList colorStateList) {
        this.J = true;
        if (this.H != colorStateList) {
            this.H = colorStateList;
            if (a0()) {
                f0.b.h(this.G, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void N(boolean z4) {
        if (this.F != z4) {
            boolean zA0 = a0();
            this.F = z4;
            boolean zA1 = a0();
            if (zA0 != zA1) {
                if (zA1) {
                    w(this.G);
                } else {
                    c0(this.G);
                }
                invalidateSelf();
                D();
            }
        }
    }

    public final void O(ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            if (this.F0) {
                r(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void P(float f) {
        if (this.C != f) {
            this.C = f;
            this.f8656g0.setStrokeWidth(f);
            if (this.F0) {
                s(f);
            }
            invalidateSelf();
        }
    }

    public final void Q(Drawable drawable) {
        Drawable drawable2 = this.L;
        Drawable drawableR = drawable2 != null ? m2.a.R(drawable2) : null;
        if (drawableR != drawable) {
            float fZ = z();
            this.L = drawable != null ? drawable.mutate() : null;
            int[] iArr = w4.a.f10735a;
            this.M = new RippleDrawable(w4.a.c(this.D), this.L, H0);
            float fZ2 = z();
            c0(drawableR);
            if (b0()) {
                w(this.L);
            }
            invalidateSelf();
            if (fZ != fZ2) {
                D();
            }
        }
    }

    public final void R(float f) {
        if (this.f8653d0 != f) {
            this.f8653d0 = f;
            invalidateSelf();
            if (b0()) {
                D();
            }
        }
    }

    public final void S(float f) {
        if (this.O != f) {
            this.O = f;
            invalidateSelf();
            if (b0()) {
                D();
            }
        }
    }

    public final void T(float f) {
        if (this.f8652c0 != f) {
            this.f8652c0 = f;
            invalidateSelf();
            if (b0()) {
                D();
            }
        }
    }

    public final void U(ColorStateList colorStateList) {
        if (this.N != colorStateList) {
            this.N = colorStateList;
            if (b0()) {
                f0.b.h(this.L, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void V(boolean z4) {
        if (this.K != z4) {
            boolean zB0 = b0();
            this.K = z4;
            boolean zB1 = b0();
            if (zB0 != zB1) {
                if (zB1) {
                    w(this.L);
                } else {
                    c0(this.L);
                }
                invalidateSelf();
                D();
            }
        }
    }

    public final void W(float f) {
        if (this.Z != f) {
            float fY = y();
            this.Z = f;
            float fY2 = y();
            invalidateSelf();
            if (fY != fY2) {
                D();
            }
        }
    }

    public final void X(float f) {
        if (this.Y != f) {
            float fY = y();
            this.Y = f;
            float fY2 = y();
            invalidateSelf();
            if (fY != fY2) {
                D();
            }
        }
    }

    public final void Y(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            this.A0 = null;
            onStateChange(getState());
        }
    }

    public final boolean Z() {
        return this.R && this.S != null && this.f8667s0;
    }

    @Override // y4.j, com.google.android.material.internal.z
    public final void a() {
        D();
        invalidateSelf();
    }

    public final boolean a0() {
        return this.F && this.G != null;
    }

    public final boolean b0() {
        return this.K && this.L != null;
    }

    @Override // y4.j, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i3;
        Canvas canvas2;
        int iSaveLayerAlpha;
        int i6;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i3 = this.f8668u0) == 0) {
            return;
        }
        if (i3 < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i3);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z4 = this.F0;
        Paint paint = this.f8656g0;
        RectF rectF = this.i0;
        if (!z4) {
            paint.setColor(this.f8661m0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, A(), A(), paint);
        }
        if (!this.F0) {
            paint.setColor(this.f8662n0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f8669v0;
            if (colorFilter == null) {
                colorFilter = this.f8670w0;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, A(), A(), paint);
        }
        if (this.F0) {
            super.draw(canvas);
        }
        if (this.C > 0.0f && !this.F0) {
            paint.setColor(this.f8664p0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.F0) {
                ColorFilter colorFilter2 = this.f8669v0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f8670w0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f = bounds.left;
            float f3 = this.C / 2.0f;
            rectF.set(f + f3, bounds.top + f3, bounds.right - f3, bounds.bottom - f3);
            float f7 = this.A - (this.C / 2.0f);
            canvas2.drawRoundRect(rectF, f7, f7, paint);
        }
        paint.setColor(this.f8665q0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.F0) {
            RectF rectF2 = new RectF(bounds);
            i iVar = this.f10934a;
            p pVar = iVar.f10917a;
            float f8 = iVar.f10924i;
            y0.h hVar = this.f10948q;
            r rVar = this.f10949r;
            Path path = this.f8659k0;
            rVar.a(pVar, f8, rectF2, hVar, path);
            e(canvas2, paint, path, this.f10934a.f10917a, g());
        } else {
            canvas2.drawRoundRect(rectF, A(), A(), paint);
        }
        if (a0()) {
            x(bounds, rectF);
            float f9 = rectF.left;
            float f10 = rectF.top;
            canvas2.translate(f9, f10);
            this.G.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.G.draw(canvas2);
            canvas2.translate(-f9, -f10);
        }
        if (Z()) {
            x(bounds, rectF);
            float f11 = rectF.left;
            float f12 = rectF.top;
            canvas2.translate(f11, f12);
            this.S.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.S.draw(canvas2);
            canvas2.translate(-f11, -f12);
        }
        if (this.D0 && this.E != null) {
            PointF pointF = this.f8658j0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.E;
            a0 a0Var = this.f8660l0;
            if (charSequence != null) {
                float fY = y() + this.X + this.f8650a0;
                if (f0.c.a(this) == 0) {
                    pointF.x = bounds.left + fY;
                } else {
                    pointF.x = bounds.right - fY;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = a0Var.f4450a;
                Paint.FontMetrics fontMetrics = this.f8657h0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.E != null) {
                float fY2 = y() + this.X + this.f8650a0;
                float fZ = z() + this.f8654e0 + this.f8651b0;
                if (f0.c.a(this) == 0) {
                    rectF.left = bounds.left + fY2;
                    rectF.right = bounds.right - fZ;
                } else {
                    rectF.left = bounds.left + fZ;
                    rectF.right = bounds.right - fY2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            v4.e eVar = a0Var.f;
            TextPaint textPaint2 = a0Var.f4450a;
            if (eVar != null) {
                textPaint2.drawableState = getState();
                a0Var.f.e(this.f8655f0, textPaint2, a0Var.f4451b);
            }
            textPaint2.setTextAlign(align);
            boolean z6 = Math.round(a0Var.a(this.E.toString())) > Math.round(rectF.width());
            if (z6) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i6 = iSave;
            } else {
                i6 = 0;
            }
            CharSequence charSequenceEllipsize = this.E;
            if (z6 && this.C0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF.width(), this.C0);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z6) {
                canvas2.restoreToCount(i6);
            }
        }
        if (b0()) {
            rectF.setEmpty();
            if (b0()) {
                float f13 = this.f8654e0 + this.f8653d0;
                if (f0.c.a(this) == 0) {
                    float f14 = bounds.right - f13;
                    rectF.right = f14;
                    rectF.left = f14 - this.O;
                } else {
                    float f15 = bounds.left + f13;
                    rectF.left = f15;
                    rectF.right = f15 + this.O;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f16 = this.O;
                float f17 = fExactCenterY - (f16 / 2.0f);
                rectF.top = f17;
                rectF.bottom = f17 + f16;
            }
            float f18 = rectF.left;
            float f19 = rectF.top;
            canvas2.translate(f18, f19);
            this.L.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            int[] iArr = w4.a.f10735a;
            this.M.setBounds(this.L.getBounds());
            this.M.jumpToCurrentState();
            this.M.draw(canvas2);
            canvas2.translate(-f18, -f19);
        }
        if (this.f8668u0 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // y4.j, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f8668u0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f8669v0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.f8675z;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(z() + this.f8660l0.a(this.E.toString()) + y() + this.X + this.f8650a0 + this.f8651b0 + this.f8654e0), this.E0);
    }

    @Override // y4.j, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // y4.j, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.F0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f8675z, this.A);
        } else {
            outline.setRoundRect(bounds, this.A);
            outline2 = outline;
        }
        outline2.setAlpha(this.f8668u0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // y4.j, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (B(this.f8671x) || B(this.f8673y) || B(this.B)) {
            return true;
        }
        v4.e eVar = this.f8660l0.f;
        if (eVar == null || (colorStateList = eVar.f10655j) == null || !colorStateList.isStateful()) {
            return (this.R && this.S != null && this.Q) || C(this.G) || C(this.S) || B(this.f8672x0);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i3) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i3);
        if (a0()) {
            zOnLayoutDirectionChanged |= f0.c.b(this.G, i3);
        }
        if (Z()) {
            zOnLayoutDirectionChanged |= f0.c.b(this.S, i3);
        }
        if (b0()) {
            zOnLayoutDirectionChanged |= f0.c.b(this.L, i3);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i3) {
        boolean zOnLevelChange = super.onLevelChange(i3);
        if (a0()) {
            zOnLevelChange |= this.G.setLevel(i3);
        }
        if (Z()) {
            zOnLevelChange |= this.S.setLevel(i3);
        }
        if (b0()) {
            zOnLevelChange |= this.L.setLevel(i3);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // y4.j, android.graphics.drawable.Drawable, com.google.android.material.internal.z
    public final boolean onStateChange(int[] iArr) {
        if (this.F0) {
            super.onStateChange(iArr);
        }
        return E(iArr, this.f8676z0);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j2);
        }
    }

    @Override // y4.j, android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        if (this.f8668u0 != i3) {
            this.f8668u0 = i3;
            invalidateSelf();
        }
    }

    @Override // y4.j, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f8669v0 != colorFilter) {
            this.f8669v0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // y4.j, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f8672x0 != colorStateList) {
            this.f8672x0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // y4.j, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f8674y0 != mode) {
            this.f8674y0 = mode;
            ColorStateList colorStateList = this.f8672x0;
            this.f8670w0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z4, boolean z6) {
        boolean visible = super.setVisible(z4, z6);
        if (a0()) {
            visible |= this.G.setVisible(z4, z6);
        }
        if (Z()) {
            visible |= this.S.setVisible(z4, z6);
        }
        if (b0()) {
            visible |= this.L.setVisible(z4, z6);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void w(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        f0.c.b(drawable, f0.c.a(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.L) {
            if (drawable.isStateful()) {
                drawable.setState(this.f8676z0);
            }
            f0.b.h(drawable, this.N);
            return;
        }
        Drawable drawable2 = this.G;
        if (drawable == drawable2 && this.J) {
            f0.b.h(drawable2, this.H);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void x(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (a0() || Z()) {
            float f = this.X + this.Y;
            Drawable drawable = this.f8667s0 ? this.S : this.G;
            float intrinsicWidth = this.I;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (f0.c.a(this) == 0) {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + intrinsicWidth;
            } else {
                float f7 = rect.right - f;
                rectF.right = f7;
                rectF.left = f7 - intrinsicWidth;
            }
            Drawable drawable2 = this.f8667s0 ? this.S : this.G;
            float fCeil = this.I;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(d0.f(this.f8655f0, 24));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float y() {
        if (!a0() && !Z()) {
            return 0.0f;
        }
        float f = this.Y;
        Drawable drawable = this.f8667s0 ? this.S : this.G;
        float intrinsicWidth = this.I;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f + this.Z;
    }

    public final float z() {
        if (b0()) {
            return this.f8652c0 + this.O + this.f8653d0;
        }
        return 0.0f;
    }
}
