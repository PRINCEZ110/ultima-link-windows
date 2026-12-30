package y5;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.d0;
import okhttp3.l;
import okhttp3.q;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ThreadPoolExecutor f11051g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0.a f11054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f11055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t4.b f11056e;
    public boolean f;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = w5.c.f10743a;
        f11051g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new w5.b("OkHttp ConnectionPool", true));
    }

    public f() {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.f11054c = new a0.a(20, this);
        this.f11055d = new ArrayDeque();
        this.f11056e = new t4.b();
        this.f11052a = 5;
        this.f11053b = timeUnit.toNanos(5L);
    }

    public final void a(d0 d0Var, IOException iOException) {
        if (d0Var.f9464b.type() != Proxy.Type.DIRECT) {
            okhttp3.a aVar = d0Var.f9463a;
            aVar.f9433g.connectFailed(aVar.f9428a.l(), d0Var.f9464b.address(), iOException);
        }
        t4.b bVar = this.f11056e;
        synchronized (bVar) {
            ((LinkedHashSet) bVar.f10355a).add(d0Var);
        }
    }

    public final int b(e eVar, long j2) {
        ArrayList arrayList = eVar.f11049p;
        int i3 = 0;
        while (i3 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i3);
            if (reference.get() != null) {
                i3++;
            } else {
                c6.i.f2931a.n(((h) reference).f11063a, "A connection to " + eVar.f11038c.f9463a.f9428a + " was leaked. Did you forget to close a response body?");
                arrayList.remove(i3);
                eVar.f11045k = true;
                if (arrayList.isEmpty()) {
                    eVar.f11050q = j2 - this.f11053b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public final boolean c(okhttp3.a aVar, i iVar, ArrayList arrayList, boolean z4) {
        e eVar;
        ArrayList arrayList2;
        Iterator it = this.f11055d.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            eVar = (e) it.next();
            if (!z4 || eVar.f11042h != null) {
                d0 d0Var = eVar.f11038c;
                arrayList2 = eVar.f11049p;
                if (arrayList2.size() < eVar.f11048o && !eVar.f11045k) {
                    l lVar = l.f9521c;
                    okhttp3.a aVar2 = d0Var.f9463a;
                    lVar.getClass();
                    boolean zA = aVar2.a(aVar);
                    q qVar = aVar.f9428a;
                    if (!zA) {
                        continue;
                    } else {
                        if (qVar.f9541d.equals(d0Var.f9463a.f9428a.f9541d)) {
                            break;
                        }
                        if (eVar.f11042h != null && arrayList != null) {
                            int size = arrayList.size();
                            for (int i3 = 0; i3 < size; i3++) {
                                d0 d0Var2 = (d0) arrayList.get(i3);
                                Proxy.Type type = d0Var2.f9464b.type();
                                Proxy.Type type2 = Proxy.Type.DIRECT;
                                if (type == type2 && d0Var.f9464b.type() == type2 && d0Var.f9465c.equals(d0Var2.f9465c)) {
                                    if (aVar.f9435i != e6.c.f8426a || !eVar.j(qVar)) {
                                        break;
                                    }
                                    try {
                                        aVar.f9436j.a(qVar.f9541d, eVar.f.f9527c);
                                        break;
                                    } catch (SSLPeerUnverifiedException unused) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (iVar.f11071i != null) {
            throw new IllegalStateException();
        }
        iVar.f11071i = eVar;
        arrayList2.add(new h(iVar, iVar.f));
        return true;
    }
}
