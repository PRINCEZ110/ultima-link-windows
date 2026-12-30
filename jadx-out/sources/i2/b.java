package i2;

import a3.n;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Window;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        com.bytedance.tools.codelocator.config.a aVar = c.f8641e;
        if (aVar == null || !aVar.j()) {
            return;
        }
        Boolean bool = l2.b.f8936b;
        try {
            activity.getSystemService("layout_inflater");
            Field fieldA = com.bytedance.tools.codelocator.utils.a.a(activity.getClass(), "mInflater");
            LayoutInflater layoutInflater = (LayoutInflater) fieldA.get(activity);
            if (layoutInflater == null) {
                return;
            }
            fieldA.set(activity, new l2.b(layoutInflater.getContext(), layoutInflater));
            Window window = activity.getWindow();
            try {
                Field fieldA2 = com.bytedance.tools.codelocator.utils.a.a(window.getClass(), "mLayoutInflater");
                LayoutInflater layoutInflater2 = (LayoutInflater) fieldA2.get(window);
                if (layoutInflater2 == null) {
                    return;
                }
                fieldA2.set(window, new l2.b(layoutInflater2.getContext(), layoutInflater2));
            } catch (Throwable th) {
                n.w(th, new StringBuilder("Hook inflater error, stackTrace: "), "CodeLocator");
            }
        } catch (Throwable th2) {
            n.w(th2, new StringBuilder("Hook inflater error, stackTrace: "), "CodeLocator");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        SoftReference softReference = c.f8638b;
        if (softReference == null || softReference.get() != activity) {
            return;
        }
        c.f8638b = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        c.f8638b = new SoftReference(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        c.f8640d++;
        c.a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (c.f8640d < 1) {
            c.f8640d = 1;
        }
        c.f8640d--;
        c.a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
