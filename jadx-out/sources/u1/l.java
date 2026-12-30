package u1;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class l extends e2.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Path f10492q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final e2.a f10493r;

    public l(com.airbnb.lottie.j jVar, e2.a aVar) {
        super(jVar, (PointF) aVar.f8399b, (PointF) aVar.f8400c, aVar.f8401d, aVar.f8402e, aVar.f, aVar.f8403g, aVar.f8404h);
        this.f10493r = aVar;
        d();
    }

    public final void d() {
        Object obj;
        Object obj2 = this.f8400c;
        Object obj3 = this.f8399b;
        boolean z4 = (obj2 == null || obj3 == null || !((PointF) obj3).equals(((PointF) obj2).x, ((PointF) obj2).y)) ? false : true;
        if (obj3 == null || (obj = this.f8400c) == null || z4) {
            return;
        }
        PointF pointF = (PointF) obj3;
        PointF pointF2 = (PointF) obj;
        e2.a aVar = this.f10493r;
        PointF pointF3 = aVar.f8410o;
        PointF pointF4 = aVar.f8411p;
        com.blankj.utilcode.util.r rVar = d2.g.f8337a;
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f = pointF3.x + pointF.x;
            float f3 = pointF.y + pointF3.y;
            float f7 = pointF2.x;
            float f8 = f7 + pointF4.x;
            float f9 = pointF2.y;
            path.cubicTo(f, f3, f8, f9 + pointF4.y, f7, f9);
        }
        this.f10492q = path;
    }
}
