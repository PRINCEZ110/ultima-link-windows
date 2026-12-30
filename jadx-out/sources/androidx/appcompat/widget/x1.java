package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public abstract class x1 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w1 f986e;
    public w1 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f989i = new int[2];

    public x1(View view) {
        this.f985d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f982a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f983b = tapTimeout;
        this.f984c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        w1 w1Var = this.f;
        View view = this.f985d;
        if (w1Var != null) {
            view.removeCallbacks(w1Var);
        }
        w1 w1Var2 = this.f986e;
        if (w1Var2 != null) {
            view.removeCallbacks(w1Var2);
        }
    }

    public abstract j.b0 b();

    public abstract boolean c();

    public boolean d() {
        j.b0 b0VarB = b();
        if (b0VarB == null || !b0VarB.b()) {
            return true;
        }
        b0VarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z4;
        u1 u1VarG;
        boolean z6 = this.f987g;
        View view2 = this.f985d;
        if (z6) {
            j.b0 b0VarB = b();
            if (b0VarB != null && b0VarB.b() && (u1VarG = b0VarB.g()) != null && u1VarG.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f989i;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                u1VarG.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = u1VarG.b(motionEventObtainNoHistory, this.f988h);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z7 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z7) {
                    z4 = true;
                } else if (d()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
            } else if (d()) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f988h = motionEvent.getPointerId(0);
                    if (this.f986e == null) {
                        this.f986e = new w1(this, 0);
                    }
                    view2.postDelayed(this.f986e, this.f983b);
                    if (this.f == null) {
                        this.f = new w1(this, 1);
                    }
                    view2.postDelayed(this.f, this.f984c);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f988h);
                    if (iFindPointerIndex >= 0) {
                        float x6 = motionEvent.getX(iFindPointerIndex);
                        float y6 = motionEvent.getY(iFindPointerIndex);
                        float f = this.f982a;
                        float f3 = -f;
                        if (x6 < f3 || y6 < f3 || x6 >= (view2.getRight() - view2.getLeft()) + f || y6 >= (view2.getBottom() - view2.getTop()) + f) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z4 = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z4 = false;
            } else {
                z4 = false;
            }
            if (z4) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f987g = z4;
        return z4 || z6;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f987g = false;
        this.f988h = -1;
        w1 w1Var = this.f986e;
        if (w1Var != null) {
            this.f985d.removeCallbacks(w1Var);
        }
    }
}
