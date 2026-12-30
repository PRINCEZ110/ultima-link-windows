package c6;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X509TrustManager f2915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f2916b;

    public c(X509TrustManager x509TrustManager, Method method) {
        this.f2916b = method;
        this.f2915a = x509TrustManager;
    }

    @Override // e6.d
    public final X509Certificate a(X509Certificate x509Certificate) {
        try {
            TrustAnchor trustAnchor = (TrustAnchor) this.f2916b.invoke(this.f2915a, x509Certificate);
            if (trustAnchor != null) {
                return trustAnchor.getTrustedCert();
            }
        } catch (IllegalAccessException e7) {
            throw new AssertionError("unable to get issues and signature", e7);
        } catch (InvocationTargetException unused) {
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f2915a.equals(cVar.f2915a) && this.f2916b.equals(cVar.f2916b);
    }

    public final int hashCode() {
        return (this.f2916b.hashCode() * 31) + this.f2915a.hashCode();
    }
}
