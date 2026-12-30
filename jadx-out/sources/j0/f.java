package j0;

import android.os.Build;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f8834a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f8835b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f8836c = true;

    public static boolean a(Handler handler, Runnable runnable) {
        return handler.hasCallbacks(runnable);
    }

    public static boolean b() {
        try {
            if (f8835b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f8835b == null) {
                f8834a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f8835b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f8835b.invoke(null, Long.valueOf(f8834a))).booleanValue();
        } catch (Exception e7) {
            if (!(e7 instanceof InvocationTargetException)) {
                Log.v("Trace", "Unable to call isTagEnabled via reflection", e7);
                return false;
            }
            Throwable cause = e7.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static void c(ViewGroup viewGroup, boolean z4) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z4);
        } else if (f8836c) {
            try {
                viewGroup.suppressLayout(z4);
            } catch (NoSuchMethodError unused) {
                f8836c = false;
            }
        }
    }
}
