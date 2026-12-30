package x5;

import a0.u;
import a3.n;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.logging.Logger;
import okhttp3.Protocol;
import okhttp3.a0;
import okhttp3.c;
import okhttp3.c0;
import okhttp3.internal.connection.RouteException;
import okhttp3.l;
import okhttp3.o;
import okhttp3.r;
import okhttp3.w;
import okhttp3.x;
import okhttp3.z;
import okio.j;
import okio.m;
import y5.d;
import y5.i;
import z5.b;
import z5.e;
import z5.f;

/* JADX INFO: loaded from: classes.dex */
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10784a;

    public /* synthetic */ a(int i3) {
        this.f10784a = i3;
    }

    public static boolean b(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static a0 c(a0 a0Var) {
        if (a0Var == null || a0Var.f9442g == null) {
            return a0Var;
        }
        z zVarD = a0Var.d();
        zVarD.f9611g = null;
        return zVarD.a();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0235  */
    @Override // okhttp3.r
    public final a0 a(e eVar) throws Throwable {
        int i3;
        String str;
        boolean z4;
        boolean z6;
        z zVarL;
        switch (this.f10784a) {
            case 0:
                System.currentTimeMillis();
                x xVar = eVar.f11199e;
                u uVar = new u(28, xVar, null, false);
                if (xVar == null) {
                    i3 = 0;
                } else {
                    c cVarA = xVar.f;
                    if (cVarA == null) {
                        cVarA = c.a(xVar.f9600c);
                        xVar.f = cVarA;
                    }
                    if (cVarA.f9460j) {
                        i3 = 0;
                        uVar = new u(28, null, null, false);
                    } else {
                        i3 = 0;
                    }
                }
                x xVar2 = (x) uVar.f38b;
                a0 a0Var = (a0) uVar.f39c;
                if (xVar2 == null && a0Var == null) {
                    z zVar = new z();
                    zVar.f9606a = eVar.f11199e;
                    zVar.f9607b = Protocol.HTTP_1_1;
                    zVar.f9608c = 504;
                    zVar.f9609d = "Unsatisfiable Request (only-if-cached)";
                    zVar.f9611g = w5.c.f10746d;
                    zVar.f9615k = -1L;
                    zVar.f9616l = System.currentTimeMillis();
                    return zVar.a();
                }
                if (xVar2 == null) {
                    z zVarD = a0Var.d();
                    a0 a0VarC = c(a0Var);
                    if (a0VarC != null) {
                        z.b("cacheResponse", a0VarC);
                    }
                    zVarD.f9613i = a0VarC;
                    return zVarD.a();
                }
                a0 a0VarA = eVar.a(xVar2);
                if (a0Var != null) {
                    if (a0VarA.f9439c == 304) {
                        z zVarD2 = a0Var.d();
                        o oVar = a0Var.f;
                        o oVar2 = a0VarA.f;
                        ArrayList arrayList = new ArrayList(20);
                        int iF = oVar.f();
                        for (int i6 = i3; i6 < iF; i6++) {
                            String strD = oVar.d(i6);
                            String strG = oVar.g(i6);
                            if ((!"Warning".equalsIgnoreCase(strD) || !strG.startsWith(SdkVersion.MINI_VERSION)) && ("Content-Length".equalsIgnoreCase(strD) || "Content-Encoding".equalsIgnoreCase(strD) || "Content-Type".equalsIgnoreCase(strD) || !b(strD) || oVar2.c(strD) == null)) {
                                l.f9521c.getClass();
                                arrayList.add(strD);
                                arrayList.add(strG.trim());
                            }
                        }
                        int iF2 = oVar2.f();
                        for (int i7 = 0; i7 < iF2; i7++) {
                            String strD2 = oVar2.d(i7);
                            if (!"Content-Length".equalsIgnoreCase(strD2) && !"Content-Encoding".equalsIgnoreCase(strD2) && !"Content-Type".equalsIgnoreCase(strD2) && b(strD2)) {
                                l lVar = l.f9521c;
                                String strG2 = oVar2.g(i7);
                                lVar.getClass();
                                arrayList.add(strD2);
                                arrayList.add(strG2.trim());
                            }
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                        a2.c cVar = new a2.c(22);
                        Collections.addAll((ArrayList) cVar.f68b, strArr);
                        zVarD2.f = cVar;
                        zVarD2.f9615k = a0VarA.f9446k;
                        zVarD2.f9616l = a0VarA.f9447l;
                        a0 a0VarC2 = c(a0Var);
                        if (a0VarC2 != null) {
                            z.b("cacheResponse", a0VarC2);
                        }
                        zVarD2.f9613i = a0VarC2;
                        a0 a0VarC3 = c(a0VarA);
                        if (a0VarC3 != null) {
                            z.b("networkResponse", a0VarC3);
                        }
                        zVarD2.f9612h = a0VarC3;
                        zVarD2.a();
                        a0VarA.f9442g.close();
                        throw null;
                    }
                    w5.c.c(a0Var.f9442g);
                }
                z zVarD3 = a0VarA.d();
                a0 a0VarC4 = c(a0Var);
                if (a0VarC4 != null) {
                    z.b("cacheResponse", a0VarC4);
                }
                zVarD3.f9613i = a0VarC4;
                a0 a0VarC5 = c(a0VarA);
                if (a0VarC5 != null) {
                    z.b("networkResponse", a0VarC5);
                }
                zVarD3.f9612h = a0VarC5;
                return zVarD3.a();
            case 1:
                x xVar3 = eVar.f11199e;
                i iVar = eVar.f11196b;
                boolean z7 = !xVar3.f9599b.equals("GET");
                synchronized (iVar.f11065b) {
                    if (iVar.f11075n) {
                        throw new IllegalStateException("released");
                    }
                    if (iVar.f11072j != null) {
                        throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                    }
                }
                d dVar = iVar.f11070h;
                okhttp3.u uVar2 = iVar.f11064a;
                dVar.getClass();
                int i8 = eVar.f11200g;
                int i9 = eVar.f11201h;
                int i10 = eVar.f11202i;
                uVar2.getClass();
                try {
                    b bVarG = dVar.b(i8, i9, i10, uVar2.f9587t, z7).g(uVar2, eVar);
                    w wVar = iVar.f11066c;
                    l lVar2 = iVar.f11067d;
                    d dVar2 = iVar.f11070h;
                    androidx.emoji2.text.u uVar3 = new androidx.emoji2.text.u();
                    uVar3.f1625a = iVar;
                    uVar3.f1626b = lVar2;
                    uVar3.f1627c = dVar2;
                    uVar3.f1628d = bVarG;
                    synchronized (iVar.f11065b) {
                        iVar.f11072j = uVar3;
                        iVar.f11073k = false;
                        iVar.f11074l = false;
                        break;
                    }
                    return eVar.b(xVar3, iVar, uVar3);
                } catch (IOException e7) {
                    synchronized (dVar.f11031c) {
                        dVar.f11035h = true;
                        throw new RouteException(e7);
                    }
                } catch (RouteException e8) {
                    synchronized (dVar.f11031c) {
                        dVar.f11035h = true;
                        throw e8;
                    }
                }
            default:
                androidx.emoji2.text.u uVar4 = eVar.f11197c;
                if (uVar4 == null) {
                    throw new IllegalStateException();
                }
                i iVar2 = (i) uVar4.f1625a;
                b bVar = (b) uVar4.f1628d;
                l lVar3 = (l) uVar4.f1626b;
                x xVar4 = eVar.f11199e;
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    lVar3.getClass();
                    bVar.b(xVar4);
                    String str2 = xVar4.f9599b;
                    no.nordicsemi.android.support.v18.scanner.b bVar2 = xVar4.f9601d;
                    if (!o3.e.y(str2) || bVar2 == null) {
                        str = "close";
                        z4 = false;
                        iVar2.c(uVar4, true, false, null);
                        z6 = false;
                        zVarL = null;
                    } else {
                        if ("100-continue".equalsIgnoreCase(xVar4.f9600c.c("Expect"))) {
                            try {
                                bVar.c();
                                lVar3.getClass();
                                zVarL = uVar4.l(true);
                                z6 = true;
                            } catch (IOException e9) {
                                lVar3.getClass();
                                uVar4.n(e9);
                                throw e9;
                            }
                        } else {
                            zVarL = null;
                            z6 = false;
                        }
                        if (zVarL == null) {
                            str = "close";
                            long j2 = bVar2.j();
                            lVar3.getClass();
                            y5.b bVar3 = new y5.b(uVar4, bVar.f(xVar4, j2), j2);
                            Logger logger = j.f9646a;
                            m mVar = new m(bVar3);
                            bVar2.t0(mVar);
                            mVar.close();
                            z4 = false;
                        } else {
                            str = "close";
                            z4 = false;
                            iVar2.c(uVar4, true, false, null);
                            if (bVar.h().f11042h == null) {
                                bVar.h().h();
                            }
                        }
                    }
                    try {
                        bVar.a();
                        if (!z6) {
                            lVar3.getClass();
                        }
                        if (zVarL == null) {
                            zVarL = uVar4.l(z4);
                        }
                        zVarL.f9606a = xVar4;
                        zVarL.f9610e = bVar.h().f;
                        zVarL.f9615k = jCurrentTimeMillis;
                        zVarL.f9616l = System.currentTimeMillis();
                        a0 a0VarA2 = zVarL.a();
                        int i11 = a0VarA2.f9439c;
                        if (i11 == 100) {
                            z zVarL2 = uVar4.l(false);
                            zVarL2.f9606a = xVar4;
                            zVarL2.f9610e = bVar.h().f;
                            zVarL2.f9615k = jCurrentTimeMillis;
                            zVarL2.f9616l = System.currentTimeMillis();
                            a0VarA2 = zVarL2.a();
                            i11 = a0VarA2.f9439c;
                        }
                        z zVarD4 = a0VarA2.d();
                        try {
                            String strB = a0VarA2.b("Content-Type");
                            long jD = bVar.d(a0VarA2);
                            y5.c cVar2 = new y5.c(uVar4, bVar.e(a0VarA2), jD);
                            Logger logger2 = j.f9646a;
                            zVarD4.f9611g = new f(strB, jD, new okio.o(cVar2));
                            a0 a0VarA3 = zVarD4.a();
                            c0 c0Var = a0VarA3.f9442g;
                            String str3 = str;
                            if (str3.equalsIgnoreCase(a0VarA3.f9437a.f9600c.c("Connection")) || str3.equalsIgnoreCase(a0VarA3.b("Connection"))) {
                                bVar.h().h();
                            }
                            if ((i11 != 204 && i11 != 205) || c0Var.d() <= 0) {
                                return a0VarA3;
                            }
                            StringBuilder sbP = n.p(i11, "HTTP ", " had non-zero Content-Length: ");
                            sbP.append(c0Var.d());
                            throw new ProtocolException(sbP.toString());
                        } catch (IOException e10) {
                            uVar4.n(e10);
                            throw e10;
                        }
                    } catch (IOException e11) {
                        uVar4.n(e11);
                        throw e11;
                    }
                } catch (IOException e12) {
                    lVar3.getClass();
                    uVar4.n(e12);
                    throw e12;
                }
        }
    }
}
