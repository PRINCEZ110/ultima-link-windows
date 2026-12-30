package v;

import a3.n;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.HashSet;
import u.h;
import u.i;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u.e f10616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u.e f10619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f10620e;
    public androidx.constraintlayout.widget.d f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f10621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f10622h;

    public final void a(androidx.constraintlayout.solver.widgets.analyzer.a aVar, int i3, ArrayList arrayList, g gVar) {
        androidx.constraintlayout.solver.widgets.analyzer.f fVar = aVar.f1175d;
        g gVar2 = fVar.f1188c;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = fVar.f1193i;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = fVar.f1192h;
        if (gVar2 == null) {
            u.e eVar = this.f10616a;
            if (fVar == eVar.f10392d || fVar == eVar.f10394e) {
                return;
            }
            if (gVar == null) {
                gVar = new g();
                gVar.f10623a = null;
                gVar.f10624b = new ArrayList();
                gVar.f10623a = fVar;
                arrayList.add(gVar);
            }
            fVar.f1188c = gVar;
            gVar.f10624b.add(fVar);
            ArrayList arrayList2 = aVar3.f1181k;
            int size = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                d dVar = (d) obj;
                if (dVar instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                    a((androidx.constraintlayout.solver.widgets.analyzer.a) dVar, i3, arrayList, gVar);
                }
            }
            ArrayList arrayList3 = aVar2.f1181k;
            int size2 = arrayList3.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj2 = arrayList3.get(i8);
                i8++;
                d dVar2 = (d) obj2;
                if (dVar2 instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                    a((androidx.constraintlayout.solver.widgets.analyzer.a) dVar2, i3, arrayList, gVar);
                }
            }
            if (i3 == 1 && (fVar instanceof androidx.constraintlayout.solver.widgets.analyzer.e)) {
                ArrayList arrayList4 = ((androidx.constraintlayout.solver.widgets.analyzer.e) fVar).f1184k.f1181k;
                int size3 = arrayList4.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList4.get(i9);
                    i9++;
                    d dVar3 = (d) obj3;
                    if (dVar3 instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                        a((androidx.constraintlayout.solver.widgets.analyzer.a) dVar3, i3, arrayList, gVar);
                    }
                }
            }
            ArrayList arrayList5 = aVar3.f1182l;
            int size4 = arrayList5.size();
            int i10 = 0;
            while (i10 < size4) {
                Object obj4 = arrayList5.get(i10);
                i10++;
                a((androidx.constraintlayout.solver.widgets.analyzer.a) obj4, i3, arrayList, gVar);
            }
            ArrayList arrayList6 = aVar2.f1182l;
            int size5 = arrayList6.size();
            int i11 = 0;
            while (i11 < size5) {
                Object obj5 = arrayList6.get(i11);
                i11++;
                a((androidx.constraintlayout.solver.widgets.analyzer.a) obj5, i3, arrayList, gVar);
            }
            if (i3 == 1 && (fVar instanceof androidx.constraintlayout.solver.widgets.analyzer.e)) {
                ArrayList arrayList7 = ((androidx.constraintlayout.solver.widgets.analyzer.e) fVar).f1184k.f1182l;
                int size6 = arrayList7.size();
                while (i6 < size6) {
                    Object obj6 = arrayList7.get(i6);
                    i6++;
                    a((androidx.constraintlayout.solver.widgets.analyzer.a) obj6, i3, arrayList, gVar);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:139:0x02db  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ed  */
    public final void b(u.e eVar) {
        int i3;
        u.c[] cVarArr;
        androidx.constraintlayout.solver.widgets.analyzer.b bVar;
        androidx.constraintlayout.solver.widgets.analyzer.b bVar2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        int iM;
        int iJ;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6;
        int i6;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9;
        ArrayList arrayList = eVar.f10416g0;
        int size = arrayList.size();
        char c2 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            u.d dVar = (u.d) obj;
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = dVar.J;
            u.c[] cVarArr2 = dVar.G;
            u.c cVar = dVar.B;
            u.c cVar2 = dVar.f10415z;
            u.c cVar3 = dVar.A;
            u.c cVar4 = dVar.f10414y;
            androidx.constraintlayout.solver.widgets.analyzer.e eVar2 = dVar.f10394e;
            androidx.constraintlayout.solver.widgets.analyzer.d dVar2 = dVar.f10392d;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour10 = constraintWidget$DimensionBehaviourArr2[c2];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour11 = constraintWidget$DimensionBehaviourArr2[1];
            c2 = c2;
            arrayList = arrayList;
            if (dVar.X == 8) {
                dVar.f10386a = true;
            } else {
                float f = dVar.f10404o;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour12 = ConstraintWidget$DimensionBehaviour.f1158c;
                if (f < 1.0f && constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour12) {
                    dVar.f10400j = 2;
                }
                float f3 = dVar.f10407r;
                if (f3 < 1.0f && constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour12) {
                    dVar.f10401k = 2;
                }
                float f7 = dVar.N;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour13 = ConstraintWidget$DimensionBehaviour.f1157b;
                int i8 = size;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour14 = ConstraintWidget$DimensionBehaviour.f1156a;
                if (f7 <= 0.0f) {
                    i3 = i7;
                } else if (constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour12 && (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour13 || constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour14)) {
                    i3 = i7;
                    dVar.f10400j = 3;
                } else {
                    i3 = i7;
                    if (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour12 && (constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour13 || constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour14)) {
                        dVar.f10401k = 3;
                    } else {
                        if (constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour12 && constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour12) {
                            cVarArr = cVarArr2;
                            if (dVar.f10400j == 0) {
                                dVar.f10400j = 3;
                            }
                            if (dVar.f10401k == 0) {
                                dVar.f10401k = 3;
                            }
                        }
                        if (constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour12 && dVar.f10400j == 1 && (cVar4.f10383d == null || cVar3.f10383d == null)) {
                            constraintWidget$DimensionBehaviour10 = constraintWidget$DimensionBehaviour13;
                        }
                        if (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour12 && dVar.f10401k == 1 && (cVar2.f10383d == null || cVar.f10383d == null)) {
                            constraintWidget$DimensionBehaviour11 = constraintWidget$DimensionBehaviour13;
                        }
                        dVar2.f1189d = constraintWidget$DimensionBehaviour10;
                        bVar = dVar2.f1190e;
                        int i9 = dVar.f10400j;
                        dVar2.f1186a = i9;
                        eVar2.f1189d = constraintWidget$DimensionBehaviour11;
                        bVar2 = eVar2.f1190e;
                        int i10 = dVar.f10401k;
                        eVar2.f1186a = i10;
                        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1159d;
                        if ((constraintWidget$DimensionBehaviour10 != constraintWidget$DimensionBehaviour || constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour14 || constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour13) && (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour || constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour14 || constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour13)) {
                            constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour10;
                            iM = dVar.m();
                            if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                                iM = (eVar.m() - cVar4.f10384e) - cVar3.f10384e;
                                constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour14;
                            }
                            iJ = dVar.j();
                            if (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour) {
                                iJ = (eVar.j() - cVar2.f10384e) - cVar.f10384e;
                                constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour14;
                            } else {
                                constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour11;
                            }
                            f(dVar, constraintWidget$DimensionBehaviour2, iM, constraintWidget$DimensionBehaviour3, iJ);
                            bVar.d(dVar.m());
                            bVar2.d(dVar.j());
                            dVar.f10386a = true;
                        } else {
                            if (constraintWidget$DimensionBehaviour10 != constraintWidget$DimensionBehaviour12 || (constraintWidget$DimensionBehaviour11 != constraintWidget$DimensionBehaviour13 && constraintWidget$DimensionBehaviour11 != constraintWidget$DimensionBehaviour14)) {
                                constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour13;
                                constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour11;
                            } else if (i9 == 3) {
                                if (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour13) {
                                    f(dVar, constraintWidget$DimensionBehaviour13, 0, constraintWidget$DimensionBehaviour13, 0);
                                }
                                int iJ2 = dVar.j();
                                f(dVar, constraintWidget$DimensionBehaviour14, (int) ((iJ2 * dVar.N) + 0.5f), constraintWidget$DimensionBehaviour14, iJ2);
                                bVar.d(dVar.m());
                                bVar2.d(dVar.j());
                                dVar.f10386a = true;
                            } else {
                                constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviour13;
                                if (i9 == 1) {
                                    f(dVar, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour11, 0);
                                    bVar.m = dVar.m();
                                } else {
                                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour15 = constraintWidget$DimensionBehaviour11;
                                    if (i9 == 2) {
                                        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour16 = eVar.J[c2];
                                        if (constraintWidget$DimensionBehaviour16 == constraintWidget$DimensionBehaviour14 || constraintWidget$DimensionBehaviour16 == constraintWidget$DimensionBehaviour) {
                                            f(dVar, constraintWidget$DimensionBehaviour14, (int) ((eVar.m() * f) + 0.5f), constraintWidget$DimensionBehaviour15, dVar.j());
                                            bVar.d(dVar.m());
                                            bVar2.d(dVar.j());
                                            dVar.f10386a = true;
                                        } else {
                                            constraintWidget$DimensionBehaviour14 = constraintWidget$DimensionBehaviour14;
                                            constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour15;
                                        }
                                    } else {
                                        constraintWidget$DimensionBehaviour14 = constraintWidget$DimensionBehaviour14;
                                        constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviour15;
                                        if (cVarArr[c2].f10383d == null || cVarArr[1].f10383d == null) {
                                            f(dVar, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour5, 0);
                                            bVar.d(dVar.m());
                                            bVar2.d(dVar.j());
                                            dVar.f10386a = true;
                                        }
                                    }
                                }
                            }
                            if (constraintWidget$DimensionBehaviour5 != constraintWidget$DimensionBehaviour12 || (constraintWidget$DimensionBehaviour10 != constraintWidget$DimensionBehaviour4 && constraintWidget$DimensionBehaviour10 != constraintWidget$DimensionBehaviour14)) {
                                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour4;
                                i6 = 1;
                                constraintWidget$DimensionBehaviour14 = constraintWidget$DimensionBehaviour14;
                                constraintWidget$DimensionBehaviour7 = constraintWidget$DimensionBehaviour10;
                            } else if (i10 == 3) {
                                if (constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour4) {
                                    f(dVar, constraintWidget$DimensionBehaviour4, 0, constraintWidget$DimensionBehaviour4, 0);
                                }
                                int iM2 = dVar.m();
                                float f8 = dVar.N;
                                if (dVar.O == -1) {
                                    f8 = 1.0f / f8;
                                }
                                f(dVar, constraintWidget$DimensionBehaviour14, iM2, constraintWidget$DimensionBehaviour14, (int) ((iM2 * f8) + 0.5f));
                                bVar.d(dVar.m());
                                bVar2.d(dVar.j());
                                dVar.f10386a = true;
                            } else if (i10 == 1) {
                                f(dVar, constraintWidget$DimensionBehaviour10, 0, constraintWidget$DimensionBehaviour4, 0);
                                bVar2.m = dVar.j();
                            } else {
                                constraintWidget$DimensionBehaviour6 = constraintWidget$DimensionBehaviour4;
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour17 = constraintWidget$DimensionBehaviour10;
                                if (i10 == 2) {
                                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour18 = eVar.J[1];
                                    if (constraintWidget$DimensionBehaviour18 == constraintWidget$DimensionBehaviour14 || constraintWidget$DimensionBehaviour18 == constraintWidget$DimensionBehaviour) {
                                        f(dVar, constraintWidget$DimensionBehaviour17, dVar.m(), constraintWidget$DimensionBehaviour14, (int) ((f3 * eVar.j()) + 0.5f));
                                        bVar.d(dVar.m());
                                        bVar2.d(dVar.j());
                                        dVar.f10386a = true;
                                    } else {
                                        constraintWidget$DimensionBehaviour7 = constraintWidget$DimensionBehaviour17;
                                        i6 = 1;
                                    }
                                } else {
                                    constraintWidget$DimensionBehaviour7 = constraintWidget$DimensionBehaviour17;
                                    if (cVarArr[2].f10383d == null || cVarArr[3].f10383d == null) {
                                        f(dVar, constraintWidget$DimensionBehaviour6, 0, constraintWidget$DimensionBehaviour5, 0);
                                        bVar.d(dVar.m());
                                        bVar2.d(dVar.j());
                                        dVar.f10386a = true;
                                    } else {
                                        i6 = 1;
                                    }
                                }
                            }
                            if (constraintWidget$DimensionBehaviour7 == constraintWidget$DimensionBehaviour12 && constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour12) {
                                if (i9 == i6 || i10 == i6) {
                                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour19 = constraintWidget$DimensionBehaviour6;
                                    f(dVar, constraintWidget$DimensionBehaviour19, 0, constraintWidget$DimensionBehaviour19, 0);
                                    bVar.m = dVar.m();
                                    bVar2.m = dVar.j();
                                } else if (i10 == 2 && i9 == 2 && (((constraintWidget$DimensionBehaviour8 = (constraintWidget$DimensionBehaviourArr = eVar.J)[c2]) == constraintWidget$DimensionBehaviour14 || constraintWidget$DimensionBehaviour8 == constraintWidget$DimensionBehaviour14) && ((constraintWidget$DimensionBehaviour9 = constraintWidget$DimensionBehaviourArr[i6]) == constraintWidget$DimensionBehaviour14 || constraintWidget$DimensionBehaviour9 == constraintWidget$DimensionBehaviour14))) {
                                    f(dVar, constraintWidget$DimensionBehaviour14, (int) ((eVar.m() * f) + 0.5f), constraintWidget$DimensionBehaviour14, (int) ((f3 * eVar.j()) + 0.5f));
                                    bVar.d(dVar.m());
                                    bVar2.d(dVar.j());
                                    dVar.f10386a = true;
                                }
                            }
                        }
                        i7 = i3;
                        size = i8;
                    }
                }
                cVarArr = cVarArr2;
                if (constraintWidget$DimensionBehaviour10 == constraintWidget$DimensionBehaviour12) {
                    constraintWidget$DimensionBehaviour10 = constraintWidget$DimensionBehaviour13;
                }
                if (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour12) {
                    constraintWidget$DimensionBehaviour11 = constraintWidget$DimensionBehaviour13;
                }
                dVar2.f1189d = constraintWidget$DimensionBehaviour10;
                bVar = dVar2.f1190e;
                int i11 = dVar.f10400j;
                dVar2.f1186a = i11;
                eVar2.f1189d = constraintWidget$DimensionBehaviour11;
                bVar2 = eVar2.f1190e;
                int i12 = dVar.f10401k;
                eVar2.f1186a = i12;
                constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1159d;
                if (constraintWidget$DimensionBehaviour10 != constraintWidget$DimensionBehaviour) {
                    constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour10;
                    iM = dVar.m();
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                        iM = (eVar.m() - cVar4.f10384e) - cVar3.f10384e;
                        constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour14;
                    }
                    iJ = dVar.j();
                    if (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour) {
                        iJ = (eVar.j() - cVar2.f10384e) - cVar.f10384e;
                        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour14;
                    } else {
                        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour11;
                    }
                    f(dVar, constraintWidget$DimensionBehaviour2, iM, constraintWidget$DimensionBehaviour3, iJ);
                    bVar.d(dVar.m());
                    bVar2.d(dVar.j());
                    dVar.f10386a = true;
                } else {
                    constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour10;
                    iM = dVar.m();
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                        iM = (eVar.m() - cVar4.f10384e) - cVar3.f10384e;
                        constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviour14;
                    }
                    iJ = dVar.j();
                    if (constraintWidget$DimensionBehaviour11 == constraintWidget$DimensionBehaviour) {
                        iJ = (eVar.j() - cVar2.f10384e) - cVar.f10384e;
                        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour14;
                    } else {
                        constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviour11;
                    }
                    f(dVar, constraintWidget$DimensionBehaviour2, iM, constraintWidget$DimensionBehaviour3, iJ);
                    bVar.d(dVar.m());
                    bVar2.d(dVar.j());
                    dVar.f10386a = true;
                }
                i7 = i3;
                size = i8;
            }
        }
    }

    public final void c() {
        u.e eVar = this.f10616a;
        ArrayList arrayList = this.f10622h;
        ArrayList arrayList2 = this.f10620e;
        arrayList2.clear();
        u.e eVar2 = this.f10619d;
        eVar2.f10392d.f();
        androidx.constraintlayout.solver.widgets.analyzer.e eVar3 = eVar2.f10394e;
        eVar3.f();
        arrayList2.add(eVar2.f10392d);
        arrayList2.add(eVar3);
        ArrayList arrayList3 = eVar2.f10416g0;
        int size = arrayList3.size();
        HashSet hashSet = null;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList3.get(i3);
            i3++;
            u.d dVar = (u.d) obj;
            if (dVar instanceof h) {
                f fVar = new f(dVar);
                dVar.f10392d.f();
                dVar.f10394e.f();
                fVar.f = ((h) dVar).f10464k0;
                arrayList2.add(fVar);
            } else {
                if (dVar.r()) {
                    if (dVar.f10388b == null) {
                        dVar.f10388b = new c(dVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f10388b);
                } else {
                    arrayList2.add(dVar.f10392d);
                }
                if (dVar.s()) {
                    if (dVar.f10390c == null) {
                        dVar.f10390c = new c(dVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f10390c);
                } else {
                    arrayList2.add(dVar.f10394e);
                }
                if (dVar instanceof i) {
                    arrayList2.add(new androidx.constraintlayout.solver.widgets.analyzer.c(dVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        int size2 = arrayList2.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList2.get(i6);
            i6++;
            ((androidx.constraintlayout.solver.widgets.analyzer.f) obj2).f();
        }
        int size3 = arrayList2.size();
        int i7 = 0;
        while (i7 < size3) {
            Object obj3 = arrayList2.get(i7);
            i7++;
            androidx.constraintlayout.solver.widgets.analyzer.f fVar2 = (androidx.constraintlayout.solver.widgets.analyzer.f) obj3;
            if (fVar2.f1187b != eVar2) {
                fVar2.d();
            }
        }
        arrayList.clear();
        e(eVar.f10392d, 0, arrayList);
        e(eVar.f10394e, 1, arrayList);
        this.f10617b = false;
    }

    public final int d(u.e eVar, int i3) {
        ArrayList arrayList;
        int i6;
        long j2;
        float f;
        long j5;
        ArrayList arrayList2 = this.f10622h;
        int size = arrayList2.size();
        long j6 = 0;
        int i7 = 0;
        long jMax = 0;
        while (i7 < size) {
            androidx.constraintlayout.solver.widgets.analyzer.f fVar = ((g) arrayList2.get(i7)).f10623a;
            if (!(fVar instanceof c) ? !(i3 != 0 ? (fVar instanceof androidx.constraintlayout.solver.widgets.analyzer.e) : (fVar instanceof androidx.constraintlayout.solver.widgets.analyzer.d)) : ((c) fVar).f != i3) {
                androidx.constraintlayout.solver.widgets.analyzer.a aVar = (i3 == 0 ? eVar.f10392d : eVar.f10394e).f1192h;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = (i3 == 0 ? eVar.f10392d : eVar.f10394e).f1193i;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = fVar.f1192h;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = fVar.f1193i;
                boolean zContains = aVar3.f1182l.contains(aVar);
                boolean zContains2 = aVar4.f1182l.contains(aVar2);
                long j7 = fVar.j();
                if (zContains && zContains2) {
                    long jB = g.b(aVar3, j6);
                    long jA = g.a(aVar4, j6);
                    long j8 = jB - j7;
                    int i8 = aVar4.f;
                    arrayList = arrayList2;
                    i6 = size;
                    if (j8 >= (-i8)) {
                        j8 += (long) i8;
                    }
                    long j9 = aVar3.f;
                    long j10 = ((-jA) - j7) - j9;
                    if (j10 >= j9) {
                        j10 -= j9;
                    }
                    u.d dVar = fVar.f1187b;
                    if (i3 == 0) {
                        f = dVar.U;
                    } else if (i3 == 1) {
                        f = dVar.V;
                    } else {
                        dVar.getClass();
                        f = -1.0f;
                    }
                    if (f > 0.0f) {
                        j5 = (long) ((j8 / (1.0f - f)) + (j10 / f));
                    } else {
                        j5 = 0;
                    }
                    float f3 = j5;
                    j2 = (((long) aVar3.f) + ((((long) ((f3 * f) + 0.5f)) + j7) + ((long) n.a(1.0f, f, f3, 0.5f)))) - ((long) aVar4.f);
                } else {
                    arrayList = arrayList2;
                    i6 = size;
                    if (zContains) {
                        j2 = Math.max(g.b(aVar3, aVar3.f), ((long) aVar3.f) + j7);
                    } else if (zContains2) {
                        j2 = Math.max(-g.a(aVar4, aVar4.f), ((long) (-aVar4.f)) + j7);
                    } else {
                        j2 = (fVar.j() + ((long) aVar3.f)) - ((long) aVar4.f);
                    }
                }
            } else {
                arrayList = arrayList2;
                i6 = size;
                j2 = j6;
            }
            jMax = Math.max(jMax, j2);
            i7++;
            arrayList2 = arrayList;
            size = i6;
            j6 = 0;
        }
        return (int) jMax;
    }

    public final void e(androidx.constraintlayout.solver.widgets.analyzer.f fVar, int i3, ArrayList arrayList) {
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = fVar.f1192h;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = fVar.f1193i;
        ArrayList arrayList2 = aVar.f1181k;
        int size = arrayList2.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList2.get(i7);
            i7++;
            d dVar = (d) obj;
            if (dVar instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                a((androidx.constraintlayout.solver.widgets.analyzer.a) dVar, i3, arrayList, null);
            } else if (dVar instanceof androidx.constraintlayout.solver.widgets.analyzer.f) {
                a(((androidx.constraintlayout.solver.widgets.analyzer.f) dVar).f1192h, i3, arrayList, null);
            }
        }
        ArrayList arrayList3 = aVar2.f1181k;
        int size2 = arrayList3.size();
        int i8 = 0;
        while (i8 < size2) {
            Object obj2 = arrayList3.get(i8);
            i8++;
            d dVar2 = (d) obj2;
            if (dVar2 instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                a((androidx.constraintlayout.solver.widgets.analyzer.a) dVar2, i3, arrayList, null);
            } else if (dVar2 instanceof androidx.constraintlayout.solver.widgets.analyzer.f) {
                a(((androidx.constraintlayout.solver.widgets.analyzer.f) dVar2).f1193i, i3, arrayList, null);
            }
        }
        if (i3 == 1) {
            ArrayList arrayList4 = ((androidx.constraintlayout.solver.widgets.analyzer.e) fVar).f1184k.f1181k;
            int size3 = arrayList4.size();
            while (i6 < size3) {
                Object obj3 = arrayList4.get(i6);
                i6++;
                d dVar3 = (d) obj3;
                if (dVar3 instanceof androidx.constraintlayout.solver.widgets.analyzer.a) {
                    a((androidx.constraintlayout.solver.widgets.analyzer.a) dVar3, i3, arrayList, null);
                }
            }
        }
    }

    public final void f(u.d dVar, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i3, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i6) {
        b bVar = this.f10621g;
        bVar.f10605a = constraintWidget$DimensionBehaviour;
        bVar.f10606b = constraintWidget$DimensionBehaviour2;
        bVar.f10607c = i3;
        bVar.f10608d = i6;
        this.f.a(dVar, bVar);
        dVar.z(bVar.f10609e);
        dVar.w(bVar.f);
        dVar.f10412w = bVar.f10611h;
        int i7 = bVar.f10610g;
        dVar.R = i7;
        dVar.f10412w = i7 > 0;
    }

    public final void g() {
        a aVar;
        ArrayList arrayList = this.f10616a.f10416g0;
        int size = arrayList.size();
        char c2 = 0;
        int i3 = 0;
        while (i3 < size) {
            i3++;
            u.d dVar = (u.d) arrayList.get(i3);
            boolean z4 = dVar.f10386a;
            androidx.constraintlayout.solver.widgets.analyzer.d dVar2 = dVar.f10392d;
            androidx.constraintlayout.solver.widgets.analyzer.e eVar = dVar.f10394e;
            if (!z4) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = dVar.J;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[c2];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
                int i6 = dVar.f10400j;
                int i7 = dVar.f10401k;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.f1158c;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.f1157b;
                char c7 = (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour4 || (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3 && i6 == 1)) ? (char) 1 : c2;
                char c8 = (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour4 || (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 && i7 == 1)) ? (char) 1 : c2;
                androidx.constraintlayout.solver.widgets.analyzer.b bVar = dVar2.f1190e;
                androidx.constraintlayout.solver.widgets.analyzer.b bVar2 = dVar2.f1190e;
                boolean z6 = bVar.f1180j;
                androidx.constraintlayout.solver.widgets.analyzer.b bVar3 = eVar.f1190e;
                ArrayList arrayList2 = arrayList;
                androidx.constraintlayout.solver.widgets.analyzer.b bVar4 = eVar.f1190e;
                boolean z7 = bVar3.f1180j;
                char c9 = c7;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.f1156a;
                if (z6 && z7) {
                    f(dVar, constraintWidget$DimensionBehaviour5, bVar.f1177g, constraintWidget$DimensionBehaviour5, bVar3.f1177g);
                    dVar.f10386a = true;
                } else if (z6 && c8 != 0) {
                    f(dVar, constraintWidget$DimensionBehaviour5, bVar.f1177g, constraintWidget$DimensionBehaviour4, bVar3.f1177g);
                    if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                        bVar4.m = dVar.j();
                    } else {
                        bVar4.d(dVar.j());
                        dVar.f10386a = true;
                    }
                } else if (z7 && c9 != 0) {
                    f(dVar, constraintWidget$DimensionBehaviour4, bVar.f1177g, constraintWidget$DimensionBehaviour5, bVar3.f1177g);
                    if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3) {
                        bVar2.m = dVar.m();
                    } else {
                        bVar2.d(dVar.m());
                        dVar.f10386a = true;
                    }
                }
                if (dVar.f10386a && (aVar = eVar.f1185l) != null) {
                    aVar.d(dVar.R);
                }
                c2 = 0;
                arrayList = arrayList2;
            }
        }
    }
}
