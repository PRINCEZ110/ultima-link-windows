package a3;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Handler.Callback {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Status f84p = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Status f85q = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Object f86r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static c f87s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f88a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f89b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TelemetryData f90c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e3.b f91d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f92e;
    public final z2.b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a0.u f93g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f94h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f95i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap f96j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f97k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p.c f98l;
    public final p.c m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p3.e f99n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f100o;

    public c(Context context, Looper looper) {
        z2.b bVar = z2.b.f11136d;
        this.f88a = JL_BluetoothManager.f5191i;
        this.f89b = false;
        this.f94h = new AtomicInteger(1);
        this.f95i = new AtomicInteger(0);
        this.f96j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f97k = null;
        this.f98l = new p.c(0);
        this.m = new p.c(0);
        this.f100o = true;
        this.f92e = context;
        p3.e eVar = new p3.e(looper, this);
        Looper.getMainLooper();
        this.f99n = eVar;
        this.f = bVar;
        this.f93g = new a0.u(12);
        PackageManager packageManager = context.getPackageManager();
        if (m2.a.f9047e == null) {
            m2.a.f9047e = Boolean.valueOf(Build.VERSION.SDK_INT >= 26 && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (m2.a.f9047e.booleanValue()) {
            this.f100o = false;
        }
        eVar.sendMessage(eVar.obtainMessage(6));
    }

    public static Status d(a aVar, ConnectionResult connectionResult) {
        return new Status(17, "API: " + ((String) aVar.f70b.f39c) + " is not available on this device. Connection failed with: " + String.valueOf(connectionResult), connectionResult.f3387c, connectionResult);
    }

    public static c g(Context context) {
        c cVar;
        HandlerThread handlerThread;
        synchronized (f86r) {
            if (f87s == null) {
                synchronized (c3.v.f2871g) {
                    try {
                        handlerThread = c3.v.f2873i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            c3.v.f2873i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = c3.v.f2873i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = z2.b.f11135c;
                f87s = new c(applicationContext, looper);
            }
            cVar = f87s;
        }
        return cVar;
    }

    public final void a(i iVar) {
        synchronized (f86r) {
            try {
                if (this.f97k != iVar) {
                    this.f97k = iVar;
                    this.f98l.clear();
                }
                this.f98l.addAll(iVar.f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        if (this.f89b) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) c3.e.b().f2836a;
        if (rootTelemetryConfiguration != null && !rootTelemetryConfiguration.f3462b) {
            return false;
        }
        int i3 = ((SparseIntArray) this.f93g.f38b).get(203400000, -1);
        return i3 == -1 || i3 == 0;
    }

    public final boolean c(ConnectionResult connectionResult, int i3) {
        z2.b bVar = this.f;
        bVar.getClass();
        Context context = this.f92e;
        if (!m3.a.m(context)) {
            int i6 = connectionResult.f3386b;
            PendingIntent activity = connectionResult.f3387c;
            if (!((i6 == 0 || activity == null) ? false : true)) {
                activity = null;
                Intent intentA = bVar.a(context, i6, null);
                if (intentA != null) {
                    activity = PendingIntent.getActivity(context, 0, intentA, 201326592);
                }
            }
            if (activity != null) {
                int i7 = GoogleApiActivity.f3396b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i3);
                intent.putExtra("notify_manager", true);
                bVar.f(context, i6, PendingIntent.getActivity(context, 0, intent, p3.d.f9803a | 134217728));
                return true;
            }
        }
        return false;
    }

    public final o e(com.google.android.gms.common.api.e eVar) {
        a aVar = eVar.f3410e;
        ConcurrentHashMap concurrentHashMap = this.f96j;
        o oVar = (o) concurrentHashMap.get(aVar);
        if (oVar == null) {
            oVar = new o(this, eVar);
            concurrentHashMap.put(aVar, oVar);
        }
        if (oVar.f125b.k()) {
            this.m.add(aVar);
        }
        oVar.l();
        return oVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046  */
    public final void f(y3.c cVar, int i3, com.google.android.gms.common.api.e eVar) {
        t tVar;
        c cVar2;
        if (i3 != 0) {
            a aVar = eVar.f3410e;
            if (b()) {
                RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) c3.e.b().f2836a;
                boolean z4 = true;
                if (rootTelemetryConfiguration != null) {
                    if (rootTelemetryConfiguration.f3462b) {
                        boolean z6 = rootTelemetryConfiguration.f3463c;
                        o oVar = (o) this.f96j.get(aVar);
                        if (oVar != null) {
                            com.google.android.gms.common.api.c cVar3 = oVar.f125b;
                            if (cVar3 instanceof c3.c) {
                                c3.c cVar4 = (c3.c) cVar3;
                                if (cVar4.f2830u == null || cVar4.isConnecting()) {
                                    z4 = z6;
                                } else {
                                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = t.b(oVar, cVar4, i3);
                                    if (connectionTelemetryConfigurationB != null) {
                                        oVar.f134l++;
                                        z4 = connectionTelemetryConfigurationB.f3436c;
                                    }
                                }
                            }
                        } else {
                            z4 = z6;
                        }
                    }
                    tVar = null;
                    cVar2 = this;
                }
                cVar2 = this;
                tVar = new t(cVar2, i3, aVar, z4 ? System.currentTimeMillis() : 0L, z4 ? SystemClock.elapsedRealtime() : 0L);
            } else {
                tVar = null;
                cVar2 = this;
            }
            if (tVar != null) {
                y3.j jVar = cVar.f10894a;
                p3.e eVar2 = cVar2.f99n;
                eVar2.getClass();
                j jVar2 = new j(eVar2);
                jVar.getClass();
                jVar.f10905b.a(new y3.f(jVar2, tVar));
                jVar.g();
            }
        }
    }

    public final void h(ConnectionResult connectionResult, int i3) {
        if (c(connectionResult, i3)) {
            return;
        }
        p3.e eVar = this.f99n;
        eVar.sendMessage(eVar.obtainMessage(5, i3, 0, connectionResult));
    }

    /* JADX WARN: Code duplicated, block: B:173:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:175:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:177:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:179:0x03dd  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v9 a3.o, still in use, count: 2, list:
          (r2v9 a3.o) from 0x0399: IGET (r2v9 a3.o) A[WRAPPED] (LINE:922) a3.o.g int
          (r2v9 a3.o) from 0x039f: PHI (r2 I:??) = (r2v6 a3.o), (r2v9 a3.o) binds: [B:171:0x039e, B:229:0x039f] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r15) {
        /*
            Method dump skipped, instruction units count: 1212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a3.c.handleMessage(android.os.Message):boolean");
    }
}
