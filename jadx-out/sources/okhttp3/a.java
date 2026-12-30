package okhttp3;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f9428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SocketFactory f9430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f9431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f9432e;
    public final List f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ProxySelector f9433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SSLSocketFactory f9434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HostnameVerifier f9435i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f9436j;

    public a(String str, int i3, b bVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, e6.c cVar, f fVar, b bVar2, List list, List list2, ProxySelector proxySelector) {
        p pVar = new p();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            pVar.f9530a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            pVar.f9530a = "https";
        }
        if (str == null) {
            throw new NullPointerException("host == null");
        }
        String strA = w5.c.a(q.g(0, str.length(), str, false));
        if (strA == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        pVar.f9533d = strA;
        if (i3 <= 0 || i3 > 65535) {
            throw new IllegalArgumentException(a3.n.e(i3, "unexpected port: "));
        }
        pVar.f9534e = i3;
        this.f9428a = pVar.a();
        if (bVar == null) {
            throw new NullPointerException("dns == null");
        }
        this.f9429b = bVar;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.f9430c = socketFactory;
        if (bVar2 == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.f9431d = bVar2;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.f9432e = w5.c.j(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.f = w5.c.j(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.f9433g = proxySelector;
        this.f9434h = sSLSocketFactory;
        this.f9435i = cVar;
        this.f9436j = fVar;
    }

    public final boolean a(a aVar) {
        return this.f9429b.equals(aVar.f9429b) && this.f9431d.equals(aVar.f9431d) && this.f9432e.equals(aVar.f9432e) && this.f.equals(aVar.f) && this.f9433g.equals(aVar.f9433g) && Objects.equals(this.f9434h, aVar.f9434h) && Objects.equals(this.f9435i, aVar.f9435i) && Objects.equals(this.f9436j, aVar.f9436j) && this.f9428a.f9542e == aVar.f9428a.f9542e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9428a.equals(aVar.f9428a) && a(aVar);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f9436j) + ((Objects.hashCode(this.f9435i) + ((Objects.hashCode(this.f9434h) + ((this.f9433g.hashCode() + ((this.f.hashCode() + ((this.f9432e.hashCode() + ((this.f9431d.hashCode() + ((this.f9429b.hashCode() + ((this.f9428a.f9544h.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        q qVar = this.f9428a;
        sb.append(qVar.f9541d);
        sb.append(":");
        sb.append(qVar.f9542e);
        sb.append(", proxySelector=");
        sb.append(this.f9433g);
        sb.append("}");
        return sb.toString();
    }
}
