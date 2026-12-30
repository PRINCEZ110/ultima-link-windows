package v;

import a3.n;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.constraintlayout.solver.widgets.analyzer.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f10614k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10615l;

    public c(u.d dVar, int i3) {
        u.d dVar2;
        super(dVar);
        ArrayList arrayList = new ArrayList();
        this.f10614k = arrayList;
        this.f = i3;
        u.d dVar3 = this.f1187b;
        u.d dVarL = dVar3.l(i3);
        while (true) {
            dVar2 = dVar3;
            dVar3 = dVarL;
            if (dVar3 == null) {
                break;
            } else {
                dVarL = dVar3.l(this.f);
            }
        }
        this.f1187b = dVar2;
        int i6 = this.f;
        arrayList.add(i6 == 0 ? dVar2.f10392d : i6 == 1 ? dVar2.f10394e : null);
        u.d dVarK = dVar2.k(this.f);
        while (dVarK != null) {
            int i7 = this.f;
            arrayList.add(i7 == 0 ? dVarK.f10392d : i7 == 1 ? dVarK.f10394e : null);
            dVarK = dVarK.k(this.f);
        }
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            androidx.constraintlayout.solver.widgets.analyzer.f fVar = (androidx.constraintlayout.solver.widgets.analyzer.f) obj;
            int i9 = this.f;
            if (i9 == 0) {
                fVar.f1187b.f10388b = this;
            } else if (i9 == 1) {
                fVar.f1187b.f10390c = this;
            }
        }
        if (this.f == 0 && ((u.e) this.f1187b.K).f10419k0 && arrayList.size() > 1) {
            this.f1187b = ((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(arrayList.size() - 1)).f1187b;
        }
        this.f10615l = this.f == 0 ? this.f1187b.Z : this.f1187b.f10387a0;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01c2 A[PHI: r1 r27
  0x01c2: PHI (r1v58 int) = (r1v56 int), (r1v61 int) binds: [B:121:0x01c0, B:112:0x01a0] A[DONT_GENERATE, DONT_INLINE]
  0x01c2: PHI (r27v1 int) = (r27v0 int), (r27v3 int) binds: [B:121:0x01c0, B:112:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:303:0x00f0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00df  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e8 A[ADDED_TO_REGION] */
    @Override // v.d
    public final void a(d dVar) {
        int i3;
        int i6;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        boolean z4;
        float f;
        int i7;
        int i8;
        int i9;
        int i10;
        float f3;
        int i11;
        int i12;
        int i13;
        int i14;
        int iMax;
        int i15;
        int i16;
        float f7;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.f1192h;
        if (aVar.f1180j) {
            androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = this.f1193i;
            if (aVar2.f1180j) {
                u.d dVar2 = this.f1187b.K;
                boolean z6 = (dVar2 == null || !(dVar2 instanceof u.e)) ? false : ((u.e) dVar2).f10419k0;
                int i17 = aVar2.f1177g - aVar.f1177g;
                ArrayList arrayList = this.f10614k;
                int size = arrayList.size();
                int i18 = 0;
                while (true) {
                    i3 = -1;
                    i6 = 8;
                    if (i18 >= size) {
                        i18 = -1;
                        break;
                    } else if (((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i18)).f1187b.X != 8) {
                        break;
                    } else {
                        i18++;
                    }
                }
                int i19 = size - 1;
                for (int i20 = i19; i20 >= 0; i20--) {
                    if (((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i20)).f1187b.X != 8) {
                        i3 = i20;
                        break;
                    }
                }
                int i21 = 0;
                while (true) {
                    constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
                    if (i21 >= 2) {
                        z4 = z6;
                        f = 0.0f;
                        i7 = 0;
                        i8 = 0;
                        i9 = 0;
                        break;
                    }
                    f = 0.0f;
                    int i22 = 0;
                    i9 = 0;
                    int i23 = 0;
                    int i24 = 0;
                    while (i22 < size) {
                        androidx.constraintlayout.solver.widgets.analyzer.f fVar = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i22);
                        boolean z7 = z6;
                        u.d dVar3 = fVar.f1187b;
                        int i25 = i21;
                        if (dVar3.X != i6) {
                            i24++;
                            if (i22 > 0 && i22 >= i18) {
                                i9 += fVar.f1192h.f;
                            }
                            androidx.constraintlayout.solver.widgets.analyzer.b bVar = fVar.f1190e;
                            int i26 = bVar.f1177g;
                            boolean z8 = fVar.f1189d != constraintWidget$DimensionBehaviour;
                            if (z8) {
                                int i27 = this.f;
                                if (i27 == 0 && !dVar3.f10392d.f1190e.f1180j) {
                                    return;
                                }
                                if (i27 == 1 && !dVar3.f10394e.f1190e.f1180j) {
                                    return;
                                } else {
                                    i15 = i9;
                                }
                            } else {
                                i15 = i9;
                                if (fVar.f1186a == 1 && i25 == 0) {
                                    i16 = bVar.m;
                                    i23++;
                                } else {
                                    if (bVar.f1180j) {
                                        i16 = i26;
                                    }
                                    if (z8) {
                                        i9 = i15 + i16;
                                    } else {
                                        i23++;
                                        f7 = dVar3.f10389b0[this.f];
                                        if (f7 >= 0.0f) {
                                            f += f7;
                                        }
                                        i9 = i15;
                                    }
                                    if (i22 >= i19 && i22 < i3) {
                                        i9 += -fVar.f1193i.f;
                                    }
                                }
                                z8 = true;
                                if (z8) {
                                    i23++;
                                    f7 = dVar3.f10389b0[this.f];
                                    if (f7 >= 0.0f) {
                                        f += f7;
                                    }
                                    i9 = i15;
                                } else {
                                    i9 = i15 + i16;
                                }
                                if (i22 >= i19) {
                                }
                            }
                            i16 = i26;
                            if (z8) {
                                i23++;
                                f7 = dVar3.f10389b0[this.f];
                                if (f7 >= 0.0f) {
                                    f += f7;
                                }
                                i9 = i15;
                            } else {
                                i9 = i15 + i16;
                            }
                            if (i22 >= i19) {
                            }
                        }
                        i22++;
                        z6 = z7;
                        i21 = i25;
                        i6 = 8;
                    }
                    z4 = z6;
                    int i28 = i21;
                    if (i9 < i17 || i23 == 0) {
                        i7 = i23;
                        i8 = i24;
                        break;
                    } else {
                        i21 = i28 + 1;
                        z6 = z4;
                        i6 = 8;
                    }
                }
                int i29 = aVar.f1177g;
                if (z4) {
                    i29 = aVar2.f1177g;
                }
                float f8 = 0.5f;
                if (i9 > i17) {
                    i29 = z4 ? i29 + ((int) (((i9 - i17) / 2.0f) + 0.5f)) : i29 - ((int) (((i9 - i17) / 2.0f) + 0.5f));
                }
                if (i7 > 0) {
                    float f9 = i17 - i9;
                    int i30 = (int) ((f9 / i7) + 0.5f);
                    int i31 = 0;
                    int i32 = 0;
                    while (i31 < size) {
                        float f10 = f8;
                        androidx.constraintlayout.solver.widgets.analyzer.f fVar2 = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i31);
                        int i33 = i29;
                        u.d dVar4 = fVar2.f1187b;
                        int i34 = i7;
                        androidx.constraintlayout.solver.widgets.analyzer.b bVar2 = fVar2.f1190e;
                        float f11 = f9;
                        int i35 = i30;
                        if (dVar4.X == 8 || fVar2.f1189d != constraintWidget$DimensionBehaviour || bVar2.f1180j) {
                            i14 = i31;
                        } else {
                            int i36 = f > 0.0f ? (int) (((dVar4.f10389b0[this.f] * f11) / f) + f10) : i35;
                            if (this.f == 0) {
                                int i37 = dVar4.f10403n;
                                i14 = i31;
                                iMax = Math.max(dVar4.m, fVar2.f1186a == 1 ? Math.min(i36, bVar2.m) : i36);
                                if (i37 > 0) {
                                    iMax = Math.min(i37, iMax);
                                }
                                if (iMax != i36) {
                                    i32++;
                                    i36 = iMax;
                                }
                            } else {
                                i14 = i31;
                                int i38 = dVar4.f10406q;
                                iMax = Math.max(dVar4.f10405p, fVar2.f1186a == 1 ? Math.min(i36, bVar2.m) : i36);
                                if (i38 > 0) {
                                    iMax = Math.min(i38, iMax);
                                }
                                if (iMax != i36) {
                                    i32++;
                                    i36 = iMax;
                                }
                            }
                            bVar2.d(i36);
                        }
                        i31 = i14 + 1;
                        i29 = i33;
                        f8 = f10;
                        i7 = i34;
                        f9 = f11;
                        i30 = i35;
                    }
                    i10 = i29;
                    f3 = f8;
                    int i39 = i7;
                    if (i32 > 0) {
                        i7 = i39 - i32;
                        i9 = 0;
                        for (int i40 = 0; i40 < size; i40++) {
                            androidx.constraintlayout.solver.widgets.analyzer.f fVar3 = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i40);
                            if (fVar3.f1187b.X != 8) {
                                if (i40 > 0 && i40 >= i18) {
                                    i9 += fVar3.f1192h.f;
                                }
                                i9 += fVar3.f1190e.f1177g;
                                if (i40 < i19 && i40 < i3) {
                                    i9 += -fVar3.f1193i.f;
                                }
                            }
                        }
                    } else {
                        i7 = i39;
                    }
                    i12 = 2;
                    if (this.f10615l == 2 && i32 == 0) {
                        i11 = 0;
                        this.f10615l = 0;
                    } else {
                        i11 = 0;
                    }
                } else {
                    i10 = i29;
                    f3 = 0.5f;
                    i11 = 0;
                    i12 = 2;
                }
                if (i9 > i17) {
                    this.f10615l = i12;
                }
                if (i8 > 0 && i7 == 0 && i18 == i3) {
                    this.f10615l = i12;
                }
                int i41 = this.f10615l;
                if (i41 == 1) {
                    int i42 = i8 > 1 ? (i17 - i9) / (i8 - 1) : i8 == 1 ? (i17 - i9) / 2 : i11;
                    if (i7 > 0) {
                        i42 = i11;
                    }
                    int i43 = i10;
                    for (int i44 = i11; i44 < size; i44++) {
                        androidx.constraintlayout.solver.widgets.analyzer.f fVar4 = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(z4 ? size - (i44 + 1) : i44);
                        u.d dVar5 = fVar4.f1187b;
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = fVar4.f1193i;
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = fVar4.f1192h;
                        if (dVar5.X == 8) {
                            aVar4.d(i43);
                            aVar3.d(i43);
                        } else {
                            if (i44 > 0) {
                                i43 = z4 ? i43 - i42 : i43 + i42;
                            }
                            if (i44 > 0 && i44 >= i18) {
                                i43 = z4 ? i43 - aVar4.f : i43 + aVar4.f;
                            }
                            if (z4) {
                                aVar3.d(i43);
                            } else {
                                aVar4.d(i43);
                            }
                            androidx.constraintlayout.solver.widgets.analyzer.b bVar3 = fVar4.f1190e;
                            int i45 = bVar3.f1177g;
                            if (fVar4.f1189d == constraintWidget$DimensionBehaviour) {
                                i13 = i43;
                                if (fVar4.f1186a == 1) {
                                    i45 = bVar3.m;
                                }
                            } else {
                                i13 = i43;
                            }
                            i43 = z4 ? i13 - i45 : i13 + i45;
                            if (z4) {
                                aVar4.d(i43);
                            } else {
                                aVar3.d(i43);
                            }
                            fVar4.f1191g = true;
                            if (i44 < i19 && i44 < i3) {
                                i43 = z4 ? i43 - (-aVar3.f) : i43 + (-aVar3.f);
                            }
                        }
                    }
                    return;
                }
                if (i41 == 0) {
                    int i46 = (i17 - i9) / (i8 + 1);
                    if (i7 > 0) {
                        i46 = i11;
                    }
                    int i47 = i10;
                    for (int i48 = i11; i48 < size; i48++) {
                        androidx.constraintlayout.solver.widgets.analyzer.f fVar5 = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(z4 ? size - (i48 + 1) : i48);
                        u.d dVar6 = fVar5.f1187b;
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar5 = fVar5.f1193i;
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar6 = fVar5.f1192h;
                        if (dVar6.X == 8) {
                            aVar6.d(i47);
                            aVar5.d(i47);
                        } else {
                            int i49 = z4 ? i47 - i46 : i47 + i46;
                            if (i48 > 0 && i48 >= i18) {
                                i49 = z4 ? i49 - aVar6.f : i49 + aVar6.f;
                            }
                            if (z4) {
                                aVar5.d(i49);
                            } else {
                                aVar6.d(i49);
                            }
                            androidx.constraintlayout.solver.widgets.analyzer.b bVar4 = fVar5.f1190e;
                            int iMin = bVar4.f1177g;
                            if (fVar5.f1189d == constraintWidget$DimensionBehaviour && fVar5.f1186a == 1) {
                                iMin = Math.min(iMin, bVar4.m);
                            }
                            i47 = z4 ? i49 - iMin : i49 + iMin;
                            if (z4) {
                                aVar6.d(i47);
                            } else {
                                aVar5.d(i47);
                            }
                            if (i48 < i19 && i48 < i3) {
                                i47 = z4 ? i47 - (-aVar5.f) : i47 + (-aVar5.f);
                            }
                        }
                    }
                    return;
                }
                if (i41 == 2) {
                    float f12 = this.f == 0 ? this.f1187b.U : this.f1187b.V;
                    if (z4) {
                        f12 = 1.0f - f12;
                    }
                    int i50 = (int) (((i17 - i9) * f12) + f3);
                    if (i50 < 0 || i7 > 0) {
                        i50 = i11;
                    }
                    int i51 = z4 ? i10 - i50 : i10 + i50;
                    for (int i52 = i11; i52 < size; i52++) {
                        androidx.constraintlayout.solver.widgets.analyzer.f fVar6 = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(z4 ? size - (i52 + 1) : i52);
                        u.d dVar7 = fVar6.f1187b;
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar7 = fVar6.f1193i;
                        androidx.constraintlayout.solver.widgets.analyzer.a aVar8 = fVar6.f1192h;
                        if (dVar7.X == 8) {
                            aVar8.d(i51);
                            aVar7.d(i51);
                        } else {
                            if (i52 > 0 && i52 >= i18) {
                                i51 = z4 ? i51 - aVar8.f : i51 + aVar8.f;
                            }
                            if (z4) {
                                aVar7.d(i51);
                            } else {
                                aVar8.d(i51);
                            }
                            androidx.constraintlayout.solver.widgets.analyzer.b bVar5 = fVar6.f1190e;
                            int i53 = bVar5.f1177g;
                            if (fVar6.f1189d == constraintWidget$DimensionBehaviour && fVar6.f1186a == 1) {
                                i53 = bVar5.m;
                            }
                            i51 = z4 ? i51 - i53 : i51 + i53;
                            if (z4) {
                                aVar8.d(i51);
                            } else {
                                aVar7.d(i51);
                            }
                            if (i52 < i19 && i52 < i3) {
                                i51 = z4 ? i51 - (-aVar7.f) : i51 + (-aVar7.f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void d() {
        ArrayList arrayList = this.f10614k;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((androidx.constraintlayout.solver.widgets.analyzer.f) obj).d();
        }
        int size2 = arrayList.size();
        if (size2 < 1) {
            return;
        }
        u.d dVar = ((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(0)).f1187b;
        u.d dVar2 = ((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(size2 - 1)).f1187b;
        int i6 = this.f;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.f1193i;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = this.f1192h;
        if (i6 == 0) {
            u.c cVar = dVar.f10414y;
            u.c cVar2 = dVar2.A;
            androidx.constraintlayout.solver.widgets.analyzer.a aVarI = androidx.constraintlayout.solver.widgets.analyzer.f.i(cVar, 0);
            int iC = cVar.c();
            u.d dVarM = m();
            if (dVarM != null) {
                iC = dVarM.f10414y.c();
            }
            if (aVarI != null) {
                androidx.constraintlayout.solver.widgets.analyzer.f.b(aVar2, aVarI, iC);
            }
            androidx.constraintlayout.solver.widgets.analyzer.a aVarI2 = androidx.constraintlayout.solver.widgets.analyzer.f.i(cVar2, 0);
            int iC2 = cVar2.c();
            u.d dVarN = n();
            if (dVarN != null) {
                iC2 = dVarN.A.c();
            }
            if (aVarI2 != null) {
                androidx.constraintlayout.solver.widgets.analyzer.f.b(aVar, aVarI2, -iC2);
            }
        } else {
            u.c cVar3 = dVar.f10415z;
            u.c cVar4 = dVar2.B;
            androidx.constraintlayout.solver.widgets.analyzer.a aVarI3 = androidx.constraintlayout.solver.widgets.analyzer.f.i(cVar3, 1);
            int iC3 = cVar3.c();
            u.d dVarM2 = m();
            if (dVarM2 != null) {
                iC3 = dVarM2.f10415z.c();
            }
            if (aVarI3 != null) {
                androidx.constraintlayout.solver.widgets.analyzer.f.b(aVar2, aVarI3, iC3);
            }
            androidx.constraintlayout.solver.widgets.analyzer.a aVarI4 = androidx.constraintlayout.solver.widgets.analyzer.f.i(cVar4, 1);
            int iC4 = cVar4.c();
            u.d dVarN2 = n();
            if (dVarN2 != null) {
                iC4 = dVarN2.B.c();
            }
            if (aVarI4 != null) {
                androidx.constraintlayout.solver.widgets.analyzer.f.b(aVar, aVarI4, -iC4);
            }
        }
        aVar2.f1172a = this;
        aVar.f1172a = this;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void e() {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f10614k;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i3)).e();
            i3++;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void f() {
        this.f1188c = null;
        ArrayList arrayList = this.f10614k;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((androidx.constraintlayout.solver.widgets.analyzer.f) obj).f();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final long j() {
        ArrayList arrayList = this.f10614k;
        int size = arrayList.size();
        long j2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            androidx.constraintlayout.solver.widgets.analyzer.f fVar = (androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i3);
            j2 = ((long) fVar.f1193i.f) + fVar.j() + j2 + ((long) fVar.f1192h.f);
        }
        return j2;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final boolean k() {
        ArrayList arrayList = this.f10614k;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (!((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i3)).k()) {
                return false;
            }
        }
        return true;
    }

    public final u.d m() {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f10614k;
            if (i3 >= arrayList.size()) {
                return null;
            }
            u.d dVar = ((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(i3)).f1187b;
            if (dVar.X != 8) {
                return dVar;
            }
            i3++;
        }
    }

    public final u.d n() {
        ArrayList arrayList = this.f10614k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            u.d dVar = ((androidx.constraintlayout.solver.widgets.analyzer.f) arrayList.get(size)).f1187b;
            if (dVar.X != 8) {
                return dVar;
            }
        }
        return null;
    }

    public final String toString() {
        String strConcat = "ChainRun ".concat(this.f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.f10614k;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            strConcat = n.y(n.y(strConcat, "<") + ((androidx.constraintlayout.solver.widgets.analyzer.f) obj), "> ");
        }
        return strConcat;
    }
}
