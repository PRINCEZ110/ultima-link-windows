package androidx.core.widget;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f1496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1498e;
    public long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1501i;

    public final float a(long j2) {
        long j5 = this.f1498e;
        if (j2 < j5) {
            return 0.0f;
        }
        long j6 = this.f1499g;
        if (j6 < 0 || j2 < j6) {
            return h.b((j2 - j5) / this.f1494a, 0.0f, 1.0f) * 0.5f;
        }
        float f = this.f1500h;
        return (h.b((j2 - j6) / this.f1501i, 0.0f, 1.0f) * f) + (1.0f - f);
    }
}
