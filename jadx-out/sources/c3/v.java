package c3;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f2871g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static v f2872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static HandlerThread f2873i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2874a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile p3.e f2876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k3.a f2877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2878e;
    public final long f;

    public v(Context context, Looper looper) {
        u uVar = new u(this);
        this.f2875b = context.getApplicationContext();
        p3.e eVar = new p3.e(looper, uVar);
        Looper.getMainLooper();
        this.f2876c = eVar;
        if (k3.a.f8886b == null) {
            synchronized (k3.a.f8885a) {
                try {
                    if (k3.a.f8886b == null) {
                        k3.a aVar = new k3.a();
                        new ConcurrentHashMap();
                        k3.a.f8886b = aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        k3.a aVar2 = k3.a.f8886b;
        m.d(aVar2);
        this.f2877d = aVar2;
        this.f2878e = 5000L;
        this.f = 300000L;
    }

    public final void a(String str, ServiceConnection serviceConnection, boolean z4) {
        s sVar = new s(str, z4);
        m.e(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f2874a) {
            try {
                t tVar = (t) this.f2874a.get(sVar);
                if (tVar == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(sVar.toString()));
                }
                if (!tVar.f2864a.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(sVar.toString()));
                }
                tVar.f2864a.remove(serviceConnection);
                if (tVar.f2864a.isEmpty()) {
                    this.f2876c.sendMessageDelayed(this.f2876c.obtainMessage(0, sVar), this.f2878e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(s sVar, p pVar, String str) {
        boolean z4;
        synchronized (this.f2874a) {
            try {
                t tVar = (t) this.f2874a.get(sVar);
                if (tVar == null) {
                    tVar = new t(this, sVar);
                    tVar.f2864a.put(pVar, pVar);
                    tVar.a(str, null);
                    this.f2874a.put(sVar, tVar);
                } else {
                    this.f2876c.removeMessages(0, sVar);
                    if (tVar.f2864a.containsKey(pVar)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(sVar.toString()));
                    }
                    tVar.f2864a.put(pVar, pVar);
                    int i3 = tVar.f2865b;
                    if (i3 == 1) {
                        pVar.onServiceConnected(tVar.f, tVar.f2867d);
                    } else if (i3 == 2) {
                        tVar.a(str, null);
                    }
                }
                z4 = tVar.f2866c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z4;
    }
}
