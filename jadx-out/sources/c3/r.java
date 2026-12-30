package c3;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public final class r extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f2859g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(c cVar, int i3) {
        super(cVar, i3, null);
        this.f2859g = cVar;
    }

    @Override // c3.j
    public final void a(ConnectionResult connectionResult) {
        this.f2859g.f2819i.a(connectionResult);
        System.currentTimeMillis();
    }

    @Override // c3.j
    public final boolean b() {
        this.f2859g.f2819i.a(ConnectionResult.f3384e);
        return true;
    }
}
