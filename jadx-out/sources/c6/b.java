package c6;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes.dex */
public final class b extends o3.e {
    public final Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Method f2914g;

    public b(Method method, Object obj) {
        this.f = obj;
        this.f2914g = method;
    }

    @Override // o3.e
    public final List b(String str, List list) throws SSLPeerUnverifiedException {
        try {
            return (List) this.f2914g.invoke(this.f, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
        } catch (IllegalAccessException e7) {
            throw new AssertionError(e7);
        } catch (InvocationTargetException e8) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e8.getMessage());
            sSLPeerUnverifiedException.initCause(e8);
            throw sSLPeerUnverifiedException;
        }
    }

    public final boolean equals(Object obj) {
        return obj instanceof b;
    }

    public final int hashCode() {
        return 0;
    }
}
