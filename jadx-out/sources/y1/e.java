package y1;

import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import com.airbnb.lottie.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GradientType f10837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x1.a f10838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x1.a f10839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x1.a f10840e;
    public final x1.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x1.b f10841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ShapeStroke$LineCapType f10842h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ShapeStroke$LineJoinType f10843i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f10844j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f10845k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final x1.b f10846l;
    public final boolean m;

    public e(String str, GradientType gradientType, x1.a aVar, x1.a aVar2, x1.a aVar3, x1.a aVar4, x1.b bVar, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f, ArrayList arrayList, x1.b bVar2, boolean z4) {
        this.f10836a = str;
        this.f10837b = gradientType;
        this.f10838c = aVar;
        this.f10839d = aVar2;
        this.f10840e = aVar3;
        this.f = aVar4;
        this.f10841g = bVar;
        this.f10842h = shapeStroke$LineCapType;
        this.f10843i = shapeStroke$LineJoinType;
        this.f10844j = f;
        this.f10845k = arrayList;
        this.f10846l = bVar2;
        this.m = z4;
    }

    @Override // y1.b
    public final t1.d a(w wVar, com.airbnb.lottie.j jVar, z1.b bVar) {
        return new t1.j(wVar, bVar, this);
    }
}
