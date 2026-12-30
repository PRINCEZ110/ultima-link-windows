package y1;

import com.airbnb.lottie.w;
import t1.s;

/* JADX INFO: loaded from: classes.dex */
public final class n implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x1.a f10882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10883d;

    public n(String str, int i3, x1.a aVar, boolean z4) {
        this.f10880a = str;
        this.f10881b = i3;
        this.f10882c = aVar;
        this.f10883d = z4;
    }

    @Override // y1.b
    public final t1.d a(w wVar, com.airbnb.lottie.j jVar, z1.b bVar) {
        return new s(wVar, bVar, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.f10880a);
        sb.append(", index=");
        return a3.n.k(sb, this.f10881b, '}');
    }
}
