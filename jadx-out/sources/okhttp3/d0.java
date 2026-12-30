package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f9463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Proxy f9464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f9465c;

    public d0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.f9463a = aVar;
        this.f9464b = proxy;
        this.f9465c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return d0Var.f9463a.equals(this.f9463a) && d0Var.f9464b.equals(this.f9464b) && d0Var.f9465c.equals(this.f9465c);
    }

    public final int hashCode() {
        return this.f9465c.hashCode() + ((this.f9464b.hashCode() + ((this.f9463a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f9465c + "}";
    }
}
