package a6;

import java.io.IOException;
import okio.s;
import okio.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final okio.g f194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f196c;

    public a(g gVar) {
        this.f196c = gVar;
        this.f194a = new okio.g(gVar.f211c.e());
    }

    public final void b() {
        g gVar = this.f196c;
        int i3 = gVar.f213e;
        if (i3 == 6) {
            return;
        }
        if (i3 != 5) {
            throw new IllegalStateException("state: " + gVar.f213e);
        }
        okio.g gVar2 = this.f194a;
        u uVar = gVar2.f9636e;
        gVar2.f9636e = u.f9670d;
        uVar.a();
        uVar.b();
        gVar.f213e = 6;
    }

    @Override // okio.s
    public final u e() {
        return this.f194a;
    }

    @Override // okio.s
    public long y(long j2, okio.d dVar) throws IOException {
        g gVar = this.f196c;
        try {
            return gVar.f211c.y(j2, dVar);
        } catch (IOException e7) {
            gVar.f210b.h();
            b();
            throw e7;
        }
    }
}
