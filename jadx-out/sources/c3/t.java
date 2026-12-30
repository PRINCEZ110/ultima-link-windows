package c3;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class t implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2864a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2865b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IBinder f2867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f2868e;
    public ComponentName f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v f2869g;

    public t(v vVar, s sVar) {
        this.f2869g = vVar;
        this.f2868e = sVar;
    }

    public final void a(String str, Executor executor) throws Throwable {
        this.f2865b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            v vVar = this.f2869g;
            k3.a aVar = vVar.f2877d;
            Context context = vVar.f2875b;
            try {
                boolean zB = aVar.b(context, str, this.f2868e.a(context), this, executor);
                this.f2866c = zB;
                if (zB) {
                    this.f2869g.f2876c.sendMessageDelayed(this.f2869g.f2876c.obtainMessage(1, this.f2868e), this.f2869g.f);
                } else {
                    this.f2865b = 2;
                    try {
                        v vVar2 = this.f2869g;
                        vVar2.f2877d.a(vVar2.f2875b, this);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                StrictMode.setVmPolicy(vmPolicy);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                StrictMode.setVmPolicy(vmPolicy);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f2869g.f2874a) {
            try {
                this.f2869g.f2876c.removeMessages(1, this.f2868e);
                this.f2867d = iBinder;
                this.f = componentName;
                Iterator it = this.f2864a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f2865b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f2869g.f2874a) {
            try {
                this.f2869g.f2876c.removeMessages(1, this.f2868e);
                this.f2867d = null;
                this.f = componentName;
                Iterator it = this.f2864a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f2865b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
