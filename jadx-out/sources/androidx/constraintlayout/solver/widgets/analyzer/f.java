package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import v.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements v.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u.d f1187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f1188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ConstraintWidget$DimensionBehaviour f1189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f1190e = new b(this);
    public int f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1191g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f1192h = new a(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f1193i = new a(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public WidgetRun$RunType f1194j = WidgetRun$RunType.f1169a;

    public f(u.d dVar) {
        this.f1187b = dVar;
    }

    public static void b(a aVar, a aVar2, int i3) {
        aVar.f1182l.add(aVar2);
        aVar.f = i3;
        aVar2.f1181k.add(aVar);
    }

    public static a h(u.c cVar) {
        u.c cVar2 = cVar.f10383d;
        if (cVar2 == null) {
            return null;
        }
        u.d dVar = cVar2.f10381b;
        d dVar2 = dVar.f10392d;
        e eVar = dVar.f10394e;
        int iOrdinal = cVar2.f10382c.ordinal();
        if (iOrdinal == 1) {
            return dVar2.f1192h;
        }
        if (iOrdinal == 2) {
            return eVar.f1192h;
        }
        if (iOrdinal == 3) {
            return dVar2.f1193i;
        }
        if (iOrdinal == 4) {
            return eVar.f1193i;
        }
        if (iOrdinal != 5) {
            return null;
        }
        return eVar.f1184k;
    }

    public static a i(u.c cVar, int i3) {
        u.c cVar2 = cVar.f10383d;
        if (cVar2 == null) {
            return null;
        }
        u.d dVar = cVar2.f10381b;
        f fVar = i3 == 0 ? dVar.f10392d : dVar.f10394e;
        int iOrdinal = cVar2.f10382c.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2) {
            return fVar.f1192h;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            return fVar.f1193i;
        }
        return null;
    }

    public final void c(a aVar, a aVar2, int i3, b bVar) {
        aVar.f1182l.add(aVar2);
        aVar.f1182l.add(this.f1190e);
        aVar.f1178h = i3;
        aVar.f1179i = bVar;
        aVar2.f1181k.add(aVar);
        bVar.f1181k.add(aVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i3, int i6) {
        if (i6 == 0) {
            u.d dVar = this.f1187b;
            int i7 = dVar.f10403n;
            int iMax = Math.max(dVar.m, i3);
            if (i7 > 0) {
                iMax = Math.min(i7, i3);
            }
            if (iMax != i3) {
                return iMax;
            }
        } else {
            u.d dVar2 = this.f1187b;
            int i8 = dVar2.f10406q;
            int iMax2 = Math.max(dVar2.f10405p, i3);
            if (i8 > 0) {
                iMax2 = Math.min(i8, i3);
            }
            if (iMax2 != i3) {
                return iMax2;
            }
        }
        return i3;
    }

    public long j() {
        b bVar = this.f1190e;
        if (bVar.f1180j) {
            return bVar.f1177g;
        }
        return 0L;
    }

    public abstract boolean k();

    public final void l(u.c cVar, u.c cVar2, int i3) {
        a aVarH = h(cVar);
        a aVarH2 = h(cVar2);
        if (aVarH.f1180j && aVarH2.f1180j) {
            int iC = cVar.c() + aVarH.f1177g;
            int iC2 = aVarH2.f1177g - cVar2.c();
            int i6 = iC2 - iC;
            b bVar = this.f1190e;
            if (!bVar.f1180j) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.f1189d;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1158c;
                if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2) {
                    int i7 = this.f1186a;
                    if (i7 == 0) {
                        bVar.d(g(i6, i3));
                    } else if (i7 == 1) {
                        bVar.d(Math.min(g(bVar.m, i3), i6));
                    } else if (i7 == 2) {
                        u.d dVar = this.f1187b;
                        u.d dVar2 = dVar.K;
                        if (dVar2 != null) {
                            b bVar2 = (i3 == 0 ? dVar2.f10392d : dVar2.f10394e).f1190e;
                            if (bVar2.f1180j) {
                                bVar.d(g((int) ((bVar2.f1177g * (i3 == 0 ? dVar.f10404o : dVar.f10407r)) + 0.5f), i3));
                            }
                        }
                    } else if (i7 == 3) {
                        u.d dVar3 = this.f1187b;
                        f fVar = dVar3.f10392d;
                        e eVar = dVar3.f10394e;
                        if (fVar.f1189d != constraintWidget$DimensionBehaviour2 || fVar.f1186a != 3 || eVar.f1189d != constraintWidget$DimensionBehaviour2 || eVar.f1186a != 3) {
                            if (i3 == 0) {
                                fVar = eVar;
                            }
                            b bVar3 = fVar.f1190e;
                            if (bVar3.f1180j) {
                                float f = dVar3.N;
                                bVar.d(i3 == 1 ? (int) ((bVar3.f1177g / f) + 0.5f) : (int) ((f * bVar3.f1177g) + 0.5f));
                            }
                        }
                    }
                }
            }
            if (bVar.f1180j) {
                int i8 = bVar.f1177g;
                a aVar = this.f1193i;
                a aVar2 = this.f1192h;
                if (i8 == i6) {
                    aVar2.d(iC);
                    aVar.d(iC2);
                    return;
                }
                u.d dVar4 = this.f1187b;
                float f3 = i3 == 0 ? dVar4.U : dVar4.V;
                if (aVarH == aVarH2) {
                    iC = aVarH.f1177g;
                    iC2 = aVarH2.f1177g;
                    f3 = 0.5f;
                }
                aVar2.d((int) ((((iC2 - iC) - i8) * f3) + iC + 0.5f));
                aVar.d(aVar2.f1177g + bVar.f1177g);
            }
        }
    }
}
