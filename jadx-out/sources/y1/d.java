package y1;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.w;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GradientType f10829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f10830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x1.a f10831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x1.a f10832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x1.a f10833e;
    public final x1.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f10834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f10835h;

    public d(String str, GradientType gradientType, Path.FillType fillType, x1.a aVar, x1.a aVar2, x1.a aVar3, x1.a aVar4, boolean z4) {
        this.f10829a = gradientType;
        this.f10830b = fillType;
        this.f10831c = aVar;
        this.f10832d = aVar2;
        this.f10833e = aVar3;
        this.f = aVar4;
        this.f10834g = str;
        this.f10835h = z4;
    }

    @Override // y1.b
    public final t1.d a(w wVar, com.airbnb.lottie.j jVar, z1.b bVar) {
        return new t1.i(wVar, jVar, bVar, this);
    }
}
