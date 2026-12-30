package z5;

import a3.n;
import b2.i;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.a0;
import okhttp3.d0;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.k;
import okhttp3.l;
import okhttp3.o;
import okhttp3.p;
import okhttp3.q;
import okhttp3.r;
import okhttp3.s;
import okhttp3.u;
import okhttp3.x;
import okhttp3.z;
import okio.h;
import okio.j;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11193b;

    public /* synthetic */ a(int i3, Object obj) {
        this.f11192a = i3;
        this.f11193b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:120:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:126:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:129:0x0208  */
    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0107  */
    /* JADX WARN: Code duplicated, block: B:69:0x0135  */
    /* JADX WARN: Code duplicated, block: B:96:0x0190  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.io.IOException, y5.d] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [javax.net.ssl.SSLSocketFactory] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [e6.c] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [okhttp3.f] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r29v0, types: [z5.a] */
    /* JADX WARN: Type inference failed for: r30v0, types: [z5.e] */
    /* JADX WARN: Type inference failed for: r6v3, types: [y5.i] */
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
    @Override // okhttp3.r
    public final a0 a(e eVar) throws IOException {
        q qVar;
        u uVar;
        ?? r23;
        ?? r22;
        ?? r21;
        boolean z4;
        String strB;
        p pVar;
        q qVarA;
        i iVarA;
        boolean zEquals;
        no.nordicsemi.android.support.v18.scanner.b bVar;
        boolean z6;
        Object obj;
        Proxy proxy;
        boolean z7 = true;
        switch (this.f11192a) {
            case 0:
                boolean z8 = true;
                l lVar = (l) this.f11193b;
                x xVar = eVar.f11199e;
                i iVarA2 = xVar.a();
                q qVar2 = xVar.f9598a;
                o oVar = xVar.f9600c;
                no.nordicsemi.android.support.v18.scanner.b bVar2 = xVar.f9601d;
                if (bVar2 != null) {
                    s sVarK = bVar2.k();
                    if (sVarK != null) {
                        ((a2.c) iVarA2.f2610d).B("Content-Type", sVarK.f9547a);
                    }
                    long j2 = bVar2.j();
                    if (j2 != -1) {
                        ((a2.c) iVarA2.f2610d).B("Content-Length", Long.toString(j2));
                        iVarA2.f("Transfer-Encoding");
                    } else {
                        ((a2.c) iVarA2.f2610d).B("Transfer-Encoding", "chunked");
                        iVarA2.f("Content-Length");
                    }
                }
                int i3 = 0;
                if (oVar.c("Host") == null) {
                    ((a2.c) iVarA2.f2610d).B("Host", w5.c.i(qVar2, false));
                }
                if (oVar.c("Connection") == null) {
                    ((a2.c) iVarA2.f2610d).B("Connection", "Keep-Alive");
                }
                if (oVar.c("Accept-Encoding") == null && oVar.c("Range") == null) {
                    ((a2.c) iVarA2.f2610d).B("Accept-Encoding", "gzip");
                } else {
                    z8 = false;
                }
                lVar.getClass();
                List list = Collections.EMPTY_LIST;
                if (!list.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    int size = list.size();
                    while (i3 < size) {
                        if (i3 > 0) {
                            sb.append("; ");
                        }
                        k kVar = (k) list.get(i3);
                        sb.append(kVar.f9511a);
                        sb.append('=');
                        sb.append(kVar.f9512b);
                        i3++;
                        list = list;
                    }
                    ((a2.c) iVarA2.f2610d).B("Cookie", sb.toString());
                }
                if (oVar.c("User-Agent") == null) {
                    ((a2.c) iVarA2.f2610d).B("User-Agent", "okhttp/3.14.9");
                }
                a0 a0VarA = eVar.a(iVarA2.a());
                o oVar2 = a0VarA.f;
                d.d(lVar, qVar2, oVar2);
                z zVarD = a0VarA.d();
                zVarD.f9606a = xVar;
                if (z8 && "gzip".equalsIgnoreCase(a0VarA.b("Content-Encoding")) && d.b(a0VarA)) {
                    h hVar = new h(a0VarA.f9442g.n());
                    a2.c cVarE = oVar2.e();
                    cVarE.A("Content-Encoding");
                    cVarE.A("Content-Length");
                    ArrayList arrayList = (ArrayList) cVarE.f68b;
                    String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                    a2.c cVar = new a2.c(22);
                    Collections.addAll((ArrayList) cVar.f68b, strArr);
                    zVarD.f = cVar;
                    String strB2 = a0VarA.b("Content-Type");
                    Logger logger = j.f9646a;
                    zVarD.f9611g = new f(strB2, -1L, new okio.o(hVar));
                }
                return zVarD.a();
            default:
                x xVar2 = eVar.f11199e;
                ?? r6 = eVar.f11196b;
                ?? r11 = 0;
                x xVarA = xVar2;
                a0 a0Var = null;
                int i6 = 0;
                while (true) {
                    x xVar3 = r6.f11069g;
                    if (xVar3 == null) {
                        r6.f11069g = xVarA;
                        y5.f fVar = r6.f11065b;
                        qVar = xVarA.f9598a;
                        uVar = r6.f11064a;
                        if (qVar.f9538a.equals("https")) {
                            r21 = uVar.f9578j;
                            r22 = uVar.f9580l;
                            r23 = uVar.m;
                        } else {
                            ?? r24 = r11;
                            ?? r25 = r24;
                            r23 = r25;
                            r21 = r24;
                            r22 = r25;
                        }
                        r6.f11070h = new y5.d(r6, fVar, new okhttp3.a(qVar.f9541d, qVar.f9542e, uVar.f9584q, uVar.f9577i, r21, r22, r23, uVar.f9581n, uVar.f9571b, uVar.f9572c, uVar.f9575g), r6.f11066c, r6.f11067d);
                    } else if (!w5.c.o(xVar3.f9598a, xVarA.f9598a) || !r6.f11070h.c()) {
                        if (r6.f11072j != null) {
                            throw new IllegalStateException();
                        }
                        if (r6.f11070h != null) {
                            r6.e(r11, z7);
                            r6.f11070h = r11;
                        }
                        r6.f11069g = xVarA;
                        y5.f fVar2 = r6.f11065b;
                        qVar = xVarA.f9598a;
                        uVar = r6.f11064a;
                        if (qVar.f9538a.equals("https")) {
                            r21 = uVar.f9578j;
                            r22 = uVar.f9580l;
                            r23 = uVar.m;
                        } else {
                            ?? r26 = r11;
                            ?? r27 = r26;
                            r23 = r27;
                            r21 = r26;
                            r22 = r27;
                        }
                        r6.f11070h = new y5.d(r6, fVar2, new okhttp3.a(qVar.f9541d, qVar.f9542e, uVar.f9584q, uVar.f9577i, r21, r22, r23, uVar.f9581n, uVar.f9571b, uVar.f9572c, uVar.f9575g), r6.f11066c, r6.f11067d);
                    }
                    if (r6.d()) {
                        throw new IOException("Canceled");
                    }
                    try {
                        try {
                            try {
                                a0 a0VarB = eVar.b(xVarA, r6, null);
                                if (a0Var != null) {
                                    z zVarD2 = a0VarB.d();
                                    z zVarD3 = a0Var.d();
                                    zVarD3.f9611g = null;
                                    a0 a0VarA2 = zVarD3.a();
                                    if (a0VarA2.f9442g != null) {
                                        throw new IllegalArgumentException("priorResponse.body != null");
                                    }
                                    zVarD2.f9614j = a0VarA2;
                                    a0VarB = zVarD2.a();
                                }
                                a0Var = a0VarB;
                                l.f9521c.getClass();
                                androidx.emoji2.text.u uVar2 = a0Var.m;
                                d0 d0Var = uVar2 != null ? ((b) uVar2.f1628d).h().f11038c : null;
                                u uVar3 = (u) this.f11193b;
                                a0 a0Var2 = a0Var.f9445j;
                                x xVar4 = a0Var.f9437a;
                                int i7 = a0Var.f9439c;
                                String str = xVar4.f9599b;
                                if (i7 != 307 && i7 != 308) {
                                    if (i7 != 401) {
                                        int iIntValue = Integer.MAX_VALUE;
                                        if (i7 != 503) {
                                            if (i7 == 407) {
                                                if (d0Var != null) {
                                                    proxy = d0Var.f9464b;
                                                } else {
                                                    uVar3.getClass();
                                                    proxy = null;
                                                }
                                                if (proxy.type() != Proxy.Type.HTTP) {
                                                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                                                }
                                                uVar3.f9581n.getClass();
                                            } else if (i7 != 408) {
                                                switch (i7) {
                                                    case 300:
                                                    case com.umeng.ccg.c.f7662o /* 301 */:
                                                    case com.umeng.ccg.c.f7663p /* 302 */:
                                                    case com.umeng.ccg.c.f7664q /* 303 */:
                                                        if (uVar3.f9586s) {
                                                            q qVar3 = xVar4.f9598a;
                                                            qVar3.getClass();
                                                            pVar = new p();
                                                            pVar.b(qVar3, strB);
                                                            if (pVar != null) {
                                                                qVarA = pVar.a();
                                                            } else {
                                                                qVarA = null;
                                                            }
                                                            if (qVarA != null) {
                                                                iVarA = xVar4.a();
                                                                if (o3.e.y(str)) {
                                                                    zEquals = str.equals("PROPFIND");
                                                                    if (str.equals("PROPFIND")) {
                                                                        if (zEquals) {
                                                                            bVar = xVar4.f9601d;
                                                                        } else {
                                                                            bVar = null;
                                                                        }
                                                                        iVarA.e(str, bVar);
                                                                    } else {
                                                                        iVarA.e("GET", null);
                                                                    }
                                                                    if (!zEquals) {
                                                                        iVarA.f("Transfer-Encoding");
                                                                        iVarA.f("Content-Length");
                                                                        iVarA.f("Content-Type");
                                                                    }
                                                                }
                                                                if (!w5.c.o(xVar4.f9598a, qVarA)) {
                                                                    iVarA.f("Authorization");
                                                                }
                                                                iVarA.f2608b = qVarA;
                                                                xVarA = iVarA.a();
                                                                break;
                                                            }
                                                        }
                                                    default:
                                                        xVarA = null;
                                                        break;
                                                }
                                            } else if (uVar3.f9587t && (a0Var2 == null || a0Var2.f9439c != 408)) {
                                                String strB3 = a0Var.b("Retry-After");
                                                if ((strB3 == null ? 0 : strB3.matches("\\d+") ? Integer.valueOf(strB3).intValue() : Integer.MAX_VALUE) <= 0) {
                                                    xVarA = xVar4;
                                                }
                                            }
                                        } else if (a0Var2 == null || a0Var2.f9439c != 503) {
                                            String strB4 = a0Var.b("Retry-After");
                                            if (strB4 != null && strB4.matches("\\d+")) {
                                                iIntValue = Integer.valueOf(strB4).intValue();
                                            }
                                            if (iIntValue == 0) {
                                                xVarA = xVar4;
                                            }
                                        }
                                    } else {
                                        uVar3.f9582o.getClass();
                                    }
                                    xVarA = null;
                                } else if (!str.equals("GET") && !str.equals("HEAD")) {
                                    xVarA = null;
                                } else if (uVar3.f9586s && (strB = a0Var.b("Location")) != null) {
                                    q qVar4 = xVar4.f9598a;
                                    qVar4.getClass();
                                    try {
                                        pVar = new p();
                                        pVar.b(qVar4, strB);
                                    } catch (IllegalArgumentException unused) {
                                        pVar = null;
                                    }
                                    if (pVar != null) {
                                        qVarA = pVar.a();
                                    } else {
                                        qVarA = null;
                                    }
                                    if (qVarA != null && (qVarA.f9538a.equals(xVar4.f9598a.f9538a) || uVar3.f9585r)) {
                                        iVarA = xVar4.a();
                                        if (o3.e.y(str)) {
                                            zEquals = str.equals("PROPFIND");
                                            if (str.equals("PROPFIND")) {
                                                iVarA.e("GET", null);
                                            } else {
                                                if (zEquals) {
                                                    bVar = xVar4.f9601d;
                                                } else {
                                                    bVar = null;
                                                }
                                                iVarA.e(str, bVar);
                                            }
                                            if (!zEquals) {
                                                iVarA.f("Transfer-Encoding");
                                                iVarA.f("Content-Length");
                                                iVarA.f("Content-Type");
                                            }
                                        }
                                        if (!w5.c.o(xVar4.f9598a, qVarA)) {
                                            iVarA.f("Authorization");
                                        }
                                        iVarA.f2608b = qVarA;
                                        xVarA = iVarA.a();
                                    } else {
                                        xVarA = null;
                                    }
                                } else {
                                    xVarA = null;
                                }
                                if (xVarA == null) {
                                    return a0Var;
                                }
                                w5.c.c(a0Var.f9442g);
                                synchronized (r6.f11065b) {
                                    z6 = r6.f11072j != null;
                                    break;
                                }
                                if (z6) {
                                    ((b) uVar2.f1628d).cancel();
                                    obj = null;
                                    ((y5.i) uVar2.f1625a).c(uVar2, true, true, null);
                                } else {
                                    obj = null;
                                }
                                i6++;
                                if (i6 > 20) {
                                    throw new ProtocolException(n.e(i6, "Too many follow-up requests: "));
                                }
                                r11 = obj;
                                z7 = true;
                            } catch (IOException e7) {
                                z4 = true;
                                if (!b(e7, r6, !(e7 instanceof ConnectionShutdownException), xVarA)) {
                                    throw e7;
                                }
                                r6.b();
                                r11 = 0;
                                z7 = z4;
                            }
                        } catch (RouteException e8) {
                            z4 = true;
                            if (!b(e8.c(), r6, false, xVarA)) {
                                throw e8.b();
                            }
                            r6.b();
                            r11 = 0;
                            z7 = z4;
                        }
                    } catch (Throwable th) {
                        r6.b();
                        throw th;
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public boolean b(IOException iOException, y5.i iVar, boolean z4, x xVar) {
        y5.d dVar;
        boolean z6;
        if (!((u) this.f11193b).f9587t || ((z4 && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException))) {
            return false;
        }
        if (!(iOException instanceof InterruptedIOException)) {
            if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
                return false;
            }
            dVar = iVar.f11070h;
            synchronized (dVar.f11031c) {
                z6 = dVar.f11035h;
                if (!z6) {
                }
            }
        } else if ((iOException instanceof SocketTimeoutException) && !z4) {
            dVar = iVar.f11070h;
            synchronized (dVar.f11031c) {
                z6 = dVar.f11035h;
            }
            if (!z6 && iVar.f11070h.c()) {
                return true;
            }
        }
        return false;
    }
}
