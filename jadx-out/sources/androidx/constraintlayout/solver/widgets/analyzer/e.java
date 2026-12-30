package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import u.i;

/* JADX INFO: loaded from: classes.dex */
public final class e extends f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f1184k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public v.a f1185l;

    public e(u.d dVar) {
        super(dVar);
        a aVar = new a(this);
        this.f1184k = aVar;
        this.f1185l = null;
        this.f1192h.f1176e = DependencyNode$Type.f;
        this.f1193i.f1176e = DependencyNode$Type.f1166g;
        aVar.f1176e = DependencyNode$Type.f1167h;
        this.f = 1;
    }

    @Override // v.d
    public final void a(v.d dVar) {
        float f;
        float f3;
        float f7;
        int i3;
        if (this.f1194j.ordinal() == 3) {
            u.d dVar2 = this.f1187b;
            l(dVar2.f10415z, dVar2.B, 1);
            return;
        }
        b bVar = this.f1190e;
        boolean z4 = bVar.f1174c;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
        if (z4 && !bVar.f1180j && this.f1189d == constraintWidget$DimensionBehaviour) {
            u.d dVar3 = this.f1187b;
            int i6 = dVar3.f10401k;
            if (i6 == 2) {
                u.d dVar4 = dVar3.K;
                if (dVar4 != null) {
                    b bVar2 = dVar4.f10394e.f1190e;
                    if (bVar2.f1180j) {
                        bVar.d((int) ((bVar2.f1177g * dVar3.f10407r) + 0.5f));
                    }
                }
            } else if (i6 == 3) {
                b bVar3 = dVar3.f10392d.f1190e;
                if (bVar3.f1180j) {
                    int i7 = dVar3.O;
                    if (i7 != -1) {
                        if (i7 == 0) {
                            f7 = bVar3.f1177g * dVar3.N;
                            i3 = (int) (f7 + 0.5f);
                        } else if (i7 != 1) {
                            i3 = 0;
                        } else {
                            f = bVar3.f1177g;
                            f3 = dVar3.N;
                        }
                        bVar.d(i3);
                    } else {
                        f = bVar3.f1177g;
                        f3 = dVar3.N;
                    }
                    f7 = f / f3;
                    i3 = (int) (f7 + 0.5f);
                    bVar.d(i3);
                }
            }
        }
        a aVar = this.f1192h;
        boolean z6 = aVar.f1174c;
        ArrayList arrayList = aVar.f1182l;
        if (z6) {
            a aVar2 = this.f1193i;
            boolean z7 = aVar2.f1174c;
            ArrayList arrayList2 = aVar2.f1182l;
            if (z7) {
                if (aVar.f1180j && aVar2.f1180j && bVar.f1180j) {
                    return;
                }
                if (!bVar.f1180j && this.f1189d == constraintWidget$DimensionBehaviour) {
                    u.d dVar5 = this.f1187b;
                    if (dVar5.f10400j == 0 && !dVar5.s()) {
                        a aVar3 = (a) arrayList.get(0);
                        a aVar4 = (a) arrayList2.get(0);
                        int i8 = aVar3.f1177g + aVar.f;
                        int i9 = aVar4.f1177g + aVar2.f;
                        aVar.d(i8);
                        aVar2.d(i9);
                        bVar.d(i9 - i8);
                        return;
                    }
                }
                if (!bVar.f1180j && this.f1189d == constraintWidget$DimensionBehaviour && this.f1186a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    a aVar5 = (a) arrayList.get(0);
                    int i10 = (((a) arrayList2.get(0)).f1177g + aVar2.f) - (aVar5.f1177g + aVar.f);
                    int i11 = bVar.m;
                    if (i10 < i11) {
                        bVar.d(i10);
                    } else {
                        bVar.d(i11);
                    }
                }
                if (bVar.f1180j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    a aVar6 = (a) arrayList.get(0);
                    a aVar7 = (a) arrayList2.get(0);
                    int i12 = aVar6.f1177g;
                    int i13 = aVar.f + i12;
                    int i14 = aVar7.f1177g;
                    int i15 = aVar2.f + i14;
                    float f8 = this.f1187b.V;
                    if (aVar6 == aVar7) {
                        f8 = 0.5f;
                    } else {
                        i12 = i13;
                        i14 = i15;
                    }
                    aVar.d((int) ((((i14 - i12) - bVar.f1177g) * f8) + i12 + 0.5f));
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
            bVar.d(dVar5.j());
        }
        boolean z6 = bVar.f1180j;
        ArrayList arrayList = bVar.f1181k;
        ArrayList arrayList2 = bVar.f1182l;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1159d;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1156a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.f1158c;
        a aVar = this.f1193i;
        a aVar2 = this.f1192h;
        if (!z6) {
            u.d dVar6 = this.f1187b;
            this.f1189d = dVar6.J[1];
            if (dVar6.f10412w) {
                this.f1185l = new v.a(this);
            }
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = this.f1189d;
            if (constraintWidget$DimensionBehaviour4 != constraintWidget$DimensionBehaviour3) {
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour && (dVar4 = this.f1187b.K) != null) {
                    e eVar = dVar4.f10394e;
                    if (dVar4.J[1] == constraintWidget$DimensionBehaviour2) {
                        int iJ = (dVar4.j() - this.f1187b.f10415z.c()) - this.f1187b.B.c();
                        f.b(aVar2, eVar.f1192h, this.f1187b.f10415z.c());
                        f.b(aVar, eVar.f1193i, -this.f1187b.B.c());
                        bVar.d(iJ);
                        return;
                    }
                }
                if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour2) {
                    bVar.d(this.f1187b.j());
                }
            }
        } else if (this.f1189d == constraintWidget$DimensionBehaviour && (dVar2 = (dVar = this.f1187b).K) != null) {
            e eVar2 = dVar2.f10394e;
            if (dVar2.J[1] == constraintWidget$DimensionBehaviour2) {
                f.b(aVar2, eVar2.f1192h, dVar.f10415z.c());
                f.b(aVar, eVar2.f1193i, -this.f1187b.B.c());
                return;
            }
        }
        boolean z7 = bVar.f1180j;
        a aVar3 = this.f1184k;
        if (z7) {
            u.d dVar7 = this.f1187b;
            if (dVar7.f10386a) {
                u.c[] cVarArr = dVar7.G;
                u.c cVar = cVarArr[2];
                u.c cVar2 = cVar.f10383d;
                if (cVar2 != null && cVarArr[3].f10383d != null) {
                    if (dVar7.s()) {
                        aVar2.f = this.f1187b.G[2].c();
                        aVar.f = -this.f1187b.G[3].c();
                    } else {
                        a aVarH = f.h(this.f1187b.G[2]);
                        if (aVarH != null) {
                            f.b(aVar2, aVarH, this.f1187b.G[2].c());
                        }
                        a aVarH2 = f.h(this.f1187b.G[3]);
                        if (aVarH2 != null) {
                            f.b(aVar, aVarH2, -this.f1187b.G[3].c());
                        }
                        aVar2.f1173b = true;
                        aVar.f1173b = true;
                    }
                    u.d dVar8 = this.f1187b;
                    if (dVar8.f10412w) {
                        f.b(aVar3, aVar2, dVar8.R);
                        return;
                    }
                    return;
                }
                if (cVar2 != null) {
                    a aVarH3 = f.h(cVar);
                    if (aVarH3 != null) {
                        f.b(aVar2, aVarH3, this.f1187b.G[2].c());
                        f.b(aVar, aVar2, bVar.f1177g);
                        u.d dVar9 = this.f1187b;
                        if (dVar9.f10412w) {
                            f.b(aVar3, aVar2, dVar9.R);
                            return;
                        }
                        return;
                    }
                    return;
                }
                u.c cVar3 = cVarArr[3];
                if (cVar3.f10383d != null) {
                    a aVarH4 = f.h(cVar3);
                    if (aVarH4 != null) {
                        f.b(aVar, aVarH4, -this.f1187b.G[3].c());
                        f.b(aVar2, aVar, -bVar.f1177g);
                    }
                    u.d dVar10 = this.f1187b;
                    if (dVar10.f10412w) {
                        f.b(aVar3, aVar2, dVar10.R);
                        return;
                    }
                    return;
                }
                u.c cVar4 = cVarArr[4];
                if (cVar4.f10383d != null) {
                    a aVarH5 = f.h(cVar4);
                    if (aVarH5 != null) {
                        f.b(aVar3, aVarH5, 0);
                        f.b(aVar2, aVar3, -this.f1187b.R);
                        f.b(aVar, aVar2, bVar.f1177g);
                        return;
                    }
                    return;
                }
                if ((dVar7 instanceof i) || dVar7.K == null || dVar7.h(ConstraintAnchor$Type.f).f10383d != null) {
                    return;
                }
                u.d dVar11 = this.f1187b;
                f.b(aVar2, dVar11.K.f10394e.f1192h, dVar11.o());
                f.b(aVar, aVar2, bVar.f1177g);
                u.d dVar12 = this.f1187b;
                if (dVar12.f10412w) {
                    f.b(aVar3, aVar2, dVar12.R);
                    return;
                }
                return;
            }
        }
        if (z7 || this.f1189d != constraintWidget$DimensionBehaviour3) {
            bVar.b(this);
        } else {
            u.d dVar13 = this.f1187b;
            int i3 = dVar13.f10401k;
            if (i3 == 2) {
                u.d dVar14 = dVar13.K;
                if (dVar14 != null) {
                    b bVar2 = dVar14.f10394e.f1190e;
                    arrayList2.add(bVar2);
                    bVar2.f1181k.add(bVar);
                    bVar.f1173b = true;
                    arrayList.add(aVar2);
                    arrayList.add(aVar);
                }
            } else if (i3 == 3 && !dVar13.s()) {
                u.d dVar15 = this.f1187b;
                if (dVar15.f10400j != 3) {
                    b bVar3 = dVar15.f10392d.f1190e;
                    arrayList2.add(bVar3);
                    bVar3.f1181k.add(bVar);
                    bVar.f1173b = true;
                    arrayList.add(aVar2);
                    arrayList.add(aVar);
                }
            }
        }
        u.d dVar16 = this.f1187b;
        u.c[] cVarArr2 = dVar16.G;
        u.c cVar5 = cVarArr2[2];
        u.c cVar6 = cVar5.f10383d;
        if (cVar6 != null && cVarArr2[3].f10383d != null) {
            if (dVar16.s()) {
                aVar2.f = this.f1187b.G[2].c();
                aVar.f = -this.f1187b.G[3].c();
            } else {
                a aVarH6 = f.h(this.f1187b.G[2]);
                a aVarH7 = f.h(this.f1187b.G[3]);
                aVarH6.b(this);
                aVarH7.b(this);
                this.f1194j = WidgetRun$RunType.f1170b;
            }
            if (this.f1187b.f10412w) {
                c(aVar3, aVar2, 1, this.f1185l);
            }
        } else if (cVar6 != null) {
            a aVarH8 = f.h(cVar5);
            if (aVarH8 != null) {
                f.b(aVar2, aVarH8, this.f1187b.G[2].c());
                c(aVar, aVar2, 1, bVar);
                if (this.f1187b.f10412w) {
                    c(aVar3, aVar2, 1, this.f1185l);
                }
                if (this.f1189d == constraintWidget$DimensionBehaviour3) {
                    u.d dVar17 = this.f1187b;
                    if (dVar17.N > 0.0f) {
                        d dVar18 = dVar17.f10392d;
                        if (dVar18.f1189d == constraintWidget$DimensionBehaviour3) {
                            dVar18.f1190e.f1181k.add(bVar);
                            arrayList2.add(this.f1187b.f10392d.f1190e);
                            bVar.f1172a = this;
                        }
                    }
                }
            }
        } else {
            u.c cVar7 = cVarArr2[3];
            if (cVar7.f10383d != null) {
                a aVarH9 = f.h(cVar7);
                if (aVarH9 != null) {
                    f.b(aVar, aVarH9, -this.f1187b.G[3].c());
                    c(aVar2, aVar, -1, bVar);
                    if (this.f1187b.f10412w) {
                        c(aVar3, aVar2, 1, this.f1185l);
                    }
                }
            } else {
                u.c cVar8 = cVarArr2[4];
                if (cVar8.f10383d != null) {
                    a aVarH10 = f.h(cVar8);
                    if (aVarH10 != null) {
                        f.b(aVar3, aVarH10, 0);
                        c(aVar2, aVar3, -1, this.f1185l);
                        c(aVar, aVar2, 1, bVar);
                    }
                } else if (!(dVar16 instanceof i) && (dVar3 = dVar16.K) != null) {
                    f.b(aVar2, dVar3.f10394e.f1192h, dVar16.o());
                    c(aVar, aVar2, 1, bVar);
                    if (this.f1187b.f10412w) {
                        c(aVar3, aVar2, 1, this.f1185l);
                    }
                    if (this.f1189d == constraintWidget$DimensionBehaviour3) {
                        u.d dVar19 = this.f1187b;
                        if (dVar19.N > 0.0f) {
                            d dVar20 = dVar19.f10392d;
                            if (dVar20.f1189d == constraintWidget$DimensionBehaviour3) {
                                dVar20.f1190e.f1181k.add(bVar);
                                arrayList2.add(this.f1187b.f10392d.f1190e);
                                bVar.f1172a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            bVar.f1174c = true;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void e() {
        a aVar = this.f1192h;
        if (aVar.f1180j) {
            this.f1187b.Q = aVar.f1177g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void f() {
        this.f1188c = null;
        this.f1192h.c();
        this.f1193i.c();
        this.f1184k.c();
        this.f1190e.c();
        this.f1191g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final boolean k() {
        return this.f1189d != ConstraintWidget$DimensionBehaviour.f1158c || this.f1187b.f10401k == 0;
    }

    public final void m() {
        this.f1191g = false;
        a aVar = this.f1192h;
        aVar.c();
        aVar.f1180j = false;
        a aVar2 = this.f1193i;
        aVar2.c();
        aVar2.f1180j = false;
        a aVar3 = this.f1184k;
        aVar3.c();
        aVar3.f1180j = false;
        this.f1190e.f1180j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f1187b.Y;
    }
}
