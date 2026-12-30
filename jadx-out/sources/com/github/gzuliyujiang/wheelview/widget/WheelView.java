package com.github.gzuliyujiang.wheelview.widget;

import a3.n;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import com.yscoco.kanha.R;
import com.yscoco.lib.util.LicenseUtil;
import java.util.ArrayList;
import java.util.List;
import v2.a;
import v2.b;
import v2.c;

/* JADX INFO: loaded from: classes.dex */
public class WheelView extends View implements Runnable {
    public int A;
    public final Handler B;
    public final Paint C;
    public final Scroller D;
    public VelocityTracker E;
    public a F;
    public final Rect G;
    public final Rect H;
    public final Rect I;
    public final Rect J;
    public final Camera K;
    public final Matrix L;
    public final Matrix M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f3325a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f3326a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f3327b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f3328b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3329c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f3330c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3331d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f3332d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3333e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f3334e0;
    public int f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f3335f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f3336g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f3337g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3338h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f3339h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3340i;
    public final int i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3341j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int f3342j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3343k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f3344k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3345l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f3346l0;
    public float m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f3347m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3348n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3349o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3350p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3351q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3352r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3353s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3354t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3355u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3356v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3357w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3358x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3359y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3360z;

    public WheelView(Context context) {
        this(context, null);
    }

    public final void a() {
        if (this.f3356v || this.f3340i != 0) {
            Rect rect = this.G;
            int i3 = rect.left;
            int i6 = this.f3330c0;
            int i7 = this.T;
            this.J.set(i3, i6 - i7, rect.right, i6 + i7);
        }
    }

    public final int b(int i3) {
        if (Math.abs(i3) > this.T) {
            return (this.f3335f0 < 0 ? -this.S : this.S) - i3;
        }
        return i3 * (-1);
    }

    public final void c() {
        int i3 = this.f3353s;
        Rect rect = this.G;
        if (i3 == 1) {
            this.f3332d0 = rect.left;
        } else if (i3 != 2) {
            this.f3332d0 = this.f3328b0;
        } else {
            this.f3332d0 = rect.right;
        }
        float f = this.f3330c0;
        Paint paint = this.C;
        this.f3334e0 = (int) (f - ((paint.descent() + paint.ascent()) / 2.0f));
    }

    public final void d() {
        int itemCount;
        int i3 = this.f3333e;
        int i6 = this.S;
        int i7 = i3 * i6;
        if (this.f3358x) {
            itemCount = Integer.MIN_VALUE;
        } else {
            itemCount = ((getItemCount() - 1) * (-i6)) + i7;
        }
        this.V = itemCount;
        if (this.f3358x) {
            i7 = Integer.MAX_VALUE;
        }
        this.f3326a0 = i7;
    }

    public final void e() {
        if (this.f3355u) {
            int i3 = this.f3359y ? this.A : 0;
            int i6 = (int) (this.m / 2.0f);
            int i7 = this.f3330c0;
            int i8 = this.T;
            int i9 = i7 + i8 + i3;
            int i10 = (i7 - i8) - i3;
            Rect rect = this.G;
            this.H.set(rect.left, i9 - i6, rect.right, i9 + i6);
            this.I.set(rect.left, i10 - i6, rect.right, i10 + i6);
        }
    }

    public final void f() {
        this.R = 0;
        this.Q = 0;
        boolean z4 = this.f3354t;
        Paint paint = this.C;
        if (z4) {
            this.Q = (int) paint.measureText(h(0));
        } else if (TextUtils.isEmpty(this.f3336g)) {
            int itemCount = getItemCount();
            for (int i3 = 0; i3 < itemCount; i3++) {
                this.Q = Math.max(this.Q, (int) paint.measureText(h(i3)));
            }
        } else {
            this.Q = (int) paint.measureText(this.f3336g);
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        this.R = (int) (fontMetrics.bottom - fontMetrics.top);
    }

    public final void g(Canvas canvas, int i3, float f) {
        int length;
        int measuredWidth = getMeasuredWidth();
        Paint paint = this.C;
        float fMeasureText = paint.measureText("...");
        int itemCount = getItemCount();
        String strH = "";
        if (this.f3358x) {
            if (itemCount != 0) {
                int i6 = i3 % itemCount;
                if (i6 < 0) {
                    i6 += itemCount;
                }
                strH = h(i6);
            }
        } else if (i3 >= 0 && i3 < itemCount) {
            strH = h(i3);
        }
        boolean z4 = false;
        while ((paint.measureText(strH) + fMeasureText) - measuredWidth > 0.0f && (length = strH.length()) > 1) {
            strH = strH.substring(0, length - 1);
            z4 = true;
        }
        if (z4) {
            strH = n.y(strH, "...");
        }
        canvas.drawText(strH, this.f3332d0, f, paint);
    }

    public <T> T getCurrentItem() {
        return (T) j(this.f);
    }

    public int getCurrentPosition() {
        return this.f;
    }

    public int getCurtainColor() {
        return this.f3349o;
    }

    public int getCurtainCorner() {
        return this.f3350p;
    }

    public float getCurtainRadius() {
        return this.f3351q;
    }

    public int getCurvedIndicatorSpace() {
        return this.A;
    }

    public int getCurvedMaxAngle() {
        return this.f3360z;
    }

    public List<?> getData() {
        return this.f3325a;
    }

    public int getIndicatorColor() {
        return this.f3348n;
    }

    public float getIndicatorSize() {
        return this.m;
    }

    public int getItemCount() {
        return this.f3325a.size();
    }

    public int getItemSpace() {
        return this.f3352r;
    }

    public String getMaxWidthText() {
        return this.f3336g;
    }

    public boolean getSelectedTextBold() {
        return this.f3345l;
    }

    public int getSelectedTextColor() {
        return this.f3340i;
    }

    public float getSelectedTextSize() {
        return this.f3343k;
    }

    public int getTextAlign() {
        return this.f3353s;
    }

    public int getTextColor() {
        return this.f3338h;
    }

    public float getTextSize() {
        return this.f3341j;
    }

    public Typeface getTypeface() {
        return this.C.getTypeface();
    }

    public int getVisibleItemCount() {
        return this.f3331d;
    }

    public final String h(int i3) {
        Object objJ = j(i3);
        if (objJ == null) {
            return "";
        }
        if (objJ instanceof b) {
            return ((b) objJ).a();
        }
        c cVar = this.f3327b;
        return cVar != null ? cVar.m(objJ) : objJ.toString();
    }

    public ArrayList i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("贵州穿青人");
        arrayList.add("大定府羡民");
        arrayList.add("不在五十六个民族之内");
        arrayList.add("已识别待定民族");
        arrayList.add("穿青山魈人马");
        arrayList.add("李裕江");
        return arrayList;
    }

    public final Object j(int i3) {
        int i6;
        int size = this.f3325a.size();
        if (size != 0 && (i6 = (i3 + size) % size) >= 0 && i6 <= size - 1) {
            return this.f3325a.get(i6);
        }
        return null;
    }

    public final void k(Context context, AttributeSet attributeSet, int i3, int i6) {
        float f = context.getResources().getDisplayMetrics().density;
        float f3 = context.getResources().getDisplayMetrics().scaledDensity;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u2.a.f10521a, i3, i6);
        this.f3331d = typedArrayObtainStyledAttributes.getInt(21, 5);
        this.f3354t = typedArrayObtainStyledAttributes.getBoolean(20, false);
        this.f3336g = typedArrayObtainStyledAttributes.getString(19);
        this.f3338h = typedArrayObtainStyledAttributes.getColor(15, -7829368);
        this.f3340i = typedArrayObtainStyledAttributes.getColor(16, -16777216);
        float dimension = typedArrayObtainStyledAttributes.getDimension(17, f3 * 15.0f);
        this.f3341j = dimension;
        this.f3343k = typedArrayObtainStyledAttributes.getDimension(18, dimension);
        this.f3345l = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f3353s = typedArrayObtainStyledAttributes.getInt(13, 0);
        this.f3352r = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, (int) (20.0f * f));
        this.f3358x = typedArrayObtainStyledAttributes.getBoolean(8, false);
        this.f3355u = typedArrayObtainStyledAttributes.getBoolean(10, true);
        this.f3348n = typedArrayObtainStyledAttributes.getColor(9, -3552823);
        float f7 = f * 1.0f;
        this.m = typedArrayObtainStyledAttributes.getDimension(11, f7);
        this.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, (int) f7);
        this.f3356v = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.f3349o = typedArrayObtainStyledAttributes.getColor(1, -1);
        this.f3350p = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f3351q = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        this.f3357w = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.f3359y = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.f3360z = typedArrayObtainStyledAttributes.getInteger(7, 90);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void l() {
        int i3 = this.f3338h;
        Paint paint = this.C;
        paint.setColor(i3);
        paint.setTextSize(this.f3341j);
        paint.setFakeBoldText(false);
        paint.setStyle(Paint.Style.FILL);
    }

    public final void m(int i3) {
        int iMax = Math.max(Math.min(i3, getItemCount() - 1), 0);
        this.f3335f0 = 0;
        this.f3329c = j(iMax);
        this.f3333e = iMax;
        this.f = iMax;
        n();
        d();
        e();
        a();
        requestLayout();
        invalidate();
    }

    public final void n() {
        int i3 = this.f3353s;
        Paint paint = this.C;
        if (i3 == 1) {
            paint.setTextAlign(Paint.Align.LEFT);
        } else if (i3 != 2) {
            paint.setTextAlign(Paint.Align.CENTER);
        } else {
            paint.setTextAlign(Paint.Align.RIGHT);
        }
    }

    public final void o() {
        int i3 = this.f3331d;
        if (i3 < 2) {
            throw new ArithmeticException("Visible item count can not be less than 2");
        }
        if (i3 % 2 == 0) {
            this.f3331d = i3 + 1;
        }
        int i6 = this.f3331d + 2;
        this.O = i6;
        this.P = i6 / 2;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i3;
        float f;
        boolean z4;
        int i6;
        int i7;
        float[] fArr;
        a aVar = this.F;
        if (aVar != null) {
            aVar.c();
        }
        if (this.S - this.P <= 0) {
            return;
        }
        boolean z6 = this.f3356v;
        int i8 = 1;
        int i9 = 2;
        int i10 = 0;
        Rect rect = this.J;
        Paint paint = this.C;
        if (z6) {
            paint.setColor(this.f3349o);
            paint.setStyle(Paint.Style.FILL);
            if (this.f3351q > 0.0f) {
                Path path = new Path();
                int i11 = this.f3350p;
                if (i11 == 1) {
                    float f3 = this.f3351q;
                    fArr = new float[]{f3, f3, f3, f3, f3, f3, f3, f3};
                } else if (i11 == 2) {
                    float f7 = this.f3351q;
                    fArr = new float[]{f7, f7, f7, f7, 0.0f, 0.0f, 0.0f, 0.0f};
                } else if (i11 == 3) {
                    float f8 = this.f3351q;
                    fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f8, f8, f8, f8};
                } else if (i11 == 4) {
                    float f9 = this.f3351q;
                    fArr = new float[]{f9, f9, 0.0f, 0.0f, 0.0f, 0.0f, f9, f9};
                } else if (i11 != 5) {
                    fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                } else {
                    float f10 = this.f3351q;
                    fArr = new float[]{0.0f, 0.0f, f10, f10, f10, f10, 0.0f, 0.0f};
                }
                path.addRoundRect(new RectF(rect), fArr, Path.Direction.CCW);
                canvas.drawPath(path, paint);
            } else {
                canvas.drawRect(rect, paint);
            }
        }
        if (this.f3355u) {
            paint.setColor(this.f3348n);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRect(this.H, paint);
            canvas.drawRect(this.I, paint);
        }
        int i12 = (this.f3335f0 * (-1)) / this.S;
        int i13 = this.P;
        int i14 = i12 - i13;
        int i15 = this.f3333e + i14;
        int i16 = i13 * (-1);
        while (i15 < this.f3333e + i14 + this.O) {
            l();
            int i17 = i15 == (this.O / i9) + (this.f3333e + i14) ? i8 : i10;
            int i18 = this.f3334e0;
            int i19 = this.S;
            int i20 = (this.f3335f0 % i19) + (i16 * i19) + i18;
            int iAbs = Math.abs(i18 - i20);
            int i21 = this.f3334e0;
            Rect rect2 = this.G;
            int i22 = rect2.top;
            float f11 = (((i21 - iAbs) - i22) * 1.0f) / (i21 - i22);
            if (i20 > i21) {
                i3 = i8;
            } else {
                i3 = i20 < i21 ? -1 : 0;
            }
            float f12 = -(1.0f - f11);
            int i23 = this.f3360z;
            float f13 = i23;
            float f14 = f12 * f13 * i3;
            float fMin = -i23;
            if (f14 >= fMin) {
                fMin = Math.min(f14, f13);
            }
            double d3 = fMin;
            float fSin = (((float) Math.sin(Math.toRadians(d3))) / ((float) Math.sin(Math.toRadians(this.f3360z)))) * this.U;
            boolean z7 = this.f3359y;
            int i24 = i14;
            Matrix matrix = this.L;
            if (z7) {
                int i25 = this.f3328b0;
                f = fSin;
                int i26 = this.f3353s;
                if (i26 != 1) {
                    i7 = i26 != 2 ? i25 : rect2.right;
                } else {
                    i7 = rect2.left;
                }
                float f15 = this.f3330c0 - f;
                Camera camera = this.K;
                camera.save();
                camera.rotateX(fMin);
                camera.getMatrix(matrix);
                camera.restore();
                float f16 = -i7;
                float f17 = -f15;
                matrix.preTranslate(f16, f17);
                float f18 = i7;
                matrix.postTranslate(f18, f15);
                camera.save();
                float fCos = (int) (((double) this.U) - (Math.cos(Math.toRadians(d3)) * ((double) this.U)));
                z4 = false;
                camera.translate(0.0f, 0.0f, fCos);
                Matrix matrix2 = this.M;
                camera.getMatrix(matrix2);
                camera.restore();
                matrix2.preTranslate(f16, f17);
                matrix2.postTranslate(f18, f15);
                matrix.postConcat(matrix2);
            } else {
                f = fSin;
                z4 = false;
            }
            if (this.f3357w) {
                int i27 = this.f3334e0;
                i6 = 0;
                paint.setAlpha(Math.max((int) ((((i27 - iAbs) * 1.0f) / i27) * 255.0f), 0));
            } else {
                i6 = 0;
            }
            float f19 = this.f3359y ? this.f3334e0 - f : i20;
            int i28 = this.f3340i;
            if (i28 == 0) {
                canvas.save();
                canvas.clipRect(rect2);
                if (this.f3359y) {
                    canvas.concat(matrix);
                }
                g(canvas, i15, f19);
                canvas.restore();
            } else if (this.f3341j == this.f3343k && !this.f3345l) {
                canvas.save();
                if (this.f3359y) {
                    canvas.concat(matrix);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    canvas.clipOutRect(rect);
                } else {
                    canvas.clipRect(rect, Region.Op.DIFFERENCE);
                }
                g(canvas, i15, f19);
                canvas.restore();
                paint.setColor(this.f3340i);
                canvas.save();
                if (this.f3359y) {
                    canvas.concat(matrix);
                }
                canvas.clipRect(rect);
                g(canvas, i15, f19);
                canvas.restore();
            } else if (i17 == 0) {
                canvas.save();
                if (this.f3359y) {
                    canvas.concat(matrix);
                }
                g(canvas, i15, f19);
                canvas.restore();
            } else {
                paint.setColor(i28);
                paint.setTextSize(this.f3343k);
                paint.setFakeBoldText(this.f3345l);
                canvas.save();
                if (this.f3359y) {
                    canvas.concat(matrix);
                }
                g(canvas, i15, f19);
                canvas.restore();
            }
            i15++;
            i16++;
            i10 = i6;
            i14 = i24;
            i8 = 1;
            i9 = 2;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i6);
        int i7 = this.Q;
        int i8 = this.R;
        int i9 = this.f3331d;
        int i10 = ((i9 - 1) * this.f3352r) + (i8 * i9);
        if (this.f3359y) {
            i10 = (int) (((double) (i10 * 2)) / 3.141592653589793d);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft() + i7;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + i10;
        if (mode != 1073741824) {
            size = mode == Integer.MIN_VALUE ? Math.min(paddingRight, size) : paddingRight;
        }
        if (mode2 != 1073741824) {
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(paddingBottom, size2) : paddingBottom;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i6, int i7, int i8) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        Rect rect = this.G;
        rect.set(paddingLeft, paddingTop, width, height);
        this.f3328b0 = rect.centerX();
        this.f3330c0 = rect.centerY();
        c();
        this.U = rect.height() / 2;
        int iHeight = rect.height() / this.f3331d;
        this.S = iHeight;
        this.T = iHeight / 2;
        d();
        e();
        a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int yVelocity;
        if (isEnabled()) {
            int action = motionEvent.getAction();
            Scroller scroller = this.D;
            if (action == 0) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                VelocityTracker velocityTracker = this.E;
                if (velocityTracker == null) {
                    this.E = VelocityTracker.obtain();
                } else {
                    velocityTracker.clear();
                }
                this.E.addMovement(motionEvent);
                if (!scroller.isFinished()) {
                    scroller.abortAnimation();
                    this.f3347m0 = true;
                }
                int y6 = (int) motionEvent.getY();
                this.f3337g0 = y6;
                this.f3339h0 = y6;
            } else if (action == 1) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                if (!this.f3346l0) {
                    VelocityTracker velocityTracker2 = this.E;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                        this.E.computeCurrentVelocity(LicenseUtil.VALIDATE_LINE, this.f3342j0);
                        yVelocity = (int) this.E.getYVelocity();
                    } else {
                        yVelocity = 0;
                    }
                    this.f3347m0 = false;
                    if (Math.abs(yVelocity) > this.i0) {
                        scroller.fling(0, this.f3335f0, 0, yVelocity, 0, 0, this.V, this.f3326a0);
                        scroller.setFinalY(scroller.getFinalY() + b(scroller.getFinalY() % this.S));
                    } else {
                        scroller.startScroll(0, this.f3335f0, 0, b(this.f3335f0 % this.S));
                    }
                    if (!this.f3358x) {
                        int finalY = scroller.getFinalY();
                        int i3 = this.f3326a0;
                        if (finalY > i3) {
                            scroller.setFinalY(i3);
                        } else {
                            int finalY2 = scroller.getFinalY();
                            int i6 = this.V;
                            if (finalY2 < i6) {
                                scroller.setFinalY(i6);
                            }
                        }
                    }
                    this.B.post(this);
                    VelocityTracker velocityTracker3 = this.E;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.E = null;
                    }
                }
            } else if (action == 2) {
                int iB = b(scroller.getFinalY() % this.S);
                if (Math.abs(this.f3339h0 - motionEvent.getY()) >= this.f3344k0 || iB <= 0) {
                    this.f3346l0 = false;
                    VelocityTracker velocityTracker4 = this.E;
                    if (velocityTracker4 != null) {
                        velocityTracker4.addMovement(motionEvent);
                    }
                    a aVar = this.F;
                    if (aVar != null) {
                        aVar.a(this, 1);
                    }
                    float y7 = motionEvent.getY() - this.f3337g0;
                    if (Math.abs(y7) >= 1.0f) {
                        this.f3335f0 = (int) (this.f3335f0 + y7);
                        this.f3337g0 = (int) motionEvent.getY();
                        invalidate();
                    }
                } else {
                    this.f3346l0 = true;
                }
            } else if (action == 3) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                VelocityTracker velocityTracker5 = this.E;
                if (velocityTracker5 != null) {
                    velocityTracker5.recycle();
                    this.E = null;
                }
            }
        }
        if (this.f3346l0) {
            super.performClick();
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar;
        if (this.S == 0) {
            return;
        }
        int itemCount = getItemCount();
        if (itemCount == 0) {
            a aVar2 = this.F;
            if (aVar2 != null) {
                aVar2.a(this, 0);
                return;
            }
            return;
        }
        Scroller scroller = this.D;
        if (scroller.isFinished() && !this.f3347m0) {
            int i3 = (((this.f3335f0 * (-1)) / this.S) + this.f3333e) % itemCount;
            if (i3 < 0) {
                i3 += itemCount;
            }
            this.f = i3;
            a aVar3 = this.F;
            if (aVar3 != null) {
                aVar3.d(this, i3);
                this.F.a(this, 0);
            }
            postInvalidate();
            return;
        }
        if (scroller.computeScrollOffset()) {
            a aVar4 = this.F;
            if (aVar4 != null) {
                aVar4.a(this, 2);
            }
            int currY = scroller.getCurrY();
            this.f3335f0 = currY;
            int i6 = (((currY * (-1)) / this.S) + this.f3333e) % itemCount;
            int i7 = this.N;
            if (i7 != i6) {
                if (i6 == 0 && i7 == itemCount - 1 && (aVar = this.F) != null) {
                    aVar.b();
                }
                this.N = i6;
            }
            postInvalidate();
            this.B.postDelayed(this, 20L);
        }
    }

    public void setAtmosphericEnabled(boolean z4) {
        this.f3357w = z4;
        invalidate();
    }

    public void setCurtainColor(int i3) {
        this.f3349o = i3;
        invalidate();
    }

    public void setCurtainCorner(int i3) {
        this.f3350p = i3;
        invalidate();
    }

    public void setCurtainEnabled(boolean z4) {
        this.f3356v = z4;
        if (z4) {
            this.f3355u = false;
        }
        a();
        invalidate();
    }

    public void setCurtainRadius(float f) {
        this.f3351q = f;
        invalidate();
    }

    public void setCurvedEnabled(boolean z4) {
        this.f3359y = z4;
        requestLayout();
        invalidate();
    }

    public void setCurvedIndicatorSpace(int i3) {
        this.A = i3;
        e();
        invalidate();
    }

    public void setCurvedMaxAngle(int i3) {
        this.f3360z = i3;
        requestLayout();
        invalidate();
    }

    public void setCyclicEnabled(boolean z4) {
        this.f3358x = z4;
        d();
        invalidate();
    }

    public void setData(List<?> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f3325a = list;
        m(0);
    }

    public void setDefaultPosition(int i3) {
        m(i3);
    }

    public void setDefaultValue(Object obj) {
        c cVar;
        int i3 = 0;
        if (obj != null) {
            int i6 = 0;
            for (Object obj2 : this.f3325a) {
                if (obj2 != null) {
                    if (obj2.equals(obj) || (((cVar = this.f3327b) != null && cVar.m(obj2).equals(this.f3327b.m(obj))) || (((obj2 instanceof b) && ((b) obj2).a().equals(obj.toString())) || obj2.toString().equals(obj.toString())))) {
                        i3 = i6;
                        break;
                    }
                    i6++;
                }
            }
        }
        setDefaultPosition(i3);
    }

    public void setFormatter(c cVar) {
        this.f3327b = cVar;
    }

    public void setIndicatorColor(int i3) {
        this.f3348n = i3;
        invalidate();
    }

    public void setIndicatorEnabled(boolean z4) {
        this.f3355u = z4;
        e();
        invalidate();
    }

    public void setIndicatorSize(float f) {
        this.m = f;
        e();
        invalidate();
    }

    public void setItemSpace(int i3) {
        this.f3352r = i3;
        requestLayout();
        invalidate();
    }

    public void setMaxWidthText(String str) {
        if (str == null) {
            throw new NullPointerException("Maximum width text can not be null!");
        }
        this.f3336g = str;
        f();
        requestLayout();
        invalidate();
    }

    public void setOnWheelChangedListener(a aVar) {
        this.F = aVar;
    }

    public void setSameWidthEnabled(boolean z4) {
        this.f3354t = z4;
        f();
        requestLayout();
        invalidate();
    }

    public void setSelectedTextBold(boolean z4) {
        this.f3345l = z4;
        f();
        requestLayout();
        invalidate();
    }

    public void setSelectedTextColor(int i3) {
        this.f3340i = i3;
        a();
        invalidate();
    }

    public void setSelectedTextSize(float f) {
        this.f3343k = f;
        f();
        requestLayout();
        invalidate();
    }

    public void setStyle(int i3) {
        k(getContext(), null, R.attr.WheelStyle, i3);
        l();
        n();
        f();
        d();
        e();
        a();
        requestLayout();
        invalidate();
    }

    public void setTextAlign(int i3) {
        this.f3353s = i3;
        n();
        c();
        invalidate();
    }

    public void setTextColor(int i3) {
        this.f3338h = i3;
        invalidate();
    }

    public void setTextSize(float f) {
        this.f3341j = f;
        f();
        requestLayout();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        if (typeface == null) {
            return;
        }
        this.C.setTypeface(typeface);
        f();
        requestLayout();
        invalidate();
    }

    public void setVisibleItemCount(int i3) {
        this.f3331d = i3;
        o();
        requestLayout();
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.WheelStyle);
    }

    public WheelView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f3325a = new ArrayList();
        this.f3360z = 90;
        this.B = new Handler();
        this.C = new Paint(69);
        this.G = new Rect();
        this.H = new Rect();
        this.I = new Rect();
        this.J = new Rect();
        this.K = new Camera();
        this.L = new Matrix();
        this.M = new Matrix();
        k(context, attributeSet, i3, R.style.WheelDefault);
        l();
        o();
        this.D = new Scroller(context);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.i0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3342j0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f3344k0 = viewConfiguration.getScaledTouchSlop();
        if (isInEditMode()) {
            setData(i());
        }
    }
}
