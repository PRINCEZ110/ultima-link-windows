package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.appcompat.app.u0;

/* JADX INFO: loaded from: classes.dex */
public class LifecycleService extends Service implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u0 f1894a = new u0(this);

    @Override // androidx.lifecycle.r
    public final m getLifecycle() {
        return (t) this.f1894a.f422b;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        s5.d.e(intent, "intent");
        this.f1894a.K(Lifecycle$Event.ON_START);
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        this.f1894a.K(Lifecycle$Event.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Lifecycle$Event lifecycle$Event = Lifecycle$Event.ON_STOP;
        u0 u0Var = this.f1894a;
        u0Var.K(lifecycle$Event);
        u0Var.K(Lifecycle$Event.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i3) {
        this.f1894a.K(Lifecycle$Event.ON_START);
        super.onStart(intent, i3);
    }
}
