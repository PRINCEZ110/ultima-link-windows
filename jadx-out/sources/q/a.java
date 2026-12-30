package q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9879c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f9880a;

    static {
        if (g.f9891d) {
            f9879c = null;
            f9878b = null;
        } else {
            f9879c = new a(null, false);
            f9878b = new a(null, true);
        }
    }

    public a(Throwable th, boolean z4) {
        this.f9880a = th;
    }
}
