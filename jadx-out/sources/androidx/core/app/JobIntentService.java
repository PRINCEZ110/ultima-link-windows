package androidx.core.app;

import a0.m;
import a0.n;
import a0.o;
import a0.r;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class JobIntentService extends Service {
    public static final HashMap f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f1441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f1442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f1443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1444d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f1445e;

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1445e = null;
        } else {
            this.f1445e = new ArrayList();
        }
    }

    public final void a(boolean z4) {
        if (this.f1443c == null) {
            this.f1443c = new m(this);
            n nVar = this.f1442b;
            if (nVar != null && z4) {
                synchronized (nVar) {
                    try {
                        if (!nVar.f22c) {
                            nVar.f22c = true;
                            nVar.f21b.acquire(600000L);
                            nVar.f20a.release();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f1443c.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public abstract void b();

    public final void c() {
        ArrayList arrayList = this.f1445e;
        if (arrayList != null) {
            synchronized (arrayList) {
                try {
                    this.f1443c = null;
                    ArrayList arrayList2 = this.f1445e;
                    if (arrayList2 != null && arrayList2.size() > 0) {
                        a(false);
                    } else if (!this.f1444d) {
                        this.f1442b.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        r rVar = this.f1441a;
        if (rVar != null) {
            return rVar.a();
        }
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            this.f1441a = new r(this);
            this.f1442b = null;
            return;
        }
        this.f1441a = null;
        ComponentName componentName = new ComponentName(this, getClass());
        HashMap map = f;
        n nVar = (n) map.get(componentName);
        if (nVar == null) {
            if (i3 >= 26) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            nVar = new n(this, componentName);
            map.put(componentName, nVar);
        }
        this.f1442b = nVar;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.f1445e;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f1444d = true;
                this.f1442b.a();
            }
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i3, int i6) {
        if (this.f1445e == null) {
            return 2;
        }
        synchronized (this.f1442b) {
        }
        synchronized (this.f1445e) {
            ArrayList arrayList = this.f1445e;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new o(this, intent, i6));
            a(true);
        }
        return 3;
    }
}
