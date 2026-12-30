package androidx.recyclerview.widget;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import androidx.appcompat.widget.s2;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class z extends a1 {
    public static final int[] C = {R.attr.state_pressed};
    public static final int[] D = new int[0];
    public int A;
    public final w B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StateListDrawable f2321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f2322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2323e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f2324g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f2325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2327j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2328k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2329l;
    public float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2330n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2331o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f2332p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f2335s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f2342z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2333q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2334r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2336t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2337u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2338v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2339w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f2340x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f2341y = new int[2];

    public z(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i3, int i6, int i7) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2342z = valueAnimatorOfFloat;
        this.A = 0;
        w wVar = new w(0, this);
        this.B = wVar;
        x xVar = new x(this);
        this.f2321c = stateListDrawable;
        this.f2322d = drawable;
        this.f2324g = stateListDrawable2;
        this.f2325h = drawable2;
        this.f2323e = Math.max(i3, stateListDrawable.getIntrinsicWidth());
        this.f = Math.max(i3, drawable.getIntrinsicWidth());
        this.f2326i = Math.max(i3, stateListDrawable2.getIntrinsicWidth());
        this.f2327j = Math.max(i3, drawable2.getIntrinsicWidth());
        this.f2319a = i6;
        this.f2320b = i7;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new s2(1, this));
        valueAnimatorOfFloat.addUpdateListener(new y(this));
        RecyclerView recyclerView2 = this.f2335s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            ArrayList arrayList = recyclerView2.f2023n;
            d1 d1Var = recyclerView2.m;
            if (d1Var != null) {
                d1Var.c("Cannot remove item decoration during a scroll  or layout");
            }
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.O();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f2335s;
            recyclerView3.f2025o.remove(this);
            if (recyclerView3.f2027p == this) {
                recyclerView3.f2027p = null;
            }
            ArrayList arrayList2 = this.f2335s.i0;
            if (arrayList2 != null) {
                arrayList2.remove(xVar);
            }
            this.f2335s.removeCallbacks(wVar);
        }
        this.f2335s = recyclerView;
        recyclerView.g(this);
        this.f2335s.f2025o.add(this);
        this.f2335s.h(xVar);
    }

    public static int e(float f, float f3, int[] iArr, int i3, int i6, int i7) {
        int i8 = iArr[1] - iArr[0];
        if (i8 != 0) {
            int i9 = i3 - i7;
            int i10 = (int) (((f3 - f) / i8) * i9);
            int i11 = i6 + i10;
            if (i11 < i9 && i11 >= 0) {
                return i10;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.a1
    public final void b(Canvas canvas, RecyclerView recyclerView) {
        int i3 = this.f2333q;
        RecyclerView recyclerView2 = this.f2335s;
        if (i3 != recyclerView2.getWidth() || this.f2334r != recyclerView2.getHeight()) {
            this.f2333q = recyclerView2.getWidth();
            this.f2334r = recyclerView2.getHeight();
            f(0);
            return;
        }
        if (this.A != 0) {
            if (this.f2336t) {
                int i6 = this.f2333q;
                int i7 = this.f2323e;
                int i8 = i6 - i7;
                int i9 = this.f2329l;
                int i10 = this.f2328k;
                int i11 = i9 - (i10 / 2);
                StateListDrawable stateListDrawable = this.f2321c;
                stateListDrawable.setBounds(0, 0, i7, i10);
                int i12 = this.f;
                int i13 = this.f2334r;
                Drawable drawable = this.f2322d;
                drawable.setBounds(0, 0, i12, i13);
                WeakHashMap weakHashMap = n0.a1.f9068a;
                if (n0.j0.d(recyclerView2) == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i7, i11);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    canvas.translate(-i7, -i11);
                } else {
                    canvas.translate(i8, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i11);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i8, -i11);
                }
            }
            if (this.f2337u) {
                int i14 = this.f2334r;
                int i15 = this.f2326i;
                int i16 = i14 - i15;
                int i17 = this.f2331o;
                int i18 = this.f2330n;
                int i19 = i17 - (i18 / 2);
                StateListDrawable stateListDrawable2 = this.f2324g;
                stateListDrawable2.setBounds(0, 0, i18, i15);
                int i20 = this.f2333q;
                int i21 = this.f2327j;
                Drawable drawable2 = this.f2325h;
                drawable2.setBounds(0, 0, i20, i21);
                canvas.translate(0.0f, i16);
                drawable2.draw(canvas);
                canvas.translate(i19, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i19, -i16);
            }
        }
    }

    public final boolean c(float f, float f3) {
        if (f3 < this.f2334r - this.f2326i) {
            return false;
        }
        int i3 = this.f2331o;
        int i6 = this.f2330n;
        return f >= ((float) (i3 - (i6 / 2))) && f <= ((float) ((i6 / 2) + i3));
    }

    public final boolean d(float f, float f3) {
        WeakHashMap weakHashMap = n0.a1.f9068a;
        int iD = n0.j0.d(this.f2335s);
        int i3 = this.f2323e;
        if (iD == 1) {
            if (f > i3 / 2) {
                return false;
            }
        } else if (f < this.f2333q - i3) {
            return false;
        }
        int i6 = this.f2329l;
        int i7 = this.f2328k / 2;
        return f3 >= ((float) (i6 - i7)) && f3 <= ((float) (i7 + i6));
    }

    public final void f(int i3) {
        w wVar = this.B;
        StateListDrawable stateListDrawable = this.f2321c;
        if (i3 == 2 && this.f2338v != 2) {
            stateListDrawable.setState(C);
            this.f2335s.removeCallbacks(wVar);
        }
        if (i3 == 0) {
            this.f2335s.invalidate();
        } else {
            g();
        }
        if (this.f2338v == 2 && i3 != 2) {
            stateListDrawable.setState(D);
            this.f2335s.removeCallbacks(wVar);
            this.f2335s.postDelayed(wVar, 1200);
        } else if (i3 == 1) {
            this.f2335s.removeCallbacks(wVar);
            this.f2335s.postDelayed(wVar, 1500);
        }
        this.f2338v = i3;
    }

    public final void g() {
        int i3 = this.A;
        ValueAnimator valueAnimator = this.f2342z;
        if (i3 != 0) {
            if (i3 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
