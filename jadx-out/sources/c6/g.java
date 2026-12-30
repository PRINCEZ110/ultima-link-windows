package c6;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f2925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f2926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f2927e;
    public final Class f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class f2928g;

    public g(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.f2925c = method;
        this.f2926d = method2;
        this.f2927e = method3;
        this.f = cls;
        this.f2928g = cls2;
    }

    @Override // c6.i
    public final void a(SSLSocket sSLSocket) {
        try {
            this.f2927e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e7) {
            throw new AssertionError("failed to remove ALPN", e7);
        }
    }

    @Override // c6.i
    public final void g(SSLSocket sSLSocket, String str, List list) {
        try {
            this.f2925c.invoke(null, sSLSocket, Proxy.newProxyInstance(i.class.getClassLoader(), new Class[]{this.f, this.f2928g}, new f(i.b(list))));
        } catch (IllegalAccessException | InvocationTargetException e7) {
            throw new AssertionError("failed to set ALPN", e7);
        }
    }

    @Override // c6.i
    public final String j(SSLSocket sSLSocket) {
        try {
            f fVar = (f) Proxy.getInvocationHandler(this.f2926d.invoke(null, sSLSocket));
            boolean z4 = fVar.f2923b;
            if (!z4 && fVar.f2924c == null) {
                i.f2931a.m(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z4) {
                return null;
            }
            return fVar.f2924c;
        } catch (IllegalAccessException e7) {
            e = e7;
            throw new AssertionError("failed to get ALPN selected protocol", e);
        } catch (InvocationTargetException e8) {
            e = e8;
            throw new AssertionError("failed to get ALPN selected protocol", e);
        }
    }
}
