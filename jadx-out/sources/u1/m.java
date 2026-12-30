package u1;

import a0.u;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m extends k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f10494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f10495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final PathMeasure f10496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l f10497l;

    public m(ArrayList arrayList) {
        super(arrayList);
        this.f10494i = new PointF();
        this.f10495j = new float[2];
        this.f10496k = new PathMeasure();
    }

    @Override // u1.e
    public final Object g(e2.a aVar, float f) {
        float f3;
        l lVar = (l) aVar;
        Path path = lVar.f10492q;
        if (path == null) {
            return (PointF) aVar.f8399b;
        }
        u uVar = this.f10479e;
        if (uVar != null) {
            f3 = f;
            PointF pointF = (PointF) uVar.u(lVar.f8403g, lVar.f8404h.floatValue(), (PointF) lVar.f8399b, (PointF) lVar.f8400c, e(), f3, this.f10478d);
            if (pointF != null) {
                return pointF;
            }
        } else {
            f3 = f;
        }
        l lVar2 = this.f10497l;
        PathMeasure pathMeasure = this.f10496k;
        if (lVar2 != lVar) {
            pathMeasure.setPath(path, false);
            this.f10497l = lVar;
        }
        float length = pathMeasure.getLength() * f3;
        float[] fArr = this.f10495j;
        pathMeasure.getPosTan(length, fArr, null);
        float f7 = fArr[0];
        float f8 = fArr[1];
        PointF pointF2 = this.f10494i;
        pointF2.set(f7, f8);
        return pointF2;
    }
}
