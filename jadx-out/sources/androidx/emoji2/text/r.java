package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class r implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b2.i f1615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z2.e f1616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1617d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f1618e;
    public ThreadPoolExecutor f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ThreadPoolExecutor f1619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public no.nordicsemi.android.support.v18.scanner.b f1620h;

    public r(Context context, b2.i iVar) {
        no.nordicsemi.android.support.v18.scanner.b.h(context, "Context cannot be null");
        this.f1614a = context.getApplicationContext();
        this.f1615b = iVar;
        this.f1616c = s.f1621d;
    }

    @Override // androidx.emoji2.text.j
    public final void a(no.nordicsemi.android.support.v18.scanner.b bVar) {
        synchronized (this.f1617d) {
            this.f1620h = bVar;
        }
        synchronized (this.f1617d) {
            try {
                if (this.f1620h == null) {
                    return;
                }
                if (this.f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f1619g = threadPoolExecutor;
                    this.f = threadPoolExecutor;
                }
                this.f.execute(new a0.a(4, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f1617d) {
            try {
                this.f1620h = null;
                Handler handler = this.f1618e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f1618e = null;
                ThreadPoolExecutor threadPoolExecutor = this.f1619g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f = null;
                this.f1619g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final k0.g c() {
        try {
            z2.e eVar = this.f1616c;
            Context context = this.f1614a;
            b2.i iVar = this.f1615b;
            eVar.getClass();
            androidx.appcompat.app.i iVarA = k0.b.a(context, iVar);
            int i3 = iVarA.f361a;
            if (i3 != 0) {
                throw new RuntimeException(a3.n.f(i3, "fetchFonts failed (", ")"));
            }
            k0.g[] gVarArr = (k0.g[]) iVarA.f362b;
            if (gVarArr == null || gVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return gVarArr[0];
        } catch (PackageManager.NameNotFoundException e7) {
            throw new RuntimeException("provider not found", e7);
        }
    }
}
