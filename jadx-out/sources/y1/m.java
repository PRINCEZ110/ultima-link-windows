package y1;

import com.airbnb.lottie.w;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f10878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10879c;

    public m(String str, List list, boolean z4) {
        this.f10877a = str;
        this.f10878b = list;
        this.f10879c = z4;
    }

    @Override // y1.b
    public final t1.d a(w wVar, com.airbnb.lottie.j jVar, z1.b bVar) {
        return new t1.e(wVar, bVar, this, jVar);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f10877a + "' Shapes: " + Arrays.toString(this.f10878b.toArray()) + '}';
    }
}
