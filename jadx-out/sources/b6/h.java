package b6;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends w5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2711b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2712c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar, Object[] objArr) {
        super("OkHttp %s ping", objArr);
        this.f2712c = oVar;
    }

    @Override // w5.a
    public final void a() {
        switch (this.f2711b) {
            case 0:
                o oVar = (o) this.f2712c;
                oVar.getClass();
                try {
                    oVar.f2746t.t(2, 0, false);
                } catch (IOException e7) {
                    oVar.d(e7);
                    return;
                }
                break;
            default:
                o oVar2 = (o) ((n) this.f2712c).f2726c;
                oVar2.f2730b.a(oVar2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(n nVar, Object[] objArr) {
        super("OkHttp %s settings", objArr);
        this.f2712c = nVar;
    }
}
