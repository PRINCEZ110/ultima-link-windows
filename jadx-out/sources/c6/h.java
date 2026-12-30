package c6;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f2929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f2930d;

    public h(Method method, Method method2) {
        this.f2929c = method;
        this.f2930d = method2;
    }

    @Override // c6.i
    public final void g(SSLSocket sSLSocket, String str, List list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            ArrayList arrayListB = i.b(list);
            this.f2929c.invoke(sSLParameters, arrayListB.toArray(new String[arrayListB.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e7) {
            throw new AssertionError("failed to set SSL parameters", e7);
        }
    }

    @Override // c6.i
    public final String j(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f2930d.invoke(sSLSocket, null);
            if (str == null || str.equals("")) {
                return null;
            }
            return str;
        } catch (IllegalAccessException e7) {
            throw new AssertionError("failed to get ALPN selected protocol", e7);
        } catch (InvocationTargetException e8) {
            if (!(e8.getCause() instanceof UnsupportedOperationException)) {
                throw new AssertionError("failed to get ALPN selected protocol", e8);
            }
        }
    }
}
