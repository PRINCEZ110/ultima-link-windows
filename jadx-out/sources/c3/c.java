package c3;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.appcompat.app.q0;
import androidx.appcompat.widget.z;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.zzk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements com.google.android.gms.common.api.c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Feature[] f2811x = new Feature[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f2812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q0 f2813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f2815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f2816e;
    public final Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f2817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l f2818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f2819i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IInterface f2820j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f2821k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f2822l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e f2823n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f2824o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f2825p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f2826q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile String f2827r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ConnectionResult f2828s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2829t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile zzk f2830u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AtomicInteger f2831v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Set f2832w;

    public c(Context context, Looper looper, int i3, z zVar, com.google.android.gms.common.api.f fVar, com.google.android.gms.common.api.g gVar) {
        synchronized (v.f2871g) {
            try {
                if (v.f2872h == null) {
                    v.f2872h = new v(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        v vVar = v.f2872h;
        Object obj = z2.b.f11135c;
        m.d(fVar);
        m.d(gVar);
        e eVar = new e(fVar);
        e eVar2 = new e(gVar);
        String str = (String) zVar.f1006d;
        this.f2812a = null;
        this.f = new Object();
        this.f2817g = new Object();
        this.f2821k = new ArrayList();
        this.m = 1;
        this.f2828s = null;
        this.f2829t = false;
        this.f2830u = null;
        this.f2831v = new AtomicInteger(0);
        m.e(context, "Context must not be null");
        this.f2814c = context;
        m.e(looper, "Looper must not be null");
        m.e(vVar, "Supervisor must not be null");
        this.f2815d = vVar;
        this.f2816e = new n(this, looper);
        this.f2825p = i3;
        this.f2823n = eVar;
        this.f2824o = eVar2;
        this.f2826q = str;
        Set set = (Set) zVar.f1004b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        this.f2832w = set;
    }

    public static /* bridge */ /* synthetic */ boolean t(c cVar, int i3, int i6, IInterface iInterface) {
        synchronized (cVar.f) {
            try {
                if (cVar.m != i3) {
                    return false;
                }
                cVar.u(i6, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.api.c
    public final boolean a() {
        boolean z4;
        synchronized (this.f) {
            z4 = this.m == 4;
        }
        return z4;
    }

    @Override // com.google.android.gms.common.api.c
    public final void b(a2.c cVar) {
        ((a3.o) cVar.f68b).m.f99n.post(new a3.l(1, cVar));
    }

    @Override // com.google.android.gms.common.api.c
    public final Set c() {
        return k() ? this.f2832w : Collections.EMPTY_SET;
    }

    @Override // com.google.android.gms.common.api.c
    public final void d(String str) {
        this.f2812a = str;
        disconnect();
    }

    @Override // com.google.android.gms.common.api.c
    public final void disconnect() {
        this.f2831v.incrementAndGet();
        synchronized (this.f2821k) {
            try {
                int size = this.f2821k.size();
                for (int i3 = 0; i3 < size; i3++) {
                    j jVar = (j) this.f2821k.get(i3);
                    synchronized (jVar) {
                        jVar.f2843a = null;
                    }
                }
                this.f2821k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f2817g) {
            this.f2818h = null;
        }
        u(1, null);
    }

    @Override // com.google.android.gms.common.api.c
    public final void e(b bVar) {
        this.f2819i = bVar;
        u(2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.c
    public final void g(d dVar, Set set) {
        Bundle bundleN = n();
        String str = this.f2827r;
        int i3 = z2.c.f11137a;
        Scope[] scopeArr = GetServiceRequest.f3439o;
        Bundle bundle = new Bundle();
        int i6 = this.f2825p;
        Feature[] featureArr = GetServiceRequest.f3440p;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i6, i3, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.f3444d = this.f2814c.getPackageName();
        getServiceRequest.f3446g = bundleN;
        if (set != null) {
            getServiceRequest.f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (k()) {
            getServiceRequest.f3447h = new Account("<<default account>>", "com.google");
            if (dVar != 0) {
                getServiceRequest.f3445e = ((com.google.android.gms.internal.location.a) dVar).f3563b;
            }
        }
        getServiceRequest.f3448i = f2811x;
        getServiceRequest.f3449j = m();
        if (this instanceof com.google.android.gms.internal.location.g) {
            getServiceRequest.m = true;
        }
        try {
            synchronized (this.f2817g) {
                try {
                    l lVar = this.f2818h;
                    if (lVar != null) {
                        lVar.a(new o(this, this.f2831v.get()), getServiceRequest);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e7) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e7);
            int i7 = this.f2831v.get();
            n nVar = this.f2816e;
            nVar.sendMessage(nVar.obtainMessage(6, i7, 3));
        } catch (RemoteException e8) {
            e = e8;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i8 = this.f2831v.get();
            q qVar = new q(this, 8, null, null);
            n nVar2 = this.f2816e;
            nVar2.sendMessage(nVar2.obtainMessage(1, i8, -1, qVar));
        } catch (SecurityException e9) {
            throw e9;
        } catch (RuntimeException e10) {
            e = e10;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i9 = this.f2831v.get();
            q qVar2 = new q(this, 8, null, null);
            n nVar3 = this.f2816e;
            nVar3.sendMessage(nVar3.obtainMessage(1, i9, -1, qVar2));
        }
    }

    @Override // com.google.android.gms.common.api.c
    public final Feature[] h() {
        zzk zzkVar = this.f2830u;
        if (zzkVar == null) {
            return null;
        }
        return zzkVar.f3483b;
    }

    @Override // com.google.android.gms.common.api.c
    public final void i() {
        if (!a() || this.f2813b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // com.google.android.gms.common.api.c
    public final boolean isConnecting() {
        boolean z4;
        synchronized (this.f) {
            int i3 = this.m;
            z4 = true;
            if (i3 != 2 && i3 != 3) {
                z4 = false;
            }
        }
        return z4;
    }

    @Override // com.google.android.gms.common.api.c
    public final String j() {
        return this.f2812a;
    }

    @Override // com.google.android.gms.common.api.c
    public boolean k() {
        return false;
    }

    public abstract IInterface l(IBinder iBinder);

    public Feature[] m() {
        return f2811x;
    }

    public Bundle n() {
        return new Bundle();
    }

    public final IInterface o() {
        IInterface iInterface;
        synchronized (this.f) {
            try {
                if (this.m == 5) {
                    throw new DeadObjectException();
                }
                if (!a()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.f2820j;
                m.e(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String p();

    public abstract String q();

    public boolean r() {
        return f() >= 211700000;
    }

    public void s() {
        System.currentTimeMillis();
    }

    public final void u(int i3, IInterface iInterface) {
        q0 q0Var;
        if ((i3 == 4) != (iInterface != null)) {
            throw new IllegalArgumentException();
        }
        synchronized (this.f) {
            try {
                this.m = i3;
                this.f2820j = iInterface;
                if (i3 == 1) {
                    p pVar = this.f2822l;
                    if (pVar != null) {
                        v vVar = this.f2815d;
                        String str = (String) this.f2813b.f400b;
                        m.d(str);
                        this.f2813b.getClass();
                        if (this.f2826q == null) {
                            this.f2814c.getClass();
                        }
                        vVar.a(str, pVar, this.f2813b.f399a);
                        this.f2822l = null;
                    }
                } else if (i3 == 2 || i3 == 3) {
                    p pVar2 = this.f2822l;
                    if (pVar2 != null && (q0Var = this.f2813b) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + ((String) q0Var.f400b) + " on com.google.android.gms");
                        v vVar2 = this.f2815d;
                        String str2 = (String) this.f2813b.f400b;
                        m.d(str2);
                        this.f2813b.getClass();
                        if (this.f2826q == null) {
                            this.f2814c.getClass();
                        }
                        vVar2.a(str2, pVar2, this.f2813b.f399a);
                        this.f2831v.incrementAndGet();
                    }
                    p pVar3 = new p(this, this.f2831v.get());
                    this.f2822l = pVar3;
                    String strQ = q();
                    boolean zR = r();
                    this.f2813b = new q0(strQ, zR);
                    if (zR && f() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf((String) this.f2813b.f400b)));
                    }
                    v vVar3 = this.f2815d;
                    String str3 = (String) this.f2813b.f400b;
                    m.d(str3);
                    this.f2813b.getClass();
                    String name = this.f2826q;
                    if (name == null) {
                        name = this.f2814c.getClass().getName();
                    }
                    if (!vVar3.b(new s(str3, this.f2813b.f399a), pVar3, name)) {
                        Log.w("GmsClient", "unable to connect to service: " + ((String) this.f2813b.f400b) + " on com.google.android.gms");
                        int i6 = this.f2831v.get();
                        r rVar = new r(this, 16);
                        n nVar = this.f2816e;
                        nVar.sendMessage(nVar.obtainMessage(7, i6, -1, rVar));
                    }
                } else if (i3 == 4) {
                    m.d(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
