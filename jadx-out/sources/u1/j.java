package u1;

import a0.u;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j extends k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f10490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f10491j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(int i3, List list) {
        super(list);
        this.f10490i = i3;
        switch (i3) {
            case 1:
                super(list);
                this.f10491j = new PointF();
                break;
            case 2:
                super(list);
                this.f10491j = new e2.c();
                break;
            default:
                y1.c cVar = (y1.c) ((e2.a) list.get(0)).f8399b;
                int length = cVar != null ? cVar.f10828b.length : 0;
                this.f10491j = new y1.c(new float[length], new int[length]);
                break;
        }
    }

    @Override // u1.e
    public final Object g(e2.a aVar, float f) {
        Object obj;
        float f3;
        switch (this.f10490i) {
            case 0:
                y1.c cVar = (y1.c) this.f10491j;
                y1.c cVar2 = (y1.c) aVar.f8399b;
                y1.c cVar3 = (y1.c) aVar.f8400c;
                cVar.getClass();
                int[] iArr = cVar2.f10828b;
                int length = iArr.length;
                int[] iArr2 = cVar3.f10828b;
                if (length != iArr2.length) {
                    StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                    sb.append(iArr.length);
                    sb.append(" vs ");
                    throw new IllegalArgumentException(a3.n.l(sb, iArr2.length, ")"));
                }
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    cVar.f10827a[i3] = d2.f.d(cVar2.f10827a[i3], cVar3.f10827a[i3], f);
                    cVar.f10828b[i3] = m2.a.r(iArr[i3], f, iArr2[i3]);
                }
                return cVar;
            case 1:
                return l(aVar, f, f, f);
            default:
                e2.c cVar4 = (e2.c) this.f10491j;
                Object obj2 = aVar.f8399b;
                if (obj2 == null || (obj = aVar.f8400c) == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                e2.c cVar5 = (e2.c) obj2;
                e2.c cVar6 = (e2.c) obj;
                u uVar = this.f10479e;
                if (uVar != null) {
                    f3 = f;
                    e2.c cVar7 = (e2.c) uVar.u(aVar.f8403g, aVar.f8404h.floatValue(), cVar5, cVar6, f3, e(), this.f10478d);
                    if (cVar7 != null) {
                        return cVar7;
                    }
                } else {
                    f3 = f;
                }
                float fD = d2.f.d(cVar5.f8418a, cVar6.f8418a, f3);
                float fD2 = d2.f.d(cVar5.f8419b, cVar6.f8419b, f3);
                cVar4.f8418a = fD;
                cVar4.f8419b = fD2;
                return cVar4;
        }
    }

    @Override // u1.e
    public /* bridge */ /* synthetic */ Object h(e2.a aVar, float f, float f3, float f7) {
        switch (this.f10490i) {
            case 1:
                return l(aVar, f, f3, f7);
            default:
                return super.h(aVar, f, f3, f7);
        }
    }

    public PointF l(e2.a aVar, float f, float f3, float f7) {
        Object obj;
        PointF pointF;
        PointF pointF2 = (PointF) this.f10491j;
        Object obj2 = aVar.f8399b;
        if (obj2 == null || (obj = aVar.f8400c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF3 = (PointF) obj2;
        PointF pointF4 = (PointF) obj;
        u uVar = this.f10479e;
        if (uVar != null && (pointF = (PointF) uVar.u(aVar.f8403g, aVar.f8404h.floatValue(), pointF3, pointF4, f, e(), this.f10478d)) != null) {
            return pointF;
        }
        float f8 = pointF3.x;
        float fA = a3.n.a(pointF4.x, f8, f3, f8);
        float f9 = pointF3.y;
        pointF2.set(fA, a3.n.a(pointF4.y, f9, f7, f9));
        return pointF2;
    }
}
