package k;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class a extends no.nordicsemi.android.support.v18.scanner.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile a f8853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d1.c f8854i = new d1.c(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f8855g = new d();

    public static a x0() {
        if (f8853h != null) {
            return f8853h;
        }
        synchronized (a.class) {
            try {
                if (f8853h == null) {
                    f8853h = new a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f8853h;
    }

    public final void y0(Runnable runnable) {
        d dVar = this.f8855g;
        if (dVar.f8859i == null) {
            synchronized (dVar.f8857g) {
                try {
                    if (dVar.f8859i == null) {
                        dVar.f8859i = d.x0(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        dVar.f8859i.post(runnable);
    }
}
