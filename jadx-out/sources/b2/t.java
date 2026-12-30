package b2;

import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.umeng.analytics.pro.bc;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0.u f2635a = a0.u.w("w", bc.aM, "ip", "op", "fr", bc.aK, "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0.u f2636b = a0.u.w("id", "layers", "w", bc.aM, bc.aD, bc.aN);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0.u f2637c = a0.u.w("list");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a0.u f2638d = a0.u.w("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0046. Please report as an issue. */
    public static com.airbnb.lottie.j a(com.airbnb.lottie.parser.moshi.b bVar) throws JsonEncodingException, EOFException {
        com.airbnb.lottie.j jVar;
        float f;
        float f3;
        float f7;
        com.airbnb.lottie.j jVar2;
        float f8;
        float f9;
        float fC = d2.g.c();
        p.e eVar = new p.e();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        p.l lVar = new p.l();
        com.airbnb.lottie.j jVar3 = new com.airbnb.lottie.j();
        bVar.d();
        float fZ = 0.0f;
        int iA = 0;
        int iA2 = 0;
        float fZ2 = 0.0f;
        float fZ3 = 0.0f;
        while (bVar.t()) {
            fC = fC;
            switch (bVar.R(f2635a)) {
                case 0:
                    iA = bVar.A();
                    fC = fC;
                    map3 = map3;
                    break;
                case 1:
                    iA2 = bVar.A();
                    fC = fC;
                    map3 = map3;
                    break;
                case 2:
                    fZ2 = (float) bVar.z();
                    arrayList2 = arrayList2;
                    map3 = map3;
                    lVar = lVar;
                    break;
                case 3:
                    fZ3 = ((float) bVar.z()) - 0.01f;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    lVar = lVar;
                    break;
                case 4:
                    fZ = (float) bVar.z();
                    arrayList2 = arrayList2;
                    map3 = map3;
                    lVar = lVar;
                    break;
                case 5:
                    map3 = map3;
                    arrayList2 = arrayList2;
                    lVar = lVar;
                    jVar = jVar3;
                    f = fZ;
                    f3 = fZ2;
                    f7 = fZ3;
                    String[] strArrSplit = bVar.H().split("\\.");
                    int i3 = Integer.parseInt(strArrSplit[0]);
                    int i6 = Integer.parseInt(strArrSplit[1]);
                    int i7 = Integer.parseInt(strArrSplit[2]);
                    if (i3 < 4 || (i3 <= 4 && (i6 < 4 || (i6 <= 4 && i7 < 0)))) {
                        jVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    jVar3 = jVar;
                    fZ2 = f3;
                    fZ3 = f7;
                    fZ = f;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    lVar = lVar;
                    break;
                case 6:
                    map3 = map3;
                    arrayList2 = arrayList2;
                    lVar = lVar;
                    com.airbnb.lottie.j jVar4 = jVar3;
                    f = fZ;
                    f3 = fZ2;
                    f7 = fZ3;
                    bVar.b();
                    int i8 = 0;
                    while (bVar.t()) {
                        com.airbnb.lottie.j jVar5 = jVar4;
                        z1.e eVarA = s.a(bVar, jVar5);
                        if (eVarA.f11112e == Layer$LayerType.f3030b) {
                            i8++;
                        }
                        arrayList.add(eVarA);
                        eVar.e(eVarA.f11111d, eVarA);
                        if (i8 > 4) {
                            d2.c.b("You have " + i8 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                        jVar4 = jVar5;
                    }
                    jVar = jVar4;
                    bVar.m();
                    jVar3 = jVar;
                    fZ2 = f3;
                    fZ3 = f7;
                    fZ = f;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    lVar = lVar;
                    break;
                case 7:
                    f = fZ;
                    f3 = fZ2;
                    f7 = fZ3;
                    bVar.b();
                    while (bVar.t()) {
                        ArrayList arrayList3 = new ArrayList();
                        p.e eVar2 = new p.e();
                        bVar.d();
                        ArrayList arrayList4 = arrayList2;
                        String strH = null;
                        String strH2 = null;
                        int iA3 = 0;
                        int iA4 = 0;
                        while (bVar.t()) {
                            map3 = map3;
                            int iR = bVar.R(f2636b);
                            if (iR != 0) {
                                p.l lVar2 = lVar;
                                if (iR != 1) {
                                    if (iR == 2) {
                                        iA3 = bVar.A();
                                    } else if (iR == 3) {
                                        iA4 = bVar.A();
                                    } else if (iR == 4) {
                                        strH2 = bVar.H();
                                    } else if (iR != 5) {
                                        bVar.S();
                                        bVar.T();
                                        jVar2 = jVar3;
                                    } else {
                                        bVar.H();
                                    }
                                    lVar = lVar2;
                                } else {
                                    bVar.b();
                                    while (bVar.t()) {
                                        z1.e eVarA2 = s.a(bVar, jVar3);
                                        eVar2.e(eVarA2.f11111d, eVarA2);
                                        arrayList3.add(eVarA2);
                                        jVar3 = jVar3;
                                    }
                                    jVar2 = jVar3;
                                    bVar.m();
                                }
                                jVar3 = jVar2;
                                lVar = lVar2;
                            } else {
                                strH = bVar.H();
                            }
                        }
                        HashMap map4 = map3;
                        p.l lVar3 = lVar;
                        com.airbnb.lottie.j jVar6 = jVar3;
                        bVar.n();
                        if (strH2 != null) {
                            map2.put(strH, new com.airbnb.lottie.x(iA3, strH, iA4, strH2));
                        } else {
                            map.put(strH, arrayList3);
                        }
                        jVar3 = jVar6;
                        arrayList2 = arrayList4;
                        map3 = map4;
                        lVar = lVar3;
                    }
                    map3 = map3;
                    arrayList2 = arrayList2;
                    lVar = lVar;
                    bVar.m();
                    jVar = jVar3;
                    jVar3 = jVar;
                    fZ2 = f3;
                    fZ3 = f7;
                    fZ = f;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    lVar = lVar;
                    break;
                case 8:
                    f = fZ;
                    f3 = fZ2;
                    float f10 = fZ3;
                    bVar.d();
                    while (bVar.t()) {
                        if (bVar.R(f2637c) != 0) {
                            bVar.S();
                            bVar.T();
                        } else {
                            bVar.b();
                            while (bVar.t()) {
                                a0.u uVar = l.f2620a;
                                bVar.d();
                                String strH3 = null;
                                String strH4 = null;
                                String strH5 = null;
                                while (bVar.t()) {
                                    int iR2 = bVar.R(l.f2620a);
                                    if (iR2 != 0) {
                                        float f11 = f10;
                                        if (iR2 == 1) {
                                            strH4 = bVar.H();
                                        } else if (iR2 == 2) {
                                            strH5 = bVar.H();
                                        } else if (iR2 != 3) {
                                            bVar.S();
                                            bVar.T();
                                        } else {
                                            bVar.z();
                                        }
                                        f10 = f11;
                                    } else {
                                        strH3 = bVar.H();
                                    }
                                }
                                bVar.n();
                                map3.put(strH4, new w1.c(strH3, strH4, strH5));
                                f10 = f10;
                            }
                            bVar.m();
                        }
                    }
                    f7 = f10;
                    bVar.n();
                    map3 = map3;
                    arrayList2 = arrayList2;
                    lVar = lVar;
                    jVar = jVar3;
                    jVar3 = jVar;
                    fZ2 = f3;
                    fZ3 = f7;
                    fZ = f;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    lVar = lVar;
                    break;
                case 9:
                    f = fZ;
                    f3 = fZ2;
                    f8 = fZ3;
                    bVar.b();
                    while (bVar.t()) {
                        a0.u uVar2 = k.f2618a;
                        ArrayList arrayList5 = new ArrayList();
                        bVar.d();
                        double dZ = 0.0d;
                        String strH6 = null;
                        String strH7 = null;
                        char cCharAt = 0;
                        while (bVar.t()) {
                            int iR3 = bVar.R(k.f2618a);
                            if (iR3 == 0) {
                                cCharAt = bVar.H().charAt(0);
                            } else if (iR3 == 1) {
                                bVar.z();
                            } else if (iR3 == 2) {
                                dZ = bVar.z();
                            } else if (iR3 == 3) {
                                strH6 = bVar.H();
                            } else if (iR3 == 4) {
                                strH7 = bVar.H();
                            } else if (iR3 != 5) {
                                bVar.S();
                                bVar.T();
                            } else {
                                bVar.d();
                                while (bVar.t()) {
                                    if (bVar.R(k.f2619b) != 0) {
                                        bVar.S();
                                        bVar.T();
                                    } else {
                                        bVar.b();
                                        while (bVar.t()) {
                                            arrayList5.add((y1.m) g.a(bVar, jVar3));
                                        }
                                        bVar.m();
                                    }
                                }
                                bVar.n();
                            }
                        }
                        bVar.n();
                        w1.d dVar = new w1.d(arrayList5, cCharAt, dZ, strH6, strH7);
                        lVar.c(dVar.hashCode(), dVar);
                    }
                    bVar.m();
                    map3 = map3;
                    arrayList2 = arrayList2;
                    lVar = lVar;
                    jVar = jVar3;
                    f7 = f8;
                    jVar3 = jVar;
                    fZ2 = f3;
                    fZ3 = f7;
                    fZ = f;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    lVar = lVar;
                    break;
                case 10:
                    bVar.b();
                    while (bVar.t()) {
                        bVar.d();
                        String strH8 = null;
                        float fZ4 = 0.0f;
                        float fZ5 = 0.0f;
                        while (bVar.t()) {
                            int iR4 = bVar.R(f2638d);
                            if (iR4 != 0) {
                                f9 = fZ;
                                if (iR4 == 1) {
                                    fZ3 = fZ3;
                                    fZ4 = (float) bVar.z();
                                } else if (iR4 != 2) {
                                    bVar.S();
                                    bVar.T();
                                } else {
                                    fZ3 = fZ3;
                                    fZ5 = (float) bVar.z();
                                }
                                fZ = f9;
                                fZ2 = fZ2;
                            } else {
                                f9 = fZ;
                                strH8 = bVar.H();
                            }
                            fZ = f9;
                        }
                        bVar.n();
                        arrayList2.add(new w1.h(strH8, fZ4, fZ5));
                        fZ3 = fZ3;
                        fZ2 = fZ2;
                        fZ = fZ;
                    }
                    f = fZ;
                    f3 = fZ2;
                    f8 = fZ3;
                    bVar.m();
                    map3 = map3;
                    arrayList2 = arrayList2;
                    lVar = lVar;
                    jVar = jVar3;
                    f7 = f8;
                    jVar3 = jVar;
                    fZ2 = f3;
                    fZ3 = f7;
                    fZ = f;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    lVar = lVar;
                    break;
                default:
                    bVar.S();
                    bVar.T();
                    map3 = map3;
                    arrayList2 = arrayList2;
                    lVar = lVar;
                    jVar = jVar3;
                    f = fZ;
                    f3 = fZ2;
                    f7 = fZ3;
                    jVar3 = jVar;
                    fZ2 = f3;
                    fZ3 = f7;
                    fZ = f;
                    arrayList2 = arrayList2;
                    map3 = map3;
                    lVar = lVar;
                    break;
            }
        }
        float f12 = fC;
        HashMap map5 = map3;
        com.airbnb.lottie.j jVar7 = jVar3;
        jVar7.f2993j = new Rect(0, 0, (int) (iA * f12), (int) (iA2 * f12));
        jVar7.f2994k = fZ2;
        jVar7.f2995l = fZ3;
        jVar7.m = fZ;
        jVar7.f2992i = arrayList;
        jVar7.f2991h = eVar;
        jVar7.f2987c = map;
        jVar7.f2988d = map2;
        jVar7.f2990g = lVar;
        jVar7.f2989e = map5;
        jVar7.f = arrayList2;
        return jVar7;
    }
}
