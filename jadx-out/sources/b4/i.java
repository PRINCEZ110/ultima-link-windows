package b4;

import a3.b0;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.yscoco.lib.util.LicenseUtil;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b0 f2661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OverScroller f2662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2663e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VelocityTracker f2666i;

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5  */
    @Override // y.b
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int y6;
        boolean z4;
        OverScroller overScroller;
        View view2;
        int iFindPointerIndex;
        if (this.f2665h < 0) {
            this.f2665h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f2663e) {
            int i3 = this.f;
            if (i3 != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i3)) != -1) {
                int y7 = (int) motionEvent.getY(iFindPointerIndex);
                if (Math.abs(y7 - this.f2664g) > this.f2665h) {
                    this.f2664g = y7;
                    return true;
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.f = -1;
                    int x6 = (int) motionEvent.getX();
                    y6 = (int) motionEvent.getY();
                    WeakReference weakReference = ((AppBarLayout.BaseBehavior) this).f3942n;
                    if (weakReference == null) {
                    }
                    this.f2663e = z4;
                    if (z4) {
                        this.f2664g = y6;
                        this.f = motionEvent.getPointerId(0);
                        if (this.f2666i == null) {
                            this.f2666i = VelocityTracker.obtain();
                        }
                        overScroller = this.f2662d;
                        if (overScroller != null) {
                            this.f2662d.abortAnimation();
                            return true;
                        }
                    }
                }
                velocityTracker = this.f2666i;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
            }
        } else {
            if (motionEvent.getActionMasked() == 0) {
                this.f = -1;
                int x7 = (int) motionEvent.getX();
                y6 = (int) motionEvent.getY();
                WeakReference weakReference2 = ((AppBarLayout.BaseBehavior) this).f3942n;
                z4 = !(weakReference2 == null && ((view2 = (View) weakReference2.get()) == null || !view2.isShown() || view2.canScrollVertically(-1))) && coordinatorLayout.t(view, x7, y6);
                this.f2663e = z4;
                if (z4) {
                    this.f2664g = y6;
                    this.f = motionEvent.getPointerId(0);
                    if (this.f2666i == null) {
                        this.f2666i = VelocityTracker.obtain();
                    }
                    overScroller = this.f2662d;
                    if (overScroller != null && !overScroller.isFinished()) {
                        this.f2662d.abortAnimation();
                        return true;
                    }
                }
            }
            velocityTracker = this.f2666i;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6 A[ADDED_TO_REGION] */
    @Override // y.b
    public final boolean r(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z4;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f);
                if (iFindPointerIndex != -1) {
                    int y6 = (int) motionEvent.getY(iFindPointerIndex);
                    int i3 = this.f2664g - y6;
                    this.f2664g = y6;
                    v(coordinatorLayout, view, u() - i3, -((AppBarLayout) view).getDownNestedScrollRange(), 0);
                }
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i6 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f = motionEvent.getPointerId(i6);
                    this.f2664g = (int) (motionEvent.getY(i6) + 0.5f);
                }
            }
            z4 = false;
            velocityTracker2 = this.f2666i;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f2663e || z4;
        }
        VelocityTracker velocityTracker3 = this.f2666i;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f2666i.computeCurrentVelocity(LicenseUtil.VALIDATE_LINE);
            float yVelocity = this.f2666i.getYVelocity(this.f);
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int i7 = -appBarLayout.getTotalScrollRange();
            b0 b0Var = this.f2661c;
            if (b0Var != null) {
                view.removeCallbacks(b0Var);
                this.f2661c = null;
            }
            if (this.f2662d == null) {
                this.f2662d = new OverScroller(view.getContext());
            }
            this.f2662d.fling(0, s(), 0, Math.round(yVelocity), 0, 0, i7, 0);
            if (this.f2662d.computeScrollOffset()) {
                b0 b0Var2 = new b0(this, coordinatorLayout, view, 2);
                this.f2661c = b0Var2;
                WeakHashMap weakHashMap = a1.f9068a;
                i0.m(view, b0Var2);
            } else {
                ((AppBarLayout.BaseBehavior) this).C(coordinatorLayout, appBarLayout);
                if (appBarLayout.f3927l) {
                    appBarLayout.f(appBarLayout.g(AppBarLayout.BaseBehavior.z(coordinatorLayout)));
                }
            }
            z4 = true;
        }
        this.f2663e = false;
        this.f = -1;
        velocityTracker = this.f2666i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2666i = null;
        }
        velocityTracker2 = this.f2666i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f2663e) {
        }
        z4 = false;
        this.f2663e = false;
        this.f = -1;
        velocityTracker = this.f2666i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2666i = null;
        }
        velocityTracker2 = this.f2666i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f2663e) {
        }
    }

    public abstract int u();

    public abstract int v(CoordinatorLayout coordinatorLayout, View view, int i3, int i6, int i7);

    public final void w(CoordinatorLayout coordinatorLayout, View view, int i3) {
        v(coordinatorLayout, view, i3, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
}
