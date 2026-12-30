package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2186a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f2187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d1 f2188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2190e;
    public View f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n1 f2191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f2193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f2194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PointF f2195k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DisplayMetrics f2196l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f2197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2198o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2199p;

    public j0(Context context) {
        n1 n1Var = new n1();
        n1Var.f2234d = -1;
        n1Var.f = false;
        n1Var.f2236g = 0;
        n1Var.f2231a = 0;
        n1Var.f2232b = 0;
        n1Var.f2233c = Integer.MIN_VALUE;
        n1Var.f2235e = null;
        this.f2191g = n1Var;
        this.f2193i = new LinearInterpolator();
        this.f2194j = new DecelerateInterpolator();
        this.m = false;
        this.f2198o = 0;
        this.f2199p = 0;
        this.f2196l = context.getResources().getDisplayMetrics();
    }

    public static int a(int i3, int i6, int i7, int i8, int i9) {
        if (i9 == -1) {
            return i7 - i3;
        }
        if (i9 != 0) {
            if (i9 == 1) {
                return i8 - i6;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i10 = i7 - i3;
        if (i10 > 0) {
            return i10;
        }
        int i11 = i8 - i6;
        if (i11 < 0) {
            return i11;
        }
        return 0;
    }

    public int b(View view, int i3) {
        d1 d1Var = this.f2188c;
        if (d1Var == null || !d1Var.d()) {
            return 0;
        }
        e1 e1Var = (e1) view.getLayoutParams();
        return a((view.getLeft() - ((e1) view.getLayoutParams()).f2139b.left) - ((ViewGroup.MarginLayoutParams) e1Var).leftMargin, view.getRight() + ((e1) view.getLayoutParams()).f2139b.right + ((ViewGroup.MarginLayoutParams) e1Var).rightMargin, d1Var.B(), d1Var.f2124n - d1Var.C(), i3);
    }

    public float c(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int d(int i3) {
        float fAbs = Math.abs(i3);
        if (!this.m) {
            this.f2197n = c(this.f2196l);
            this.m = true;
        }
        return (int) Math.ceil(fAbs * this.f2197n);
    }

    public PointF e(int i3) {
        Object obj = this.f2188c;
        if (obj instanceof o1) {
            return ((o1) obj).a(i3);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + o1.class.getCanonicalName());
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00f8  */
    public final void f(int i3, int i6) {
        PointF pointFE;
        RecyclerView recyclerView = this.f2187b;
        if (this.f2186a == -1 || recyclerView == null) {
            h();
        }
        if (this.f2189d && this.f == null && this.f2188c != null && (pointFE = e(this.f2186a)) != null) {
            float f = pointFE.x;
            if (f != 0.0f || pointFE.y != 0.0f) {
                recyclerView.a0(null, (int) Math.signum(f), (int) Math.signum(pointFE.y));
            }
        }
        this.f2189d = false;
        View view = this.f;
        n1 n1Var = this.f2191g;
        if (view != null) {
            this.f2187b.getClass();
            s1 s1VarJ = RecyclerView.J(view);
            if ((s1VarJ != null ? s1VarJ.getLayoutPosition() : -1) == this.f2186a) {
                View view2 = this.f;
                p1 p1Var = recyclerView.f2012g0;
                g(view2, n1Var);
                n1Var.a(recyclerView);
                h();
            } else {
                Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f = null;
            }
        }
        if (this.f2190e) {
            p1 p1Var2 = recyclerView.f2012g0;
            if (this.f2187b.m.v() == 0) {
                h();
            } else {
                int i7 = this.f2198o;
                int i8 = i7 - i3;
                if (i7 * i8 <= 0) {
                    i8 = 0;
                }
                this.f2198o = i8;
                int i9 = this.f2199p;
                int i10 = i9 - i6;
                if (i9 * i10 <= 0) {
                    i10 = 0;
                }
                this.f2199p = i10;
                if (i8 == 0 && i10 == 0) {
                    PointF pointFE2 = e(this.f2186a);
                    if (pointFE2 != null) {
                        float f3 = pointFE2.x;
                        if (f3 == 0.0f && pointFE2.y == 0.0f) {
                            n1Var.f2234d = this.f2186a;
                            h();
                        } else {
                            float f7 = pointFE2.y;
                            float fSqrt = (float) Math.sqrt((f7 * f7) + (f3 * f3));
                            float f8 = pointFE2.x / fSqrt;
                            pointFE2.x = f8;
                            float f9 = pointFE2.y / fSqrt;
                            pointFE2.y = f9;
                            this.f2195k = pointFE2;
                            this.f2198o = (int) (f8 * 10000.0f);
                            this.f2199p = (int) (f9 * 10000.0f);
                            int iD = d(10000);
                            int i11 = (int) (this.f2198o * 1.2f);
                            int i12 = (int) (this.f2199p * 1.2f);
                            n1Var.f2231a = i11;
                            n1Var.f2232b = i12;
                            n1Var.f2233c = (int) (iD * 1.2f);
                            n1Var.f2235e = this.f2193i;
                            n1Var.f = true;
                        }
                    } else {
                        n1Var.f2234d = this.f2186a;
                        h();
                    }
                }
            }
            boolean z4 = n1Var.f2234d >= 0;
            n1Var.a(recyclerView);
            if (z4 && this.f2190e) {
                this.f2189d = true;
                recyclerView.f2007d0.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    /* JADX WARN: Code duplicated, block: B:18:0x0029  */
    public void g(View view, n1 n1Var) {
        int i3;
        PointF pointF = this.f2195k;
        int i6 = -1;
        int iA = 0;
        if (pointF != null) {
            float f = pointF.x;
            if (f == 0.0f) {
                i3 = 0;
            } else {
                i3 = f > 0.0f ? 1 : -1;
            }
        } else {
            i3 = 0;
        }
        int iB = b(view, i3);
        PointF pointF2 = this.f2195k;
        if (pointF2 != null) {
            float f3 = pointF2.y;
            if (f3 == 0.0f) {
                i6 = 0;
            } else if (f3 > 0.0f) {
                i6 = 1;
            }
        } else {
            i6 = 0;
        }
        d1 d1Var = this.f2188c;
        if (d1Var != null && d1Var.e()) {
            e1 e1Var = (e1) view.getLayoutParams();
            iA = a((view.getTop() - ((e1) view.getLayoutParams()).f2139b.top) - ((ViewGroup.MarginLayoutParams) e1Var).topMargin, view.getBottom() + ((e1) view.getLayoutParams()).f2139b.bottom + ((ViewGroup.MarginLayoutParams) e1Var).bottomMargin, d1Var.D(), d1Var.f2125o - d1Var.A(), i6);
        }
        int iCeil = (int) Math.ceil(((double) d((int) Math.sqrt((iA * iA) + (iB * iB)))) / 0.3356d);
        if (iCeil > 0) {
            n1Var.f2231a = -iB;
            n1Var.f2232b = -iA;
            n1Var.f2233c = iCeil;
            n1Var.f2235e = this.f2194j;
            n1Var.f = true;
        }
    }

    public final void h() {
        if (this.f2190e) {
            this.f2190e = false;
            this.f2199p = 0;
            this.f2198o = 0;
            this.f2195k = null;
            this.f2187b.f2012g0.f2260a = -1;
            this.f = null;
            this.f2186a = -1;
            this.f2189d = false;
            d1 d1Var = this.f2188c;
            if (d1Var.f2117e == this) {
                d1Var.f2117e = null;
            }
            this.f2188c = null;
            this.f2187b = null;
        }
    }
}
