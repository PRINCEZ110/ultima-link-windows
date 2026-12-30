package b2;

import android.graphics.Color;
import android.view.animation.BaseInterpolator;
import com.airbnb.lottie.model.content.Mask$MaskMode;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import com.airbnb.lottie.parser.moshi.JsonEncodingException;
import com.umeng.analytics.pro.bc;
import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0.u f2632a = a0.u.w("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", bc.aO, "ef", "sr", "st", "w", bc.aM, "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0.u f2633b = a0.u.w("d", bc.aB);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0.u f2634c = a0.u.w("ty", "nm");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [x1.a] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v9, types: [x1.a] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [x1.a] */
    /* JADX WARN: Type inference failed for: r5v7, types: [x1.a] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v50 */
    public static z1.e a(com.airbnb.lottie.parser.moshi.b bVar, com.airbnb.lottie.j jVar) throws JsonEncodingException, EOFException {
        Float f;
        String str;
        boolean z4;
        byte b3;
        long j2;
        x1.b bVar2;
        x1.b bVar3;
        x1.b bVar4;
        x1.b bVar5;
        ?? r6;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        bVar.d();
        boolean z6 = false;
        int iC = 0;
        int iC2 = 0;
        int color = 0;
        boolean zX = false;
        float fZ = 0.0f;
        float fZ2 = 0.0f;
        float fZ3 = 0.0f;
        float fZ4 = 0.0f;
        float fZ5 = 0.0f;
        Layer$MatteType layer$MatteType = Layer$MatteType.f3033a;
        Layer$LayerType layer$LayerType = null;
        String strH = null;
        t4.b bVar6 = null;
        i iVar = null;
        x1.d dVarA = null;
        x1.a aVar = null;
        androidx.emoji2.text.u uVar = null;
        x1.b bVarU = null;
        float fZ6 = 1.0f;
        String strH2 = null;
        String strH3 = "UNSET";
        long jA = 0;
        long jA2 = -1;
        while (bVar.t()) {
            boolean z7 = true;
            switch (bVar.R(f2632a)) {
                case 0:
                    jA2 = jA2;
                    strH3 = bVar.H();
                    jA2 = jA2;
                    break;
                case 1:
                    jA = bVar.A();
                    fValueOf = fValueOf;
                    jA2 = jA2;
                    break;
                case 2:
                    jA2 = jA2;
                    strH = bVar.H();
                    jA2 = jA2;
                    break;
                case 3:
                    f = fValueOf;
                    str = strH2;
                    jA2 = jA2;
                    z4 = z6;
                    int iA = bVar.A();
                    layer$LayerType = iA < 6 ? Layer$LayerType.values()[iA] : Layer$LayerType.f3031c;
                    z6 = z4;
                    fValueOf = f;
                    strH2 = str;
                    jA2 = jA2;
                    break;
                case 4:
                    jA2 = bVar.A();
                    fValueOf = fValueOf;
                    strH2 = strH2;
                    break;
                case 5:
                    f = fValueOf;
                    str = strH2;
                    jA2 = jA2;
                    iC = (int) (d2.g.c() * bVar.A());
                    fValueOf = f;
                    strH2 = str;
                    jA2 = jA2;
                    break;
                case 6:
                    f = fValueOf;
                    str = strH2;
                    jA2 = jA2;
                    iC2 = (int) (d2.g.c() * bVar.A());
                    fValueOf = f;
                    strH2 = str;
                    jA2 = jA2;
                    break;
                case 7:
                    color = Color.parseColor(bVar.H());
                    fValueOf = fValueOf;
                    jA2 = jA2;
                    break;
                case 8:
                    jA2 = jA2;
                    dVarA = c.a(bVar, jVar);
                    jA2 = jA2;
                    break;
                case 9:
                    f = fValueOf;
                    str = strH2;
                    jA2 = jA2;
                    z4 = z6;
                    int iA2 = bVar.A();
                    if (iA2 >= Layer$MatteType.values().length) {
                        jVar.a("Unsupported matte type: " + iA2);
                    } else {
                        layer$MatteType = Layer$MatteType.values()[iA2];
                        int iOrdinal = layer$MatteType.ordinal();
                        if (iOrdinal == 3) {
                            jVar.a("Unsupported matte type: Luma");
                        } else if (iOrdinal == 4) {
                            jVar.a("Unsupported matte type: Luma Inverted");
                        }
                        jVar.f2997o++;
                    }
                    z6 = z4;
                    fValueOf = f;
                    strH2 = str;
                    jA2 = jA2;
                    break;
                case 10:
                    f = fValueOf;
                    str = strH2;
                    jA2 = jA2;
                    Mask$MaskMode mask$MaskMode = null;
                    bVar.b();
                    while (bVar.t()) {
                        bVar.d();
                        Mask$MaskMode mask$MaskMode2 = mask$MaskMode;
                        Mask$MaskMode mask$MaskMode3 = mask$MaskMode2;
                        ?? W = mask$MaskMode3;
                        boolean zX2 = false;
                        ?? aVar2 = mask$MaskMode3;
                        while (bVar.t()) {
                            String strZ = bVar.Z();
                            strZ.getClass();
                            switch (strZ) {
                                case "o":
                                    W = o3.e.w(bVar, jVar);
                                    break;
                                case "pt":
                                    aVar2 = new x1.a(5, r.a(bVar, jVar, d2.g.c(), z.f2644a, false));
                                    break;
                                case "inv":
                                    zX2 = bVar.x();
                                    break;
                                case "mode":
                                    String strH4 = bVar.H();
                                    strH4.getClass();
                                    switch (strH4) {
                                        case "a":
                                            b3 = 0;
                                            break;
                                        case "i":
                                            b3 = 1;
                                            break;
                                        case "n":
                                            b3 = 2;
                                            break;
                                        case "s":
                                            b3 = 3;
                                            break;
                                        default:
                                            b3 = -1;
                                            break;
                                    }
                                    Mask$MaskMode mask$MaskMode4 = Mask$MaskMode.f3012a;
                                    switch (b3) {
                                        case 0:
                                            mask$MaskMode2 = mask$MaskMode4;
                                            break;
                                        case 1:
                                            jVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            mask$MaskMode2 = Mask$MaskMode.f3014c;
                                            break;
                                        case 2:
                                            mask$MaskMode2 = Mask$MaskMode.f3015d;
                                            break;
                                        case 3:
                                            mask$MaskMode2 = Mask$MaskMode.f3013b;
                                            break;
                                        default:
                                            d2.c.b("Unknown mask mode " + strZ + ". Defaulting to Add.");
                                            mask$MaskMode2 = mask$MaskMode4;
                                            break;
                                    }
                                    break;
                                default:
                                    bVar.T();
                                    break;
                            }
                            aVar2 = aVar2;
                            W = W;
                        }
                        bVar.n();
                        arrayList.add(new y1.f(mask$MaskMode2, aVar2, W, zX2));
                        mask$MaskMode = null;
                    }
                    z4 = false;
                    jVar.f2997o += arrayList.size();
                    bVar.m();
                    z6 = z4;
                    fValueOf = f;
                    strH2 = str;
                    jA2 = jA2;
                    break;
                case 11:
                    f = fValueOf;
                    str = strH2;
                    jA2 = jA2;
                    bVar.b();
                    while (bVar.t()) {
                        y1.b bVarA = g.a(bVar, jVar);
                        if (bVarA != null) {
                            arrayList2.add(bVarA);
                        }
                    }
                    bVar.m();
                    z4 = false;
                    z6 = z4;
                    fValueOf = f;
                    strH2 = str;
                    jA2 = jA2;
                    break;
                case 12:
                    bVar.d();
                    while (bVar.t()) {
                        int iR = bVar.R(f2633b);
                        if (iR == 0) {
                            aVar = new x1.a(6, r.a(bVar, jVar, d2.g.c(), h.f2605a, false));
                        } else if (iR != 1) {
                            bVar.S();
                            bVar.T();
                        } else {
                            bVar.b();
                            if (bVar.t()) {
                                a0.u uVar2 = b.f2586a;
                                bVar.d();
                                androidx.emoji2.text.u uVar3 = null;
                                while (bVar.t()) {
                                    if (bVar.R(b.f2586a) != 0) {
                                        bVar.S();
                                        bVar.T();
                                    } else {
                                        bVar.d();
                                        x1.a aVarT = null;
                                        x1.a aVarT2 = null;
                                        x1.b bVarU2 = null;
                                        x1.b bVarU3 = null;
                                        while (bVar.t()) {
                                            int iR2 = bVar.R(b.f2587b);
                                            if (iR2 != 0) {
                                                long j5 = jA2;
                                                if (iR2 == 1) {
                                                    aVarT2 = o3.e.t(bVar, jVar);
                                                } else if (iR2 == 2) {
                                                    bVarU2 = o3.e.u(bVar, jVar, true);
                                                } else if (iR2 != 3) {
                                                    bVar.S();
                                                    bVar.T();
                                                } else {
                                                    bVarU3 = o3.e.u(bVar, jVar, true);
                                                }
                                                jA2 = j5;
                                            } else {
                                                aVarT = o3.e.t(bVar, jVar);
                                            }
                                        }
                                        bVar.n();
                                        uVar3 = new androidx.emoji2.text.u(aVarT, aVarT2, bVarU2, bVarU3);
                                    }
                                }
                                j2 = jA2;
                                bVar.n();
                                if (uVar3 == null) {
                                    uVar3 = new androidx.emoji2.text.u(null, null, null, null);
                                }
                                uVar = uVar3;
                            } else {
                                j2 = jA2;
                            }
                            while (bVar.t()) {
                                bVar.T();
                            }
                            bVar.m();
                            jA2 = j2;
                        }
                    }
                    bVar.n();
                    fValueOf = fValueOf;
                    strH2 = strH2;
                    z6 = false;
                    break;
                case 13:
                    bVar.b();
                    ArrayList arrayList3 = new ArrayList();
                    while (bVar.t()) {
                        bVar.d();
                        while (bVar.t()) {
                            int iR3 = bVar.R(f2634c);
                            if (iR3 == 0) {
                                int iA3 = bVar.A();
                                if (iA3 == 29) {
                                    a0.u uVar4 = d.f2592a;
                                    bVar6 = null;
                                    while (bVar.t()) {
                                        if (bVar.R(d.f2592a) != 0) {
                                            bVar.S();
                                            bVar.T();
                                        } else {
                                            bVar.b();
                                            while (bVar.t()) {
                                                bVar.d();
                                                boolean z8 = false;
                                                t4.b bVar7 = null;
                                                while (bVar.t()) {
                                                    int iR4 = bVar.R(d.f2593b);
                                                    if (iR4 == 0) {
                                                        z8 = bVar.A() == 0 ? z7 : false;
                                                    } else if (iR4 != z7) {
                                                        bVar.S();
                                                        bVar.T();
                                                    } else if (z8) {
                                                        bVar7 = new t4.b(o3.e.u(bVar, jVar, z7));
                                                    } else {
                                                        bVar.T();
                                                    }
                                                }
                                                bVar.n();
                                                if (bVar7 != null) {
                                                    bVar6 = bVar7;
                                                }
                                            }
                                            bVar.m();
                                        }
                                    }
                                } else if (iA3 == 25) {
                                    j jVar2 = new j();
                                    while (bVar.t()) {
                                        if (bVar.R(j.f) != 0) {
                                            bVar.S();
                                            bVar.T();
                                        } else {
                                            bVar.b();
                                            while (bVar.t()) {
                                                bVar.d();
                                                String strH5 = "";
                                                while (bVar.t()) {
                                                    int iR5 = bVar.R(j.f2612g);
                                                    if (iR5 == 0) {
                                                        strH5 = bVar.H();
                                                    } else if (iR5 == z7) {
                                                        strH5.getClass();
                                                        switch (strH5.hashCode()) {
                                                            case 353103893:
                                                                r6 = !strH5.equals("Distance") ? -1 : 0;
                                                                break;
                                                            case 397447147:
                                                                r6 = !strH5.equals("Opacity") ? -1 : z7;
                                                                break;
                                                            case 1041377119:
                                                                r6 = !strH5.equals("Direction") ? -1 : 2;
                                                                break;
                                                            case 1379387491:
                                                                r6 = !strH5.equals("Shadow Color") ? -1 : 3;
                                                                break;
                                                            case 1383710113:
                                                                r6 = !strH5.equals("Softness") ? -1 : 4;
                                                                break;
                                                            default:
                                                                r6 = -1;
                                                                break;
                                                        }
                                                        switch (r6) {
                                                            case 0:
                                                                jVar2.f2616d = o3.e.u(bVar, jVar, z7);
                                                                break;
                                                            case 1:
                                                                jVar2.f2614b = o3.e.u(bVar, jVar, false);
                                                                break;
                                                            case 2:
                                                                jVar2.f2615c = o3.e.u(bVar, jVar, false);
                                                                break;
                                                            case 3:
                                                                jVar2.f2613a = o3.e.t(bVar, jVar);
                                                                break;
                                                            case 4:
                                                                jVar2.f2617e = o3.e.u(bVar, jVar, z7);
                                                                break;
                                                            default:
                                                                bVar.T();
                                                                break;
                                                        }
                                                    } else {
                                                        bVar.S();
                                                        bVar.T();
                                                    }
                                                    z7 = true;
                                                }
                                                bVar.n();
                                                z7 = true;
                                            }
                                            bVar.m();
                                            z7 = true;
                                        }
                                    }
                                    x1.a aVar3 = jVar2.f2613a;
                                    iVar = (aVar3 == null || (bVar2 = jVar2.f2614b) == null || (bVar3 = jVar2.f2615c) == null || (bVar4 = jVar2.f2616d) == null || (bVar5 = jVar2.f2617e) == null) ? null : new i(aVar3, bVar2, bVar3, bVar4, bVar5);
                                }
                            } else if (iR3 != z7) {
                                bVar.S();
                                bVar.T();
                            } else {
                                arrayList3.add(bVar.H());
                            }
                            z7 = true;
                        }
                        bVar.n();
                        z7 = true;
                    }
                    bVar.m();
                    jVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fValueOf = fValueOf;
                    strH2 = strH2;
                    z6 = false;
                    break;
                case 14:
                    fZ6 = (float) bVar.z();
                    fValueOf = fValueOf;
                    strH2 = strH2;
                    z6 = false;
                    break;
                case 15:
                    fZ5 = (float) bVar.z();
                    fValueOf = fValueOf;
                    strH2 = strH2;
                    z6 = false;
                    break;
                case 16:
                    fZ3 = (float) (bVar.z() * ((double) d2.g.c()));
                    fValueOf = fValueOf;
                    strH2 = strH2;
                    z6 = false;
                    break;
                case 17:
                    fZ4 = (float) (bVar.z() * ((double) d2.g.c()));
                    fValueOf = fValueOf;
                    strH2 = strH2;
                    z6 = false;
                    break;
                case 18:
                    fZ = (float) bVar.z();
                    break;
                case 19:
                    fZ2 = (float) bVar.z();
                    break;
                case 20:
                    bVarU = o3.e.u(bVar, jVar, z6);
                    break;
                case 21:
                    strH2 = bVar.H();
                    break;
                case 22:
                    zX = bVar.x();
                    break;
                default:
                    bVar.S();
                    bVar.T();
                    f = fValueOf;
                    str = strH2;
                    jA2 = jA2;
                    z4 = z6;
                    z6 = z4;
                    fValueOf = f;
                    strH2 = str;
                    jA2 = jA2;
                    break;
            }
        }
        Float f3 = fValueOf;
        String str2 = strH2;
        long j6 = jA2;
        bVar.n();
        ArrayList arrayList4 = new ArrayList();
        if (fZ > 0.0f) {
            arrayList4.add(new e2.a(jVar, f3, f3, (BaseInterpolator) null, 0.0f, Float.valueOf(fZ)));
        }
        if (fZ2 <= 0.0f) {
            fZ2 = jVar.f2995l;
        }
        arrayList4.add(new e2.a(jVar, fValueOf2, fValueOf2, (BaseInterpolator) null, fZ, Float.valueOf(fZ2)));
        arrayList4.add(new e2.a(jVar, f3, f3, (BaseInterpolator) null, fZ2, Float.valueOf(Float.MAX_VALUE)));
        if (strH3.endsWith(".ai") || "ai".equals(str2)) {
            jVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new z1.e(arrayList2, jVar, strH3, jA, layer$LayerType, j6, strH, arrayList, dVarA, iC, iC2, color, fZ6, fZ5, fZ3, fZ4, aVar, uVar, arrayList4, layer$MatteType, bVarU, zX, bVar6, iVar);
    }
}
