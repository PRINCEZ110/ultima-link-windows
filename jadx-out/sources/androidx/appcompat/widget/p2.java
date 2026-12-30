package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f921e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f923h;

    public final void a(int i3, int i6) {
        this.f919c = i3;
        this.f920d = i6;
        this.f923h = true;
        if (this.f922g) {
            if (i6 != Integer.MIN_VALUE) {
                this.f917a = i6;
            }
            if (i3 != Integer.MIN_VALUE) {
                this.f918b = i3;
                return;
            }
            return;
        }
        if (i3 != Integer.MIN_VALUE) {
            this.f917a = i3;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f918b = i6;
        }
    }
}
