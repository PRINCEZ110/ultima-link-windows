package e0;

import a3.n;
import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f8372e = new c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8376d;

    public c(int i3, int i6, int i7, int i8) {
        this.f8373a = i3;
        this.f8374b = i6;
        this.f8375c = i7;
        this.f8376d = i8;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.f8373a, cVar2.f8373a), Math.max(cVar.f8374b, cVar2.f8374b), Math.max(cVar.f8375c, cVar2.f8375c), Math.max(cVar.f8376d, cVar2.f8376d));
    }

    public static c b(int i3, int i6, int i7, int i8) {
        return (i3 == 0 && i6 == 0 && i7 == 0 && i8 == 0) ? f8372e : new c(i3, i6, i7, i8);
    }

    public static c c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return b.a(this.f8373a, this.f8374b, this.f8375c, this.f8376d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f8376d == cVar.f8376d && this.f8373a == cVar.f8373a && this.f8375c == cVar.f8375c && this.f8374b == cVar.f8374b;
    }

    public final int hashCode() {
        return (((((this.f8373a * 31) + this.f8374b) * 31) + this.f8375c) * 31) + this.f8376d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f8373a);
        sb.append(", top=");
        sb.append(this.f8374b);
        sb.append(", right=");
        sb.append(this.f8375c);
        sb.append(", bottom=");
        return n.k(sb, this.f8376d, '}');
    }
}
