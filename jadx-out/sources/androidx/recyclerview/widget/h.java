package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class h implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f2159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2160b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2161c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2162d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2163e = null;

    public h(c cVar) {
        this.f2159a = cVar;
    }

    @Override // androidx.recyclerview.widget.m0
    public final void a(int i3, int i6) {
        int i7;
        if (this.f2160b == 2 && (i7 = this.f2161c) >= i3 && i7 <= i3 + i6) {
            this.f2162d += i6;
            this.f2161c = i3;
        } else {
            e();
            this.f2161c = i3;
            this.f2162d = i6;
            this.f2160b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.m0
    public final void b(int i3, int i6) {
        e();
        this.f2159a.b(i3, i6);
    }

    @Override // androidx.recyclerview.widget.m0
    public final void c(int i3, int i6) {
        int i7;
        if (this.f2160b == 1 && i3 >= (i7 = this.f2161c)) {
            int i8 = this.f2162d;
            if (i3 <= i7 + i8) {
                this.f2162d = i8 + i6;
                this.f2161c = Math.min(i3, i7);
                return;
            }
        }
        e();
        this.f2161c = i3;
        this.f2162d = i6;
        this.f2160b = 1;
    }

    @Override // androidx.recyclerview.widget.m0
    public final void d(int i3, int i6, Object obj) {
        int i7;
        int i8;
        int i9;
        if (this.f2160b == 3 && i3 <= (i8 = this.f2162d + (i7 = this.f2161c)) && (i9 = i3 + i6) >= i7 && this.f2163e == obj) {
            this.f2161c = Math.min(i3, i7);
            this.f2162d = Math.max(i8, i9) - this.f2161c;
            return;
        }
        e();
        this.f2161c = i3;
        this.f2162d = i6;
        this.f2163e = obj;
        this.f2160b = 3;
    }

    public final void e() {
        int i3 = this.f2160b;
        if (i3 == 0) {
            return;
        }
        m0 m0Var = this.f2159a;
        if (i3 == 1) {
            m0Var.c(this.f2161c, this.f2162d);
        } else if (i3 == 2) {
            m0Var.a(this.f2161c, this.f2162d);
        } else if (i3 == 3) {
            m0Var.d(this.f2161c, this.f2162d, this.f2163e);
        }
        this.f2163e = null;
        this.f2160b = 0;
    }
}
