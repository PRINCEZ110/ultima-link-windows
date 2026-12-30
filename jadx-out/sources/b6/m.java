package b6;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class m extends w5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f2724e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, int i3, int i6) {
        super("OkHttp %s ping %08x%08x", oVar.f2732d, Integer.valueOf(i3), Integer.valueOf(i6));
        this.f2724e = oVar;
        this.f2721b = true;
        this.f2722c = i3;
        this.f2723d = i6;
    }

    @Override // w5.a
    public final void a() {
        o oVar = this.f2724e;
        boolean z4 = this.f2721b;
        try {
            oVar.f2746t.t(this.f2722c, this.f2723d, z4);
        } catch (IOException e7) {
            oVar.d(e7);
        }
    }
}
