package b2;

import android.graphics.PointF;
import android.view.animation.BaseInterpolator;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.umeng.analytics.pro.bc;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0.u f2589a = a0.u.w(bc.aB, bc.aD, bc.aH, "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0.u f2590b = a0.u.w("k");

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x0086  */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX WARN: Code duplicated, block: B:75:0x0173  */
    public static x1.d a(com.airbnb.lottie.parser.moshi.b bVar, com.airbnb.lottie.j jVar) {
        x1.a aVar;
        x1.b bVarU;
        List list;
        x1.b bVar2;
        x1.b bVar3;
        Float fValueOf = Float.valueOf(0.0f);
        boolean z4 = bVar.K() == JsonReader$Token.f3051c;
        if (z4) {
            bVar.d();
        }
        x1.b bVar4 = null;
        x1.b bVarU2 = null;
        t1.c cVarA = null;
        x1.e eVarB = null;
        x1.a aVar2 = null;
        x1.b bVarU3 = null;
        x1.a aVarW = null;
        x1.b bVarU4 = null;
        x1.b bVarU5 = null;
        while (bVar.t()) {
            switch (bVar.R(f2589a)) {
                case 0:
                    bVar.d();
                    while (bVar.t()) {
                        if (bVar.R(f2590b) != 0) {
                            bVar.S();
                            bVar.T();
                        } else {
                            cVarA = a.a(bVar, jVar);
                        }
                    }
                    bVar.n();
                    bVarU2 = bVarU2;
                    break;
                case 1:
                    eVarB = a.b(bVar, jVar);
                    break;
                case 2:
                    aVar2 = new x1.a(4, r.a(bVar, jVar, 1.0f, f.f2602g, false));
                    bVarU2 = bVarU2;
                    break;
                case 3:
                    jVar.a("Lottie doesn't support 3D layers.");
                    bVarU = o3.e.u(bVar, jVar, false);
                    list = bVarU.f10766a;
                    if (list.isEmpty()) {
                        bVar2 = bVarU;
                        bVar3 = bVarU2;
                        list.add(new e2.a(jVar, fValueOf, fValueOf, (BaseInterpolator) null, 0.0f, Float.valueOf(jVar.f2995l)));
                    } else {
                        bVar2 = bVarU;
                        bVar3 = bVarU2;
                        if (((e2.a) list.get(0)).f8399b == null) {
                            list.set(0, new e2.a(jVar, fValueOf, fValueOf, (BaseInterpolator) null, 0.0f, Float.valueOf(jVar.f2995l)));
                        }
                    }
                    bVarU2 = bVar3;
                    bVar4 = bVar2;
                    break;
                case 4:
                    bVarU = o3.e.u(bVar, jVar, false);
                    list = bVarU.f10766a;
                    if (list.isEmpty()) {
                        bVar2 = bVarU;
                        bVar3 = bVarU2;
                        list.add(new e2.a(jVar, fValueOf, fValueOf, (BaseInterpolator) null, 0.0f, Float.valueOf(jVar.f2995l)));
                    } else {
                        bVar2 = bVarU;
                        bVar3 = bVarU2;
                        if (((e2.a) list.get(0)).f8399b == null) {
                            list.set(0, new e2.a(jVar, fValueOf, fValueOf, (BaseInterpolator) null, 0.0f, Float.valueOf(jVar.f2995l)));
                        }
                    }
                    bVarU2 = bVar3;
                    bVar4 = bVar2;
                    break;
                case 5:
                    aVarW = o3.e.w(bVar, jVar);
                    break;
                case 6:
                    bVarU4 = o3.e.u(bVar, jVar, false);
                    break;
                case 7:
                    bVarU5 = o3.e.u(bVar, jVar, false);
                    break;
                case 8:
                    bVarU3 = o3.e.u(bVar, jVar, false);
                    break;
                case 9:
                    bVarU2 = o3.e.u(bVar, jVar, false);
                    break;
                default:
                    bVar.S();
                    bVar.T();
                    break;
            }
        }
        x1.b bVar5 = bVarU2;
        if (z4) {
            bVar.n();
        }
        t1.c cVar = (cVarA == null || (cVarA.c() && ((PointF) ((e2.a) cVarA.f10217a.get(0)).f8399b).equals(0.0f, 0.0f))) ? null : cVarA;
        if (eVarB == null || (!(eVarB instanceof x1.c) && eVarB.c() && ((PointF) ((e2.a) eVarB.b().get(0)).f8399b).equals(0.0f, 0.0f))) {
            eVarB = null;
        }
        x1.b bVar6 = (bVar4 == null || (bVar4.c() && ((Float) ((e2.a) bVar4.f10766a.get(0)).f8399b).floatValue() == 0.0f)) ? null : bVar4;
        if (aVar2 == null) {
            aVar = null;
        } else {
            if (aVar2.c()) {
                e2.c cVar2 = (e2.c) ((e2.a) aVar2.f10766a.get(0)).f8399b;
                if (cVar2.f8418a == 1.0f && cVar2.f8419b == 1.0f) {
                    aVar = null;
                }
            }
            aVar = aVar2;
        }
        return new x1.d(cVar, eVarB, aVar, bVar6, aVarW, bVarU4, bVarU5, (bVarU3 == null || (bVarU3.c() && ((Float) ((e2.a) bVarU3.f10766a.get(0)).f8399b).floatValue() == 0.0f)) ? null : bVarU3, (bVar5 == null || (bVar5.c() && ((Float) ((e2.a) bVar5.f10766a.get(0)).f8399b).floatValue() == 0.0f)) ? null : bVar5);
    }
}
