package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import w5.c;

/* JADX INFO: loaded from: classes.dex */
public final class RouteException extends RuntimeException {
    private IOException firstException;
    private IOException lastException;

    public RouteException(IOException iOException) {
        super(iOException);
        this.firstException = iOException;
        this.lastException = iOException;
    }

    public final void a(IOException iOException) {
        IOException iOException2 = this.firstException;
        Method method = c.f10751j;
        if (method != null) {
            try {
                method.invoke(iOException2, iOException);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        this.lastException = iOException;
    }

    public final IOException b() {
        return this.firstException;
    }

    public final IOException c() {
        return this.lastException;
    }
}
