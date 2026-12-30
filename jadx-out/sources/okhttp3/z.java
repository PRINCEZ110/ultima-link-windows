package okhttp3;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f9606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Protocol f9607b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n f9610e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c0 f9611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a0 f9612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a0 f9613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a0 f9614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f9615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9616l;
    public androidx.emoji2.text.u m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9608c = -1;
    public a2.c f = new a2.c(22);

    public static void b(String str, a0 a0Var) {
        if (a0Var.f9442g != null) {
            throw new IllegalArgumentException(str.concat(".body != null"));
        }
        if (a0Var.f9443h != null) {
            throw new IllegalArgumentException(str.concat(".networkResponse != null"));
        }
        if (a0Var.f9444i != null) {
            throw new IllegalArgumentException(str.concat(".cacheResponse != null"));
        }
        if (a0Var.f9445j != null) {
            throw new IllegalArgumentException(str.concat(".priorResponse != null"));
        }
    }

    public final a0 a() {
        if (this.f9606a == null) {
            throw new IllegalStateException("request == null");
        }
        if (this.f9607b == null) {
            throw new IllegalStateException("protocol == null");
        }
        if (this.f9608c >= 0) {
            if (this.f9609d != null) {
                return new a0(this);
            }
            throw new IllegalStateException("message == null");
        }
        throw new IllegalStateException("code < 0: " + this.f9608c);
    }
}
