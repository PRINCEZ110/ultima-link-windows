package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OverScroller f2283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Interpolator f2284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2285e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f2286g;

    public r1(RecyclerView recyclerView) {
        this.f2286g = recyclerView;
        r0 r0Var = RecyclerView.f1999y0;
        this.f2284d = r0Var;
        this.f2285e = false;
        this.f = false;
        this.f2283c = new OverScroller(recyclerView.getContext(), r0Var);
    }

    public final void a() {
        if (this.f2285e) {
            this.f = true;
            return;
        }
        RecyclerView recyclerView = this.f2286g;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = n0.a1.f9068a;
        n0.i0.m(recyclerView, this);
    }

    public final void b(int i3, int i6, int i7, Interpolator interpolator) {
        int iRound;
        RecyclerView recyclerView = this.f2286g;
        if (i7 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i3);
            int iAbs2 = Math.abs(i6);
            boolean z4 = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt(0);
            int iSqrt2 = (int) Math.sqrt((i6 * i6) + (i3 * i3));
            int width = z4 ? recyclerView.getWidth() : recyclerView.getHeight();
            int i8 = width / 2;
            float f = width;
            float f3 = i8;
            float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f) - 0.5f) * 0.47123894f)) * f3) + f3;
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z4) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
            }
            i7 = Math.min(iRound, 2000);
        }
        int i9 = i7;
        if (interpolator == null) {
            interpolator = RecyclerView.f1999y0;
        }
        if (this.f2284d != interpolator) {
            this.f2284d = interpolator;
            this.f2283c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f2282b = 0;
        this.f2281a = 0;
        recyclerView.setScrollState(2);
        this.f2283c.startScroll(0, 0, i3, i6, i9);
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = this.f2286g;
        int[] iArr = recyclerView.f2034s0;
        if (recyclerView.m == null) {
            recyclerView.removeCallbacks(this);
            this.f2283c.abortAnimation();
            return;
        }
        this.f = false;
        this.f2285e = true;
        recyclerView.m();
        OverScroller overScroller = this.f2283c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i10 = currX - this.f2281a;
            int i11 = currY - this.f2282b;
            this.f2281a = currX;
            this.f2282b = currY;
            int[] iArr2 = recyclerView.f2034s0;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.s(i10, i11, iArr2, null, 1)) {
                i3 = i10 - iArr[0];
                i6 = i11 - iArr[1];
            } else {
                i3 = i10;
                i6 = i11;
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.l(i3, i6);
            }
            if (recyclerView.f2020l != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.a0(iArr, i3, i6);
                i7 = iArr[0];
                i8 = iArr[1];
                i3 -= i7;
                i6 -= i8;
                j0 j0Var = recyclerView.m.f2117e;
                if (j0Var != null && !j0Var.f2189d && j0Var.f2190e) {
                    int iB = recyclerView.f2012g0.b();
                    if (iB == 0) {
                        j0Var.h();
                    } else if (j0Var.f2186a >= iB) {
                        j0Var.f2186a = iB - 1;
                        j0Var.f(i7, i8);
                    } else {
                        j0Var.f(i7, i8);
                    }
                }
            } else {
                i7 = 0;
                i8 = 0;
            }
            if (!recyclerView.f2023n.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.f2034s0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.t(i7, i8, i3, i6, null, 1, iArr3);
            int i12 = i3 - iArr[0];
            int i13 = i6 - iArr[1];
            if (i7 != 0 || i8 != 0) {
                recyclerView.u(i7, i8);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z4 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i12 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i13 != 0));
            j0 j0Var2 = recyclerView.m.f2117e;
            if ((j0Var2 == null || !j0Var2.f2189d) && z4) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i12 < 0) {
                        i9 = -currVelocity;
                    } else {
                        i9 = i12 > 0 ? currVelocity : 0;
                    }
                    if (i13 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i13 <= 0) {
                        currVelocity = 0;
                    }
                    if (i9 < 0) {
                        recyclerView.w();
                        if (recyclerView.G.isFinished()) {
                            recyclerView.G.onAbsorb(-i9);
                        }
                    } else if (i9 > 0) {
                        recyclerView.x();
                        if (recyclerView.I.isFinished()) {
                            recyclerView.I.onAbsorb(i9);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.y();
                        if (recyclerView.H.isFinished()) {
                            recyclerView.H.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.v();
                        if (recyclerView.J.isFinished()) {
                            recyclerView.J.onAbsorb(currVelocity);
                        }
                    }
                    if (i9 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = n0.a1.f9068a;
                        n0.i0.k(recyclerView);
                    }
                }
                a0 a0Var = recyclerView.f2010f0;
                int[] iArr4 = a0Var.f2075c;
                if (iArr4 != null) {
                    Arrays.fill(iArr4, -1);
                }
                a0Var.f2076d = 0;
            } else {
                a();
                c0 c0Var = recyclerView.f2009e0;
                if (c0Var != null) {
                    c0Var.a(recyclerView, i7, i8);
                }
            }
        }
        j0 j0Var3 = recyclerView.m.f2117e;
        if (j0Var3 != null && j0Var3.f2189d) {
            j0Var3.f(0, 0);
        }
        this.f2285e = false;
        if (!this.f) {
            recyclerView.setScrollState(0);
            recyclerView.g0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = n0.a1.f9068a;
            n0.i0.m(recyclerView, this);
        }
    }
}
