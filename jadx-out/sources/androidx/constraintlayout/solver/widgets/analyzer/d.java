package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import u.i;

/* JADX INFO: loaded from: classes.dex */
public final class d extends f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f1183k = new int[2];

    public d(u.d dVar) {
        super(dVar);
        this.f1192h.f1176e = DependencyNode$Type.f1164d;
        this.f1193i.f1176e = DependencyNode$Type.f1165e;
        this.f = 0;
    }

    public static void m(int[] iArr, int i3, int i6, int i7, int i8, float f, int i9) {
        int i10 = i6 - i3;
        int i11 = i8 - i7;
        if (i9 != -1) {
            if (i9 == 0) {
                iArr[0] = (int) ((i11 * f) + 0.5f);
                iArr[1] = i11;
                return;
            } else {
                if (i9 != 1) {
                    return;
                }
                iArr[0] = i10;
                iArr[1] = (int) ((i10 * f) + 0.5f);
                return;
            }
        }
        int i12 = (int) ((i11 * f) + 0.5f);
        int i13 = (int) ((i10 / f) + 0.5f);
        if (i12 <= i10) {
            iArr[0] = i12;
            iArr[1] = i11;
        } else if (i13 <= i11) {
            iArr[0] = i10;
            iArr[1] = i13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0264  */
    /* JADX WARN: Code duplicated, block: B:118:0x0274  */
    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    @Override // v.d
    public final void a(v.d dVar) {
        float f;
        int iG;
        int i3;
        int iG2;
        float f3;
        float f7;
        float f8;
        int i6;
        if (this.f1194j.ordinal() == 3) {
            u.d dVar2 = this.f1187b;
            l(dVar2.f10414y, dVar2.A, 0);
            return;
        }
        b bVar = this.f1190e;
        boolean z4 = bVar.f1180j;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
        a aVar = this.f1192h;
        a aVar2 = this.f1193i;
        if (z4 || this.f1189d != constraintWidget$DimensionBehaviour) {
            f = 0.5f;
        } else {
            u.d dVar3 = this.f1187b;
            int i7 = dVar3.f10400j;
            e eVar = dVar3.f10394e;
            if (i7 == 2) {
                f = 0.5f;
                u.d dVar4 = dVar3.K;
                if (dVar4 != null) {
                    b bVar2 = dVar4.f10392d.f1190e;
                    if (bVar2.f1180j) {
                        bVar.d((int) ((bVar2.f1177g * dVar3.f10404o) + 0.5f));
                    }
                }
            } else if (i7 == 3) {
                int i8 = dVar3.f10401k;
                if (i8 == 0 || i8 == 3) {
                    a aVar3 = eVar.f1192h;
                    a aVar4 = eVar.f1193i;
                    boolean z6 = dVar3.f10414y.f10383d != null;
                    boolean z7 = dVar3.f10415z.f10383d != null;
                    boolean z8 = dVar3.A.f10383d != null;
                    boolean z9 = dVar3.B.f10383d != null;
                    f = 0.5f;
                    int i9 = dVar3.O;
                    if (z6 && z7 && z8 && z9) {
                        float f9 = dVar3.N;
                        boolean z10 = aVar3.f1180j;
                        ArrayList arrayList = aVar3.f1182l;
                        int[] iArr = f1183k;
                        if (z10 && aVar4.f1180j) {
                            if (aVar.f1174c && aVar2.f1174c) {
                                m(iArr, ((a) aVar.f1182l.get(0)).f1177g + aVar.f, ((a) aVar2.f1182l.get(0)).f1177g - aVar2.f, aVar3.f1177g + aVar3.f, aVar4.f1177g - aVar4.f, f9, i9);
                                bVar.d(iArr[0]);
                                this.f1187b.f10394e.f1190e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        if (aVar.f1180j && aVar2.f1180j) {
                            if (!aVar3.f1174c || !aVar4.f1174c) {
                                return;
                            }
                            m(iArr, aVar.f1177g + aVar.f, aVar2.f1177g - aVar2.f, ((a) arrayList.get(0)).f1177g + aVar3.f, ((a) aVar4.f1182l.get(0)).f1177g - aVar4.f, f9, i9);
                            bVar.d(iArr[0]);
                            this.f1187b.f10394e.f1190e.d(iArr[1]);
                        }
                        if (!aVar.f1174c || !aVar2.f1174c || !aVar3.f1174c || !aVar4.f1174c) {
                            return;
                        }
                        m(iArr, ((a) aVar.f1182l.get(0)).f1177g + aVar.f, ((a) aVar2.f1182l.get(0)).f1177g - aVar2.f, ((a) arrayList.get(0)).f1177g + aVar3.f, ((a) aVar4.f1182l.get(0)).f1177g - aVar4.f, f9, i9);
                        bVar.d(iArr[0]);
                        this.f1187b.f10394e.f1190e.d(iArr[1]);
                    } else if (z6 && z8) {
                        if (!aVar.f1174c || !aVar2.f1174c) {
                            return;
                        }
                        float f10 = dVar3.N;
                        int i10 = ((a) aVar.f1182l.get(0)).f1177g + aVar.f;
                        int i11 = ((a) aVar2.f1182l.get(0)).f1177g - aVar2.f;
                        if (i9 == -1 || i9 == 0) {
                            int iG3 = g(i11 - i10, 0);
                            int i12 = (int) ((iG3 * f10) + 0.5f);
                            int iG4 = g(i12, 1);
                            if (i12 != iG4) {
                                iG3 = (int) ((iG4 / f10) + 0.5f);
                            }
                            bVar.d(iG3);
                            this.f1187b.f10394e.f1190e.d(iG4);
                        } else if (i9 == 1) {
                            int iG5 = g(i11 - i10, 0);
                            int i13 = (int) ((iG5 / f10) + 0.5f);
                            int iG6 = g(i13, 1);
                            if (i13 != iG6) {
                                iG5 = (int) ((iG6 * f10) + 0.5f);
                            }
                            bVar.d(iG5);
                            this.f1187b.f10394e.f1190e.d(iG6);
                        }
                    } else if (z7 && z9) {
                        if (!aVar3.f1174c || !aVar4.f1174c) {
                            return;
                        }
                        float f11 = dVar3.N;
                        int i14 = ((a) aVar3.f1182l.get(0)).f1177g + aVar3.f;
                        int i15 = ((a) aVar4.f1182l.get(0)).f1177g - aVar4.f;
                        if (i9 == -1) {
                            iG = g(i15 - i14, 1);
                            i3 = (int) ((iG / f11) + 0.5f);
                            iG2 = g(i3, 0);
                            if (i3 != iG2) {
                                iG = (int) ((iG2 * f11) + 0.5f);
                            }
                            bVar.d(iG2);
                            this.f1187b.f10394e.f1190e.d(iG);
                        } else if (i9 == 0) {
                            int iG7 = g(i15 - i14, 1);
                            int i16 = (int) ((iG7 * f11) + 0.5f);
                            int iG8 = g(i16, 0);
                            if (i16 != iG8) {
                                iG7 = (int) ((iG8 / f11) + 0.5f);
                            }
                            bVar.d(iG8);
                            this.f1187b.f10394e.f1190e.d(iG7);
                        } else if (i9 == 1) {
                            iG = g(i15 - i14, 1);
                            i3 = (int) ((iG / f11) + 0.5f);
                            iG2 = g(i3, 0);
                            if (i3 != iG2) {
                                iG = (int) ((iG2 * f11) + 0.5f);
                            }
                            bVar.d(iG2);
                            this.f1187b.f10394e.f1190e.d(iG);
                        }
                    }
                } else {
                    int i17 = dVar3.O;
                    if (i17 != -1) {
                        if (i17 == 0) {
                            f8 = eVar.f1190e.f1177g / dVar3.N;
                            i6 = (int) (f8 + 0.5f);
                        } else if (i17 != 1) {
                            i6 = 0;
                        } else {
                            f3 = eVar.f1190e.f1177g;
                            f7 = dVar3.N;
                        }
                        bVar.d(i6);
                        f = 0.5f;
                    } else {
                        f3 = eVar.f1190e.f1177g;
                        f7 = dVar3.N;
                    }
                    f8 = f3 * f7;
                    i6 = (int) (f8 + 0.5f);
                    bVar.d(i6);
                    f = 0.5f;
                }
            } else {
                f = 0.5f;
            }
        }
        boolean z11 = aVar.f1174c;
        ArrayList arrayList2 = aVar.f1182l;
        if (z11) {
            boolean z12 = aVar2.f1174c;
            ArrayList arrayList3 = aVar2.f1182l;
            if (z12) {
                if (aVar.f1180j && aVar2.f1180j && bVar.f1180j) {
                    return;
                }
                if (!bVar.f1180j && this.f1189d == constraintWidget$DimensionBehaviour) {
                    u.d dVar5 = this.f1187b;
                    if (dVar5.f10400j == 0 && !dVar5.r()) {
                        a aVar5 = (a) arrayList2.get(0);
                        a aVar6 = (a) arrayList3.get(0);
                        int i18 = aVar5.f1177g + aVar.f;
                        int i19 = aVar6.f1177g + aVar2.f;
                        aVar.d(i18);
                        aVar2.d(i19);
                        bVar.d(i19 - i18);
                        return;
                    }
                }
                if (!bVar.f1180j && this.f1189d == constraintWidget$DimensionBehaviour && this.f1186a == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    int iMin = Math.min((((a) arrayList3.get(0)).f1177g + aVar2.f) - (((a) arrayList2.get(0)).f1177g + aVar.f), bVar.m);
                    u.d dVar6 = this.f1187b;
                    int i20 = dVar6.f10403n;
                    int iMax = Math.max(dVar6.m, iMin);
                    if (i20 > 0) {
                        iMax = Math.min(i20, iMax);
                    }
                    bVar.d(iMax);
                }
                if (bVar.f1180j) {
                    a aVar7 = (a) arrayList2.get(0);
                    a aVar8 = (a) arrayList3.get(0);
                    int i21 = aVar7.f1177g;
                    int i22 = aVar.f + i21;
                    int i23 = aVar8.f1177g;
                    int i24 = aVar2.f + i23;
                    float f12 = this.f1187b.U;
                    if (aVar7 == aVar8) {
                        f12 = f;
                    } else {
                        i21 = i22;
                        i23 = i24;
                    }
                    aVar.d((int) ((((i23 - i21) - bVar.f1177g) * f12) + i21 + f));
                    aVar2.d(aVar.f1177g + bVar.f1177g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void d() {
        u.d dVar;
        u.d dVar2;
        u.d dVar3;
        u.d dVar4;
        u.d dVar5 = this.f1187b;
        boolean z4 = dVar5.f10386a;
        b bVar = this.f1190e;
        if (z4) {
            bVar.d(dVar5.m());
        }
        boolean z6 = bVar.f1180j;
        ArrayList arrayList = bVar.f1181k;
        ArrayList arrayList2 = bVar.f1182l;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1159d;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1158c;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.f1156a;
        a aVar = this.f1193i;
        a aVar2 = this.f1192h;
        if (!z6) {
            u.d dVar6 = this.f1187b;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = dVar6.J[0];
            this.f1189d = constraintWidget$DimensionBehaviour4;
            if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour2) {
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour && (((dVar4 = dVar6.K) != null && dVar4.J[0] == constraintWidget$DimensionBehaviour3) || dVar4.J[0] == constraintWidget$DimensionBehaviour)) {
                    int iM = dVar4.m();
                    d dVar7 = dVar4.f10392d;
                    int iC = (iM - this.f1187b.f10414y.c()) - this.f1187b.A.c();
                    f.b(aVar2, dVar7.f1192h, this.f1187b.f10414y.c());
                    f.b(aVar, dVar7.f1193i, -this.f1187b.A.c());
                    bVar.d(iC);
                    return;
                }
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour3) {
                    bVar.d(dVar6.m());
                }
            }
        } else if (this.f1189d == constraintWidget$DimensionBehaviour && (((dVar2 = (dVar = this.f1187b).K) != null && dVar2.J[0] == constraintWidget$DimensionBehaviour3) || dVar2.J[0] == constraintWidget$DimensionBehaviour)) {
            f.b(aVar2, dVar2.f10392d.f1192h, dVar.f10414y.c());
            f.b(aVar, dVar2.f10392d.f1193i, -this.f1187b.A.c());
            return;
        }
        if (bVar.f1180j) {
            u.d dVar8 = this.f1187b;
            if (dVar8.f10386a) {
                u.c[] cVarArr = dVar8.G;
                u.c cVar = cVarArr[0];
                u.c cVar2 = cVar.f10383d;
                if (cVar2 != null && cVarArr[1].f10383d != null) {
                    if (dVar8.r()) {
                        aVar2.f = this.f1187b.G[0].c();
                        aVar.f = -this.f1187b.G[1].c();
                        return;
                    }
                    a aVarH = f.h(this.f1187b.G[0]);
                    if (aVarH != null) {
                        f.b(aVar2, aVarH, this.f1187b.G[0].c());
                    }
                    a aVarH2 = f.h(this.f1187b.G[1]);
                    if (aVarH2 != null) {
                        f.b(aVar, aVarH2, -this.f1187b.G[1].c());
                    }
                    aVar2.f1173b = true;
                    aVar.f1173b = true;
                    return;
                }
                if (cVar2 != null) {
                    a aVarH3 = f.h(cVar);
                    if (aVarH3 != null) {
                        f.b(aVar2, aVarH3, this.f1187b.G[0].c());
                        f.b(aVar, aVar2, bVar.f1177g);
                        return;
                    }
                    return;
                }
                u.c cVar3 = cVarArr[1];
                if (cVar3.f10383d != null) {
                    a aVarH4 = f.h(cVar3);
                    if (aVarH4 != null) {
                        f.b(aVar, aVarH4, -this.f1187b.G[1].c());
                        f.b(aVar2, aVar, -bVar.f1177g);
                        return;
                    }
                    return;
                }
                if ((dVar8 instanceof i) || dVar8.K == null || dVar8.h(ConstraintAnchor$Type.f).f10383d != null) {
                    return;
                }
                u.d dVar9 = this.f1187b;
                f.b(aVar2, dVar9.K.f10392d.f1192h, dVar9.n());
                f.b(aVar, aVar2, bVar.f1177g);
                return;
            }
        }
        if (this.f1189d == constraintWidget$DimensionBehaviour2) {
            u.d dVar10 = this.f1187b;
            int i3 = dVar10.f10400j;
            e eVar = dVar10.f10394e;
            if (i3 == 2) {
                u.d dVar11 = dVar10.K;
                if (dVar11 != null) {
                    b bVar2 = dVar11.f10394e.f1190e;
                    arrayList2.add(bVar2);
                    bVar2.f1181k.add(bVar);
                    bVar.f1173b = true;
                    arrayList.add(aVar2);
                    arrayList.add(aVar);
                }
            } else if (i3 == 3) {
                if (dVar10.f10401k == 3) {
                    aVar2.f1172a = this;
                    aVar.f1172a = this;
                    eVar.f1192h.f1172a = this;
                    eVar.f1193i.f1172a = this;
                    bVar.f1172a = this;
                    if (dVar10.s()) {
                        arrayList2.add(this.f1187b.f10394e.f1190e);
                        this.f1187b.f10394e.f1190e.f1181k.add(bVar);
                        e eVar2 = this.f1187b.f10394e;
                        eVar2.f1190e.f1172a = this;
                        arrayList2.add(eVar2.f1192h);
                        arrayList2.add(this.f1187b.f10394e.f1193i);
                        this.f1187b.f10394e.f1192h.f1181k.add(bVar);
                        this.f1187b.f10394e.f1193i.f1181k.add(bVar);
                    } else if (this.f1187b.r()) {
                        this.f1187b.f10394e.f1190e.f1182l.add(bVar);
                        arrayList.add(this.f1187b.f10394e.f1190e);
                    } else {
                        this.f1187b.f10394e.f1190e.f1182l.add(bVar);
                    }
                } else {
                    b bVar3 = eVar.f1190e;
                    arrayList2.add(bVar3);
                    bVar3.f1181k.add(bVar);
                    this.f1187b.f10394e.f1192h.f1181k.add(bVar);
                    this.f1187b.f10394e.f1193i.f1181k.add(bVar);
                    bVar.f1173b = true;
                    arrayList.add(aVar2);
                    arrayList.add(aVar);
                    aVar2.f1182l.add(bVar);
                    aVar.f1182l.add(bVar);
                }
            }
        }
        u.d dVar12 = this.f1187b;
        u.c[] cVarArr2 = dVar12.G;
        u.c cVar4 = cVarArr2[0];
        u.c cVar5 = cVar4.f10383d;
        if (cVar5 != null && cVarArr2[1].f10383d != null) {
            if (dVar12.r()) {
                aVar2.f = this.f1187b.G[0].c();
                aVar.f = -this.f1187b.G[1].c();
                return;
            }
            a aVarH5 = f.h(this.f1187b.G[0]);
            a aVarH6 = f.h(this.f1187b.G[1]);
            aVarH5.b(this);
            aVarH6.b(this);
            this.f1194j = WidgetRun$RunType.f1170b;
            return;
        }
        if (cVar5 != null) {
            a aVarH7 = f.h(cVar4);
            if (aVarH7 != null) {
                f.b(aVar2, aVarH7, this.f1187b.G[0].c());
                c(aVar, aVar2, 1, bVar);
                return;
            }
            return;
        }
        u.c cVar6 = cVarArr2[1];
        if (cVar6.f10383d != null) {
            a aVarH8 = f.h(cVar6);
            if (aVarH8 != null) {
                f.b(aVar, aVarH8, -this.f1187b.G[1].c());
                c(aVar2, aVar, -1, bVar);
                return;
            }
            return;
        }
        if ((dVar12 instanceof i) || (dVar3 = dVar12.K) == null) {
            return;
        }
        f.b(aVar2, dVar3.f10392d.f1192h, dVar12.n());
        c(aVar, aVar2, 1, bVar);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void e() {
        a aVar = this.f1192h;
        if (aVar.f1180j) {
            this.f1187b.P = aVar.f1177g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void f() {
        this.f1188c = null;
        this.f1192h.c();
        this.f1193i.c();
        this.f1190e.c();
        this.f1191g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final boolean k() {
        return this.f1189d != ConstraintWidget$DimensionBehaviour.f1158c || this.f1187b.f10400j == 0;
    }

    public final void n() {
        this.f1191g = false;
        a aVar = this.f1192h;
        aVar.c();
        aVar.f1180j = false;
        a aVar2 = this.f1193i;
        aVar2.c();
        aVar2.f1180j = false;
        this.f1190e.f1180j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f1187b.Y;
    }
}
