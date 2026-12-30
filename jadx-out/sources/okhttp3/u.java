package okhttp3;

import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public class u implements Cloneable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final List f9568x = w5.c.k(Protocol.HTTP_2, Protocol.HTTP_1_1);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final List f9569y = w5.c.k(j.f9503e, j.f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.emoji2.text.u f9570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f9571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f9572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f9573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f9574e;
    public final b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ProxySelector f9575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f9576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SocketFactory f9577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SSLSocketFactory f9578j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o3.e f9579k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e6.c f9580l;
    public final f m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f9581n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f9582o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a2.b f9583p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f9584q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f9585r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f9586s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f9587t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f9588u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f9589v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9590w;

    static {
        l.f9521c = new l();
    }

    public u() {
        this(new t());
    }

    public u(t tVar) {
        boolean z4;
        this.f9570a = tVar.f9549a;
        this.f9571b = tVar.f9550b;
        List list = tVar.f9551c;
        this.f9572c = list;
        this.f9573d = w5.c.j(tVar.f9552d);
        this.f9574e = w5.c.j(tVar.f9553e);
        this.f = tVar.f;
        this.f9575g = tVar.f9554g;
        this.f9576h = tVar.f9555h;
        this.f9577i = tVar.f9556i;
        Iterator it = list.iterator();
        loop0: while (true) {
            z4 = false;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                } else {
                    z4 = (z4 || ((j) it.next()).f9504a) ? true : z4;
                }
            }
        }
        if (z4) {
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                        try {
                            c6.i iVar = c6.i.f2931a;
                            SSLContext sSLContextI = iVar.i();
                            sSLContextI.init(null, new TrustManager[]{x509TrustManager}, null);
                            this.f9578j = sSLContextI.getSocketFactory();
                            this.f9579k = iVar.c(x509TrustManager);
                        } catch (GeneralSecurityException e7) {
                            throw new AssertionError("No System TLS", e7);
                        }
                    }
                }
                throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
            } catch (GeneralSecurityException e8) {
                throw new AssertionError("No System TLS", e8);
            }
        }
        this.f9578j = null;
        this.f9579k = null;
        SSLSocketFactory sSLSocketFactory = this.f9578j;
        if (sSLSocketFactory != null) {
            c6.i.f2931a.f(sSLSocketFactory);
        }
        this.f9580l = tVar.f9557j;
        f fVar = tVar.f9558k;
        o3.e eVar = this.f9579k;
        this.m = Objects.equals(fVar.f9468b, eVar) ? fVar : new f(fVar.f9467a, eVar);
        this.f9581n = tVar.f9559l;
        this.f9582o = tVar.m;
        this.f9583p = tVar.f9560n;
        this.f9584q = tVar.f9561o;
        this.f9585r = tVar.f9562p;
        this.f9586s = tVar.f9563q;
        this.f9587t = tVar.f9564r;
        this.f9588u = tVar.f9565s;
        this.f9589v = tVar.f9566t;
        this.f9590w = tVar.f9567u;
        if (this.f9573d.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f9573d);
        }
        if (this.f9574e.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f9574e);
        }
    }
}
