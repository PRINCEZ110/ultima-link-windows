package a3;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.appcompat.app.u0;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class o implements com.google.android.gms.common.api.f, com.google.android.gms.common.api.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.c f125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0.u f127d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f131i;
    public final /* synthetic */ c m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f124a = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f128e = new HashSet();
    public final HashMap f = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f132j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ConnectionResult f133k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f134l = 0;

    public o(c cVar, com.google.android.gms.common.api.e eVar) {
        this.m = cVar;
        Looper looper = cVar.f99n.getLooper();
        u0 u0VarA = eVar.a();
        androidx.appcompat.widget.z zVar = new androidx.appcompat.widget.z((p.c) u0VarA.f422b, (String) u0VarA.f423c, (String) u0VarA.f424d);
        no.nordicsemi.android.support.v18.scanner.b bVar = (no.nordicsemi.android.support.v18.scanner.b) eVar.f3408c.f38b;
        c3.m.d(bVar);
        com.google.android.gms.common.api.c cVarA = bVar.a(eVar.f3406a, looper, zVar, eVar.f3409d, this, this);
        String str = eVar.f3407b;
        if (str != null && (cVarA instanceof c3.c)) {
            ((c3.c) cVarA).f2827r = str;
        }
        if (str != null && (cVarA instanceof g)) {
            if (cVarA != null) {
                throw new ClassCastException();
            }
            throw null;
        }
        this.f125b = cVarA;
        this.f126c = eVar.f3410e;
        this.f127d = new a0.u(3);
        this.f129g = eVar.f;
        if (!cVarA.k()) {
            this.f130h = null;
            return;
        }
        Context context = cVar.f92e;
        p3.e eVar2 = cVar.f99n;
        u0 u0VarA2 = eVar.a();
        this.f130h = new w(context, eVar2, new androidx.appcompat.widget.z((p.c) u0VarA2.f422b, (String) u0VarA2.f423c, (String) u0VarA2.f424d));
    }

    @Override // com.google.android.gms.common.api.f
    public final void a(int i3) {
        Looper looperMyLooper = Looper.myLooper();
        p3.e eVar = this.m.f99n;
        if (looperMyLooper == eVar.getLooper()) {
            h(i3);
        } else {
            eVar.post(new m(i3, 0, this));
        }
    }

    @Override // com.google.android.gms.common.api.g
    public final void b(ConnectionResult connectionResult) {
        n(connectionResult, null);
    }

    public final void c(ConnectionResult connectionResult) {
        HashSet hashSet = this.f128e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
        } else {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (c3.m.g(connectionResult, ConnectionResult.f3384e)) {
                this.f125b.i();
            }
            throw null;
        }
    }

    public final void d(Status status) {
        c3.m.c(this.m.f99n);
        e(status, null, false);
    }

    public final void e(Status status, Exception exc, boolean z4) {
        c3.m.c(this.m.f99n);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f124a.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            if (!z4 || sVar.f142a == 2) {
                if (status != null) {
                    sVar.c(status);
                } else {
                    sVar.d(exc);
                }
                it.remove();
            }
        }
    }

    public final void f() {
        LinkedList linkedList = this.f124a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            s sVar = (s) arrayList.get(i3);
            if (!this.f125b.a()) {
                return;
            }
            if (j(sVar)) {
                linkedList.remove(sVar);
            }
        }
    }

    public final void g() {
        c cVar = this.m;
        c3.m.c(cVar.f99n);
        this.f133k = null;
        c(ConnectionResult.f3384e);
        p3.e eVar = cVar.f99n;
        if (this.f131i) {
            a aVar = this.f126c;
            eVar.removeMessages(11, aVar);
            eVar.removeMessages(9, aVar);
            this.f131i = false;
        }
        Iterator it = this.f.values().iterator();
        if (it.hasNext()) {
            throw n.d(it);
        }
        f();
        i();
    }

    public final void h(int i3) {
        c cVar = this.m;
        p3.e eVar = cVar.f99n;
        c3.m.c(cVar.f99n);
        this.f133k = null;
        this.f131i = true;
        String strJ = this.f125b.j();
        a0.u uVar = this.f127d;
        uVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i3 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i3 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strJ != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strJ);
        }
        uVar.z(true, new Status(20, sb.toString(), null, null));
        a aVar = this.f126c;
        eVar.sendMessageDelayed(Message.obtain(eVar, 9, aVar), 5000L);
        eVar.sendMessageDelayed(Message.obtain(eVar, 11, aVar), 120000L);
        ((SparseIntArray) cVar.f93g.f38b).clear();
        Iterator it = this.f.values().iterator();
        if (it.hasNext()) {
            throw n.d(it);
        }
    }

    public final void i() {
        c cVar = this.m;
        p3.e eVar = cVar.f99n;
        a aVar = this.f126c;
        eVar.removeMessages(12, aVar);
        eVar.sendMessageDelayed(eVar.obtainMessage(12, aVar), cVar.f88a);
    }

    public final boolean j(s sVar) {
        Feature feature;
        if (sVar == null) {
            a0.u uVar = this.f127d;
            com.google.android.gms.common.api.c cVar = this.f125b;
            sVar.f(uVar, cVar.k());
            try {
                sVar.e(this);
                return true;
            } catch (DeadObjectException unused) {
                a(1);
                cVar.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        Feature[] featureArrB = sVar.b(this);
        if (featureArrB == null || featureArrB.length == 0) {
            feature = null;
            break;
        }
        Feature[] featureArrH = this.f125b.h();
        if (featureArrH == null) {
            featureArrH = new Feature[0];
        }
        p.b bVar = new p.b(featureArrH.length);
        for (Feature feature2 : featureArrH) {
            bVar.put(feature2.f3389a, Long.valueOf(feature2.R()));
        }
        int length = featureArrB.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                feature = null;
                break;
            }
            feature = featureArrB[i3];
            Long l6 = (Long) bVar.getOrDefault(feature.f3389a, null);
            if (l6 == null || l6.longValue() < feature.R()) {
                break;
            }
            i3++;
        }
        if (feature == null) {
            a0.u uVar2 = this.f127d;
            com.google.android.gms.common.api.c cVar2 = this.f125b;
            sVar.f(uVar2, cVar2.k());
            try {
                sVar.e(this);
                return true;
            } catch (DeadObjectException unused2) {
                a(1);
                cVar2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        Log.w("GoogleApiManager", this.f125b.getClass().getName() + " could not execute call because it requires feature (" + feature.f3389a + ", " + feature.R() + ").");
        if (!this.m.f100o || !sVar.a(this)) {
            sVar.d(new UnsupportedApiCallException(feature));
            return true;
        }
        p pVar = new p(this.f126c, feature);
        int iIndexOf = this.f132j.indexOf(pVar);
        if (iIndexOf >= 0) {
            p pVar2 = (p) this.f132j.get(iIndexOf);
            this.m.f99n.removeMessages(15, pVar2);
            p3.e eVar = this.m.f99n;
            eVar.sendMessageDelayed(Message.obtain(eVar, 15, pVar2), 5000L);
        } else {
            this.f132j.add(pVar);
            p3.e eVar2 = this.m.f99n;
            eVar2.sendMessageDelayed(Message.obtain(eVar2, 15, pVar), 5000L);
            p3.e eVar3 = this.m.f99n;
            eVar3.sendMessageDelayed(Message.obtain(eVar3, 16, pVar), 120000L);
            ConnectionResult connectionResult = new ConnectionResult(2, null);
            if (!k(connectionResult)) {
                this.m.c(connectionResult, this.f129g);
            }
        }
        return false;
    }

    public final boolean k(ConnectionResult connectionResult) {
        AtomicReference atomicReference;
        synchronized (c.f86r) {
            try {
                c cVar = this.m;
                if (cVar.f97k == null || !cVar.f98l.contains(this.f126c)) {
                    return false;
                }
                i iVar = this.m.f97k;
                int i3 = this.f129g;
                iVar.getClass();
                a0 a0Var = new a0(connectionResult, i3);
                loop0: do {
                    atomicReference = iVar.f112c;
                    do {
                        if (atomicReference.compareAndSet(null, a0Var)) {
                            iVar.f113d.post(new a0.g(5, iVar, a0Var, false));
                            break loop0;
                        }
                    } while (atomicReference.get() == null);
                } while (atomicReference.get() == null);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        c cVar = this.m;
        c3.m.c(cVar.f99n);
        com.google.android.gms.common.api.c cVar2 = this.f125b;
        if (cVar2.a() || cVar2.isConnecting()) {
            return;
        }
        try {
            a0.u uVar = cVar.f93g;
            Context context = cVar.f92e;
            SparseIntArray sparseIntArray = (SparseIntArray) uVar.f38b;
            c3.m.d(context);
            int iF = cVar2.f();
            int iB = ((SparseIntArray) uVar.f38b).get(iF, -1);
            if (iB == -1) {
                iB = 0;
                int i3 = 0;
                while (true) {
                    if (i3 >= sparseIntArray.size()) {
                        iB = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i3);
                    if (iKeyAt > iF && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (iB == -1) {
                    iB = ((z2.b) uVar.f39c).b(context, iF);
                }
                sparseIntArray.put(iF, iB);
            }
            if (iB != 0) {
                ConnectionResult connectionResult = new ConnectionResult(iB, null);
                Log.w("GoogleApiManager", "The service for " + cVar2.getClass().getName() + " is not available: " + connectionResult.toString());
                n(connectionResult, null);
                return;
            }
            q qVar = new q();
            qVar.f = cVar;
            qVar.f140d = null;
            qVar.f141e = null;
            qVar.f137a = false;
            qVar.f138b = cVar2;
            qVar.f139c = this.f126c;
            if (cVar2.k()) {
                w wVar = this.f130h;
                c3.m.d(wVar);
                Handler handler = wVar.f157c;
                androidx.appcompat.widget.z zVar = wVar.f;
                x3.a aVar = wVar.f160g;
                if (aVar != null) {
                    aVar.disconnect();
                }
                zVar.f = Integer.valueOf(System.identityHashCode(wVar));
                wVar.f160g = (x3.a) wVar.f158d.a(wVar.f156b, handler.getLooper(), zVar, (w3.a) zVar.f1007e, wVar, wVar);
                wVar.f161h = qVar;
                Set set = wVar.f159e;
                if (set == null || set.isEmpty()) {
                    handler.post(new l(2, wVar));
                } else {
                    x3.a aVar2 = wVar.f160g;
                    aVar2.getClass();
                    aVar2.e(new c3.e(aVar2));
                }
            }
            try {
                cVar2.e(qVar);
            } catch (SecurityException e7) {
                n(new ConnectionResult(10), e7);
            }
        } catch (IllegalStateException e8) {
            n(new ConnectionResult(10), e8);
        }
    }

    public final void m(s sVar) {
        c3.m.c(this.m.f99n);
        boolean zA = this.f125b.a();
        LinkedList linkedList = this.f124a;
        if (zA) {
            if (j(sVar)) {
                i();
                return;
            } else {
                linkedList.add(sVar);
                return;
            }
        }
        linkedList.add(sVar);
        ConnectionResult connectionResult = this.f133k;
        if (connectionResult == null || connectionResult.f3386b == 0 || connectionResult.f3387c == null) {
            l();
        } else {
            n(connectionResult, null);
        }
    }

    public final void n(ConnectionResult connectionResult, RuntimeException runtimeException) {
        x3.a aVar;
        c3.m.c(this.m.f99n);
        w wVar = this.f130h;
        if (wVar != null && (aVar = wVar.f160g) != null) {
            aVar.disconnect();
        }
        c3.m.c(this.m.f99n);
        this.f133k = null;
        ((SparseIntArray) this.m.f93g.f38b).clear();
        c(connectionResult);
        if ((this.f125b instanceof e3.c) && connectionResult.f3386b != 24) {
            c cVar = this.m;
            cVar.f89b = true;
            p3.e eVar = cVar.f99n;
            eVar.sendMessageDelayed(eVar.obtainMessage(19), 300000L);
        }
        if (connectionResult.f3386b == 4) {
            d(c.f85q);
            return;
        }
        if (this.f124a.isEmpty()) {
            this.f133k = connectionResult;
            return;
        }
        if (runtimeException != null) {
            c3.m.c(this.m.f99n);
            e(null, runtimeException, false);
            return;
        }
        if (!this.m.f100o) {
            d(c.d(this.f126c, connectionResult));
            return;
        }
        e(c.d(this.f126c, connectionResult), null, true);
        if (this.f124a.isEmpty() || k(connectionResult) || this.m.c(connectionResult, this.f129g)) {
            return;
        }
        if (connectionResult.f3386b == 18) {
            this.f131i = true;
        }
        if (!this.f131i) {
            d(c.d(this.f126c, connectionResult));
            return;
        }
        c cVar2 = this.m;
        a aVar2 = this.f126c;
        p3.e eVar2 = cVar2.f99n;
        eVar2.sendMessageDelayed(Message.obtain(eVar2, 9, aVar2), 5000L);
    }

    public final void o(ConnectionResult connectionResult) {
        c3.m.c(this.m.f99n);
        com.google.android.gms.common.api.c cVar = this.f125b;
        cVar.d("onSignInFailed for " + cVar.getClass().getName() + " with " + String.valueOf(connectionResult));
        n(connectionResult, null);
    }

    @Override // com.google.android.gms.common.api.f
    public final void onConnected() {
        Looper looperMyLooper = Looper.myLooper();
        p3.e eVar = this.m.f99n;
        if (looperMyLooper == eVar.getLooper()) {
            g();
        } else {
            eVar.post(new l(0, this));
        }
    }

    public final void p() {
        c3.m.c(this.m.f99n);
        Status status = c.f84p;
        d(status);
        this.f127d.z(false, status);
        for (f fVar : (f[]) this.f.keySet().toArray(new f[0])) {
            m(new z(fVar, new y3.c()));
        }
        c(new ConnectionResult(4));
        com.google.android.gms.common.api.c cVar = this.f125b;
        if (cVar.a()) {
            cVar.b(new a2.c(2, this));
        }
    }
}
