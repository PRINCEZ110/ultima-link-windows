package a3;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class i extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p3.e f113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z2.b f114e;
    public final p.c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f115g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(e eVar, c cVar) {
        super(eVar);
        z2.b bVar = z2.b.f11136d;
        this.f112c = new AtomicReference(null);
        this.f113d = new p3.e(Looper.getMainLooper(), 0);
        this.f114e = bVar;
        this.f = new p.c(0);
        this.f115g = cVar;
        eVar.a("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void c(int i3, int i6, Intent intent) {
        AtomicReference atomicReference = this.f112c;
        a0 a0Var = (a0) atomicReference.get();
        c cVar = this.f115g;
        if (i3 != 1) {
            if (i3 == 2) {
                int iB = this.f114e.b(a(), z2.c.f11137a);
                if (iB == 0) {
                    atomicReference.set(null);
                    p3.e eVar = cVar.f99n;
                    eVar.sendMessage(eVar.obtainMessage(3));
                    return;
                } else {
                    if (a0Var == null) {
                        return;
                    }
                    if (a0Var.f74b.f3386b == 18 && iB == 18) {
                        return;
                    }
                }
            }
        } else if (i6 == -1) {
            atomicReference.set(null);
            p3.e eVar2 = cVar.f99n;
            eVar2.sendMessage(eVar2.obtainMessage(3));
            return;
        } else if (i6 == 0) {
            if (a0Var != null) {
                ConnectionResult connectionResult = new ConnectionResult(1, intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, a0Var.f74b.toString());
                int i7 = a0Var.f73a;
                atomicReference.set(null);
                cVar.h(connectionResult, i7);
                return;
            }
            return;
        }
        if (a0Var != null) {
            ConnectionResult connectionResult2 = a0Var.f74b;
            int i8 = a0Var.f73a;
            atomicReference.set(null);
            cVar.h(connectionResult2, i8);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void d(Bundle bundle) {
        if (bundle != null) {
            this.f112c.set(bundle.getBoolean("resolving_error", false) ? new a0(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e() {
        if (this.f.isEmpty()) {
            return;
        }
        this.f115g.a(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        a0 a0Var = (a0) this.f112c.get();
        if (a0Var == null) {
            return;
        }
        ConnectionResult connectionResult = a0Var.f74b;
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", a0Var.f73a);
        bundle.putInt("failed_status", connectionResult.f3386b);
        bundle.putParcelable("failed_resolution", connectionResult.f3387c);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void g() {
        this.f111b = true;
        if (this.f.isEmpty()) {
            return;
        }
        this.f115g.a(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        this.f111b = false;
        c cVar = this.f115g;
        cVar.getClass();
        synchronized (c.f86r) {
            try {
                if (cVar.f97k == this) {
                    cVar.f97k = null;
                    cVar.f98l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ConnectionResult connectionResult = new ConnectionResult(13, null);
        AtomicReference atomicReference = this.f112c;
        a0 a0Var = (a0) atomicReference.get();
        int i3 = a0Var == null ? -1 : a0Var.f73a;
        atomicReference.set(null);
        this.f115g.h(connectionResult, i3);
    }
}
