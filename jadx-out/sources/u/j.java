package u;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f10467a = new boolean[3];

    /* JADX WARN: Code duplicated, block: B:174:0x0276  */
    /* JADX WARN: Code duplicated, block: B:191:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:195:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:197:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:219:0x0357  */
    /* JADX WARN: Code duplicated, block: B:221:0x0373  */
    /* JADX WARN: Code duplicated, block: B:223:0x0378  */
    /* JADX WARN: Code duplicated, block: B:227:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:238:0x040c  */
    /* JADX WARN: Code duplicated, block: B:390:0x068c  */
    /* JADX WARN: Code duplicated, block: B:391:0x068f  */
    /* JADX WARN: Code duplicated, block: B:394:0x0695  */
    /* JADX WARN: Code duplicated, block: B:395:0x0698  */
    /* JADX WARN: Code duplicated, block: B:397:0x069c  */
    /* JADX WARN: Code duplicated, block: B:399:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:402:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:404:0x06b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:413:0x06ce A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x0111  */
    public static void a(e eVar, t.e eVar2, int i3) {
        int i6;
        b[] bVarArr;
        int i7;
        c[] cVarArr;
        float f;
        boolean z4;
        boolean z6;
        boolean z7;
        boolean z8;
        d dVar;
        t.e eVar3;
        t.i iVar;
        c cVar;
        t.i iVar2;
        int i8;
        c cVar2;
        t.i iVar3;
        t.i iVar4;
        d dVar2;
        int i9;
        c[] cVarArr2;
        int i10;
        c cVar3;
        c cVar4;
        t.i iVar5;
        c cVar5;
        t.i iVar6;
        int size;
        ArrayList arrayList;
        float f3;
        t.i iVar7;
        t.i iVar8;
        t.i iVar9;
        t.i iVar10;
        t.c cVarK;
        float f7;
        c cVar6;
        d dVar3;
        int i11;
        int i12;
        d dVar4;
        float f8;
        e eVar4 = eVar;
        if (i3 == 0) {
            i6 = eVar4.f10423o0;
            bVarArr = eVar4.f10426r0;
            i7 = 0;
        } else {
            i6 = eVar4.f10424p0;
            bVarArr = eVar4.f10425q0;
            i7 = 2;
        }
        int i13 = i6;
        b[] bVarArr2 = bVarArr;
        int i14 = 0;
        while (i14 < i13) {
            b bVar = bVarArr2[i14];
            boolean z9 = bVar.f10379q;
            d dVar5 = bVar.f10365a;
            c[] cVarArr3 = dVar5.G;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
            int i15 = 8;
            if (z9) {
                cVarArr = cVarArr3;
                f = 0.0f;
            } else {
                int i16 = bVar.f10375l;
                int i17 = i16 * 2;
                d dVar6 = dVar5;
                d dVar7 = dVar6;
                boolean z10 = false;
                f = 0.0f;
                while (!z10) {
                    bVar.f10372i++;
                    d[] dVarArr = dVar6.f10393d0;
                    c[] cVarArr4 = dVar6.G;
                    dVarArr[i16] = null;
                    dVar6.f10391c0[i16] = null;
                    if (dVar6.X != i15) {
                        dVar6.i(i16);
                        cVarArr4[i17].c();
                        int i18 = i17 + 1;
                        cVarArr4[i18].c();
                        cVarArr4[i17].c();
                        cVarArr4[i18].c();
                        if (bVar.f10366b == null) {
                            bVar.f10366b = dVar6;
                        }
                        bVar.f10368d = dVar6;
                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = dVar6.J[i16];
                        if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                            int i19 = dVar6.f10402l[i16];
                            i12 = i16;
                            if (i19 == 0 || i19 == 3 || i19 == 2) {
                                bVar.f10373j++;
                                float f9 = dVar6.f10389b0[i12];
                                if (f9 > 0.0f) {
                                    f8 = f9;
                                    bVar.f10374k += f8;
                                } else {
                                    f8 = f9;
                                }
                                if (dVar6.X != 8 && constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour && (i19 == 0 || i19 == 3)) {
                                    if (f8 < 0.0f) {
                                        bVar.f10376n = true;
                                    } else {
                                        bVar.f10377o = true;
                                    }
                                    if (bVar.f10371h == null) {
                                        bVar.f10371h = new ArrayList();
                                    }
                                    bVar.f10371h.add(dVar6);
                                }
                                if (bVar.f == null) {
                                    bVar.f = dVar6;
                                }
                                d dVar8 = bVar.f10370g;
                                if (dVar8 != null) {
                                    dVar8.f10391c0[i12] = dVar6;
                                }
                                bVar.f10370g = dVar6;
                            }
                            if (i12 == 0) {
                                if (dVar6.f10400j == 0 && dVar6.m == 0) {
                                    int i20 = dVar6.f10403n;
                                }
                            } else if (dVar6.f10401k == 0 && dVar6.f10405p == 0) {
                                int i21 = dVar6.f10406q;
                            }
                        } else {
                            i12 = i16;
                            cVarArr3 = cVarArr3;
                        }
                    } else {
                        i12 = i16;
                        cVarArr3 = cVarArr3;
                    }
                    if (dVar7 != dVar6) {
                        dVar7.f10393d0[i12] = dVar6;
                    }
                    c cVar7 = cVarArr4[i17 + 1].f10383d;
                    if (cVar7 != null) {
                        dVar4 = cVar7.f10381b;
                        c cVar8 = dVar4.G[i17].f10383d;
                        if (cVar8 == null || cVar8.f10381b != dVar6) {
                            dVar4 = null;
                        }
                    } else {
                        dVar4 = null;
                    }
                    if (dVar4 == null) {
                        dVar4 = dVar6;
                        z10 = true;
                    }
                    dVar7 = dVar6;
                    cVarArr3 = cVarArr3;
                    i15 = 8;
                    dVar6 = dVar4;
                    i16 = i12;
                }
                int i22 = i16;
                cVarArr = cVarArr3;
                d dVar9 = bVar.f10366b;
                if (dVar9 != null) {
                    dVar9.G[i17].c();
                }
                d dVar10 = bVar.f10368d;
                if (dVar10 != null) {
                    dVar10.G[i17 + 1].c();
                }
                bVar.f10367c = dVar6;
                if (i22 == 0 && bVar.m) {
                    bVar.f10369e = dVar6;
                } else {
                    bVar.f10369e = dVar5;
                }
                bVar.f10378p = bVar.f10377o && bVar.f10376n;
            }
            bVar.f10379q = true;
            d dVar11 = bVar.f10367c;
            d dVar12 = bVar.f10366b;
            d dVar13 = bVar.f10368d;
            d dVar14 = bVar.f10369e;
            float f10 = bVar.f10374k;
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = eVar4.J;
            c[] cVarArr5 = eVar4.G;
            float f11 = f10;
            boolean z11 = constraintWidget$DimensionBehaviourArr[i3] == ConstraintWidget$DimensionBehaviour.f1157b;
            if (i3 == 0) {
                int i23 = dVar14.Z;
                boolean z12 = i23 == 0;
                boolean z13 = i23 == 1;
                z6 = i23 == 2;
                z7 = z13;
                z8 = false;
                z4 = z12;
            } else {
                int i24 = dVar14.f10387a0;
                z4 = i24 == 0;
                boolean z14 = i24 == 1;
                z6 = i24 == 2;
                z7 = z14;
                z8 = false;
            }
            while (!z8) {
                c[] cVarArr6 = dVar5.G;
                c cVar9 = cVarArr6[i7];
                int i25 = z6 ? 1 : 4;
                int iC = cVar9.c();
                boolean z15 = z6;
                boolean z16 = dVar5.J[i3] == constraintWidget$DimensionBehaviour && dVar5.f10402l[i3] == 0;
                c cVar10 = cVar9.f10383d;
                if (cVar10 != null && dVar5 != dVar5) {
                    iC = cVar10.c() + iC;
                }
                int i26 = iC;
                if (z15 && dVar5 != dVar5 && dVar5 != dVar12) {
                    i25 = 5;
                }
                d dVar15 = dVar5;
                c cVar11 = cVar9.f10383d;
                if (cVar11 != null) {
                    if (dVar5 == dVar12) {
                        eVar2.f(cVar9.f10385g, cVar11.f10385g, i26, 6);
                    } else {
                        eVar2.f(cVar9.f10385g, cVar11.f10385g, i26, 8);
                    }
                    eVar2.e(cVar9.f10385g, cVar9.f10383d.f10385g, i26, (!z16 || z15) ? i25 : 5);
                } else {
                    i13 = i13;
                    bVarArr2 = bVarArr2;
                }
                if (z11) {
                    if (dVar5.X == 8 || dVar5.J[i3] != constraintWidget$DimensionBehaviour) {
                        i11 = 0;
                    } else {
                        i11 = 0;
                        eVar2.f(cVarArr6[i7 + 1].f10385g, cVarArr6[i7].f10385g, 0, 5);
                    }
                    eVar2.f(cVarArr6[i7].f10385g, cVarArr5[i7].f10385g, i11, 8);
                }
                c cVar12 = cVarArr6[i7 + 1].f10383d;
                if (cVar12 != null) {
                    dVar3 = cVar12.f10381b;
                    c cVar13 = dVar3.G[i7].f10383d;
                    if (cVar13 == null || cVar13.f10381b != dVar5) {
                        dVar3 = null;
                    }
                } else {
                    dVar3 = null;
                }
                if (dVar3 != null) {
                    dVar5 = dVar3;
                } else {
                    z8 = true;
                }
                dVar5 = dVar15;
                z6 = z15;
                i13 = i13;
                bVarArr2 = bVarArr2;
            }
            boolean z17 = z6;
            int i27 = i13;
            b[] bVarArr3 = bVarArr2;
            if (dVar13 != null) {
                int i28 = i7 + 1;
                if (dVar11.G[i28].f10383d != null) {
                    c cVar14 = dVar13.G[i28];
                    if (dVar13.J[i3] == constraintWidget$DimensionBehaviour && dVar13.f10402l[i3] == 0 && !z17) {
                        c cVar15 = cVar14.f10383d;
                        if (cVar15.f10381b == eVar4) {
                            eVar2.e(cVar14.f10385g, cVar15.f10385g, -cVar14.c(), 5);
                        } else if (z17) {
                            cVar6 = cVar14.f10383d;
                            if (cVar6.f10381b == eVar4) {
                                eVar2.e(cVar14.f10385g, cVar6.f10385g, -cVar14.c(), 4);
                            }
                        }
                    } else if (z17) {
                        cVar6 = cVar14.f10383d;
                        if (cVar6.f10381b == eVar4) {
                            eVar2.e(cVar14.f10385g, cVar6.f10385g, -cVar14.c(), 4);
                        }
                    }
                    eVar2.g(cVar14.f10385g, dVar11.G[i28].f10383d.f10385g, -cVar14.c(), 6);
                }
            }
            if (z11 != 0) {
                int i29 = i7 + 1;
                t.i iVar11 = cVarArr5[i29].f10385g;
                c cVar16 = dVar11.G[i29];
                eVar2.f(iVar11, cVar16.f10385g, cVar16.c(), 8);
            }
            ArrayList arrayList2 = bVar.f10371h;
            if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                if (bVar.f10376n && !bVar.f10378p) {
                    f11 = bVar.f10373j;
                }
                d dVar16 = null;
                float f12 = f;
                int i30 = 0;
                while (i30 < size) {
                    d dVar17 = (d) arrayList2.get(i30);
                    float[] fArr = dVar17.f10389b0;
                    c[] cVarArr7 = dVar17.G;
                    float f13 = fArr[i3];
                    if (f13 >= f) {
                        arrayList = arrayList2;
                        if (f13 == f) {
                            eVar2.e(cVarArr7[i7 + 1].f10385g, cVarArr7[i7].f10385g, 0, 8);
                            size = size;
                            i30 = i30;
                            f3 = f;
                            f12 = f12;
                        } else {
                            float f14 = f12;
                            if (dVar16 != null) {
                                c[] cVarArr8 = dVar16.G;
                                iVar7 = cVarArr8[i7].f10385g;
                                int i31 = i7 + 1;
                                iVar8 = cVarArr8[i31].f10385g;
                                iVar9 = cVarArr7[i7].f10385g;
                                iVar10 = cVarArr7[i31].f10385g;
                                cVarK = eVar2.k();
                                f7 = f;
                                cVarK.f10156b = f7;
                                f3 = f7;
                                if (f11 != f7 || f14 == f13) {
                                    cVarK.f10158d.d(iVar7, 1.0f);
                                    cVarK.f10158d.d(iVar8, -1.0f);
                                    cVarK.f10158d.d(iVar10, 1.0f);
                                    cVarK.f10158d.d(iVar9, -1.0f);
                                } else if (f14 == f3) {
                                    cVarK.f10158d.d(iVar7, 1.0f);
                                    cVarK.f10158d.d(iVar8, -1.0f);
                                } else if (f13 == f) {
                                    cVarK.f10158d.d(iVar9, 1.0f);
                                    cVarK.f10158d.d(iVar10, -1.0f);
                                } else {
                                    float f15 = (f14 / f11) / (f13 / f11);
                                    cVarK.f10158d.d(iVar7, 1.0f);
                                    cVarK.f10158d.d(iVar8, -1.0f);
                                    cVarK.f10158d.d(iVar10, f15);
                                    cVarK.f10158d.d(iVar9, -f15);
                                }
                                eVar2.c(cVarK);
                            } else {
                                i30 = i30;
                                f3 = f;
                                f13 = f13;
                            }
                            f12 = f13;
                            dVar16 = dVar17;
                        }
                    } else {
                        if (bVar.f10378p) {
                            arrayList = arrayList2;
                            eVar2.e(cVarArr7[i7 + 1].f10385g, cVarArr7[i7].f10385g, 0, 4);
                        } else {
                            f13 = 1.0f;
                            arrayList = arrayList2;
                            if (f13 == f) {
                                eVar2.e(cVarArr7[i7 + 1].f10385g, cVarArr7[i7].f10385g, 0, 8);
                            } else {
                                float f16 = f12;
                                if (dVar16 != null) {
                                    c[] cVarArr9 = dVar16.G;
                                    iVar7 = cVarArr9[i7].f10385g;
                                    int i32 = i7 + 1;
                                    iVar8 = cVarArr9[i32].f10385g;
                                    iVar9 = cVarArr7[i7].f10385g;
                                    iVar10 = cVarArr7[i32].f10385g;
                                    cVarK = eVar2.k();
                                    f7 = f;
                                    cVarK.f10156b = f7;
                                    f3 = f7;
                                    if (f11 != f7) {
                                        cVarK.f10158d.d(iVar7, 1.0f);
                                        cVarK.f10158d.d(iVar8, -1.0f);
                                        cVarK.f10158d.d(iVar10, 1.0f);
                                        cVarK.f10158d.d(iVar9, -1.0f);
                                    } else {
                                        cVarK.f10158d.d(iVar7, 1.0f);
                                        cVarK.f10158d.d(iVar8, -1.0f);
                                        cVarK.f10158d.d(iVar10, 1.0f);
                                        cVarK.f10158d.d(iVar9, -1.0f);
                                    }
                                    eVar2.c(cVarK);
                                } else {
                                    i30 = i30;
                                    f3 = f;
                                    f13 = f13;
                                }
                                f12 = f13;
                                dVar16 = dVar17;
                            }
                        }
                        size = size;
                        i30 = i30;
                        f3 = f;
                        f12 = f12;
                    }
                    i30++;
                    arrayList2 = arrayList;
                    size = size;
                    f = f3;
                }
            }
            if (dVar12 == null || !(dVar12 == dVar13 || z17)) {
                dVar = dVar13;
                if (!z4 || dVar12 == null) {
                    int i33 = 8;
                    if (z7 && dVar12 != null) {
                        int i34 = bVar.f10373j;
                        boolean z18 = i34 > 0 && bVar.f10372i == i34;
                        d dVar18 = dVar12;
                        d dVar19 = dVar18;
                        while (dVar19 != null) {
                            c[] cVarArr10 = dVar19.G;
                            d dVar20 = dVar19.f10393d0[i3];
                            while (dVar20 != null && dVar20.X == i33) {
                                dVar20 = dVar20.f10393d0[i3];
                            }
                            if (dVar19 == dVar12 || dVar19 == dVar || dVar20 == null) {
                                dVar18 = dVar18;
                            } else {
                                if (dVar20 == dVar) {
                                    dVar20 = null;
                                }
                                c cVar17 = cVarArr10[i7];
                                t.i iVar12 = cVar17.f10385g;
                                int i35 = i7 + 1;
                                t.i iVar13 = dVar18.G[i35].f10385g;
                                int iC2 = cVar17.c();
                                int iC3 = cVarArr10[i35].c();
                                if (dVar20 != null) {
                                    cVar = dVar20.G[i7];
                                    iVar2 = cVar.f10385g;
                                    c cVar18 = cVar.f10383d;
                                    iVar = cVar18 != null ? cVar18.f10385g : null;
                                } else {
                                    c cVar19 = dVar.G[i7];
                                    t.i iVar14 = cVar19 != null ? cVar19.f10385g : null;
                                    iVar = cVarArr10[i35].f10385g;
                                    cVar = cVar19;
                                    iVar2 = iVar14;
                                }
                                if (cVar != null) {
                                    iC3 += cVar.c();
                                }
                                int iC4 = iC2 + dVar18.G[i35].c();
                                int i36 = z18 ? 8 : 4;
                                if (iVar12 != null && iVar13 != null && iVar2 != null && iVar != null) {
                                    eVar2.b(iVar12, iVar13, iC4, 0.5f, iVar2, iVar, iC3, i36);
                                }
                                dVar20 = dVar20;
                            }
                            if (dVar19.X != 8) {
                                dVar18 = dVar19;
                            }
                            dVar19 = dVar20;
                            dVar18 = dVar18;
                            i33 = 8;
                        }
                        eVar3 = eVar2;
                        c cVar20 = dVar12.G[i7];
                        c cVar21 = cVarArr[i7].f10383d;
                        int i37 = i7 + 1;
                        c cVar22 = dVar.G[i37];
                        c cVar23 = dVar11.G[i37].f10383d;
                        if (cVar21 != null) {
                            if (dVar12 != dVar) {
                                eVar3.e(cVar20.f10385g, cVar21.f10385g, cVar20.c(), 5);
                            } else if (cVar23 != null) {
                                eVar3.b(cVar20.f10385g, cVar21.f10385g, cVar20.c(), 0.5f, cVar22.f10385g, cVar23.f10385g, cVar22.c(), 5);
                            }
                        }
                        if (cVar23 != null && dVar12 != dVar) {
                            eVar3.e(cVar22.f10385g, cVar23.f10385g, -cVar22.c(), 5);
                        }
                    }
                    if ((z4 || z7) && dVar12 != null && dVar12 != dVar) {
                        cVarArr2 = dVar12.G;
                        c cVar24 = cVarArr2[i7];
                        i10 = i7 + 1;
                        cVar3 = dVar.G[i10];
                        cVar4 = cVar24.f10383d;
                        if (cVar4 != null) {
                            iVar5 = cVar4.f10385g;
                        } else {
                            iVar5 = null;
                        }
                        cVar5 = cVar3.f10383d;
                        if (cVar5 != null) {
                            iVar6 = cVar5.f10385g;
                        } else {
                            iVar6 = null;
                        }
                        if (dVar11 != dVar) {
                            c cVar25 = dVar11.G[i10].f10383d;
                            iVar6 = cVar25 != null ? cVar25.f10385g : null;
                        }
                        if (dVar12 == dVar) {
                            cVar3 = cVarArr2[i10];
                        }
                        if (iVar5 == null && iVar6 != null) {
                            eVar3.b(cVar24.f10385g, iVar5, cVar24.c(), 0.5f, iVar6, cVar3.f10385g, dVar.G[i10].c(), 5);
                        }
                    }
                    i14++;
                    eVar4 = eVar;
                    i13 = i27;
                    bVarArr2 = bVarArr3;
                } else {
                    int i38 = bVar.f10373j;
                    boolean z19 = i38 > 0 && bVar.f10372i == i38;
                    d dVar21 = dVar12;
                    d dVar22 = dVar21;
                    while (dVar21 != null) {
                        c[] cVarArr11 = dVar21.G;
                        d dVar23 = dVar21.f10393d0[i3];
                        while (true) {
                            if (dVar23 == null) {
                                i8 = 8;
                                break;
                            }
                            i8 = 8;
                            if (dVar23.X != 8) {
                                break;
                            } else {
                                dVar23 = dVar23.f10393d0[i3];
                            }
                        }
                        if (dVar23 != null || dVar21 == dVar) {
                            c cVar26 = cVarArr11[i7];
                            t.i iVar15 = cVar26.f10385g;
                            c cVar27 = cVar26.f10383d;
                            t.i iVar16 = cVar27 != null ? cVar27.f10385g : null;
                            if (dVar22 != dVar21) {
                                iVar16 = dVar22.G[i7 + 1].f10385g;
                            } else if (dVar21 == dVar12 && dVar22 == dVar21) {
                                c cVar28 = cVarArr[i7].f10383d;
                                iVar16 = cVar28 != null ? cVar28.f10385g : null;
                            }
                            int iC5 = cVar26.c();
                            int i39 = i7 + 1;
                            int iC6 = cVarArr11[i39].c();
                            if (dVar23 != null) {
                                cVar2 = dVar23.G[i7];
                                iVar3 = cVar2.f10385g;
                                iVar4 = cVarArr11[i39].f10385g;
                            } else {
                                cVar2 = dVar11.G[i39].f10383d;
                                iVar3 = cVar2 != null ? cVar2.f10385g : null;
                                iVar4 = cVarArr11[i39].f10385g;
                            }
                            if (cVar2 != null) {
                                iC6 += cVar2.c();
                            }
                            if (dVar22 != null) {
                                iC5 += dVar22.G[i39].c();
                            }
                            if (iVar15 == null || iVar16 == null || iVar3 == null || iVar4 == null) {
                                dVar2 = dVar23;
                                i9 = 8;
                            } else {
                                if (dVar21 == dVar12) {
                                    iC5 = dVar12.G[i7].c();
                                }
                                if (dVar21 == dVar) {
                                    iC6 = dVar.G[i39].c();
                                }
                                dVar2 = dVar23;
                                i9 = 8;
                                eVar2.b(iVar15, iVar16, iC5, 0.5f, iVar3, iVar4, iC6, z19 ? 8 : 5);
                            }
                        } else {
                            dVar2 = dVar23;
                            i9 = i8;
                        }
                        if (dVar21.X != i9) {
                            dVar22 = dVar21;
                        }
                        dVar21 = dVar2;
                        dVar22 = dVar22;
                    }
                }
            } else {
                c cVar29 = cVarArr[i7];
                int i40 = i7 + 1;
                c cVar30 = dVar11.G[i40];
                c cVar31 = cVar29.f10383d;
                t.i iVar17 = cVar31 != null ? cVar31.f10385g : null;
                c cVar32 = cVar30.f10383d;
                t.i iVar18 = cVar32 != null ? cVar32.f10385g : null;
                c cVar33 = dVar12.G[i7];
                c cVar34 = dVar13.G[i40];
                if (iVar17 == null || iVar18 == null) {
                    dVar = dVar13;
                } else {
                    t.i iVar19 = iVar17;
                    dVar = dVar13;
                    eVar2.b(cVar33.f10385g, iVar19, cVar33.c(), i3 == 0 ? dVar14.U : dVar14.V, iVar18, cVar34.f10385g, cVar34.c(), 7);
                }
            }
            eVar3 = eVar2;
            if (z4) {
                cVarArr2 = dVar12.G;
                c cVar210 = cVarArr2[i7];
                i10 = i7 + 1;
                cVar3 = dVar.G[i10];
                cVar4 = cVar210.f10383d;
                if (cVar4 != null) {
                    iVar5 = cVar4.f10385g;
                } else {
                    iVar5 = null;
                }
                cVar5 = cVar3.f10383d;
                if (cVar5 != null) {
                    iVar6 = cVar5.f10385g;
                } else {
                    iVar6 = null;
                }
                if (dVar11 != dVar) {
                    c cVar211 = dVar11.G[i10].f10383d;
                    iVar6 = cVar211 != null ? cVar211.f10385g : null;
                }
                if (dVar12 == dVar) {
                    cVar3 = cVarArr2[i10];
                }
                if (iVar5 == null) {
                }
            } else {
                cVarArr2 = dVar12.G;
                c cVar212 = cVarArr2[i7];
                i10 = i7 + 1;
                cVar3 = dVar.G[i10];
                cVar4 = cVar212.f10383d;
                if (cVar4 != null) {
                    iVar5 = cVar4.f10385g;
                } else {
                    iVar5 = null;
                }
                cVar5 = cVar3.f10383d;
                if (cVar5 != null) {
                    iVar6 = cVar5.f10385g;
                } else {
                    iVar6 = null;
                }
                if (dVar11 != dVar) {
                    c cVar213 = dVar11.G[i10].f10383d;
                    iVar6 = cVar213 != null ? cVar213.f10385g : null;
                }
                if (dVar12 == dVar) {
                    cVar3 = cVarArr2[i10];
                }
                if (iVar5 == null) {
                }
            }
            i14++;
            eVar4 = eVar;
            i13 = i27;
            bVarArr2 = bVarArr3;
        }
    }
}
