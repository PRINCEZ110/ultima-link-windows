package c3;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f2843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f2845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f2847e;
    public final /* synthetic */ c f;

    public j(c cVar, int i3, Bundle bundle) {
        this.f = cVar;
        Boolean bool = Boolean.TRUE;
        this.f2845c = cVar;
        this.f2843a = bool;
        this.f2844b = false;
        this.f2846d = i3;
        this.f2847e = bundle;
    }

    public abstract void a(ConnectionResult connectionResult);

    public abstract boolean b();

    public final void c() {
        synchronized (this) {
            this.f2843a = null;
        }
        synchronized (this.f2845c.f2821k) {
            this.f2845c.f2821k.remove(this);
        }
    }
}
