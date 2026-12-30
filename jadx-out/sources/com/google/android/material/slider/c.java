package com.google.android.material.slider;

import a3.m;
import a3.n;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.internal.a0;
import com.google.android.material.internal.d0;
import com.umeng.analytics.pro.bc;
import com.yscoco.kanha.R;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;
import n0.l0;
import u3.f;
import y4.j;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends View {
    public int A;
    public int B;
    public int C;
    public int D;
    public final int E;
    public float F;
    public MotionEvent G;
    public boolean H;
    public float I;
    public float J;
    public ArrayList K;
    public int L;
    public int M;
    public float N;
    public float[] O;
    public boolean P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public ColorStateList V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4777a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f4778a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f4779b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public ColorStateList f4780b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f4781c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public ColorStateList f4782c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f4783d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public ColorStateList f4784d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f4785e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final j f4786e0;
    public final Paint f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Drawable f4787f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f4788g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public List f4789g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f4790h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f4791h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f4792i;
    public int i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f4795l;
    public final ArrayList m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4796n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ValueAnimator f4797o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f4798p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4799q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4800r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4801s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4802t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4803u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f4804v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f4805w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f4806x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4807y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4808z;

    public c(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_MaterialComponents_Slider), attributeSet, i3);
        this.f4794k = new ArrayList();
        this.f4795l = new ArrayList();
        this.m = new ArrayList();
        this.f4796n = false;
        this.H = false;
        this.K = new ArrayList();
        this.L = -1;
        this.M = -1;
        this.N = 0.0f;
        this.P = true;
        this.T = false;
        j jVar = new j();
        this.f4786e0 = jVar;
        this.f4789g0 = Collections.EMPTY_LIST;
        this.i0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f4777a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = new Paint();
        this.f4779b = paint2;
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint(1);
        this.f4781c = paint3;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.f4783d = paint4;
        paint4.setStyle(style2);
        Paint paint5 = new Paint();
        this.f4785e = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.f = paint6;
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        Resources resources = context2.getResources();
        this.f4806x = resources.getDimensionPixelSize(R.dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_side_padding);
        this.f4800r = dimensionPixelOffset;
        this.B = dimensionPixelOffset;
        this.f4801s = resources.getDimensionPixelSize(R.dimen.mtrl_slider_thumb_radius);
        this.f4802t = resources.getDimensionPixelSize(R.dimen.mtrl_slider_track_height);
        this.f4803u = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.f4804v = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.E = resources.getDimensionPixelSize(R.dimen.mtrl_slider_label_padding);
        d0.b(context2, attributeSet, i3, R.style.Widget_MaterialComponents_Slider);
        int[] iArr = z3.a.Y;
        d0.c(context2, attributeSet, iArr, i3, R.style.Widget_MaterialComponents_Slider, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i3, R.style.Widget_MaterialComponents_Slider);
        this.f4793j = typedArrayObtainStyledAttributes.getResourceId(8, R.style.Widget_MaterialComponents_Tooltip);
        this.I = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
        this.J = typedArrayObtainStyledAttributes.getFloat(4, 1.0f);
        setValues(Float.valueOf(this.I));
        this.N = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        this.f4805w = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(9, (float) Math.ceil(d0.f(getContext(), 48))));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(21);
        int i6 = zHasValue ? 21 : 23;
        int i7 = zHasValue ? 21 : 22;
        ColorStateList colorStateListQ = f.q(context2, typedArrayObtainStyledAttributes, i6);
        setTrackInactiveTintList(colorStateListQ == null ? c0.e.c(context2, R.color.material_slider_inactive_track_color) : colorStateListQ);
        ColorStateList colorStateListQ2 = f.q(context2, typedArrayObtainStyledAttributes, i7);
        setTrackActiveTintList(colorStateListQ2 == null ? c0.e.c(context2, R.color.material_slider_active_track_color) : colorStateListQ2);
        jVar.m(f.q(context2, typedArrayObtainStyledAttributes, 10));
        if (typedArrayObtainStyledAttributes.hasValue(13)) {
            setThumbStrokeColor(f.q(context2, typedArrayObtainStyledAttributes, 13));
        }
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(14, 0.0f));
        ColorStateList colorStateListQ3 = f.q(context2, typedArrayObtainStyledAttributes, 5);
        setHaloTintList(colorStateListQ3 == null ? c0.e.c(context2, R.color.material_slider_halo_color) : colorStateListQ3);
        this.P = typedArrayObtainStyledAttributes.getBoolean(20, true);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(15);
        int i8 = zHasValue2 ? 15 : 17;
        int i9 = zHasValue2 ? 15 : 16;
        ColorStateList colorStateListQ4 = f.q(context2, typedArrayObtainStyledAttributes, i8);
        setTickInactiveTintList(colorStateListQ4 == null ? c0.e.c(context2, R.color.material_slider_inactive_tick_marks_color) : colorStateListQ4);
        ColorStateList colorStateListQ5 = f.q(context2, typedArrayObtainStyledAttributes, i9);
        setTickActiveTintList(colorStateListQ5 == null ? c0.e.c(context2, R.color.material_slider_active_tick_marks_color) : colorStateListQ5);
        setThumbRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0));
        setHaloRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0));
        setThumbElevation(typedArrayObtainStyledAttributes.getDimension(11, 0.0f));
        setTrackHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(24, 0));
        setTickActiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(18, 0));
        setTickInactiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(19, 0));
        setLabelBehavior(typedArrayObtainStyledAttributes.getInt(7, 0));
        if (!typedArrayObtainStyledAttributes.getBoolean(0, true)) {
            setEnabled(false);
        }
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(true);
        setClickable(true);
        jVar.q(2);
        this.f4799q = ViewConfiguration.get(context2).getScaledTouchSlop();
        a aVar = new a(this);
        this.f4788g = aVar;
        a1.p(this, aVar);
        this.f4790h = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public final void a(Drawable drawable) {
        int i3 = this.C * 2;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, i3, i3);
        } else {
            float fMax = i3 / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    public final int b() {
        int i3 = this.f4807y / 2;
        int i6 = this.f4808z;
        return i3 + ((i6 == 1 || i6 == 3) ? ((e5.a) this.f4794k.get(0)).getIntrinsicHeight() : 0);
    }

    public final ValueAnimator c(boolean z4) {
        int iF0;
        TimeInterpolator timeInterpolatorG0;
        float fFloatValue = z4 ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z4 ? this.f4798p : this.f4797o;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z4 ? 1.0f : 0.0f);
        if (z4) {
            iF0 = no.nordicsemi.android.support.v18.scanner.b.f0(getContext(), R.attr.motionDurationMedium4, 83);
            timeInterpolatorG0 = no.nordicsemi.android.support.v18.scanner.b.g0(getContext(), R.attr.motionEasingEmphasizedInterpolator, a4.a.f176e);
        } else {
            iF0 = no.nordicsemi.android.support.v18.scanner.b.f0(getContext(), R.attr.motionDurationShort3, 117);
            timeInterpolatorG0 = no.nordicsemi.android.support.v18.scanner.b.g0(getContext(), R.attr.motionEasingEmphasizedAccelerateInterpolator, a4.a.f174c);
        }
        valueAnimatorOfFloat.setDuration(iF0);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorG0);
        valueAnimatorOfFloat.addUpdateListener(new b4.e(4, this));
        return valueAnimatorOfFloat;
    }

    public final void d(Canvas canvas, int i3, int i6, float f, Drawable drawable) {
        canvas.save();
        canvas.translate((this.B + ((int) (m(f) * i3))) - (drawable.getBounds().width() / 2.0f), i6 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f4788g.m(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.f4777a.setColor(f(this.f4784d0));
        this.f4779b.setColor(f(this.f4782c0));
        this.f4785e.setColor(f(this.f4780b0));
        this.f.setColor(f(this.f4778a0));
        ArrayList arrayList = this.f4794k;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            e5.a aVar = (e5.a) obj;
            if (aVar.isStateful()) {
                aVar.setState(getDrawableState());
            }
        }
        j jVar = this.f4786e0;
        if (jVar.isStateful()) {
            jVar.setState(getDrawableState());
        }
        int iF = f(this.V);
        Paint paint = this.f4783d;
        paint.setColor(iF);
        paint.setAlpha(63);
    }

    public final float[] e() {
        float fFloatValue = ((Float) Collections.max(getValues())).floatValue();
        float fFloatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.K.size() == 1) {
            fFloatValue2 = this.I;
        }
        float fM = m(fFloatValue2);
        float fM2 = m(fFloatValue);
        return i() ? new float[]{fM2, fM} : new float[]{fM, fM2};
    }

    public final int f(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final boolean g(float f) {
        double dDoubleValue = new BigDecimal(Float.toString(f)).divide(new BigDecimal(Float.toString(this.N)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f4788g.f10099k;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public abstract float getValueFrom();

    public abstract float getValueTo();

    public List<Float> getValues() {
        return new ArrayList(this.K);
    }

    public final boolean h(MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) != 3) {
            for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean i() {
        WeakHashMap weakHashMap = a1.f9068a;
        return j0.d(this) == 1;
    }

    public final void j() {
        if (this.N <= 0.0f) {
            return;
        }
        w();
        int iMin = Math.min((int) (((this.J - this.I) / this.N) + 1.0f), (this.S / (this.A * 2)) + 1);
        float[] fArr = this.O;
        if (fArr == null || fArr.length != iMin * 2) {
            this.O = new float[iMin * 2];
        }
        float f = this.S / (iMin - 1);
        for (int i3 = 0; i3 < iMin * 2; i3 += 2) {
            float[] fArr2 = this.O;
            fArr2[i3] = ((i3 / 2.0f) * f) + this.B;
            fArr2[i3 + 1] = b();
        }
    }

    public final boolean k(int i3) {
        int i6 = this.M;
        long j2 = ((long) i6) + ((long) i3);
        long size = this.K.size() - 1;
        if (j2 < 0) {
            j2 = 0;
        } else if (j2 > size) {
            j2 = size;
        }
        int i7 = (int) j2;
        this.M = i7;
        if (i7 == i6) {
            return false;
        }
        if (this.L != -1) {
            this.L = i7;
        }
        u();
        postInvalidate();
        return true;
    }

    public final void l(int i3) {
        if (i()) {
            i3 = i3 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i3;
        }
        k(i3);
    }

    public final float m(float f) {
        float f3 = this.I;
        float f7 = (f - f3) / (this.J - f3);
        return i() ? 1.0f - f7 : f7;
    }

    public final void n() {
        Iterator it = this.m.iterator();
        if (it.hasNext()) {
            throw n.d(it);
        }
    }

    public boolean o() {
        if (this.L == -1) {
            float f = this.f4791h0;
            if (i()) {
                f = 1.0f - f;
            }
            float f3 = this.J;
            float f7 = this.I;
            float fA = n.a(f3, f7, f, f7);
            float fM = (m(fA) * this.S) + this.B;
            this.L = 0;
            float fAbs = Math.abs(((Float) this.K.get(0)).floatValue() - fA);
            for (int i3 = 1; i3 < this.K.size(); i3++) {
                float fAbs2 = Math.abs(((Float) this.K.get(i3)).floatValue() - fA);
                float fM2 = (m(((Float) this.K.get(i3)).floatValue()) * this.S) + this.B;
                if (Float.compare(fAbs2, fAbs) > 1) {
                    break;
                }
                boolean z4 = !i() ? fM2 - fM >= 0.0f : fM2 - fM <= 0.0f;
                if (Float.compare(fAbs2, fAbs) < 0) {
                    this.L = i3;
                } else {
                    if (Float.compare(fAbs2, fAbs) != 0) {
                        continue;
                    } else {
                        if (Math.abs(fM2 - fM) < this.f4799q) {
                            this.L = -1;
                            return false;
                        }
                        if (z4) {
                            this.L = i3;
                        }
                    }
                }
                fAbs = fAbs2;
            }
            if (this.L == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ArrayList arrayList = this.f4794k;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            e5.a aVar = (e5.a) obj;
            ViewGroup viewGroupH = d0.h(this);
            if (viewGroupH == null) {
                aVar.getClass();
            } else {
                aVar.getClass();
                int[] iArr = new int[2];
                viewGroupH.getLocationOnScreen(iArr);
                aVar.I = iArr[0];
                viewGroupH.getWindowVisibleDisplayFrame(aVar.C);
                viewGroupH.addOnLayoutChangeListener(aVar.B);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        m mVar = this.f4792i;
        if (mVar != null) {
            removeCallbacks(mVar);
        }
        int i3 = 0;
        this.f4796n = false;
        ArrayList arrayList = this.f4794k;
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            e5.a aVar = (e5.a) obj;
            ViewGroup viewGroupH = d0.h(this);
            a2.b bVar = viewGroupH == null ? null : new a2.b(viewGroupH);
            if (bVar != null) {
                ((ViewOverlay) bVar.f65b).remove(aVar);
                ViewGroup viewGroupH2 = d0.h(this);
                if (viewGroupH2 == null) {
                    aVar.getClass();
                } else {
                    viewGroupH2.removeOnLayoutChangeListener(aVar.B);
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i3;
        if (this.U) {
            w();
            j();
        }
        super.onDraw(canvas);
        int iB = b();
        int i6 = this.S;
        float[] fArrE = e();
        int i7 = this.B;
        float f = i6;
        float f3 = (fArrE[1] * f) + i7;
        float f7 = i7 + i6;
        Paint paint = this.f4777a;
        if (f3 < f7) {
            float f8 = iB;
            canvas.drawLine(f3, f8, f7, f8, paint);
        }
        float f9 = this.B;
        int i8 = 0;
        float f10 = (fArrE[0] * f) + f9;
        if (f10 > f9) {
            float f11 = iB;
            canvas.drawLine(f9, f11, f10, f11, paint);
        }
        if (((Float) Collections.max(getValues())).floatValue() > this.I) {
            int i9 = this.S;
            float[] fArrE2 = e();
            float f12 = this.B;
            float f13 = i9;
            float f14 = (fArrE2[1] * f13) + f12;
            float f15 = (fArrE2[0] * f13) + f12;
            float f16 = iB;
            canvas.drawLine(f15, f16, f14, f16, this.f4779b);
        }
        if (this.P && this.N > 0.0f) {
            float[] fArrE3 = e();
            int iRound = Math.round(fArrE3[0] * ((this.O.length / 2) - 1));
            int iRound2 = Math.round(fArrE3[1] * ((this.O.length / 2) - 1));
            float[] fArr = this.O;
            int i10 = iRound * 2;
            Paint paint2 = this.f4785e;
            canvas.drawPoints(fArr, 0, i10, paint2);
            int i11 = iRound2 * 2;
            canvas.drawPoints(this.O, i10, i11 - i10, this.f);
            float[] fArr2 = this.O;
            canvas.drawPoints(fArr2, i11, fArr2.length - i11, paint2);
        }
        if ((this.H || isFocused()) && isEnabled()) {
            int i12 = this.S;
            if (!(getBackground() instanceof RippleDrawable)) {
                int iM = (int) ((m(((Float) this.K.get(this.M)).floatValue()) * i12) + this.B);
                if (Build.VERSION.SDK_INT < 28) {
                    int i13 = this.D;
                    canvas.clipRect(iM - i13, iB - i13, iM + i13, i13 + iB, Region.Op.UNION);
                }
                canvas.drawCircle(iM, iB, this.D, this.f4783d);
            }
        }
        if ((this.L != -1 || this.f4808z == 3) && isEnabled()) {
            if (this.f4808z != 2) {
                if (!this.f4796n) {
                    this.f4796n = true;
                    ValueAnimator valueAnimatorC = c(true);
                    this.f4797o = valueAnimatorC;
                    this.f4798p = null;
                    valueAnimatorC.start();
                }
                ArrayList arrayList = this.f4794k;
                Iterator it = arrayList.iterator();
                for (int i14 = 0; i14 < this.K.size() && it.hasNext(); i14++) {
                    if (i14 != this.M) {
                        p((e5.a) it.next(), ((Float) this.K.get(i14)).floatValue());
                    }
                }
                if (!it.hasNext()) {
                    throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(this.K.size())));
                }
                p((e5.a) it.next(), ((Float) this.K.get(this.M)).floatValue());
            }
        } else if (this.f4796n) {
            this.f4796n = false;
            ValueAnimator valueAnimatorC2 = c(false);
            this.f4798p = valueAnimatorC2;
            this.f4797o = null;
            valueAnimatorC2.addListener(new androidx.appcompat.widget.c(2, this));
            this.f4798p.start();
        }
        int i15 = this.S;
        while (i8 < this.K.size()) {
            float fFloatValue = ((Float) this.K.get(i8)).floatValue();
            Drawable drawable = this.f4787f0;
            if (drawable != null) {
                i3 = iB;
                d(canvas, i15, i3, fFloatValue, drawable);
            } else {
                i3 = iB;
                if (i8 < this.f4789g0.size()) {
                    d(canvas, i15, i3, fFloatValue, (Drawable) this.f4789g0.get(i8));
                } else {
                    if (!isEnabled()) {
                        canvas.drawCircle((m(fFloatValue) * i15) + this.B, i3, this.C, this.f4781c);
                    }
                    d(canvas, i15, i3, fFloatValue, this.f4786e0);
                }
            }
            i8++;
            iB = i3;
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z4, int i3, Rect rect) {
        super.onFocusChanged(z4, i3, rect);
        a aVar = this.f4788g;
        if (!z4) {
            this.L = -1;
            aVar.j(this.M);
            return;
        }
        if (i3 == 1) {
            k(Integer.MAX_VALUE);
        } else if (i3 == 2) {
            k(Integer.MIN_VALUE);
        } else if (i3 == 17) {
            l(Integer.MAX_VALUE);
        } else if (i3 == 66) {
            l(Integer.MIN_VALUE);
        }
        aVar.w(this.M);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i3, keyEvent);
        }
        if (this.K.size() == 1) {
            this.L = 0;
        }
        Float fValueOf = null;
        Boolean boolValueOf = null;
        if (this.L == -1) {
            if (i3 != 61) {
                if (i3 == 66) {
                    this.L = this.M;
                    postInvalidate();
                    boolValueOf = Boolean.TRUE;
                } else if (i3 == 81) {
                    k(1);
                    boolValueOf = Boolean.TRUE;
                } else if (i3 == 69) {
                    k(-1);
                    boolValueOf = Boolean.TRUE;
                } else if (i3 != 70) {
                    switch (i3) {
                        case 21:
                            l(-1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 22:
                            l(1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 23:
                            this.L = this.M;
                            postInvalidate();
                            boolValueOf = Boolean.TRUE;
                            break;
                    }
                } else {
                    k(1);
                    boolValueOf = Boolean.TRUE;
                }
            } else if (keyEvent.hasNoModifiers()) {
                boolValueOf = Boolean.valueOf(k(1));
            } else {
                boolValueOf = keyEvent.isShiftPressed() ? Boolean.valueOf(k(-1)) : Boolean.FALSE;
            }
            return boolValueOf != null ? boolValueOf.booleanValue() : super.onKeyDown(i3, keyEvent);
        }
        boolean zIsLongPress = this.T | keyEvent.isLongPress();
        this.T = zIsLongPress;
        float fRound = 1.0f;
        if (zIsLongPress) {
            float f = this.N;
            fRound = f != 0.0f ? f : 1.0f;
            float f3 = (this.J - this.I) / fRound;
            float f7 = 20;
            if (f3 > f7) {
                fRound *= Math.round(f3 / f7);
            }
        } else {
            float f8 = this.N;
            if (f8 != 0.0f) {
                fRound = f8;
            }
        }
        if (i3 == 21) {
            if (!i()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i3 == 22) {
            if (i()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i3 == 69) {
            fValueOf = Float.valueOf(-fRound);
        } else if (i3 == 70 || i3 == 81) {
            fValueOf = Float.valueOf(fRound);
        }
        if (fValueOf != null) {
            if (r(this.L, fValueOf.floatValue() + ((Float) this.K.get(this.L)).floatValue())) {
                u();
                postInvalidate();
            }
            return true;
        }
        if (i3 != 23) {
            if (i3 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return k(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return k(-1);
                }
                return false;
            }
            if (i3 != 66) {
                return super.onKeyDown(i3, keyEvent);
            }
        }
        this.L = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i3, KeyEvent keyEvent) {
        this.T = false;
        return super.onKeyUp(i3, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        int i7 = this.f4807y;
        int i8 = this.f4808z;
        super.onMeasure(i3, View.MeasureSpec.makeMeasureSpec(i7 + ((i8 == 1 || i8 == 3) ? ((e5.a) this.f4794k.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        BaseSlider$SliderState baseSlider$SliderState = (BaseSlider$SliderState) parcelable;
        super.onRestoreInstanceState(baseSlider$SliderState.getSuperState());
        this.I = baseSlider$SliderState.f4766a;
        this.J = baseSlider$SliderState.f4767b;
        q(baseSlider$SliderState.f4768c);
        this.N = baseSlider$SliderState.f4769d;
        if (baseSlider$SliderState.f4770e) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        BaseSlider$SliderState baseSlider$SliderState = new BaseSlider$SliderState(super.onSaveInstanceState());
        baseSlider$SliderState.f4766a = this.I;
        baseSlider$SliderState.f4767b = this.J;
        baseSlider$SliderState.f4768c = new ArrayList(this.K);
        baseSlider$SliderState.f4769d = this.N;
        baseSlider$SliderState.f4770e = hasFocus();
        return baseSlider$SliderState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i6, int i7, int i8) {
        this.S = Math.max(i3 - (this.B * 2), 0);
        j();
        u();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        Iterator it;
        float f;
        if (isEnabled()) {
            float x6 = motionEvent.getX();
            float f3 = (x6 - this.B) / this.S;
            this.f4791h0 = f3;
            float fMax = Math.max(0.0f, f3);
            this.f4791h0 = fMax;
            this.f4791h0 = Math.min(1.0f, fMax);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                int i3 = this.f4799q;
                if (actionMasked == 1) {
                    this.H = false;
                    motionEvent2 = this.G;
                    if (motionEvent2 != null && motionEvent2.getActionMasked() == 0) {
                        f = i3;
                        if (Math.abs(this.G.getX() - motionEvent.getX()) <= f && Math.abs(this.G.getY() - motionEvent.getY()) <= f && o()) {
                            n();
                        }
                    }
                    if (this.L != -1) {
                        s();
                        u();
                        this.L = -1;
                        it = this.m.iterator();
                        if (it.hasNext()) {
                            throw n.d(it);
                        }
                    }
                    invalidate();
                } else if (actionMasked == 2) {
                    if (!this.H) {
                        if (!h(motionEvent) || Math.abs(x6 - this.F) >= i3) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            n();
                        }
                    }
                    if (o()) {
                        this.H = true;
                        s();
                        u();
                        invalidate();
                    }
                } else if (actionMasked == 3) {
                    this.H = false;
                    motionEvent2 = this.G;
                    if (motionEvent2 != null) {
                        f = i3;
                        if (Math.abs(this.G.getX() - motionEvent.getX()) <= f) {
                            n();
                        }
                    }
                    if (this.L != -1) {
                        s();
                        u();
                        this.L = -1;
                        it = this.m.iterator();
                        if (it.hasNext()) {
                            throw n.d(it);
                        }
                    }
                    invalidate();
                }
            } else {
                this.F = x6;
                if (!h(motionEvent)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    if (o()) {
                        requestFocus();
                        this.H = true;
                        s();
                        u();
                        invalidate();
                        n();
                    }
                }
            }
            setPressed(this.H);
            this.G = MotionEvent.obtain(motionEvent);
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (i3 != 0) {
            ViewGroup viewGroupH = d0.h(this);
            a2.b bVar = viewGroupH == null ? null : new a2.b(viewGroupH);
            if (bVar == null) {
                return;
            }
            ArrayList arrayList = this.f4794k;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                ((ViewOverlay) bVar.f65b).remove((e5.a) obj);
            }
        }
    }

    public final void p(e5.a aVar, float f) {
        String str = String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
        if (!TextUtils.equals(aVar.f8422x, str)) {
            aVar.f8422x = str;
            aVar.A.f4453d = true;
            aVar.invalidateSelf();
        }
        int iM = (this.B + ((int) (m(f) * this.S))) - (aVar.getIntrinsicWidth() / 2);
        int iB = b() - (this.E + this.C);
        aVar.setBounds(iM, iB - aVar.getIntrinsicHeight(), aVar.getIntrinsicWidth() + iM, iB);
        Rect rect = new Rect(aVar.getBounds());
        com.google.android.material.internal.d.c(d0.h(this), this, rect);
        aVar.setBounds(rect);
        ViewGroup viewGroupH = d0.h(this);
        ((ViewOverlay) (viewGroupH == null ? null : new a2.b(viewGroupH)).f65b).add(aVar);
    }

    public final void q(ArrayList arrayList) {
        ViewGroup viewGroupH;
        int resourceId;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.K.size() == arrayList.size() && this.K.equals(arrayList)) {
            return;
        }
        this.K = arrayList;
        this.U = true;
        int i3 = 0;
        this.M = 0;
        u();
        ArrayList arrayList2 = this.f4794k;
        if (arrayList2.size() > this.K.size()) {
            List<e5.a> listSubList = arrayList2.subList(this.K.size(), arrayList2.size());
            for (e5.a aVar : listSubList) {
                WeakHashMap weakHashMap = a1.f9068a;
                if (l0.b(this)) {
                    ViewGroup viewGroupH2 = d0.h(this);
                    a2.b bVar = viewGroupH2 == null ? null : new a2.b(viewGroupH2);
                    if (bVar != null) {
                        ((ViewOverlay) bVar.f65b).remove(aVar);
                        ViewGroup viewGroupH3 = d0.h(this);
                        if (viewGroupH3 == null) {
                            aVar.getClass();
                        } else {
                            viewGroupH3.removeOnLayoutChangeListener(aVar.B);
                        }
                    }
                }
            }
            listSubList.clear();
        }
        while (arrayList2.size() < this.K.size()) {
            Context context = getContext();
            int i6 = this.f4793j;
            e5.a aVar2 = new e5.a(context, i6);
            TypedArray typedArrayM = d0.m(aVar2.f8423y, null, z3.a.f11174h0, 0, i6, new int[0]);
            Context context2 = aVar2.f8423y;
            aVar2.H = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_tooltip_arrowSize);
            y4.n nVarG = aVar2.f10934a.f10917a.g();
            nVarG.f10966k = aVar2.x();
            aVar2.setShapeAppearanceModel(nVarG.a());
            CharSequence text = typedArrayM.getText(6);
            boolean zEquals = TextUtils.equals(aVar2.f8422x, text);
            a0 a0Var = aVar2.A;
            if (!zEquals) {
                aVar2.f8422x = text;
                a0Var.f4453d = true;
                aVar2.invalidateSelf();
            }
            v4.e eVar = (!typedArrayM.hasValue(0) || (resourceId = typedArrayM.getResourceId(0, 0)) == 0) ? null : new v4.e(context2, resourceId);
            if (eVar != null && typedArrayM.hasValue(1)) {
                eVar.f10655j = f.q(context2, typedArrayM, 1);
            }
            a0Var.b(eVar, context2);
            TypedValue typedValueE = o3.e.E(context2, R.attr.colorOnBackground, e5.a.class.getCanonicalName());
            int i7 = typedValueE.resourceId;
            int iA = i7 != 0 ? c0.d.a(context2, i7) : typedValueE.data;
            TypedValue typedValueE2 = o3.e.E(context2, android.R.attr.colorBackground, e5.a.class.getCanonicalName());
            int i8 = typedValueE2.resourceId;
            aVar2.m(ColorStateList.valueOf(typedArrayM.getColor(7, e0.a.c(e0.a.e(iA, 153), e0.a.e(i8 != 0 ? c0.d.a(context2, i8) : typedValueE2.data, 229)))));
            TypedValue typedValueE3 = o3.e.E(context2, R.attr.colorSurface, e5.a.class.getCanonicalName());
            int i9 = typedValueE3.resourceId;
            aVar2.r(ColorStateList.valueOf(i9 != 0 ? c0.d.a(context2, i9) : typedValueE3.data));
            aVar2.D = typedArrayM.getDimensionPixelSize(2, 0);
            aVar2.E = typedArrayM.getDimensionPixelSize(4, 0);
            aVar2.F = typedArrayM.getDimensionPixelSize(5, 0);
            aVar2.G = typedArrayM.getDimensionPixelSize(3, 0);
            typedArrayM.recycle();
            arrayList2.add(aVar2);
            WeakHashMap weakHashMap2 = a1.f9068a;
            if (l0.b(this) && (viewGroupH = d0.h(this)) != null) {
                int[] iArr = new int[2];
                viewGroupH.getLocationOnScreen(iArr);
                aVar2.I = iArr[0];
                viewGroupH.getWindowVisibleDisplayFrame(aVar2.C);
                viewGroupH.addOnLayoutChangeListener(aVar2.B);
            }
        }
        int i10 = arrayList2.size() == 1 ? 0 : 1;
        int size = arrayList2.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList2.get(i11);
            i11++;
            ((e5.a) obj).s(i10);
        }
        ArrayList arrayList3 = this.f4795l;
        int size2 = arrayList3.size();
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            if (obj2 != null) {
                throw new ClassCastException();
            }
            Iterator it = this.K.iterator();
            if (it.hasNext()) {
                ((Float) it.next()).getClass();
                throw null;
            }
        }
        postInvalidate();
    }

    public final boolean r(int i3, float f) {
        this.M = i3;
        if (Math.abs(f - ((Float) this.K.get(i3)).floatValue()) < 1.0E-4d) {
            return false;
        }
        float minSeparation = getMinSeparation();
        if (this.i0 == 0) {
            if (minSeparation == 0.0f) {
                minSeparation = 0.0f;
            } else {
                float f3 = (minSeparation - this.B) / this.S;
                float f7 = this.I;
                minSeparation = n.a(f7, this.J, f3, f7);
            }
        }
        if (i()) {
            minSeparation = -minSeparation;
        }
        int i6 = i3 + 1;
        int i7 = i3 - 1;
        this.K.set(i3, Float.valueOf(m2.a.c(f, i7 < 0 ? this.I : minSeparation + ((Float) this.K.get(i7)).floatValue(), i6 >= this.K.size() ? this.J : ((Float) this.K.get(i6)).floatValue() - minSeparation)));
        Iterator it = this.f4795l.iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            ((Float) this.K.get(i3)).getClass();
            throw null;
        }
        AccessibilityManager accessibilityManager = this.f4790h;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            Runnable runnable = this.f4792i;
            if (runnable == null) {
                this.f4792i = new m(this);
            } else {
                removeCallbacks(runnable);
            }
            m mVar = this.f4792i;
            mVar.f122b = i3;
            postDelayed(mVar, 200L);
        }
        return true;
    }

    public final void s() {
        double dRound;
        float f = this.f4791h0;
        float f3 = this.N;
        if (f3 > 0.0f) {
            int i3 = (int) ((this.J - this.I) / f3);
            dRound = ((double) Math.round(f * i3)) / ((double) i3);
        } else {
            dRound = f;
        }
        if (i()) {
            dRound = 1.0d - dRound;
        }
        float f7 = this.J;
        float f8 = this.I;
        r(this.L, (float) ((dRound * ((double) (f7 - f8))) + ((double) f8)));
    }

    public void setActiveThumbIndex(int i3) {
        this.L = i3;
    }

    public void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            drawableArr[i3] = getResources().getDrawable(iArr[i3]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        setLayerType(z4 ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i3) {
        if (i3 < 0 || i3 >= this.K.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.M = i3;
        this.f4788g.w(i3);
        postInvalidate();
    }

    public void setHaloRadius(int i3) {
        if (i3 == this.D) {
            return;
        }
        this.D = i3;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setRadius(this.D);
        } else {
            postInvalidate();
        }
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.V)) {
            return;
        }
        this.V = colorStateList;
        Drawable background = getBackground();
        if ((getBackground() instanceof RippleDrawable) && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        int iF = f(colorStateList);
        Paint paint = this.f4783d;
        paint.setColor(iF);
        paint.setAlpha(63);
        invalidate();
    }

    public abstract void setLabelBehavior(int i3);

    public void setSeparationUnit(int i3) {
        this.i0 = i3;
        this.U = true;
        postInvalidate();
    }

    public void setStepSize(float f) {
        if (f >= 0.0f) {
            if (this.N != f) {
                this.N = f;
                this.U = true;
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("The stepSize(" + f + ") must be 0, or a factor of the valueFrom(" + this.I + ")-valueTo(" + this.J + ") range");
    }

    public abstract void setThumbElevation(float f);

    public void setThumbRadius(int i3) {
        if (i3 == this.C) {
            return;
        }
        this.C = i3;
        y4.f fVar = new y4.f(0);
        y4.f fVar2 = new y4.f(0);
        y4.f fVar3 = new y4.f(0);
        y4.f fVar4 = new y4.f(0);
        float f = this.C;
        m2.a aVarQ = no.nordicsemi.android.support.v18.scanner.b.q(0);
        y4.a aVar = new y4.a(f);
        y4.a aVar2 = new y4.a(f);
        y4.a aVar3 = new y4.a(f);
        y4.a aVar4 = new y4.a(f);
        p pVar = new p();
        pVar.f10968a = aVarQ;
        pVar.f10969b = aVarQ;
        pVar.f10970c = aVarQ;
        pVar.f10971d = aVarQ;
        pVar.f10972e = aVar;
        pVar.f = aVar2;
        pVar.f10973g = aVar3;
        pVar.f10974h = aVar4;
        pVar.f10975i = fVar;
        pVar.f10976j = fVar2;
        pVar.f10977k = fVar3;
        pVar.f10978l = fVar4;
        j jVar = this.f4786e0;
        jVar.setShapeAppearanceModel(pVar);
        int i6 = this.C * 2;
        jVar.setBounds(0, 0, i6, i6);
        Drawable drawable = this.f4787f0;
        if (drawable != null) {
            a(drawable);
        }
        Iterator it = this.f4789g0.iterator();
        while (it.hasNext()) {
            a((Drawable) it.next());
        }
        v();
    }

    public abstract void setThumbStrokeColor(ColorStateList colorStateList);

    public abstract void setThumbStrokeWidth(float f);

    public abstract void setTickActiveRadius(int i3);

    public abstract void setTickActiveTintList(ColorStateList colorStateList);

    public abstract void setTickInactiveRadius(int i3);

    public abstract void setTickInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackActiveTintList(ColorStateList colorStateList);

    public abstract void setTrackHeight(int i3);

    public abstract void setTrackInactiveTintList(ColorStateList colorStateList);

    public void setValues(Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        q(arrayList);
    }

    public final void t(int i3, Rect rect) {
        int iM = this.B + ((int) (m(getValues().get(i3).floatValue()) * this.S));
        int iB = b();
        int i6 = this.C;
        int i7 = this.f4805w;
        if (i6 <= i7) {
            i6 = i7;
        }
        int i8 = i6 / 2;
        rect.set(iM - i8, iB - i8, iM + i8, iB + i8);
    }

    public final void u() {
        if (!(getBackground() instanceof RippleDrawable) || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iM = (int) ((m(((Float) this.K.get(this.M)).floatValue()) * this.S) + this.B);
            int iB = b();
            int i3 = this.D;
            f0.b.f(background, iM - i3, iB - i3, iM + i3, iB + i3);
        }
    }

    public final void v() {
        boolean z4;
        int iMax = Math.max(this.f4806x, Math.max(this.A + getPaddingBottom() + getPaddingTop(), getPaddingBottom() + getPaddingTop() + (this.C * 2)));
        boolean z6 = true;
        if (iMax == this.f4807y) {
            z4 = false;
        } else {
            this.f4807y = iMax;
            z4 = true;
        }
        int iMax2 = Math.max(Math.max(Math.max(this.C - this.f4801s, 0), Math.max((this.A - this.f4802t) / 2, 0)), Math.max(Math.max(this.Q - this.f4803u, 0), Math.max(this.R - this.f4804v, 0))) + this.f4800r;
        if (this.B == iMax2) {
            z6 = false;
        } else {
            this.B = iMax2;
            WeakHashMap weakHashMap = a1.f9068a;
            if (l0.c(this)) {
                this.S = Math.max(getWidth() - (this.B * 2), 0);
                j();
            }
        }
        if (z4) {
            requestLayout();
        } else if (z6) {
            postInvalidate();
        }
    }

    public final void w() {
        if (this.U) {
            float f = this.I;
            float f3 = this.J;
            if (f >= f3) {
                throw new IllegalStateException("valueFrom(" + this.I + ") must be smaller than valueTo(" + this.J + ")");
            }
            if (f3 <= f) {
                throw new IllegalStateException("valueTo(" + this.J + ") must be greater than valueFrom(" + this.I + ")");
            }
            if (this.N > 0.0f && !g(f3 - f)) {
                throw new IllegalStateException("The stepSize(" + this.N + ") must be 0, or a factor of the valueFrom(" + this.I + ")-valueTo(" + this.J + ") range");
            }
            ArrayList arrayList = this.K;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                Float f7 = (Float) obj;
                if (f7.floatValue() < this.I || f7.floatValue() > this.J) {
                    throw new IllegalStateException("Slider value(" + f7 + ") must be greater or equal to valueFrom(" + this.I + "), and lower or equal to valueTo(" + this.J + ")");
                }
                if (this.N > 0.0f && !g(f7.floatValue() - this.I)) {
                    float f8 = this.I;
                    float f9 = this.N;
                    throw new IllegalStateException("Value(" + f7 + ") must be equal to valueFrom(" + f8 + ") plus a multiple of stepSize(" + f9 + ") when using stepSize(" + f9 + ")");
                }
            }
            float minSeparation = getMinSeparation();
            if (minSeparation < 0.0f) {
                throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal to 0");
            }
            float f10 = this.N;
            if (f10 > 0.0f && minSeparation > 0.0f) {
                if (this.i0 != 1) {
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") cannot be set as a dimension when using stepSize(" + this.N + ")");
                }
                if (minSeparation < f10 || !g(minSeparation)) {
                    float f11 = this.N;
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal and a multiple of stepSize(" + f11 + ") when using stepSize(" + f11 + ")");
                }
            }
            float f12 = this.N;
            if (f12 != 0.0f) {
                if (((int) f12) != f12) {
                    Log.w(bc.aL, "Floating point value used for stepSize(" + f12 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
                float f13 = this.I;
                if (((int) f13) != f13) {
                    Log.w(bc.aL, "Floating point value used for valueFrom(" + f13 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
                float f14 = this.J;
                if (((int) f14) != f14) {
                    Log.w(bc.aL, "Floating point value used for valueTo(" + f14 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
            }
            this.U = false;
        }
    }

    public void setValues(List<Float> list) {
        q(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.f4787f0 = null;
        this.f4789g0 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            List list = this.f4789g0;
            Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
            a(drawableNewDrawable);
            list.add(drawableNewDrawable);
        }
        postInvalidate();
    }
}
