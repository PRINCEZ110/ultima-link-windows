package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements r {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d0 f1910i = new d0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1912b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f1915e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1913c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1914d = true;
    public final t f = new t(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a0.a f1916g = new a0.a(5, this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a2.c f1917h = new a2.c(7, this);

    public final void a() {
        int i3 = this.f1912b + 1;
        this.f1912b = i3;
        if (i3 == 1) {
            if (this.f1913c) {
                this.f.e(Lifecycle$Event.ON_RESUME);
                this.f1913c = false;
            } else {
                Handler handler = this.f1915e;
                s5.d.b(handler);
                handler.removeCallbacks(this.f1916g);
            }
        }
    }

    @Override // androidx.lifecycle.r
    public final m getLifecycle() {
        return this.f;
    }
}
