package b2;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.MergePaths$MergePathsMode;
import com.airbnb.lottie.model.content.PolystarShape$Type;
import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0.u f2604a = a0.u.w("ty", "d");

    /* JADX WARN: Code duplicated, block: B:420:0x0724 A[LOOP:1: B:418:0x071e->B:420:0x0724, LOOP_END] */
    public static y1.b a(com.airbnb.lottie.parser.moshi.b bVar, com.airbnb.lottie.j jVar) {
        String strH;
        byte b3;
        y1.b aVar;
        y1.b lVar;
        y1.b mVar;
        y1.b eVar;
        ShapeTrimPath$Type shapeTrimPath$Type;
        bVar.d();
        int iA = 2;
        while (true) {
            if (!bVar.t()) {
                strH = null;
                break;
            }
            int iR = bVar.R(f2604a);
            if (iR == 0) {
                strH = bVar.H();
                break;
            }
            if (iR != 1) {
                bVar.S();
                bVar.T();
            } else {
                iA = bVar.A();
            }
        }
        if (strH == null) {
            return null;
        }
        boolean zX = false;
        switch (strH) {
            case "el":
                b3 = 0;
                break;
            case "fl":
                b3 = 1;
                break;
            case "gf":
                b3 = 2;
                break;
            case "gr":
                b3 = 3;
                break;
            case "gs":
                b3 = 4;
                break;
            case "mm":
                b3 = 5;
                break;
            case "rc":
                b3 = 6;
                break;
            case "rd":
                b3 = 7;
                break;
            case "rp":
                b3 = 8;
                break;
            case "sh":
                b3 = 9;
                break;
            case "sr":
                b3 = 10;
                break;
            case "st":
                b3 = 11;
                break;
            case "tm":
                b3 = 12;
                break;
            case "tr":
                b3 = 13;
                break;
            default:
                b3 = -1;
                break;
        }
        GradientType gradientType = GradientType.f3010b;
        GradientType gradientType2 = GradientType.f3009a;
        switch (b3) {
            case 0:
                a0.u uVar = e.f2596a;
                boolean z4 = iA == 3;
                boolean zX2 = false;
                String strH2 = null;
                x1.e eVarB = null;
                x1.a aVarX = null;
                while (bVar.t()) {
                    int iR2 = bVar.R(e.f2596a);
                    if (iR2 == 0) {
                        strH2 = bVar.H();
                    } else if (iR2 == 1) {
                        eVarB = a.b(bVar, jVar);
                    } else if (iR2 == 2) {
                        aVarX = o3.e.x(bVar, jVar);
                    } else if (iR2 == 3) {
                        zX2 = bVar.x();
                    } else if (iR2 != 4) {
                        bVar.S();
                        bVar.T();
                    } else {
                        z4 = bVar.A() == 3;
                    }
                }
                aVar = new y1.a(strH2, eVarB, aVarX, z4, zX2);
                lVar = aVar;
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 1:
                a0.u uVar2 = a0.f2585a;
                int iA2 = 1;
                boolean zX3 = false;
                boolean zX4 = false;
                x1.a aVar2 = null;
                String strH3 = null;
                x1.a aVarT = null;
                while (bVar.t()) {
                    int iR3 = bVar.R(a0.f2585a);
                    if (iR3 == 0) {
                        strH3 = bVar.H();
                    } else if (iR3 == 1) {
                        aVarT = o3.e.t(bVar, jVar);
                    } else if (iR3 == 2) {
                        aVar2 = o3.e.w(bVar, jVar);
                    } else if (iR3 == 3) {
                        zX3 = bVar.x();
                    } else if (iR3 == 4) {
                        iA2 = bVar.A();
                    } else if (iR3 != 5) {
                        bVar.S();
                        bVar.T();
                    } else {
                        zX4 = bVar.x();
                    }
                }
                if (aVar2 == null) {
                    aVar2 = new x1.a(2, Collections.singletonList(new e2.a(100)));
                }
                lVar = new y1.l(strH3, zX3, iA2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarT, aVar2, zX4);
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 2:
                a0.u uVar3 = n.f2622a;
                Path.FillType fillType = Path.FillType.WINDING;
                boolean zX5 = false;
                x1.a aVar3 = null;
                String strH4 = null;
                GradientType gradientType3 = null;
                x1.a aVarV = null;
                x1.a aVarX2 = null;
                x1.a aVarX3 = null;
                while (bVar.t()) {
                    switch (bVar.R(n.f2622a)) {
                        case 0:
                            strH4 = bVar.H();
                            break;
                        case 1:
                            bVar.d();
                            int iA3 = -1;
                            while (bVar.t()) {
                                int iR4 = bVar.R(n.f2623b);
                                if (iR4 == 0) {
                                    iA3 = bVar.A();
                                } else if (iR4 != 1) {
                                    bVar.S();
                                    bVar.T();
                                } else {
                                    aVarV = o3.e.v(bVar, jVar, iA3);
                                }
                            }
                            bVar.n();
                            break;
                        case 2:
                            aVar3 = o3.e.w(bVar, jVar);
                            break;
                        case 3:
                            gradientType3 = bVar.A() != 1 ? gradientType : gradientType2;
                            break;
                        case 4:
                            aVarX2 = o3.e.x(bVar, jVar);
                            break;
                        case 5:
                            aVarX3 = o3.e.x(bVar, jVar);
                            break;
                        case 6:
                            fillType = bVar.A() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zX5 = bVar.x();
                            break;
                        default:
                            bVar.S();
                            bVar.T();
                            break;
                    }
                }
                if (aVar3 == null) {
                    aVar3 = new x1.a(2, Collections.singletonList(new e2.a(100)));
                }
                lVar = new y1.d(strH4, gradientType3, fillType, aVarV, aVar3, aVarX2, aVarX3, zX5);
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 3:
                a0.u uVar4 = b0.f2588a;
                ArrayList arrayList = new ArrayList();
                String strH5 = null;
                while (bVar.t()) {
                    int iR5 = bVar.R(b0.f2588a);
                    if (iR5 == 0) {
                        strH5 = bVar.H();
                    } else if (iR5 == 1) {
                        zX = bVar.x();
                    } else if (iR5 != 2) {
                        bVar.T();
                    } else {
                        bVar.b();
                        while (bVar.t()) {
                            y1.b bVarA = a(bVar, jVar);
                            if (bVarA != null) {
                                arrayList.add(bVarA);
                            }
                        }
                        bVar.m();
                    }
                }
                mVar = new y1.m(strH5, arrayList, zX);
                lVar = mVar;
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 4:
                a0.u uVar5 = o.f2624a;
                ArrayList arrayList2 = new ArrayList();
                boolean zX6 = false;
                float fZ = 0.0f;
                x1.a aVar4 = null;
                String strH6 = null;
                GradientType gradientType4 = null;
                x1.a aVarV2 = null;
                x1.a aVarX4 = null;
                x1.a aVarX5 = null;
                x1.b bVarU = null;
                ShapeStroke$LineCapType shapeStroke$LineCapType = null;
                ShapeStroke$LineJoinType shapeStroke$LineJoinType = null;
                x1.b bVar2 = null;
                while (bVar.t()) {
                    switch (bVar.R(o.f2624a)) {
                        case 0:
                            strH6 = bVar.H();
                            break;
                        case 1:
                            bVar.d();
                            int iA4 = -1;
                            while (bVar.t()) {
                                int iR6 = bVar.R(o.f2625b);
                                if (iR6 == 0) {
                                    iA4 = bVar.A();
                                } else if (iR6 != 1) {
                                    bVar.S();
                                    bVar.T();
                                } else {
                                    aVarV2 = o3.e.v(bVar, jVar, iA4);
                                }
                            }
                            bVar.n();
                            break;
                        case 2:
                            aVar4 = o3.e.w(bVar, jVar);
                            break;
                        case 3:
                            gradientType4 = bVar.A() != 1 ? gradientType : gradientType2;
                            break;
                        case 4:
                            aVarX4 = o3.e.x(bVar, jVar);
                            break;
                        case 5:
                            aVarX5 = o3.e.x(bVar, jVar);
                            break;
                        case 6:
                            bVarU = o3.e.u(bVar, jVar, true);
                            break;
                        case 7:
                            shapeStroke$LineCapType = ShapeStroke$LineCapType.values()[bVar.A() - 1];
                            break;
                        case 8:
                            shapeStroke$LineJoinType = ShapeStroke$LineJoinType.values()[bVar.A() - 1];
                            break;
                        case 9:
                            fZ = (float) bVar.z();
                            break;
                        case 10:
                            zX6 = bVar.x();
                            break;
                        case 11:
                            bVar.b();
                            while (bVar.t()) {
                                bVar.d();
                                String strH7 = null;
                                x1.b bVarU2 = null;
                                while (bVar.t()) {
                                    int iR7 = bVar.R(o.f2626c);
                                    if (iR7 == 0) {
                                        strH7 = bVar.H();
                                    } else if (iR7 != 1) {
                                        bVar.S();
                                        bVar.T();
                                    } else {
                                        bVarU2 = o3.e.u(bVar, jVar, true);
                                    }
                                }
                                bVar.n();
                                if (strH7.equals("o")) {
                                    bVar2 = bVarU2;
                                } else if (strH7.equals("d") || strH7.equals("g")) {
                                    jVar.f2996n = true;
                                    arrayList2.add(bVarU2);
                                }
                            }
                            bVar.m();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((x1.b) arrayList2.get(0));
                            }
                            break;
                        default:
                            bVar.S();
                            bVar.T();
                            break;
                    }
                }
                if (aVar4 == null) {
                    aVar4 = new x1.a(2, Collections.singletonList(new e2.a(100)));
                }
                eVar = new y1.e(strH6, gradientType4, aVarV2, aVar4, aVarX4, aVarX5, bVarU, shapeStroke$LineCapType, shapeStroke$LineJoinType, fZ, arrayList2, bVar2, zX6);
                lVar = eVar;
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 5:
                a0.u uVar6 = u.f2639a;
                MergePaths$MergePathsMode mergePaths$MergePathsMode = null;
                String strH8 = null;
                while (bVar.t()) {
                    int iR8 = bVar.R(u.f2639a);
                    if (iR8 == 0) {
                        strH8 = bVar.H();
                    } else if (iR8 == 1) {
                        int iA5 = bVar.A();
                        MergePaths$MergePathsMode mergePaths$MergePathsMode2 = MergePaths$MergePathsMode.f3017a;
                        if (iA5 != 1) {
                            if (iA5 == 2) {
                                mergePaths$MergePathsMode = MergePaths$MergePathsMode.f3018b;
                            } else if (iA5 == 3) {
                                mergePaths$MergePathsMode = MergePaths$MergePathsMode.f3019c;
                            } else if (iA5 == 4) {
                                mergePaths$MergePathsMode = MergePaths$MergePathsMode.f3020d;
                            } else if (iA5 == 5) {
                                mergePaths$MergePathsMode = MergePaths$MergePathsMode.f3021e;
                            }
                        }
                        mergePaths$MergePathsMode = mergePaths$MergePathsMode2;
                    } else if (iR8 != 2) {
                        bVar.S();
                        bVar.T();
                    } else {
                        zX = bVar.x();
                    }
                }
                y1.g gVar = new y1.g(strH8, mergePaths$MergePathsMode, zX);
                jVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                lVar = gVar;
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 6:
                a0.u uVar7 = w.f2641a;
                boolean zX7 = false;
                String strH9 = null;
                x1.e eVarB2 = null;
                x1.a aVarX6 = null;
                x1.b bVarU3 = null;
                while (bVar.t()) {
                    int iR9 = bVar.R(w.f2641a);
                    if (iR9 == 0) {
                        strH9 = bVar.H();
                    } else if (iR9 == 1) {
                        eVarB2 = a.b(bVar, jVar);
                    } else if (iR9 == 2) {
                        aVarX6 = o3.e.x(bVar, jVar);
                    } else if (iR9 == 3) {
                        bVarU3 = o3.e.u(bVar, jVar, true);
                    } else if (iR9 != 4) {
                        bVar.T();
                    } else {
                        zX7 = bVar.x();
                    }
                }
                aVar = new y1.i(strH9, eVarB2, aVarX6, bVarU3, zX7);
                lVar = aVar;
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 7:
                a0.u uVar8 = y.f2643a;
                String strH10 = null;
                x1.b bVarU4 = null;
                while (bVar.t()) {
                    int iR10 = bVar.R(y.f2643a);
                    if (iR10 == 0) {
                        strH10 = bVar.H();
                    } else if (iR10 == 1) {
                        bVarU4 = o3.e.u(bVar, jVar, true);
                    } else if (iR10 != 2) {
                        bVar.T();
                    } else {
                        zX = bVar.x();
                    }
                }
                lVar = zX ? null : new y1.j(strH10, bVarU4);
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 8:
                a0.u uVar9 = x.f2642a;
                boolean zX8 = false;
                String strH11 = null;
                x1.b bVarU5 = null;
                x1.b bVarU6 = null;
                x1.d dVarA = null;
                while (bVar.t()) {
                    int iR11 = bVar.R(x.f2642a);
                    if (iR11 == 0) {
                        strH11 = bVar.H();
                    } else if (iR11 == 1) {
                        bVarU5 = o3.e.u(bVar, jVar, false);
                    } else if (iR11 == 2) {
                        bVarU6 = o3.e.u(bVar, jVar, false);
                    } else if (iR11 == 3) {
                        dVarA = c.a(bVar, jVar);
                    } else if (iR11 != 4) {
                        bVar.T();
                    } else {
                        zX8 = bVar.x();
                    }
                }
                aVar = new y1.i(strH11, bVarU5, bVarU6, dVarA, zX8);
                lVar = aVar;
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 9:
                a0.u uVar10 = c0.f2591a;
                int iA6 = 0;
                boolean zX9 = false;
                x1.a aVar5 = null;
                String strH12 = null;
                while (bVar.t()) {
                    int iR12 = bVar.R(c0.f2591a);
                    if (iR12 == 0) {
                        strH12 = bVar.H();
                    } else if (iR12 == 1) {
                        iA6 = bVar.A();
                    } else if (iR12 == 2) {
                        aVar5 = new x1.a(5, r.a(bVar, jVar, d2.g.c(), z.f2644a, false));
                    } else if (iR12 != 3) {
                        bVar.T();
                    } else {
                        zX9 = bVar.x();
                    }
                }
                mVar = new y1.n(strH12, iA6, aVar5, zX9);
                lVar = mVar;
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 10:
                a0.u uVar11 = v.f2640a;
                boolean z6 = iA == 3;
                boolean zX10 = false;
                String strH13 = null;
                PolystarShape$Type polystarShape$TypeA = null;
                x1.b bVarU7 = null;
                x1.e eVarB3 = null;
                x1.b bVarU8 = null;
                x1.b bVarU9 = null;
                x1.b bVarU10 = null;
                x1.b bVarU11 = null;
                x1.b bVarU12 = null;
                while (bVar.t()) {
                    switch (bVar.R(v.f2640a)) {
                        case 0:
                            strH13 = bVar.H();
                            break;
                        case 1:
                            polystarShape$TypeA = PolystarShape$Type.a(bVar.A());
                            break;
                        case 2:
                            bVarU7 = o3.e.u(bVar, jVar, false);
                            break;
                        case 3:
                            eVarB3 = a.b(bVar, jVar);
                            break;
                        case 4:
                            bVarU8 = o3.e.u(bVar, jVar, false);
                            break;
                        case 5:
                            bVarU10 = o3.e.u(bVar, jVar, true);
                            break;
                        case 6:
                            bVarU12 = o3.e.u(bVar, jVar, false);
                            break;
                        case 7:
                            bVarU9 = o3.e.u(bVar, jVar, true);
                            break;
                        case 8:
                            bVarU11 = o3.e.u(bVar, jVar, false);
                            break;
                        case 9:
                            zX10 = bVar.x();
                            break;
                        case 10:
                            z6 = bVar.A() == 3;
                            break;
                        default:
                            bVar.S();
                            bVar.T();
                            break;
                    }
                }
                aVar = new y1.h(strH13, polystarShape$TypeA, bVarU7, eVarB3, bVarU8, bVarU9, bVarU10, bVarU11, bVarU12, zX10, z6);
                lVar = aVar;
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 11:
                a0.u uVar12 = d0.f2594a;
                ArrayList arrayList3 = new ArrayList();
                boolean zX11 = false;
                float fZ2 = 0.0f;
                x1.a aVar6 = null;
                String strH14 = null;
                x1.b bVar3 = null;
                x1.a aVarT2 = null;
                x1.b bVarU13 = null;
                ShapeStroke$LineCapType shapeStroke$LineCapType2 = null;
                ShapeStroke$LineJoinType shapeStroke$LineJoinType2 = null;
                while (bVar.t()) {
                    switch (bVar.R(d0.f2594a)) {
                        case 0:
                            strH14 = bVar.H();
                            break;
                        case 1:
                            aVarT2 = o3.e.t(bVar, jVar);
                            break;
                        case 2:
                            bVarU13 = o3.e.u(bVar, jVar, true);
                            break;
                        case 3:
                            aVar6 = o3.e.w(bVar, jVar);
                            break;
                        case 4:
                            shapeStroke$LineCapType2 = ShapeStroke$LineCapType.values()[bVar.A() - 1];
                            break;
                        case 5:
                            shapeStroke$LineJoinType2 = ShapeStroke$LineJoinType.values()[bVar.A() - 1];
                            break;
                        case 6:
                            fZ2 = (float) bVar.z();
                            break;
                        case 7:
                            zX11 = bVar.x();
                            break;
                        case 8:
                            bVar.b();
                            while (bVar.t()) {
                                bVar.d();
                                String strH15 = null;
                                x1.b bVarU14 = null;
                                while (bVar.t()) {
                                    int iR13 = bVar.R(d0.f2595b);
                                    if (iR13 == 0) {
                                        strH15 = bVar.H();
                                    } else if (iR13 != 1) {
                                        bVar.S();
                                        bVar.T();
                                    } else {
                                        bVarU14 = o3.e.u(bVar, jVar, true);
                                    }
                                }
                                bVar.n();
                                strH15.getClass();
                                switch (strH15) {
                                    case "d":
                                    case "g":
                                        jVar.f2996n = true;
                                        arrayList3.add(bVarU14);
                                        break;
                                    case "o":
                                        bVar3 = bVarU14;
                                        break;
                                }
                            }
                            bVar.m();
                            if (arrayList3.size() == 1) {
                                arrayList3.add((x1.b) arrayList3.get(0));
                            }
                            break;
                        default:
                            bVar.T();
                            break;
                    }
                }
                if (aVar6 == null) {
                    aVar6 = new x1.a(2, Collections.singletonList(new e2.a(100)));
                }
                eVar = new y1.o(strH14, bVar3, arrayList3, aVarT2, aVar6, bVarU13, shapeStroke$LineCapType2, shapeStroke$LineJoinType2, fZ2, zX11);
                lVar = eVar;
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 12:
                a0.u uVar13 = e0.f2597a;
                boolean zX12 = false;
                String strH16 = null;
                ShapeTrimPath$Type shapeTrimPath$Type2 = null;
                x1.b bVarU15 = null;
                x1.b bVarU16 = null;
                x1.b bVarU17 = null;
                while (bVar.t()) {
                    int iR14 = bVar.R(e0.f2597a);
                    if (iR14 == 0) {
                        bVarU15 = o3.e.u(bVar, jVar, false);
                    } else if (iR14 == 1) {
                        bVarU16 = o3.e.u(bVar, jVar, false);
                    } else if (iR14 == 2) {
                        bVarU17 = o3.e.u(bVar, jVar, false);
                    } else if (iR14 == 3) {
                        strH16 = bVar.H();
                    } else if (iR14 == 4) {
                        int iA7 = bVar.A();
                        if (iA7 == 1) {
                            shapeTrimPath$Type = ShapeTrimPath$Type.f3026a;
                        } else {
                            if (iA7 != 2) {
                                throw new IllegalArgumentException(a3.n.e(iA7, "Unknown trim path type "));
                            }
                            shapeTrimPath$Type = ShapeTrimPath$Type.f3027b;
                        }
                        shapeTrimPath$Type2 = shapeTrimPath$Type;
                    } else if (iR14 != 5) {
                        bVar.T();
                    } else {
                        zX12 = bVar.x();
                    }
                }
                aVar = new y1.i(strH16, shapeTrimPath$Type2, bVarU15, bVarU16, bVarU17, zX12);
                lVar = aVar;
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            case 13:
                lVar = c.a(bVar, jVar);
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
            default:
                d2.c.b("Unknown shape type ".concat(strH));
                while (bVar.t()) {
                    bVar.T();
                }
                bVar.n();
                return lVar;
        }
    }
}
