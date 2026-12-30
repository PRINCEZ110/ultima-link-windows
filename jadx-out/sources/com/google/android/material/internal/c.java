package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewGroup;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public Typeface A;
    public Typeface B;
    public Typeface C;
    public v4.b D;
    public v4.b E;
    public CharSequence G;
    public CharSequence H;
    public boolean I;
    public Bitmap K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public int Q;
    public int[] R;
    public boolean S;
    public final TextPaint T;
    public final TextPaint U;
    public TimeInterpolator V;
    public TimeInterpolator W;
    public float X;
    public float Y;
    public float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f4455a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f4456a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f4457b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f4458b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4459c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f4460c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4461d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f4462d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4463e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public ColorStateList f4464e0;
    public int f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f4465f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f4466g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f4467g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f4468h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f4469h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f4470i;
    public StaticLayout i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f4472j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f4474k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f4476l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public CharSequence f4477m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f4478n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f4480o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4482p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4484q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f4486r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f4487s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f4488t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f4489u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f4490v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Typeface f4491w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Typeface f4492x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Typeface f4493y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Typeface f4494z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4471j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4473k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4475l = 15.0f;
    public float m = 15.0f;
    public TextUtils.TruncateAt F = TextUtils.TruncateAt.END;
    public boolean J = true;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f4479n0 = 1;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public float f4481o0 = 0.0f;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public float f4483p0 = 1.0f;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f4485q0 = 1;

    public c(ViewGroup viewGroup) {
        this.f4455a = viewGroup;
        TextPaint textPaint = new TextPaint(129);
        this.T = textPaint;
        this.U = new TextPaint(textPaint);
        this.f4468h = new Rect();
        this.f4466g = new Rect();
        this.f4470i = new RectF();
        float f = this.f4461d;
        this.f4463e = a3.n.a(1.0f, f, 0.5f, f);
        h(viewGroup.getContext().getResources().getConfiguration());
    }

    public static int a(int i3, float f, int i6) {
        float f3 = 1.0f - f;
        return Color.argb(Math.round((Color.alpha(i6) * f) + (Color.alpha(i3) * f3)), Math.round((Color.red(i6) * f) + (Color.red(i3) * f3)), Math.round((Color.green(i6) * f) + (Color.green(i3) * f3)), Math.round((Color.blue(i6) * f) + (Color.blue(i3) * f3)));
    }

    public static float g(float f, float f3, float f7, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f7 = timeInterpolator.getInterpolation(f7);
        }
        return a4.a.a(f, f3, f7);
    }

    public final boolean b(CharSequence charSequence) {
        WeakHashMap weakHashMap = a1.f9068a;
        boolean z4 = j0.d(this.f4455a) == 1;
        if (this.J) {
            return (z4 ? l0.g.f8927d : l0.g.f8926c).c(charSequence, charSequence.length());
        }
        return z4;
    }

    public final void c(float f, boolean z4) {
        float f3;
        float f7;
        Typeface typeface;
        boolean z6;
        Layout.Alignment alignment;
        if (this.G == null) {
            return;
        }
        float fWidth = this.f4468h.width();
        float fWidth2 = this.f4466g.width();
        if (Math.abs(f - 1.0f) < 1.0E-5f) {
            f3 = this.m;
            f7 = this.f4465f0;
            this.L = 1.0f;
            typeface = this.f4491w;
        } else {
            float f8 = this.f4475l;
            float f9 = this.f4467g0;
            Typeface typeface2 = this.f4494z;
            if (Math.abs(f - 0.0f) < 1.0E-5f) {
                this.L = 1.0f;
            } else {
                this.L = g(this.f4475l, this.m, f, this.W) / this.f4475l;
            }
            float f10 = this.m / this.f4475l;
            fWidth = (!z4 && fWidth2 * f10 > fWidth) ? Math.min(fWidth / f10, fWidth2) : fWidth2;
            f3 = f8;
            f7 = f9;
            typeface = typeface2;
        }
        TextPaint textPaint = this.T;
        if (fWidth > 0.0f) {
            boolean z7 = this.M != f3;
            boolean z8 = this.f4469h0 != f7;
            boolean z9 = this.C != typeface;
            StaticLayout staticLayout = this.i0;
            boolean z10 = z7 || z8 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z9 || this.S;
            this.M = f3;
            this.f4469h0 = f7;
            this.C = typeface;
            this.S = false;
            textPaint.setLinearText(this.L != 1.0f);
            z6 = z10;
        } else {
            z6 = false;
        }
        if (this.H == null || z6) {
            textPaint.setTextSize(this.M);
            textPaint.setTypeface(this.C);
            textPaint.setLetterSpacing(this.f4469h0);
            boolean zB = b(this.G);
            this.I = zB;
            int i3 = this.f4479n0;
            if (i3 <= 1 || (zB && !this.f4459c)) {
                i3 = 1;
            }
            if (i3 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                int absoluteGravity = Gravity.getAbsoluteGravity(this.f4471j, zB ? 1 : 0) & 7;
                if (absoluteGravity == 1) {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                } else if (absoluteGravity != 5) {
                    alignment = this.I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                } else {
                    alignment = this.I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                }
            }
            x xVar = new x(this.G, textPaint, (int) fWidth);
            xVar.f4562l = this.F;
            xVar.f4561k = zB;
            xVar.f4556e = alignment;
            xVar.f4560j = false;
            xVar.f = i3;
            float f11 = this.f4481o0;
            float f12 = this.f4483p0;
            xVar.f4557g = f11;
            xVar.f4558h = f12;
            xVar.f4559i = this.f4485q0;
            StaticLayout staticLayoutA = xVar.a();
            staticLayoutA.getClass();
            this.i0 = staticLayoutA;
            this.H = staticLayoutA.getText();
        }
    }

    public final void d(Canvas canvas) {
        int iSave = canvas.save();
        if (this.H != null) {
            RectF rectF = this.f4470i;
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            float f = this.M;
            TextPaint textPaint = this.T;
            textPaint.setTextSize(f);
            float f3 = this.f4489u;
            float f7 = this.f4490v;
            float f8 = this.L;
            if (f8 != 1.0f && !this.f4459c) {
                canvas.scale(f8, f8, f3, f7);
            }
            if (this.f4479n0 <= 1 || ((this.I && !this.f4459c) || (this.f4459c && this.f4457b <= this.f4463e))) {
                canvas.translate(f3, f7);
                this.i0.draw(canvas);
            } else {
                float lineStart = this.f4489u - this.i0.getLineStart(0);
                int alpha = textPaint.getAlpha();
                canvas.translate(lineStart, f7);
                if (!this.f4459c) {
                    textPaint.setAlpha((int) (this.f4476l0 * alpha));
                    if (Build.VERSION.SDK_INT >= 31) {
                        textPaint.setShadowLayer(this.N, this.O, this.P, u3.f.g(this.Q, textPaint.getAlpha()));
                    }
                    this.i0.draw(canvas);
                }
                if (!this.f4459c) {
                    textPaint.setAlpha((int) (this.f4474k0 * alpha));
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 31) {
                    textPaint.setShadowLayer(this.N, this.O, this.P, u3.f.g(this.Q, textPaint.getAlpha()));
                }
                int lineBaseline = this.i0.getLineBaseline(0);
                CharSequence charSequence = this.f4477m0;
                float f9 = lineBaseline;
                canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f9, textPaint);
                if (i3 >= 31) {
                    textPaint.setShadowLayer(this.N, this.O, this.P, this.Q);
                }
                if (!this.f4459c) {
                    String strTrim = this.f4477m0.toString().trim();
                    if (strTrim.endsWith("…")) {
                        strTrim = strTrim.substring(0, strTrim.length() - 1);
                    }
                    String str = strTrim;
                    textPaint.setAlpha(alpha);
                    canvas.drawText(str, 0, Math.min(this.i0.getLineEnd(0), str.length()), 0.0f, f9, (Paint) textPaint);
                }
                canvas = canvas;
            }
            canvas.restoreToCount(iSave);
        }
    }

    public final float e() {
        float f = this.m;
        TextPaint textPaint = this.U;
        textPaint.setTextSize(f);
        textPaint.setTypeface(this.f4491w);
        textPaint.setLetterSpacing(this.f4465f0);
        return -textPaint.ascent();
    }

    public final int f(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.R;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public final void h(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f4493y;
            if (typeface != null) {
                this.f4492x = v4.f.a(configuration, typeface);
            }
            Typeface typeface2 = this.B;
            if (typeface2 != null) {
                this.A = v4.f.a(configuration, typeface2);
            }
            Typeface typeface3 = this.f4492x;
            if (typeface3 == null) {
                typeface3 = this.f4493y;
            }
            this.f4491w = typeface3;
            Typeface typeface4 = this.A;
            if (typeface4 == null) {
                typeface4 = this.B;
            }
            this.f4494z = typeface4;
            i(true);
        }
    }

    public final void i(boolean z4) {
        float fMeasureText;
        float f;
        StaticLayout staticLayout;
        ViewGroup viewGroup = this.f4455a;
        if ((viewGroup.getHeight() <= 0 || viewGroup.getWidth() <= 0) && !z4) {
            return;
        }
        c(1.0f, z4);
        CharSequence charSequence = this.H;
        TextPaint textPaint = this.T;
        if (charSequence != null && (staticLayout = this.i0) != null) {
            this.f4477m0 = TextUtils.ellipsize(charSequence, textPaint, staticLayout.getWidth(), this.F);
        }
        CharSequence charSequence2 = this.f4477m0;
        if (charSequence2 != null) {
            this.f4472j0 = textPaint.measureText(charSequence2, 0, charSequence2.length());
        } else {
            this.f4472j0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f4473k, this.I ? 1 : 0);
        int i3 = absoluteGravity & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        Rect rect = this.f4468h;
        if (i3 == 48) {
            this.f4486r = rect.top;
        } else if (i3 != 80) {
            this.f4486r = rect.centerY() - ((textPaint.descent() - textPaint.ascent()) / 2.0f);
        } else {
            this.f4486r = textPaint.ascent() + rect.bottom;
        }
        int i6 = absoluteGravity & 8388615;
        if (i6 == 1) {
            this.f4488t = rect.centerX() - (this.f4472j0 / 2.0f);
        } else if (i6 != 5) {
            this.f4488t = rect.left;
        } else {
            this.f4488t = rect.right - this.f4472j0;
        }
        c(0.0f, z4);
        StaticLayout staticLayout2 = this.i0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.i0;
        if (staticLayout3 == null || this.f4479n0 <= 1) {
            CharSequence charSequence3 = this.H;
            fMeasureText = charSequence3 != null ? textPaint.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        } else {
            fMeasureText = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.i0;
        this.f4482p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f4471j, this.I ? 1 : 0);
        int i7 = absoluteGravity2 & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        Rect rect2 = this.f4466g;
        if (i7 == 48) {
            this.f4484q = rect2.top;
        } else if (i7 != 80) {
            this.f4484q = rect2.centerY() - (height / 2.0f);
        } else {
            this.f4484q = textPaint.descent() + (rect2.bottom - height);
        }
        int i8 = absoluteGravity2 & 8388615;
        if (i8 == 1) {
            this.f4487s = rect2.centerX() - (fMeasureText / 2.0f);
        } else if (i8 != 5) {
            this.f4487s = rect2.left;
        } else {
            this.f4487s = rect2.right - fMeasureText;
        }
        Bitmap bitmap = this.K;
        if (bitmap != null) {
            bitmap.recycle();
            this.K = null;
        }
        q(this.f4457b);
        float f3 = this.f4457b;
        boolean z6 = this.f4459c;
        RectF rectF = this.f4470i;
        if (z6) {
            if (f3 < this.f4463e) {
                rect = rect2;
            }
            rectF.set(rect);
        } else {
            rectF.left = g(rect2.left, rect.left, f3, this.V);
            rectF.top = g(this.f4484q, this.f4486r, f3, this.V);
            rectF.right = g(rect2.right, rect.right, f3, this.V);
            rectF.bottom = g(rect2.bottom, rect.bottom, f3, this.V);
        }
        if (!this.f4459c) {
            this.f4489u = g(this.f4487s, this.f4488t, f3, this.V);
            this.f4490v = g(this.f4484q, this.f4486r, f3, this.V);
            q(f3);
            f = f3;
        } else if (f3 < this.f4463e) {
            this.f4489u = this.f4487s;
            this.f4490v = this.f4484q;
            q(0.0f);
            f = 0.0f;
        } else {
            this.f4489u = this.f4488t;
            this.f4490v = this.f4486r - Math.max(0, this.f);
            q(1.0f);
            f = 1.0f;
        }
        a1.a aVar = a4.a.f173b;
        this.f4474k0 = 1.0f - g(0.0f, 1.0f, 1.0f - f3, aVar);
        WeakHashMap weakHashMap = a1.f9068a;
        i0.k(viewGroup);
        this.f4476l0 = g(1.0f, 0.0f, f3, aVar);
        i0.k(viewGroup);
        ColorStateList colorStateList = this.f4480o;
        ColorStateList colorStateList2 = this.f4478n;
        if (colorStateList != colorStateList2) {
            textPaint.setColor(a(f(colorStateList2), f, f(this.f4480o)));
        } else {
            textPaint.setColor(f(colorStateList));
        }
        float f7 = this.f4465f0;
        float f8 = this.f4467g0;
        if (f7 != f8) {
            textPaint.setLetterSpacing(g(f8, f7, f3, aVar));
        } else {
            textPaint.setLetterSpacing(f7);
        }
        this.N = a4.a.a(this.f4458b0, this.X, f3);
        this.O = a4.a.a(this.f4460c0, this.Y, f3);
        this.P = a4.a.a(this.f4462d0, this.Z, f3);
        int iA = a(f(this.f4464e0), f3, f(this.f4456a0));
        this.Q = iA;
        textPaint.setShadowLayer(this.N, this.O, this.P, iA);
        if (this.f4459c) {
            int alpha = textPaint.getAlpha();
            float f9 = this.f4463e;
            textPaint.setAlpha((int) ((f3 <= f9 ? a4.a.b(1.0f, 0.0f, this.f4461d, f9, f3) : a4.a.b(0.0f, 1.0f, f9, 1.0f, f3)) * alpha));
        }
        i0.k(viewGroup);
    }

    public final void j(ColorStateList colorStateList) {
        if (this.f4480o == colorStateList && this.f4478n == colorStateList) {
            return;
        }
        this.f4480o = colorStateList;
        this.f4478n = colorStateList;
        i(false);
    }

    public final void k(int i3) {
        ViewGroup viewGroup = this.f4455a;
        v4.e eVar = new v4.e(viewGroup.getContext(), i3);
        ColorStateList colorStateList = eVar.f10655j;
        if (colorStateList != null) {
            this.f4480o = colorStateList;
        }
        float f = eVar.f10656k;
        if (f != 0.0f) {
            this.m = f;
        }
        ColorStateList colorStateList2 = eVar.f10647a;
        if (colorStateList2 != null) {
            this.f4456a0 = colorStateList2;
        }
        this.Y = eVar.f10651e;
        this.Z = eVar.f;
        this.X = eVar.f10652g;
        this.f4465f0 = eVar.f10654i;
        v4.b bVar = this.E;
        if (bVar != null) {
            bVar.f10640j = true;
        }
        a2.c cVar = new a2.c(13, this);
        eVar.a();
        this.E = new v4.b(cVar, eVar.f10658n);
        eVar.c(viewGroup.getContext(), this.E);
        i(false);
    }

    public final void l(int i3) {
        if (this.f4473k != i3) {
            this.f4473k = i3;
            i(false);
        }
    }

    public final boolean m(Typeface typeface) {
        v4.b bVar = this.E;
        if (bVar != null) {
            bVar.f10640j = true;
        }
        if (this.f4493y == typeface) {
            return false;
        }
        this.f4493y = typeface;
        Typeface typefaceA = v4.f.a(this.f4455a.getContext().getResources().getConfiguration(), typeface);
        this.f4492x = typefaceA;
        if (typefaceA == null) {
            typefaceA = this.f4493y;
        }
        this.f4491w = typefaceA;
        return true;
    }

    public final void n(int i3) {
        ViewGroup viewGroup = this.f4455a;
        v4.e eVar = new v4.e(viewGroup.getContext(), i3);
        ColorStateList colorStateList = eVar.f10655j;
        if (colorStateList != null) {
            this.f4478n = colorStateList;
        }
        float f = eVar.f10656k;
        if (f != 0.0f) {
            this.f4475l = f;
        }
        ColorStateList colorStateList2 = eVar.f10647a;
        if (colorStateList2 != null) {
            this.f4464e0 = colorStateList2;
        }
        this.f4460c0 = eVar.f10651e;
        this.f4462d0 = eVar.f;
        this.f4458b0 = eVar.f10652g;
        this.f4467g0 = eVar.f10654i;
        v4.b bVar = this.D;
        if (bVar != null) {
            bVar.f10640j = true;
        }
        a2.b bVar2 = new a2.b(14, this);
        eVar.a();
        this.D = new v4.b(bVar2, eVar.f10658n);
        eVar.c(viewGroup.getContext(), this.D);
        i(false);
    }

    public final boolean o(Typeface typeface) {
        v4.b bVar = this.D;
        if (bVar != null) {
            bVar.f10640j = true;
        }
        if (this.B == typeface) {
            return false;
        }
        this.B = typeface;
        Typeface typefaceA = v4.f.a(this.f4455a.getContext().getResources().getConfiguration(), typeface);
        this.A = typefaceA;
        if (typefaceA == null) {
            typefaceA = this.B;
        }
        this.f4494z = typefaceA;
        return true;
    }

    public final void p(float f) {
        float f3;
        float fC = m2.a.c(f, 0.0f, 1.0f);
        if (fC != this.f4457b) {
            this.f4457b = fC;
            boolean z4 = this.f4459c;
            Rect rect = this.f4468h;
            Rect rect2 = this.f4466g;
            RectF rectF = this.f4470i;
            if (z4) {
                if (fC < this.f4463e) {
                    rect = rect2;
                }
                rectF.set(rect);
            } else {
                rectF.left = g(rect2.left, rect.left, fC, this.V);
                rectF.top = g(this.f4484q, this.f4486r, fC, this.V);
                rectF.right = g(rect2.right, rect.right, fC, this.V);
                rectF.bottom = g(rect2.bottom, rect.bottom, fC, this.V);
            }
            if (!this.f4459c) {
                this.f4489u = g(this.f4487s, this.f4488t, fC, this.V);
                this.f4490v = g(this.f4484q, this.f4486r, fC, this.V);
                q(fC);
                f3 = fC;
            } else if (fC < this.f4463e) {
                this.f4489u = this.f4487s;
                this.f4490v = this.f4484q;
                q(0.0f);
                f3 = 0.0f;
            } else {
                this.f4489u = this.f4488t;
                this.f4490v = this.f4486r - Math.max(0, this.f);
                q(1.0f);
                f3 = 1.0f;
            }
            a1.a aVar = a4.a.f173b;
            this.f4474k0 = 1.0f - g(0.0f, 1.0f, 1.0f - fC, aVar);
            WeakHashMap weakHashMap = a1.f9068a;
            ViewGroup viewGroup = this.f4455a;
            i0.k(viewGroup);
            this.f4476l0 = g(1.0f, 0.0f, fC, aVar);
            i0.k(viewGroup);
            ColorStateList colorStateList = this.f4480o;
            ColorStateList colorStateList2 = this.f4478n;
            TextPaint textPaint = this.T;
            if (colorStateList != colorStateList2) {
                textPaint.setColor(a(f(colorStateList2), f3, f(this.f4480o)));
            } else {
                textPaint.setColor(f(colorStateList));
            }
            float f7 = this.f4465f0;
            float f8 = this.f4467g0;
            if (f7 != f8) {
                textPaint.setLetterSpacing(g(f8, f7, fC, aVar));
            } else {
                textPaint.setLetterSpacing(f7);
            }
            this.N = a4.a.a(this.f4458b0, this.X, fC);
            this.O = a4.a.a(this.f4460c0, this.Y, fC);
            this.P = a4.a.a(this.f4462d0, this.Z, fC);
            int iA = a(f(this.f4464e0), fC, f(this.f4456a0));
            this.Q = iA;
            textPaint.setShadowLayer(this.N, this.O, this.P, iA);
            if (this.f4459c) {
                int alpha = textPaint.getAlpha();
                float f9 = this.f4463e;
                textPaint.setAlpha((int) ((fC <= f9 ? a4.a.b(1.0f, 0.0f, this.f4461d, f9, fC) : a4.a.b(0.0f, 1.0f, f9, 1.0f, fC)) * alpha));
            }
            i0.k(viewGroup);
        }
    }

    public final void q(float f) {
        c(f, false);
        WeakHashMap weakHashMap = a1.f9068a;
        i0.k(this.f4455a);
    }
}
