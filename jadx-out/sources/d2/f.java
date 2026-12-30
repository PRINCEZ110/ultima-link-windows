package d2;

import a3.n;
import android.graphics.PointF;
import java.util.ArrayList;
import t1.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f8336a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f, float f3, float f7) {
        return Math.max(f3, Math.min(f7, f));
    }

    public static int c(float f, float f3) {
        int i3 = (int) f;
        int i6 = (int) f3;
        int i7 = i3 / i6;
        int i8 = i3 % i6;
        if (!((i3 ^ i6) >= 0) && i8 != 0) {
            i7--;
        }
        return i3 - (i6 * i7);
    }

    public static float d(float f, float f3, float f7) {
        return n.a(f3, f, f7, f);
    }

    public static void e(w1.e eVar, int i3, ArrayList arrayList, w1.e eVar2, l lVar) {
        if (eVar.a(i3, lVar.getName())) {
            String name = lVar.getName();
            w1.e eVar3 = new w1.e(eVar2);
            eVar3.f10726a.add(name);
            w1.e eVar4 = new w1.e(eVar3);
            eVar4.f10727b = lVar;
            arrayList.add(eVar4);
        }
    }
}
