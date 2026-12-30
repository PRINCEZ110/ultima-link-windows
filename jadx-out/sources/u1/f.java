package u1;

import a0.u;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f10482i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i3, List list) {
        super(list);
        this.f10482i = i3;
    }

    @Override // u1.e
    public final Object g(e2.a aVar, float f) {
        Object obj;
        switch (this.f10482i) {
            case 0:
                return Integer.valueOf(l(aVar, f));
            case 1:
                return Integer.valueOf(l(aVar, f));
            default:
                Object obj2 = aVar.f8399b;
                u uVar = this.f10479e;
                if (uVar == null) {
                    return (f != 1.0f || (obj = aVar.f8400c) == null) ? (w1.b) obj2 : (w1.b) obj;
                }
                float f3 = aVar.f8403g;
                Float f7 = aVar.f8404h;
                float fFloatValue = f7 == null ? Float.MAX_VALUE : f7.floatValue();
                w1.b bVar = (w1.b) obj2;
                Object obj3 = aVar.f8400c;
                return (w1.b) uVar.u(f3, fFloatValue, bVar, obj3 == null ? bVar : (w1.b) obj3, f, d(), this.f10478d);
        }
    }

    public int l(e2.a aVar, float f) {
        Integer num;
        float f3;
        switch (this.f10482i) {
            case 0:
                Object obj = aVar.f8399b;
                Object obj2 = aVar.f8399b;
                if (obj == null || aVar.f8400c == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                u uVar = this.f10479e;
                return (uVar == null || (num = (Integer) uVar.u(aVar.f8403g, aVar.f8404h.floatValue(), (Integer) obj2, (Integer) aVar.f8400c, f, e(), this.f10478d)) == null) ? m2.a.r(((Integer) obj2).intValue(), d2.f.b(f, 0.0f, 1.0f), ((Integer) aVar.f8400c).intValue()) : num.intValue();
            default:
                Object obj3 = aVar.f8399b;
                Object obj4 = aVar.f8399b;
                if (obj3 == null || aVar.f8400c == null) {
                    throw new IllegalStateException("Missing values for keyframe.");
                }
                u uVar2 = this.f10479e;
                if (uVar2 != null) {
                    f3 = f;
                    Integer num2 = (Integer) uVar2.u(aVar.f8403g, aVar.f8404h.floatValue(), (Integer) obj4, (Integer) aVar.f8400c, f3, e(), this.f10478d);
                    if (num2 != null) {
                        return num2.intValue();
                    }
                } else {
                    f3 = f;
                }
                if (aVar.f8407k == 784923401) {
                    aVar.f8407k = ((Integer) obj4).intValue();
                }
                int i3 = aVar.f8407k;
                if (aVar.f8408l == 784923401) {
                    aVar.f8408l = ((Integer) aVar.f8400c).intValue();
                }
                int i6 = aVar.f8408l;
                PointF pointF = d2.f.f8336a;
                return (int) ((f3 * (i6 - i3)) + i3);
        }
    }
}
