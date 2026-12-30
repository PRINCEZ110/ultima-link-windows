package b2;

import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0.u f2631a = a0.u.w("k");

    public static ArrayList a(com.airbnb.lottie.parser.moshi.a aVar, com.airbnb.lottie.j jVar, float f, f0 f0Var, boolean z4) {
        com.airbnb.lottie.parser.moshi.a aVar2;
        com.airbnb.lottie.j jVar2;
        float f3;
        f0 f0Var2;
        boolean z6;
        ArrayList arrayList = new ArrayList();
        if (aVar.K() == JsonReader$Token.f) {
            jVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        aVar.d();
        while (aVar.t()) {
            if (aVar.R(f2631a) != 0) {
                aVar.T();
            } else if (aVar.K() == JsonReader$Token.f3049a) {
                aVar.b();
                if (aVar.K() == JsonReader$Token.f3054g) {
                    com.airbnb.lottie.parser.moshi.a aVar3 = aVar;
                    com.airbnb.lottie.j jVar3 = jVar;
                    float f7 = f;
                    f0 f0Var3 = f0Var;
                    boolean z7 = z4;
                    e2.a aVarB = q.b(aVar3, jVar3, f7, f0Var3, false, z7);
                    aVar2 = aVar3;
                    jVar2 = jVar3;
                    f3 = f7;
                    f0Var2 = f0Var3;
                    z6 = z7;
                    arrayList.add(aVarB);
                } else {
                    aVar2 = aVar;
                    jVar2 = jVar;
                    f3 = f;
                    f0Var2 = f0Var;
                    z6 = z4;
                    while (aVar2.t()) {
                        arrayList.add(q.b(aVar2, jVar2, f3, f0Var2, true, z6));
                    }
                }
                aVar2.m();
                aVar = aVar2;
                jVar = jVar2;
                f = f3;
                f0Var = f0Var2;
                z4 = z6;
            } else {
                com.airbnb.lottie.parser.moshi.a aVar4 = aVar;
                arrayList.add(q.b(aVar4, jVar, f, f0Var, false, z4));
                aVar = aVar4;
            }
        }
        aVar.n();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i3;
        Object obj;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            i3 = size - 1;
            if (i6 >= i3) {
                break;
            }
            e2.a aVar = (e2.a) arrayList.get(i6);
            i6++;
            e2.a aVar2 = (e2.a) arrayList.get(i6);
            aVar.f8404h = Float.valueOf(aVar2.f8403g);
            if (aVar.f8400c == null && (obj = aVar2.f8399b) != null) {
                aVar.f8400c = obj;
                if (aVar instanceof u1.l) {
                    ((u1.l) aVar).d();
                }
            }
        }
        e2.a aVar3 = (e2.a) arrayList.get(i3);
        if ((aVar3.f8399b == null || aVar3.f8400c == null) && arrayList.size() > 1) {
            arrayList.remove(aVar3);
        }
    }
}
