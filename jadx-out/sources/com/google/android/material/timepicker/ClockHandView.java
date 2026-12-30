package com.google.android.material.timepicker;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import com.yscoco.lib.util.LicenseUtil;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ValueAnimator f5050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f5052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5054e;
    public final Paint f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f5055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5057i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5058j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f5059k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5060l;
    public int m;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.f5050a = new ValueAnimator();
        this.f5052c = new ArrayList();
        Paint paint = new Paint();
        this.f = paint;
        this.f5055g = new RectF();
        this.m = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3.a.m, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        no.nordicsemi.android.support.v18.scanner.b.f0(context, R.attr.motionDurationLong2, LicenseUtil.VALIDATE_SUCCESS);
        no.nordicsemi.android.support.v18.scanner.b.g0(context, R.attr.motionEasingEmphasizedInterpolator, a4.a.f173b);
        this.f5060l = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f5053d = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        Resources resources = getResources();
        this.f5056h = resources.getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.f5054e = resources.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = a1.f9068a;
        i0.s(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int a(int i3) {
        return i3 == 2 ? Math.round(this.f5060l * 0.66f) : this.f5060l;
    }

    public final void b(float f) {
        ValueAnimator valueAnimator = this.f5050a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f3 = f % 360.0f;
        this.f5057i = f3;
        this.f5059k = Math.toRadians(f3 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fA = a(this.m);
        float fCos = (((float) Math.cos(this.f5059k)) * fA) + width;
        float fSin = (fA * ((float) Math.sin(this.f5059k))) + height;
        float f7 = this.f5053d;
        this.f5055g.set(fCos - f7, fSin - f7, fCos + f7, fSin + f7);
        ArrayList arrayList = this.f5052c;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ClockFaceView clockFaceView = (ClockFaceView) ((d) obj);
            if (Math.abs(clockFaceView.f5048q - f3) > 0.001f) {
                clockFaceView.f5048q = f3;
                clockFaceView.f();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iA = a(this.m);
        float f = width;
        float f3 = iA;
        float fCos = (((float) Math.cos(this.f5059k)) * f3) + f;
        float f7 = height;
        float fSin = (f3 * ((float) Math.sin(this.f5059k))) + f7;
        Paint paint = this.f;
        paint.setStrokeWidth(0.0f);
        int i3 = this.f5053d;
        canvas.drawCircle(fCos, fSin, i3, paint);
        double dSin = Math.sin(this.f5059k);
        double d3 = iA - i3;
        paint.setStrokeWidth(this.f5056h);
        canvas.drawLine(f, f7, width + ((int) (Math.cos(this.f5059k) * d3)), height + ((int) (d3 * dSin)), paint);
        canvas.drawCircle(f, f7, this.f5054e, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        if (this.f5050a.isRunning()) {
            return;
        }
        b(this.f5057i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        boolean z6;
        int actionMasked = motionEvent.getActionMasked();
        float x6 = motionEvent.getX();
        float y6 = motionEvent.getY();
        boolean z7 = false;
        if (actionMasked == 0) {
            this.f5058j = false;
            z4 = true;
            z6 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z6 = this.f5058j;
            if (this.f5051b) {
                this.m = m2.a.p((float) (getWidth() / 2), (float) (getHeight() / 2), x6, y6) <= ((float) a(2)) + d0.f(getContext(), 12) ? 2 : 1;
            }
            z4 = false;
        } else {
            z6 = false;
            z4 = false;
        }
        boolean z8 = this.f5058j;
        int degrees = (int) Math.toDegrees(Math.atan2(y6 - (getHeight() / 2), x6 - (getWidth() / 2)));
        int i3 = degrees + 90;
        if (i3 < 0) {
            i3 = degrees + 450;
        }
        float f = i3;
        boolean z9 = this.f5057i != f;
        if (z4 && z9) {
            z7 = true;
        } else if (z9 || z6) {
            b(f);
            z7 = true;
        }
        this.f5058j = z8 | z7;
        return true;
    }
}
