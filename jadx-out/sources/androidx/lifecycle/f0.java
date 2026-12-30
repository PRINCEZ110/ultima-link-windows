package androidx.lifecycle;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {
    public static void a(Activity activity) {
        s5.d.e(activity, "activity");
        activity.registerActivityLifecycleCallbacks(new g0.a());
    }
}
