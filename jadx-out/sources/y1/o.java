package y1;

import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import com.airbnb.lottie.w;
import java.util.ArrayList;
import t1.t;

/* JADX INFO: loaded from: classes.dex */
public final class o implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x1.b f10885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f10886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x1.a f10887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x1.a f10888e;
    public final x1.b f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ShapeStroke$LineCapType f10889g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ShapeStroke$LineJoinType f10890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f10891i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f10892j;

    public o(String str, x1.b bVar, ArrayList arrayList, x1.a aVar, x1.a aVar2, x1.b bVar2, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f, boolean z4) {
        this.f10884a = str;
        this.f10885b = bVar;
        this.f10886c = arrayList;
        this.f10887d = aVar;
        this.f10888e = aVar2;
        this.f = bVar2;
        this.f10889g = shapeStroke$LineCapType;
        this.f10890h = shapeStroke$LineJoinType;
        this.f10891i = f;
        this.f10892j = z4;
    }

    @Override // y1.b
    public final t1.d a(w wVar, com.airbnb.lottie.j jVar, z1.b bVar) {
        return new t(wVar, bVar, this);
    }
}
