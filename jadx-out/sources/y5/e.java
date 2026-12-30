package y5;

import androidx.exifinterface.media.ExifInterface;
import b6.l;
import b6.o;
import b6.p;
import b6.v;
import b6.w;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Protocol;
import okhttp3.a0;
import okhttp3.d0;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.j;
import okhttp3.n;
import okhttp3.q;
import okhttp3.x;
import okhttp3.z;
import okio.m;
import okio.u;

/* JADX INFO: loaded from: classes.dex */
public final class e extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f11037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f11038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Socket f11039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Socket f11040e;
    public n f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Protocol f11041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o f11042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public okio.o f11043i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m f11044j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11045k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11046l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11047n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11048o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f11049p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f11050q = Long.MAX_VALUE;

    public e(f fVar, d0 d0Var) {
        this.f11037b = fVar;
        this.f11038c = d0Var;
    }

    @Override // b6.l
    public final void a(o oVar) {
        synchronized (this.f11037b) {
            this.f11048o = oVar.n();
        }
    }

    @Override // b6.l
    public final void b(v vVar) {
        vVar.c(ErrorCode.REFUSED_STREAM, null);
    }

    public final void c(int i3, int i6, int i7, boolean z4, okhttp3.l lVar) {
        if (this.f11041g != null) {
            throw new IllegalStateException("already connected");
        }
        okhttp3.a aVar = this.f11038c.f9463a;
        List list = aVar.f;
        a aVar2 = new a(list);
        if (aVar.f9434h == null) {
            if (!list.contains(j.f)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f11038c.f9463a.f9428a.f9541d;
            if (!c6.i.f2931a.l(str)) {
                throw new RouteException(new UnknownServiceException(a3.n.i("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (aVar.f9432e.contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            boolean z6 = false;
            try {
                d0 d0Var = this.f11038c;
                if (d0Var.f9463a.f9434h != null && d0Var.f9464b.type() == Proxy.Type.HTTP) {
                    e(i3, i6, i7, lVar);
                    if (this.f11039d != null) {
                        break;
                    } else {
                        break;
                    }
                }
                d(i3, i6, lVar);
                f(aVar2, lVar);
                InetSocketAddress inetSocketAddress = this.f11038c.f9465c;
                lVar.getClass();
                break;
            } catch (IOException e7) {
                w5.c.d(this.f11040e);
                w5.c.d(this.f11039d);
                this.f11040e = null;
                this.f11039d = null;
                this.f11043i = null;
                this.f11044j = null;
                this.f = null;
                this.f11041g = null;
                this.f11042h = null;
                InetSocketAddress inetSocketAddress2 = this.f11038c.f9465c;
                lVar.getClass();
                if (routeException == null) {
                    routeException = new RouteException(e7);
                } else {
                    routeException.a(e7);
                }
                if (!z4) {
                    throw routeException;
                }
                aVar2.f11018d = true;
                if (aVar2.f11017c && !(e7 instanceof ProtocolException) && !(e7 instanceof InterruptedIOException) && ((!(e7 instanceof SSLHandshakeException) || !(e7.getCause() instanceof CertificateException)) && !(e7 instanceof SSLPeerUnverifiedException))) {
                    z6 = e7 instanceof SSLException;
                }
                if (!z6) {
                    throw routeException;
                }
            }
        }
        d0 d0Var2 = this.f11038c;
        if (d0Var2.f9463a.f9434h != null && d0Var2.f9464b.type() == Proxy.Type.HTTP && this.f11039d == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        if (this.f11042h != null) {
            synchronized (this.f11037b) {
                this.f11048o = this.f11042h.n();
            }
        }
    }

    public final void d(int i3, int i6, okhttp3.l lVar) throws IOException {
        d0 d0Var = this.f11038c;
        Proxy proxy = d0Var.f9464b;
        InetSocketAddress inetSocketAddress = d0Var.f9465c;
        this.f11039d = (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) ? d0Var.f9463a.f9430c.createSocket() : new Socket(proxy);
        lVar.getClass();
        this.f11039d.setSoTimeout(i6);
        try {
            c6.i.f2931a.h(this.f11039d, inetSocketAddress, i3);
            try {
                this.f11043i = new okio.o(okio.j.b(this.f11039d));
                this.f11044j = new m(okio.j.a(this.f11039d));
            } catch (NullPointerException e7) {
                if ("throw with null exception".equals(e7.getMessage())) {
                    throw new IOException(e7);
                }
            }
        } catch (ConnectException e8) {
            ConnectException connectException = new ConnectException("Failed to connect to " + inetSocketAddress);
            connectException.initCause(e8);
            throw connectException;
        }
    }

    public final void e(int i3, int i6, int i7, okhttp3.l lVar) throws IOException {
        b2.i iVar = new b2.i(4);
        d0 d0Var = this.f11038c;
        okhttp3.a aVar = d0Var.f9463a;
        okhttp3.a aVar2 = d0Var.f9463a;
        q qVar = aVar.f9428a;
        if (qVar == null) {
            throw new NullPointerException("url == null");
        }
        iVar.f2608b = qVar;
        iVar.e("CONNECT", null);
        ((a2.c) iVar.f2610d).B("Host", w5.c.i(aVar2.f9428a, true));
        ((a2.c) iVar.f2610d).B("Proxy-Connection", "Keep-Alive");
        ((a2.c) iVar.f2610d).B("User-Agent", "okhttp/3.14.9");
        x xVarA = iVar.a();
        z zVar = new z();
        zVar.f9606a = xVarA;
        zVar.f9607b = Protocol.HTTP_1_1;
        zVar.f9608c = 407;
        zVar.f9609d = "Preemptive Authenticate";
        zVar.f9611g = w5.c.f10746d;
        zVar.f9615k = -1L;
        zVar.f9616l = -1L;
        zVar.f.B("Proxy-Authenticate", "OkHttp-Preemptive");
        zVar.a();
        aVar2.f9431d.getClass();
        q qVar2 = xVarA.f9598a;
        d(i3, i6, lVar);
        String str = "CONNECT " + w5.c.i(qVar2, true) + " HTTP/1.1";
        okio.o oVar = this.f11043i;
        a6.g gVar = new a6.g(null, null, oVar, this.f11044j);
        u uVarE = oVar.f9659b.e();
        long j2 = i6;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        uVarE.g(j2);
        this.f11044j.f9655b.e().g(i7);
        gVar.k(xVarA.f9600c, str);
        gVar.a();
        z zVarG = gVar.g(false);
        zVarG.f9606a = xVarA;
        a0 a0VarA = zVarG.a();
        int i8 = a0VarA.f9439c;
        long jA = z5.d.a(a0VarA);
        if (jA != -1) {
            a6.d dVarI = gVar.i(jA);
            w5.c.p(dVarI, Integer.MAX_VALUE);
            dVarI.close();
        }
        if (i8 != 200) {
            if (i8 != 407) {
                throw new IOException(a3.n.e(i8, "Unexpected response code for CONNECT: "));
            }
            aVar2.f9431d.getClass();
            throw new IOException("Failed to authenticate with proxy");
        }
        if (!this.f11043i.f9658a.m() || !this.f11044j.f9654a.m()) {
            throw new IOException("TLS tunnel buffered too many bytes!");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void f(a aVar, okhttp3.l lVar) throws Throwable {
        d0 d0Var = this.f11038c;
        okhttp3.a aVar2 = d0Var.f9463a;
        SSLSocketFactory sSLSocketFactory = aVar2.f9434h;
        Protocol protocolA = Protocol.HTTP_1_1;
        if (sSLSocketFactory == null) {
            List list = aVar2.f9432e;
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(protocol)) {
                this.f11040e = this.f11039d;
                this.f11041g = protocolA;
                return;
            } else {
                this.f11040e = this.f11039d;
                this.f11041g = protocol;
                i();
                return;
            }
        }
        lVar.getClass();
        okhttp3.a aVar3 = d0Var.f9463a;
        SSLSocketFactory sSLSocketFactory2 = aVar3.f9434h;
        q qVar = aVar3.f9428a;
        SSLSocket sSLSocket = null;
        try {
            try {
                Socket socket = this.f11039d;
                String str = qVar.f9541d;
                SSLSocket sSLSocket2 = (SSLSocket) sSLSocketFactory2.createSocket(socket, str, qVar.f9542e, true);
                try {
                    boolean z4 = aVar.a(sSLSocket2).f9505b;
                    if (z4) {
                        c6.i.f2931a.g(sSLSocket2, str, aVar3.f9432e);
                    }
                    sSLSocket2.startHandshake();
                    SSLSession session = sSLSocket2.getSession();
                    n nVarA = n.a(session);
                    List list2 = nVarA.f9527c;
                    if (aVar3.f9435i.verify(str, session)) {
                        aVar3.f9436j.a(str, list2);
                        String strJ = z4 ? c6.i.f2931a.j(sSLSocket2) : null;
                        this.f11040e = sSLSocket2;
                        this.f11043i = new okio.o(okio.j.b(sSLSocket2));
                        this.f11044j = new m(okio.j.a(this.f11040e));
                        this.f = nVarA;
                        if (strJ != null) {
                            protocolA = Protocol.a(strJ);
                        }
                        this.f11041g = protocolA;
                        c6.i.f2931a.a(sSLSocket2);
                        if (this.f11041g == Protocol.HTTP_2) {
                            i();
                            return;
                        }
                        return;
                    }
                    if (list2.isEmpty()) {
                        throw new SSLPeerUnverifiedException("Hostname " + str + " not verified (no certificates)");
                    }
                    X509Certificate x509Certificate = (X509Certificate) list2.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + str + " not verified:\n    certificate: " + okhttp3.f.b(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + e6.c.a(x509Certificate));
                } catch (AssertionError e7) {
                    e = e7;
                    if (!w5.c.m(e)) {
                        throw e;
                    }
                    throw new IOException(e);
                } catch (Throwable th) {
                    th = th;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        c6.i.f2931a.a(sSLSocket);
                    }
                    w5.c.d(sSLSocket);
                    throw th;
                }
            } catch (AssertionError e8) {
                e = e8;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final z5.b g(okhttp3.u uVar, z5.e eVar) throws SocketException {
        int i3 = eVar.f11201h;
        if (this.f11042h != null) {
            return new p(uVar, this, eVar, this.f11042h);
        }
        this.f11040e.setSoTimeout(i3);
        u uVarE = this.f11043i.f9659b.e();
        long j2 = i3;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        uVarE.g(j2);
        this.f11044j.f9655b.e().g(eVar.f11202i);
        return new a6.g(uVar, this, this.f11043i, this.f11044j);
    }

    public final void h() {
        synchronized (this.f11037b) {
            this.f11045k = true;
        }
    }

    public final void i() throws SocketException {
        int i3;
        this.f11040e.setSoTimeout(0);
        a3.q qVar = new a3.q();
        qVar.f = l.f2720a;
        qVar.f137a = true;
        Socket socket = this.f11040e;
        String str = this.f11038c.f9463a.f9428a.f9541d;
        okio.o oVar = this.f11043i;
        m mVar = this.f11044j;
        qVar.f138b = socket;
        qVar.f139c = str;
        qVar.f140d = oVar;
        qVar.f141e = mVar;
        qVar.f = this;
        o oVar2 = new o(qVar);
        this.f11042h = oVar2;
        w wVar = oVar2.f2746t;
        synchronized (wVar) {
            try {
                if (wVar.f2793e) {
                    throw new IOException("closed");
                }
                if (wVar.f2790b) {
                    Logger logger = w.f2788g;
                    if (logger.isLoggable(Level.FINE)) {
                        String strG = b6.e.f2701a.g();
                        byte[] bArr = w5.c.f10743a;
                        Locale locale = Locale.US;
                        logger.fine(">> CONNECTION " + strG);
                    }
                    wVar.f2789a.write(b6.e.f2701a.o());
                    wVar.f2789a.flush();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        w wVar2 = oVar2.f2746t;
        androidx.appcompat.app.i iVar = oVar2.f2743q;
        synchronized (wVar2) {
            try {
                if (wVar2.f2793e) {
                    throw new IOException("closed");
                }
                wVar2.m(0, Integer.bitCount(iVar.f361a) * 6, (byte) 4, (byte) 0);
                int i6 = 0;
                while (i6 < 10) {
                    if (((1 << i6) & iVar.f361a) != 0) {
                        if (i6 == 4) {
                            i3 = 3;
                        } else {
                            i3 = i6 == 7 ? 4 : i6;
                        }
                        wVar2.f2789a.writeShort(i3);
                        wVar2.f2789a.writeInt(((int[]) iVar.f362b)[i6]);
                    }
                    i6++;
                }
                wVar2.f2789a.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iC = oVar2.f2743q.c();
        if (iC != 65535) {
            oVar2.f2746t.z(0, iC - ExifInterface.COLOR_SPACE_UNCALIBRATED);
        }
        new Thread(oVar2.f2747u).start();
    }

    public final boolean j(q qVar) {
        int i3 = qVar.f9542e;
        String str = qVar.f9541d;
        q qVar2 = this.f11038c.f9463a.f9428a;
        if (i3 == qVar2.f9542e) {
            if (str.equals(qVar2.f9541d)) {
                return true;
            }
            n nVar = this.f;
            if (nVar != null && e6.c.c(str, (X509Certificate) nVar.f9527c.get(0))) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        d0 d0Var = this.f11038c;
        sb.append(d0Var.f9463a.f9428a.f9541d);
        sb.append(":");
        sb.append(d0Var.f9463a.f9428a.f9542e);
        sb.append(", proxy=");
        sb.append(d0Var.f9464b);
        sb.append(" hostAddress=");
        sb.append(d0Var.f9465c);
        sb.append(" cipherSuite=");
        n nVar = this.f;
        sb.append(nVar != null ? nVar.f9526b : "none");
        sb.append(" protocol=");
        sb.append(this.f11041g);
        sb.append('}');
        return sb.toString();
    }
}
