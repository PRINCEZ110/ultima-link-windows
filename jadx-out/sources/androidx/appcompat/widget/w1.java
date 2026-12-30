package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class w1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x1 f974b;

    public /* synthetic */ w1(x1 x1Var, int i3) {
        this.f973a = i3;
        this.f974b = x1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f973a) {
            case 0:
                ViewParent parent = this.f974b.f985d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                x1 x1Var = this.f974b;
                x1Var.a();
                View view = x1Var.f985d;
                if (view.isEnabled() && !view.isLongClickable() && x1Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    x1Var.f987g = true;
                    break;
                }
                break;
        }
    }
}
