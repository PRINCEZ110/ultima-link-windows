package y5;

import b6.o;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.d0;
import okhttp3.l;
import okhttp3.q;
import okhttp3.w;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f11029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final okhttp3.a f11030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f11031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f11032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.appcompat.app.i f11033e;
    public final g f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f11034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d0 f11036i;

    public d(i iVar, f fVar, okhttp3.a aVar, w wVar, l lVar) {
        this.f11029a = iVar;
        this.f11031c = fVar;
        this.f11030b = aVar;
        this.f11032d = lVar;
        this.f = new g(aVar, fVar.f11056e, wVar, lVar);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    public final e a(int i3, int i6, int i7, boolean z4) throws SocketException, UnknownHostException {
        e eVar;
        Socket socket;
        Socket socketG;
        e eVar2;
        int i8;
        boolean z6;
        d0 d0Var;
        boolean z7;
        ArrayList arrayList;
        e eVar3;
        androidx.appcompat.app.i iVar;
        String hostName;
        int port;
        boolean zContains;
        synchronized (this.f11031c) {
            try {
                if (this.f11029a.d()) {
                    throw new IOException("Canceled");
                }
                this.f11035h = false;
                i iVar2 = this.f11029a;
                eVar = iVar2.f11071i;
                socket = null;
                socketG = (eVar == null || !eVar.f11045k) ? null : iVar2.g();
                i iVar3 = this.f11029a;
                eVar2 = iVar3.f11071i;
                if (eVar2 != null) {
                    eVar = null;
                } else {
                    eVar2 = null;
                }
                i8 = 1;
                if (eVar2 != null) {
                    z6 = false;
                    d0Var = null;
                } else if (this.f11031c.c(this.f11030b, iVar3, null, false)) {
                    eVar2 = this.f11029a.f11071i;
                    d0Var = null;
                    z6 = true;
                } else {
                    d0Var = this.f11036i;
                    if (d0Var != null) {
                        this.f11036i = null;
                    } else if (d()) {
                        d0Var = this.f11029a.f11071i.f11038c;
                    } else {
                        z6 = false;
                        d0Var = null;
                    }
                    z6 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        w5.c.d(socketG);
        if (eVar != null) {
            this.f11032d.getClass();
        }
        if (z6) {
            this.f11032d.getClass();
        }
        if (eVar2 != null) {
            return eVar2;
        }
        if (d0Var != null || ((iVar = this.f11033e) != null && iVar.f361a < ((ArrayList) iVar.f362b).size())) {
            z7 = false;
        } else {
            g gVar = this.f;
            if (gVar.f11061e >= gVar.f11060d.size() && gVar.f11062g.isEmpty()) {
                throw new NoSuchElementException();
            }
            ArrayList arrayList2 = new ArrayList();
            while (gVar.f11061e < gVar.f11060d.size()) {
                okhttp3.a aVar = gVar.f11057a;
                if (gVar.f11061e >= gVar.f11060d.size()) {
                    throw new SocketException("No route to " + aVar.f9428a.f9541d + "; exhausted proxy configurations: " + gVar.f11060d);
                }
                List list = gVar.f11060d;
                int i9 = gVar.f11061e;
                gVar.f11061e = i9 + 1;
                Proxy proxy = (Proxy) list.get(i9);
                l lVar = gVar.f11059c;
                gVar.f = new ArrayList();
                if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                    q qVar = aVar.f9428a;
                    hostName = qVar.f9541d;
                    port = qVar.f9542e;
                } else {
                    SocketAddress socketAddressAddress = proxy.address();
                    if (!(socketAddressAddress instanceof InetSocketAddress)) {
                        throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
                    }
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    InetAddress address = inetSocketAddress.getAddress();
                    hostName = address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
                    port = inetSocketAddress.getPort();
                }
                if (port < i8 || port > 65535) {
                    throw new SocketException("No route to " + hostName + ":" + port + "; port is out of range");
                }
                if (proxy.type() == Proxy.Type.SOCKS) {
                    gVar.f.add(InetSocketAddress.createUnresolved(hostName, port));
                } else {
                    lVar.getClass();
                    aVar.f9429b.getClass();
                    if (hostName == null) {
                        throw new UnknownHostException("hostname == null");
                    }
                    try {
                        List listAsList = Arrays.asList(InetAddress.getAllByName(hostName));
                        if (listAsList.isEmpty()) {
                            throw new UnknownHostException(aVar.f9429b + " returned no addresses for " + hostName);
                        }
                        int size = listAsList.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            gVar.f.add(new InetSocketAddress((InetAddress) listAsList.get(i10), port));
                        }
                    } catch (NullPointerException e7) {
                        UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostName));
                        unknownHostException.initCause(e7);
                        throw unknownHostException;
                    }
                }
                int size2 = gVar.f.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    d0 d0Var2 = new d0(gVar.f11057a, proxy, (InetSocketAddress) gVar.f.get(i11));
                    t4.b bVar = gVar.f11058b;
                    synchronized (bVar) {
                        zContains = ((LinkedHashSet) bVar.f10355a).contains(d0Var2);
                    }
                    if (zContains) {
                        gVar.f11062g.add(d0Var2);
                    } else {
                        arrayList2.add(d0Var2);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    break;
                }
                i8 = 1;
            }
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(gVar.f11062g);
                gVar.f11062g.clear();
            }
            this.f11033e = new androidx.appcompat.app.i(arrayList2);
            z7 = true;
        }
        synchronized (this.f11031c) {
            try {
                if (this.f11029a.d()) {
                    throw new IOException("Canceled");
                }
                if (z7) {
                    androidx.appcompat.app.i iVar4 = this.f11033e;
                    iVar4.getClass();
                    arrayList = new ArrayList((ArrayList) iVar4.f362b);
                    if (this.f11031c.c(this.f11030b, this.f11029a, arrayList, false)) {
                        eVar2 = this.f11029a.f11071i;
                        z6 = true;
                    }
                } else {
                    arrayList = null;
                }
                if (!z6) {
                    if (d0Var == null) {
                        androidx.appcompat.app.i iVar5 = this.f11033e;
                        if (!(iVar5.f361a < ((ArrayList) iVar5.f362b).size())) {
                            throw new NoSuchElementException();
                        }
                        ArrayList arrayList3 = (ArrayList) iVar5.f362b;
                        int i12 = iVar5.f361a;
                        iVar5.f361a = i12 + 1;
                        d0Var = (d0) arrayList3.get(i12);
                    }
                    eVar2 = new e(this.f11031c, d0Var);
                    this.f11034g = eVar2;
                }
                eVar3 = eVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z6) {
            this.f11032d.getClass();
            return eVar3;
        }
        eVar3.c(i3, i6, i7, z4, this.f11032d);
        this.f11031c.f11056e.a(eVar3.f11038c);
        synchronized (this.f11031c) {
            try {
                this.f11034g = null;
                if (this.f11031c.c(this.f11030b, this.f11029a, arrayList, true)) {
                    eVar3.f11045k = true;
                    socket = eVar3.f11040e;
                    eVar3 = this.f11029a.f11071i;
                    this.f11036i = d0Var;
                } else {
                    f fVar = this.f11031c;
                    if (!fVar.f) {
                        fVar.f = true;
                        f.f11051g.execute(fVar.f11054c);
                    }
                    fVar.f11055d.add(eVar3);
                    i iVar6 = this.f11029a;
                    if (iVar6.f11071i != null) {
                        throw new IllegalStateException();
                    }
                    iVar6.f11071i = eVar3;
                    eVar3.f11049p.add(new h(iVar6, iVar6.f));
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        w5.c.d(socket);
        this.f11032d.getClass();
        return eVar3;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001b A[Catch: all -> 0x0018, DONT_GENERATE, TRY_LEAVE, TryCatch #3 {all -> 0x0018, blocks: (B:4:0x0007, B:6:0x000c, B:11:0x0015, B:15:0x001b), top: B:61:0x0007 }] */
    public final e b(int i3, int i6, int i7, boolean z4, boolean z6) throws SocketException, UnknownHostException {
        e eVarA;
        while (true) {
            eVarA = a(i3, i6, i7, z4);
            synchronized (this.f11031c) {
                try {
                    if (eVarA.m != 0) {
                        if (eVarA.f11040e.isClosed() && !eVarA.f11040e.isInputShutdown() && !eVarA.f11040e.isOutputShutdown()) {
                            o oVar = eVarA.f11042h;
                            if (oVar == null) {
                                if (!z6) {
                                    break;
                                }
                                try {
                                    int soTimeout = eVarA.f11040e.getSoTimeout();
                                    try {
                                        eVarA.f11040e.setSoTimeout(1);
                                        if (!eVarA.f11043i.b()) {
                                            break;
                                        }
                                        eVarA.f11040e.setSoTimeout(soTimeout);
                                    } finally {
                                        eVarA.f11040e.setSoTimeout(soTimeout);
                                    }
                                } catch (SocketTimeoutException unused) {
                                } catch (IOException unused2) {
                                    continue;
                                }
                            } else {
                                long jNanoTime = System.nanoTime();
                                synchronized (oVar) {
                                    if (!oVar.f2734g) {
                                        if (oVar.m >= oVar.f2739l || jNanoTime < oVar.f2740n) {
                                        }
                                    }
                                }
                                break;
                            }
                        }
                        eVarA.h();
                    } else {
                        if (!(eVarA.f11042h != null)) {
                            break;
                        }
                        if (eVarA.f11040e.isClosed()) {
                        }
                        eVarA.h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return eVarA;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0032 A[Catch: all -> 0x000a, TryCatch #0 {all -> 0x000a, blocks: (B:4:0x0003, B:6:0x0008, B:10:0x000c, B:12:0x0012, B:13:0x001a, B:15:0x001c, B:17:0x0021, B:32:0x004e, B:22:0x0032, B:25:0x003f), top: B:36:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x004d  */
    public final boolean c() {
        g gVar;
        synchronized (this.f11031c) {
            try {
                boolean z4 = true;
                if (this.f11036i != null) {
                    return true;
                }
                if (d()) {
                    this.f11036i = this.f11029a.f11071i.f11038c;
                    return true;
                }
                androidx.appcompat.app.i iVar = this.f11033e;
                if (iVar == null) {
                    gVar = this.f;
                    if (!(gVar.f11061e < gVar.f11060d.size() || !gVar.f11062g.isEmpty())) {
                        z4 = false;
                    }
                } else {
                    if (!(iVar.f361a < ((ArrayList) iVar.f362b).size())) {
                        gVar = this.f;
                        if (gVar.f11061e < gVar.f11060d.size()) {
                            if (!(gVar.f11061e < gVar.f11060d.size() || !gVar.f11062g.isEmpty())) {
                                z4 = false;
                            }
                        }
                        if (!(gVar.f11061e < gVar.f11060d.size() || !gVar.f11062g.isEmpty())) {
                            z4 = false;
                        }
                    }
                }
                return z4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        e eVar = this.f11029a.f11071i;
        return eVar != null && eVar.f11046l == 0 && w5.c.o(eVar.f11038c.f9463a.f9428a, this.f11030b.f9428a);
    }
}
