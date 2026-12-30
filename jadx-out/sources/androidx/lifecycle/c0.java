package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class c0 extends g {
    final /* synthetic */ d0 this$0;

    public static final class a extends g {
        final /* synthetic */ d0 this$0;

        public a(d0 d0Var) {
            this.this$0 = d0Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            s5.d.e(activity, "activity");
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            s5.d.e(activity, "activity");
            d0 d0Var = this.this$0;
            int i3 = d0Var.f1911a + 1;
            d0Var.f1911a = i3;
            if (i3 == 1 && d0Var.f1914d) {
                d0Var.f.e(Lifecycle$Event.ON_START);
                d0Var.f1914d = false;
            }
        }
    }

    public c0(d0 d0Var) {
        this.this$0 = d0Var;
    }

    @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        s5.d.e(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i3 = g0.f1919b;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            s5.d.c(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((g0) fragmentFindFragmentByTag).f1920a = this.this$0.f1917h;
        }
    }

    @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        s5.d.e(activity, "activity");
        d0 d0Var = this.this$0;
        int i3 = d0Var.f1912b - 1;
        d0Var.f1912b = i3;
        if (i3 == 0) {
            Handler handler = d0Var.f1915e;
            s5.d.b(handler);
            handler.postDelayed(d0Var.f1916g, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        s5.d.e(activity, "activity");
        b0.a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.g, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        s5.d.e(activity, "activity");
        d0 d0Var = this.this$0;
        int i3 = d0Var.f1911a - 1;
        d0Var.f1911a = i3;
        if (i3 == 0 && d0Var.f1913c) {
            d0Var.f.e(Lifecycle$Event.ON_STOP);
            d0Var.f1914d = true;
        }
    }
}
