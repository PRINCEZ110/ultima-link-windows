package a3;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public final class q implements c3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f141e;
    public Object f;

    @Override // c3.b
    public void a(ConnectionResult connectionResult) {
        ((c) this.f).f99n.post(new a0.g(3, this, connectionResult, false));
    }

    public void b(ConnectionResult connectionResult) {
        o oVar = (o) ((c) this.f).f96j.get((a) this.f139c);
        if (oVar != null) {
            oVar.o(connectionResult);
        }
    }
}
