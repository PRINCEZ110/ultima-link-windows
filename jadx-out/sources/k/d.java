package k;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class d extends no.nordicsemi.android.support.v18.scanner.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f8857g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f8858h = Executors.newFixedThreadPool(4, new b());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile Handler f8859i;

    public static Handler x0(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
