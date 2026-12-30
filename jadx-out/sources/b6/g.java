package b6;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class g extends w5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f2709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f2710d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(o oVar, Object[] objArr, int i3, long j2) {
        super("OkHttp Window Update %s stream %d", objArr);
        this.f2710d = oVar;
        this.f2708b = i3;
        this.f2709c = j2;
    }

    @Override // w5.a
    public final void a() {
        o oVar = this.f2710d;
        try {
            oVar.f2746t.z(this.f2708b, this.f2709c);
        } catch (IOException e7) {
            oVar.d(e7);
        }
    }
}
