package androidx.appcompat.app;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, g0 g0Var) {
        Objects.requireNonNull(g0Var);
        androidx.activity.j jVar = new androidx.activity.j(1, g0Var);
        x.d(obj).registerOnBackInvokedCallback(1000000, jVar);
        return jVar;
    }

    public static void c(Object obj, Object obj2) {
        x.d(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
