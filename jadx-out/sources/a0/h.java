package a0;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f9b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12e = false;
    public boolean f = false;

    public h(Activity activity) {
        this.f9b = activity;
        this.f10c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f9b == activity) {
            this.f9b = null;
            this.f12e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f12e || this.f || this.f11d) {
            return;
        }
        Object obj = this.f8a;
        try {
            Object obj2 = i.f15c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f10c) {
                i.f18g.postAtFrontOfQueue(new g(2, i.f14b.get(activity), obj2, false));
                this.f = true;
                this.f8a = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f9b == activity) {
            this.f11d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
