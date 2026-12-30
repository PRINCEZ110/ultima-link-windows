package y1;

import android.graphics.Path;
import com.airbnb.lottie.w;

/* JADX INFO: loaded from: classes.dex */
public final class l implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f10873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x1.a f10875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x1.a f10876e;
    public final boolean f;

    public l(String str, boolean z4, Path.FillType fillType, x1.a aVar, x1.a aVar2, boolean z6) {
        this.f10874c = str;
        this.f10872a = z4;
        this.f10873b = fillType;
        this.f10875d = aVar;
        this.f10876e = aVar2;
        this.f = z6;
    }

    @Override // y1.b
    public final t1.d a(w wVar, com.airbnb.lottie.j jVar, z1.b bVar) {
        return new t1.h(wVar, bVar, this);
    }

    public final String toString() {
        return a3.n.n(new StringBuilder("ShapeFill{color=, fillEnabled="), this.f10872a, '}');
    }
}
