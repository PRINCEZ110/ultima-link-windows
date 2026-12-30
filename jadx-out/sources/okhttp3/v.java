package okhttp3;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class v extends w5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f9591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile AtomicInteger f9592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f9593d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, e eVar) {
        super("OkHttp %s", wVar.f9596c.f9598a.k());
        this.f9593d = wVar;
        this.f9592c = new AtomicInteger(0);
        this.f9591b = eVar;
    }

    @Override // w5.a
    public final void a() {
        e eVar = this.f9591b;
        w wVar = this.f9593d;
        u uVar = wVar.f9594a;
        wVar.f9595b.f11068e.i();
        boolean z4 = false;
        try {
            try {
                try {
                    eVar.onResponse(wVar, wVar.b());
                } catch (IOException e7) {
                    e = e7;
                    z4 = true;
                    if (z4) {
                        c6.i.f2931a.m(4, "Callback failure for " + wVar.d(), e);
                    } else {
                        eVar.onFailure(wVar, e);
                    }
                } catch (Throwable th) {
                    th = th;
                    z4 = true;
                    wVar.f9595b.a();
                    if (!z4) {
                        IOException iOException = new IOException("canceled due to " + th);
                        iOException.addSuppressed(th);
                        eVar.onFailure(wVar, iOException);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                uVar.f9570a.f(this);
                throw th2;
            }
        } catch (IOException e8) {
            e = e8;
        } catch (Throwable th3) {
            th = th3;
        }
        uVar.f9570a.f(this);
    }
}
