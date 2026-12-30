package u;

import a3.n;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.emoji2.text.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public final c A;
    public final c B;
    public final c C;
    public final c D;
    public final c E;
    public final c F;
    public final c[] G;
    public final ArrayList H;
    public final boolean[] I;
    public ConstraintWidget$DimensionBehaviour[] J;
    public d K;
    public int L;
    public int M;
    public float N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public float U;
    public float V;
    public View W;
    public int X;
    public String Y;
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f10387a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v.c f10388b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float[] f10389b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public v.c f10390c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final d[] f10391c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final d[] f10393d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public d f10395e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public d f10396f0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f10413x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final c f10414y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final c f10415z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10386a = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.analyzer.d f10392d = new androidx.constraintlayout.solver.widgets.analyzer.d(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.analyzer.e f10394e = new androidx.constraintlayout.solver.widgets.analyzer.e(this);
    public final boolean[] f = {true, true};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f10397g = {0, 0, 0, 0};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10398h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10399i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10400j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10401k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f10402l = new int[2];
    public int m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10403n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f10404o = 1.0f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10405p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10406q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f10407r = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10408s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f10409t = 1.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f10410u = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f10411v = 0.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f10412w = false;

    public d() {
        c cVar = new c(this, ConstraintAnchor$Type.f1148a);
        this.f10414y = cVar;
        c cVar2 = new c(this, ConstraintAnchor$Type.f1149b);
        this.f10415z = cVar2;
        c cVar3 = new c(this, ConstraintAnchor$Type.f1150c);
        this.A = cVar3;
        c cVar4 = new c(this, ConstraintAnchor$Type.f1151d);
        this.B = cVar4;
        c cVar5 = new c(this, ConstraintAnchor$Type.f1152e);
        this.C = cVar5;
        c cVar6 = new c(this, ConstraintAnchor$Type.f1153g);
        this.D = cVar6;
        c cVar7 = new c(this, ConstraintAnchor$Type.f1154h);
        this.E = cVar7;
        c cVar8 = new c(this, ConstraintAnchor$Type.f);
        this.F = cVar8;
        this.G = new c[]{cVar, cVar3, cVar2, cVar4, cVar5, cVar8};
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = new boolean[2];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1156a;
        this.J = new ConstraintWidget$DimensionBehaviour[]{constraintWidget$DimensionBehaviour, constraintWidget$DimensionBehaviour};
        this.K = null;
        this.L = 0;
        this.M = 0;
        this.N = 0.0f;
        this.O = -1;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.U = 0.5f;
        this.V = 0.5f;
        this.X = 0;
        this.Y = null;
        this.Z = 0;
        this.f10387a0 = 0;
        this.f10389b0 = new float[]{-1.0f, -1.0f};
        this.f10391c0 = new d[]{null, null};
        this.f10393d0 = new d[]{null, null};
        this.f10395e0 = null;
        this.f10396f0 = null;
        arrayList.add(cVar);
        arrayList.add(cVar2);
        arrayList.add(cVar3);
        arrayList.add(cVar4);
        arrayList.add(cVar6);
        arrayList.add(cVar7);
        arrayList.add(cVar8);
        arrayList.add(cVar5);
    }

    public void A(boolean z4, boolean z6) {
        int i3;
        int i6;
        androidx.constraintlayout.solver.widgets.analyzer.d dVar = this.f10392d;
        boolean z7 = z4 & dVar.f1191g;
        androidx.constraintlayout.solver.widgets.analyzer.e eVar = this.f10394e;
        boolean z8 = z6 & eVar.f1191g;
        int i7 = dVar.f1192h.f1177g;
        int i8 = eVar.f1192h.f1177g;
        int i9 = dVar.f1193i.f1177g;
        int i10 = eVar.f1193i.f1177g;
        int i11 = i10 - i8;
        if (i9 - i7 < 0 || i11 < 0 || i7 == Integer.MIN_VALUE || i7 == Integer.MAX_VALUE || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE || i9 == Integer.MIN_VALUE || i9 == Integer.MAX_VALUE || i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE) {
            i9 = 0;
            i10 = 0;
            i7 = 0;
            i8 = 0;
        }
        int i12 = i9 - i7;
        int i13 = i10 - i8;
        if (z7) {
            this.P = i7;
        }
        if (z8) {
            this.Q = i8;
        }
        if (this.X == 8) {
            this.L = 0;
            this.M = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1156a;
        if (z7) {
            if (this.J[0] == constraintWidget$DimensionBehaviour && i12 < (i6 = this.L)) {
                i12 = i6;
            }
            this.L = i12;
            int i14 = this.S;
            if (i12 < i14) {
                this.L = i14;
            }
        }
        if (z8) {
            if (this.J[1] == constraintWidget$DimensionBehaviour && i13 < (i3 = this.M)) {
                i13 = i3;
            }
            this.M = i13;
            int i15 = this.T;
            if (i13 < i15) {
                this.M = i15;
            }
        }
    }

    public void B(t.e eVar) {
        int i3;
        int i6;
        eVar.getClass();
        int iM = t.e.m(this.f10414y);
        int iM2 = t.e.m(this.f10415z);
        int iM3 = t.e.m(this.A);
        int iM4 = t.e.m(this.B);
        androidx.constraintlayout.solver.widgets.analyzer.d dVar = this.f10392d;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = dVar.f1192h;
        if (aVar.f1180j) {
            androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = dVar.f1193i;
            if (aVar2.f1180j) {
                iM = aVar.f1177g;
                iM3 = aVar2.f1177g;
            }
        }
        androidx.constraintlayout.solver.widgets.analyzer.e eVar2 = this.f10394e;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = eVar2.f1192h;
        if (aVar3.f1180j) {
            androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = eVar2.f1193i;
            if (aVar4.f1180j) {
                iM2 = aVar3.f1177g;
                iM4 = aVar4.f1177g;
            }
        }
        int i7 = iM4 - iM2;
        if (iM3 - iM < 0 || i7 < 0 || iM == Integer.MIN_VALUE || iM == Integer.MAX_VALUE || iM2 == Integer.MIN_VALUE || iM2 == Integer.MAX_VALUE || iM3 == Integer.MIN_VALUE || iM3 == Integer.MAX_VALUE || iM4 == Integer.MIN_VALUE || iM4 == Integer.MAX_VALUE) {
            iM = 0;
            iM2 = 0;
            iM3 = 0;
            iM4 = 0;
        }
        int i8 = iM3 - iM;
        int i9 = iM4 - iM2;
        this.P = iM;
        this.Q = iM2;
        if (this.X == 8) {
            this.L = 0;
            this.M = 0;
            return;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.J;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviourArr[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1156a;
        if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && i8 < (i6 = this.L)) {
            i8 = i6;
        }
        if (constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2 && i9 < (i3 = this.M)) {
            i9 = i3;
        }
        this.L = i8;
        this.M = i9;
        int i10 = this.T;
        if (i9 < i10) {
            this.M = i10;
        }
        int i11 = this.S;
        if (i8 < i11) {
            this.L = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:194:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:198:0x02fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x0306  */
    /* JADX WARN: Code duplicated, block: B:206:0x030f  */
    /* JADX WARN: Code duplicated, block: B:208:0x0315  */
    /* JADX WARN: Code duplicated, block: B:209:0x0317  */
    /* JADX WARN: Code duplicated, block: B:212:0x0334  */
    /* JADX WARN: Code duplicated, block: B:214:0x033c  */
    /* JADX WARN: Code duplicated, block: B:226:0x0382  */
    /* JADX WARN: Code duplicated, block: B:228:0x0386  */
    /* JADX WARN: Code duplicated, block: B:229:0x038d  */
    /* JADX WARN: Code duplicated, block: B:232:0x0393  */
    /* JADX WARN: Code duplicated, block: B:234:0x039d  */
    /* JADX WARN: Code duplicated, block: B:236:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:239:0x041d  */
    /* JADX WARN: Code duplicated, block: B:251:0x045a  */
    /* JADX WARN: Code duplicated, block: B:254:0x046a  */
    /* JADX WARN: Code duplicated, block: B:256:0x046d  */
    /* JADX WARN: Code duplicated, block: B:258:0x0475  */
    /* JADX WARN: Code duplicated, block: B:261:0x047b  */
    /* JADX WARN: Code duplicated, block: B:263:0x047e  */
    /* JADX WARN: Code duplicated, block: B:264:0x0480  */
    /* JADX WARN: Code duplicated, block: B:266:0x0484  */
    /* JADX WARN: Code duplicated, block: B:271:0x048e  */
    /* JADX WARN: Code duplicated, block: B:274:0x0494  */
    /* JADX WARN: Code duplicated, block: B:275:0x049b  */
    /* JADX WARN: Code duplicated, block: B:278:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:281:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:283:0x04af  */
    /* JADX WARN: Code duplicated, block: B:285:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:287:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:289:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:291:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:293:0x051e  */
    /* JADX WARN: Code duplicated, block: B:295:0x0524  */
    /* JADX WARN: Code duplicated, block: B:297:0x052b  */
    /* JADX WARN: Code duplicated, block: B:298:0x0554  */
    /* JADX WARN: Code duplicated, block: B:301:0x0582  */
    /* JADX WARN: Code duplicated, block: B:307:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(t.e eVar) {
        c cVar;
        boolean z4;
        boolean z6;
        boolean z7;
        boolean z8;
        t.i iVar;
        boolean z9;
        Object obj;
        int i3;
        int i6;
        boolean z10;
        boolean z11;
        boolean z12;
        int i7;
        c cVar2;
        boolean z13;
        boolean z14;
        boolean z15;
        Object obj2;
        t.i iVar2;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        boolean z16;
        boolean z17;
        androidx.constraintlayout.solver.widgets.analyzer.e eVar2;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar;
        t.i iVar3;
        t.i iVar4;
        t.i iVar5;
        int i8;
        int i9;
        int i10;
        int i11;
        t.i iVar6;
        int i12;
        int i13;
        boolean z18;
        d dVar;
        t.i iVarJ;
        int i14;
        Object obj3;
        boolean z19;
        int i15;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar2;
        d dVar2;
        t.i iVarJ2;
        d dVar3;
        t.i iVarJ3;
        int i16;
        int i17;
        boolean zR;
        int i18;
        boolean zS;
        boolean z20;
        t.e eVar3 = eVar;
        c cVar3 = this.f10414y;
        t.i iVarJ4 = eVar3.j(cVar3);
        c cVar4 = this.A;
        t.i iVarJ5 = eVar3.j(cVar4);
        c cVar5 = this.f10415z;
        t.i iVarJ6 = eVar3.j(cVar5);
        c cVar6 = this.B;
        t.i iVarJ7 = eVar3.j(cVar6);
        c cVar7 = this.C;
        t.i iVarJ8 = eVar3.j(cVar7);
        androidx.constraintlayout.solver.widgets.analyzer.d dVar4 = this.f10392d;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar3 = dVar4.f1192h;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar4 = dVar4.f1193i;
        boolean z21 = aVar3.f1180j;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1157b;
        boolean[] zArr = this.f;
        androidx.constraintlayout.solver.widgets.analyzer.e eVar4 = this.f10394e;
        if (z21 && aVar4.f1180j) {
            androidx.constraintlayout.solver.widgets.analyzer.a aVar5 = eVar4.f1192h;
            cVar = cVar6;
            androidx.constraintlayout.solver.widgets.analyzer.a aVar6 = eVar4.f1193i;
            if (aVar5.f1180j && aVar6.f1180j) {
                eVar3.d(iVarJ4, aVar3.f1177g);
                eVar3.d(iVarJ5, aVar4.f1177g);
                eVar3.d(iVarJ6, eVar4.f1192h.f1177g);
                eVar3.d(iVarJ7, aVar6.f1177g);
                eVar3.d(iVarJ8, eVar4.f1184k.f1177g);
                d dVar5 = this.K;
                if (dVar5 != null) {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = dVar5.J;
                    boolean z22 = constraintWidget$DimensionBehaviourArr[0] == constraintWidget$DimensionBehaviour2;
                    boolean z23 = constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour2;
                    if (z22 && zArr[0] && !r()) {
                        eVar3.f(eVar3.j(this.K.A), iVarJ5, 0, 8);
                    }
                    if (z23 && zArr[1] && !s()) {
                        eVar3.f(eVar3.j(this.K.B), iVarJ7, 0, 8);
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            cVar = cVar6;
        }
        d dVar6 = this.K;
        if (dVar6 != null) {
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = dVar6.J;
            z6 = constraintWidget$DimensionBehaviourArr2[0] == constraintWidget$DimensionBehaviour2;
            boolean z24 = constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour2;
            if (q(0)) {
                ((e) this.K).C(this, 0);
                zR = true;
                i18 = 1;
            } else {
                zR = r();
                i18 = 1;
            }
            if (q(i18)) {
                ((e) this.K).C(this, i18);
                zS = true;
            } else {
                zS = s();
            }
            if (zR == 0 && z6) {
                z20 = zS;
                if (this.X != 8 && cVar3.f10383d == null && cVar4.f10383d == null) {
                    eVar3.f(eVar3.j(this.K.A), iVarJ5, 0, 1);
                }
            } else {
                z20 = zS;
            }
            if (!z20 && z24 && this.X != 8 && cVar5.f10383d == null) {
                c cVar8 = cVar;
                if (cVar8.f10383d == null && cVar7 == null) {
                    cVar = cVar8;
                    eVar3.f(eVar3.j(this.K.B), iVarJ7, 0, 1);
                } else {
                    cVar = cVar8;
                }
            }
            z4 = z24;
            z7 = zR;
            z8 = z20;
        } else {
            cVar3 = cVar3;
            iVarJ6 = iVarJ6;
            z4 = false;
            z6 = false;
            z7 = false;
            z8 = false;
        }
        int i19 = this.L;
        int i20 = this.S;
        int i21 = i19 < i20 ? i20 : i19;
        int i22 = this.M;
        boolean z25 = z4;
        int i23 = this.T;
        int i24 = i22 < i23 ? i23 : i22;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr3 = this.J;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr3[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.f1158c;
        boolean z26 = constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = constraintWidget$DimensionBehaviourArr3[1];
        boolean z27 = constraintWidget$DimensionBehaviour5 != constraintWidget$DimensionBehaviour4;
        int i25 = this.O;
        this.f10408s = i25;
        float f = this.N;
        this.f10409t = f;
        int i26 = this.f10400j;
        int i27 = this.f10401k;
        if (f > 0.0f) {
            iVar = iVarJ8;
            if (this.X != 8) {
                int i28 = (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && i26 == 0) ? 3 : i26;
                int i29 = (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour4 && i27 == 0) ? 3 : i27;
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour4 && i28 == 3) {
                    z9 = z6;
                    i17 = i29;
                    if (i17 == 3) {
                        if (i25 == -1) {
                            if (z26 && !z27) {
                                this.f10408s = 0;
                            } else if (!z26 && z27) {
                                this.f10408s = 1;
                                if (i25 == -1) {
                                    this.f10409t = 1.0f / f;
                                }
                            }
                        }
                        if (this.f10408s == 0 && (!cVar5.f() || !cVar.f())) {
                            this.f10408s = 1;
                        } else if (this.f10408s == 1 && (!cVar3.f() || !cVar4.f())) {
                            this.f10408s = 0;
                        }
                        if (this.f10408s == -1 && (!cVar5.f() || !cVar.f() || !cVar3.f() || !cVar4.f())) {
                            if (cVar5.f() && cVar.f()) {
                                this.f10408s = 0;
                            } else if (cVar3.f() && cVar4.f()) {
                                this.f10409t = 1.0f / this.f10409t;
                                this.f10408s = 1;
                            }
                        }
                        if (this.f10408s == -1) {
                            int i30 = this.m;
                            if (i30 > 0 && this.f10405p == 0) {
                                this.f10408s = 0;
                            } else if (i30 == 0 && this.f10405p > 0) {
                                this.f10409t = 1.0f / this.f10409t;
                                this.f10408s = 1;
                            }
                        }
                    }
                    i3 = i28;
                    obj = cVar;
                    z10 = true;
                    i6 = i17;
                    int[] iArr = this.f10402l;
                    iArr[0] = i3;
                    iArr[1] = i6;
                    z11 = !z10 && ((i16 = this.f10408s) == 0 || i16 == -1);
                    if (this.J[0] == constraintWidget$DimensionBehaviour2 || !(this instanceof e)) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        i7 = 0;
                    } else {
                        i7 = i21;
                    }
                    cVar2 = this.F;
                    z13 = !cVar2.f();
                    boolean[] zArr2 = this.I;
                    z14 = zArr2[0];
                    z15 = zArr2[1];
                    obj2 = obj;
                    if (this.f10398h != 2) {
                        aVar2 = dVar4.f1192h;
                        if (aVar2.f1180j || !aVar4.f1180j) {
                            dVar2 = this.K;
                            if (dVar2 != null) {
                                iVarJ2 = eVar3.j(dVar2.A);
                            } else {
                                iVarJ2 = null;
                            }
                            dVar3 = this.K;
                            if (dVar3 != null) {
                                iVarJ3 = eVar3.j(dVar3.f10414y);
                            } else {
                                iVarJ3 = null;
                            }
                            boolean z28 = z11;
                            z16 = z25;
                            iVar2 = iVarJ5;
                            z17 = z9;
                            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                            eVar3 = eVar;
                            c(eVar3, true, z17, z16, zArr[0], iVarJ3, iVarJ2, this.J[0], z12, this.f10414y, this.A, this.P, i7, this.S, this.f10410u[0], this.U, z28, z7, z8, z14, i3, i6, this.m, this.f10403n, this.f10404o, z13);
                            eVar2 = eVar4;
                        } else {
                            eVar3.d(iVarJ4, aVar2.f1177g);
                            eVar3.d(iVarJ5, aVar4.f1177g);
                            if (this.K != null && z9 && zArr[0] && !r()) {
                                eVar3.f(eVar3.j(this.K.A), iVarJ5, 0, 8);
                            }
                            iVar2 = iVarJ5;
                            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                            eVar2 = eVar4;
                            z16 = z25;
                            z17 = z9;
                        }
                    } else {
                        iVar2 = iVarJ5;
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                        z16 = z25;
                        z17 = z9;
                        eVar2 = eVar4;
                    }
                    aVar = eVar2.f1192h;
                    androidx.constraintlayout.solver.widgets.analyzer.a aVar7 = eVar2.f1193i;
                    if (aVar.f1180j || !aVar7.f1180j) {
                        iVar3 = iVarJ6;
                        iVar4 = r34;
                        iVar5 = iVar;
                        i8 = 1;
                        i9 = 0;
                        i10 = 8;
                        i11 = 1;
                    } else {
                        iVar3 = iVarJ6;
                        eVar3.d(iVar3, aVar.f1177g);
                        int i31 = aVar7.f1177g;
                        iVar4 = iVarJ7;
                        eVar3.d(iVar4, i31);
                        iVar5 = iVar;
                        eVar3.d(iVar5, eVar2.f1184k.f1177g);
                        d dVar7 = this.K;
                        if (dVar7 == null || z8 || !z16) {
                            i8 = 1;
                        } else {
                            i8 = 1;
                            if (zArr[1]) {
                                i9 = 0;
                                i10 = 8;
                                eVar3.f(eVar3.j(dVar7.B), iVar4, 0, 8);
                            }
                            i11 = i9;
                        }
                        i9 = 0;
                        i10 = 8;
                        i11 = i9;
                    }
                    if (this.f10399i == 2) {
                        i11 = i9;
                    }
                    if (i11 != 0) {
                        if (this.J[i8] == constraintWidget$DimensionBehaviour || !(this instanceof e)) {
                            i12 = i9;
                        } else {
                            i12 = i8;
                        }
                        if (i12 != 0) {
                            i13 = i9;
                        } else {
                            i13 = i24;
                        }
                        if (z10 || !((i15 = this.f10408s) == i8 || i15 == -1)) {
                            z18 = i9;
                        } else {
                            z18 = i8;
                        }
                        dVar = this.K;
                        if (dVar != null) {
                            iVarJ = eVar3.j(dVar.B);
                        } else {
                            iVarJ = null;
                        }
                        d dVar8 = this.K;
                        t.i iVarJ9 = dVar8 != null ? eVar3.j(dVar8.f10415z) : null;
                        i14 = this.R;
                        if (i14 <= 0) {
                            z19 = z13;
                            if (this.X == i10) {
                                eVar3.e(iVar5, iVar3, i14, i10);
                                obj3 = cVar7.f10383d;
                                if (obj3 != null) {
                                    eVar3.e(iVar5, eVar3.j(obj3), i9, i10);
                                    if (z16) {
                                        eVar3.f(iVarJ, eVar3.j(obj2), i9, 5);
                                    }
                                    z19 = i9;
                                } else {
                                    z19 = z13;
                                    if (this.X == i10) {
                                        eVar3.e(iVar5, iVar3, i9, i10);
                                        z19 = z13;
                                    }
                                }
                            }
                        } else {
                            eVar3.e(iVar5, iVar3, i14, i10);
                            obj3 = cVar7.f10383d;
                            if (obj3 != null) {
                                eVar3.e(iVar5, eVar3.j(obj3), i9, i10);
                                if (z16) {
                                    eVar3.f(iVarJ, eVar3.j(obj2), i9, 5);
                                }
                                z19 = i9;
                            } else {
                                z19 = z13;
                                if (this.X == i10) {
                                    eVar3.e(iVar5, iVar3, i9, i10);
                                    z19 = z13;
                                }
                            }
                        }
                        iVar6 = iVar3;
                        eVar3 = eVar;
                        c(eVar3, false, z16, z17, r24[i8], iVarJ9, iVarJ, this.J[i8], i12, this.f10415z, this.B, this.Q, i13, this.T, this.f10410u[i8], this.V, z18, z8, z7, z15, i6, i3, this.f10405p, this.f10406q, this.f10407r, z19);
                    } else {
                        iVar6 = iVar3;
                    }
                    if (z10) {
                        if (this.f10408s == 1) {
                            float f3 = this.f10409t;
                            t.c cVarK = eVar3.k();
                            cVarK.f10158d.d(iVar4, -1.0f);
                            cVarK.f10158d.d(iVar6, 1.0f);
                            cVarK.f10158d.d(iVar2, f3);
                            cVarK.f10158d.d(iVarJ4, -f3);
                            eVar3.c(cVarK);
                        } else {
                            float f7 = this.f10409t;
                            t.c cVarK2 = eVar3.k();
                            cVarK2.f10158d.d(iVar2, -1.0f);
                            cVarK2.f10158d.d(iVarJ4, 1.0f);
                            cVarK2.f10158d.d(iVar4, f7);
                            cVarK2.f10158d.d(iVar6, -f7);
                            eVar3.c(cVarK2);
                        }
                    }
                    if (cVar2.f()) {
                        d dVar9 = cVar2.f10383d.f10381b;
                        float radians = (float) Math.toRadians(this.f10411v + 90.0f);
                        int iC = cVar2.c();
                        ConstraintAnchor$Type constraintAnchor$Type = ConstraintAnchor$Type.f1148a;
                        t.i iVarJ10 = eVar3.j(h(constraintAnchor$Type));
                        ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.f1149b;
                        t.i iVarJ11 = eVar3.j(h(constraintAnchor$Type2));
                        ConstraintAnchor$Type constraintAnchor$Type3 = ConstraintAnchor$Type.f1150c;
                        t.i iVarJ12 = eVar3.j(h(constraintAnchor$Type3));
                        ConstraintAnchor$Type constraintAnchor$Type4 = ConstraintAnchor$Type.f1151d;
                        t.i iVarJ13 = eVar3.j(h(constraintAnchor$Type4));
                        t.i iVarJ14 = eVar3.j(dVar9.h(constraintAnchor$Type));
                        t.i iVarJ15 = eVar3.j(dVar9.h(constraintAnchor$Type2));
                        t.i iVarJ16 = eVar3.j(dVar9.h(constraintAnchor$Type3));
                        t.i iVarJ17 = eVar3.j(dVar9.h(constraintAnchor$Type4));
                        t.c cVarK3 = eVar3.k();
                        double d3 = radians;
                        double dSin = Math.sin(d3);
                        double d7 = iC;
                        cVarK3.f10158d.d(iVarJ15, 0.5f);
                        cVarK3.f10158d.d(iVarJ17, 0.5f);
                        cVarK3.f10158d.d(iVarJ11, -0.5f);
                        cVarK3.f10158d.d(iVarJ13, -0.5f);
                        cVarK3.f10156b = -((float) (dSin * d7));
                        eVar3.c(cVarK3);
                        t.c cVarK4 = eVar3.k();
                        float fCos = (float) (Math.cos(d3) * d7);
                        cVarK4.f10158d.d(iVarJ14, 0.5f);
                        cVarK4.f10158d.d(iVarJ16, 0.5f);
                        cVarK4.f10158d.d(iVarJ10, -0.5f);
                        cVarK4.f10158d.d(iVarJ12, -0.5f);
                        cVarK4.f10156b = -fCos;
                        eVar3.c(cVarK4);
                    }
                }
                z9 = z6;
                i17 = i29;
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && i28 == 3) {
                    this.f10408s = 0;
                    i21 = (int) (f * i22);
                    if (constraintWidget$DimensionBehaviour5 != constraintWidget$DimensionBehaviour4) {
                        obj = cVar;
                        i3 = 4;
                        z10 = false;
                    }
                    i6 = i17;
                    int[] iArr2 = this.f10402l;
                    iArr2[0] = i3;
                    iArr2[1] = i6;
                    if (z10) {
                    }
                    if (this.J[0] == constraintWidget$DimensionBehaviour2) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        i7 = 0;
                    } else {
                        i7 = i21;
                    }
                    cVar2 = this.F;
                    z13 = !cVar2.f();
                    boolean[] zArr3 = this.I;
                    z14 = zArr3[0];
                    z15 = zArr3[1];
                    obj2 = obj;
                    if (this.f10398h != 2) {
                        aVar2 = dVar4.f1192h;
                        if (aVar2.f1180j) {
                            dVar2 = this.K;
                            if (dVar2 != null) {
                                iVarJ2 = eVar3.j(dVar2.A);
                            } else {
                                iVarJ2 = null;
                            }
                            dVar3 = this.K;
                            if (dVar3 != null) {
                                iVarJ3 = eVar3.j(dVar3.f10414y);
                            } else {
                                iVarJ3 = null;
                            }
                            boolean z29 = z11;
                            z16 = z25;
                            iVar2 = iVarJ5;
                            z17 = z9;
                            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                            eVar3 = eVar;
                            c(eVar3, true, z17, z16, zArr[0], iVarJ3, iVarJ2, this.J[0], z12, this.f10414y, this.A, this.P, i7, this.S, this.f10410u[0], this.U, z29, z7, z8, z14, i3, i6, this.m, this.f10403n, this.f10404o, z13);
                            eVar2 = eVar4;
                        } else {
                            dVar2 = this.K;
                            if (dVar2 != null) {
                                iVarJ2 = eVar3.j(dVar2.A);
                            } else {
                                iVarJ2 = null;
                            }
                            dVar3 = this.K;
                            if (dVar3 != null) {
                                iVarJ3 = eVar3.j(dVar3.f10414y);
                            } else {
                                iVarJ3 = null;
                            }
                            boolean z210 = z11;
                            z16 = z25;
                            iVar2 = iVarJ5;
                            z17 = z9;
                            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                            eVar3 = eVar;
                            c(eVar3, true, z17, z16, zArr[0], iVarJ3, iVarJ2, this.J[0], z12, this.f10414y, this.A, this.P, i7, this.S, this.f10410u[0], this.U, z210, z7, z8, z14, i3, i6, this.m, this.f10403n, this.f10404o, z13);
                            eVar2 = eVar4;
                        }
                    } else {
                        iVar2 = iVarJ5;
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                        z16 = z25;
                        z17 = z9;
                        eVar2 = eVar4;
                    }
                    aVar = eVar2.f1192h;
                    androidx.constraintlayout.solver.widgets.analyzer.a aVar8 = eVar2.f1193i;
                    if (aVar.f1180j) {
                        iVar3 = iVarJ6;
                        iVar4 = r34;
                        iVar5 = iVar;
                        i8 = 1;
                        i9 = 0;
                        i10 = 8;
                        i11 = 1;
                    } else {
                        iVar3 = iVarJ6;
                        iVar4 = r34;
                        iVar5 = iVar;
                        i8 = 1;
                        i9 = 0;
                        i10 = 8;
                        i11 = 1;
                    }
                    if (this.f10399i == 2) {
                        i11 = i9;
                    }
                    if (i11 != 0) {
                        if (this.J[i8] == constraintWidget$DimensionBehaviour) {
                            i12 = i9;
                        } else {
                            i12 = i9;
                        }
                        if (i12 != 0) {
                            i13 = i9;
                        } else {
                            i13 = i24;
                        }
                        if (z10) {
                            z18 = i9;
                        } else {
                            z18 = i9;
                        }
                        dVar = this.K;
                        if (dVar != null) {
                            iVarJ = eVar3.j(dVar.B);
                        } else {
                            iVarJ = null;
                        }
                        d dVar10 = this.K;
                        if (dVar10 != null) {
                        }
                        i14 = this.R;
                        if (i14 <= 0) {
                            z19 = z13;
                            if (this.X == i10) {
                                eVar3.e(iVar5, iVar3, i14, i10);
                                obj3 = cVar7.f10383d;
                                if (obj3 != null) {
                                    eVar3.e(iVar5, eVar3.j(obj3), i9, i10);
                                    if (z16) {
                                        eVar3.f(iVarJ, eVar3.j(obj2), i9, 5);
                                    }
                                    z19 = i9;
                                } else {
                                    z19 = z13;
                                    if (this.X == i10) {
                                        eVar3.e(iVar5, iVar3, i9, i10);
                                        z19 = z13;
                                    }
                                }
                            }
                        } else {
                            eVar3.e(iVar5, iVar3, i14, i10);
                            obj3 = cVar7.f10383d;
                            if (obj3 != null) {
                                eVar3.e(iVar5, eVar3.j(obj3), i9, i10);
                                if (z16) {
                                    eVar3.f(iVarJ, eVar3.j(obj2), i9, 5);
                                }
                                z19 = i9;
                            } else {
                                z19 = z13;
                                if (this.X == i10) {
                                    eVar3.e(iVar5, iVar3, i9, i10);
                                    z19 = z13;
                                }
                            }
                        }
                        iVar6 = iVar3;
                        eVar3 = eVar;
                        c(eVar3, false, z16, z17, r24[i8], iVarJ9, iVarJ, this.J[i8], i12, this.f10415z, this.B, this.Q, i13, this.T, this.f10410u[i8], this.V, z18, z8, z7, z15, i6, i3, this.f10405p, this.f10406q, this.f10407r, z19);
                    } else {
                        iVar6 = iVar3;
                    }
                    if (z10) {
                        if (this.f10408s == 1) {
                            float f8 = this.f10409t;
                            t.c cVarK5 = eVar3.k();
                            cVarK5.f10158d.d(iVar4, -1.0f);
                            cVarK5.f10158d.d(iVar6, 1.0f);
                            cVarK5.f10158d.d(iVar2, f8);
                            cVarK5.f10158d.d(iVarJ4, -f8);
                            eVar3.c(cVarK5);
                        } else {
                            float f9 = this.f10409t;
                            t.c cVarK6 = eVar3.k();
                            cVarK6.f10158d.d(iVar2, -1.0f);
                            cVarK6.f10158d.d(iVarJ4, 1.0f);
                            cVarK6.f10158d.d(iVar4, f9);
                            cVarK6.f10158d.d(iVar6, -f9);
                            eVar3.c(cVarK6);
                        }
                    }
                    if (cVar2.f()) {
                        d dVar11 = cVar2.f10383d.f10381b;
                        float radians2 = (float) Math.toRadians(this.f10411v + 90.0f);
                        int iC2 = cVar2.c();
                        ConstraintAnchor$Type constraintAnchor$Type5 = ConstraintAnchor$Type.f1148a;
                        t.i iVarJ18 = eVar3.j(h(constraintAnchor$Type5));
                        ConstraintAnchor$Type constraintAnchor$Type6 = ConstraintAnchor$Type.f1149b;
                        t.i iVarJ19 = eVar3.j(h(constraintAnchor$Type6));
                        ConstraintAnchor$Type constraintAnchor$Type7 = ConstraintAnchor$Type.f1150c;
                        t.i iVarJ110 = eVar3.j(h(constraintAnchor$Type7));
                        ConstraintAnchor$Type constraintAnchor$Type8 = ConstraintAnchor$Type.f1151d;
                        t.i iVarJ111 = eVar3.j(h(constraintAnchor$Type8));
                        t.i iVarJ112 = eVar3.j(dVar11.h(constraintAnchor$Type5));
                        t.i iVarJ113 = eVar3.j(dVar11.h(constraintAnchor$Type6));
                        t.i iVarJ114 = eVar3.j(dVar11.h(constraintAnchor$Type7));
                        t.i iVarJ115 = eVar3.j(dVar11.h(constraintAnchor$Type8));
                        t.c cVarK7 = eVar3.k();
                        double d8 = radians2;
                        double dSin2 = Math.sin(d8);
                        double d9 = iC2;
                        cVarK7.f10158d.d(iVarJ113, 0.5f);
                        cVarK7.f10158d.d(iVarJ115, 0.5f);
                        cVarK7.f10158d.d(iVarJ19, -0.5f);
                        cVarK7.f10158d.d(iVarJ111, -0.5f);
                        cVarK7.f10156b = -((float) (dSin2 * d9));
                        eVar3.c(cVarK7);
                        t.c cVarK8 = eVar3.k();
                        float fCos2 = (float) (Math.cos(d8) * d9);
                        cVarK8.f10158d.d(iVarJ112, 0.5f);
                        cVarK8.f10158d.d(iVarJ114, 0.5f);
                        cVarK8.f10158d.d(iVarJ18, -0.5f);
                        cVarK8.f10158d.d(iVarJ110, -0.5f);
                        cVarK8.f10156b = -fCos2;
                        eVar3.c(cVarK8);
                    }
                }
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour4 && i17 == 3) {
                    this.f10408s = 1;
                    if (i25 == -1) {
                        this.f10409t = 1.0f / f;
                    }
                    i24 = (int) (this.f10409t * i19);
                    i3 = i28;
                    obj = cVar;
                    if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4) {
                        i6 = 4;
                    }
                }
                z10 = true;
                i6 = i17;
                int[] iArr3 = this.f10402l;
                iArr3[0] = i3;
                iArr3[1] = i6;
                if (z10) {
                }
                if (this.J[0] == constraintWidget$DimensionBehaviour2) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                if (z12) {
                    i7 = 0;
                } else {
                    i7 = i21;
                }
                cVar2 = this.F;
                z13 = !cVar2.f();
                boolean[] zArr4 = this.I;
                z14 = zArr4[0];
                z15 = zArr4[1];
                obj2 = obj;
                if (this.f10398h != 2) {
                    aVar2 = dVar4.f1192h;
                    if (aVar2.f1180j) {
                        dVar2 = this.K;
                        if (dVar2 != null) {
                            iVarJ2 = eVar3.j(dVar2.A);
                        } else {
                            iVarJ2 = null;
                        }
                        dVar3 = this.K;
                        if (dVar3 != null) {
                            iVarJ3 = eVar3.j(dVar3.f10414y);
                        } else {
                            iVarJ3 = null;
                        }
                        boolean z211 = z11;
                        z16 = z25;
                        iVar2 = iVarJ5;
                        z17 = z9;
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                        eVar3 = eVar;
                        c(eVar3, true, z17, z16, zArr[0], iVarJ3, iVarJ2, this.J[0], z12, this.f10414y, this.A, this.P, i7, this.S, this.f10410u[0], this.U, z211, z7, z8, z14, i3, i6, this.m, this.f10403n, this.f10404o, z13);
                        eVar2 = eVar4;
                    } else {
                        dVar2 = this.K;
                        if (dVar2 != null) {
                            iVarJ2 = eVar3.j(dVar2.A);
                        } else {
                            iVarJ2 = null;
                        }
                        dVar3 = this.K;
                        if (dVar3 != null) {
                            iVarJ3 = eVar3.j(dVar3.f10414y);
                        } else {
                            iVarJ3 = null;
                        }
                        boolean z212 = z11;
                        z16 = z25;
                        iVar2 = iVarJ5;
                        z17 = z9;
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                        eVar3 = eVar;
                        c(eVar3, true, z17, z16, zArr[0], iVarJ3, iVarJ2, this.J[0], z12, this.f10414y, this.A, this.P, i7, this.S, this.f10410u[0], this.U, z212, z7, z8, z14, i3, i6, this.m, this.f10403n, this.f10404o, z13);
                        eVar2 = eVar4;
                    }
                } else {
                    iVar2 = iVarJ5;
                    constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                    z16 = z25;
                    z17 = z9;
                    eVar2 = eVar4;
                }
                aVar = eVar2.f1192h;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar9 = eVar2.f1193i;
                if (aVar.f1180j) {
                    iVar3 = iVarJ6;
                    iVar4 = r34;
                    iVar5 = iVar;
                    i8 = 1;
                    i9 = 0;
                    i10 = 8;
                    i11 = 1;
                } else {
                    iVar3 = iVarJ6;
                    iVar4 = r34;
                    iVar5 = iVar;
                    i8 = 1;
                    i9 = 0;
                    i10 = 8;
                    i11 = 1;
                }
                if (this.f10399i == 2) {
                    i11 = i9;
                }
                if (i11 != 0) {
                    if (this.J[i8] == constraintWidget$DimensionBehaviour) {
                        i12 = i9;
                    } else {
                        i12 = i9;
                    }
                    if (i12 != 0) {
                        i13 = i9;
                    } else {
                        i13 = i24;
                    }
                    if (z10) {
                        z18 = i9;
                    } else {
                        z18 = i9;
                    }
                    dVar = this.K;
                    if (dVar != null) {
                        iVarJ = eVar3.j(dVar.B);
                    } else {
                        iVarJ = null;
                    }
                    d dVar12 = this.K;
                    if (dVar12 != null) {
                    }
                    i14 = this.R;
                    if (i14 <= 0) {
                        z19 = z13;
                        if (this.X == i10) {
                            eVar3.e(iVar5, iVar3, i14, i10);
                            obj3 = cVar7.f10383d;
                            if (obj3 != null) {
                                eVar3.e(iVar5, eVar3.j(obj3), i9, i10);
                                if (z16) {
                                    eVar3.f(iVarJ, eVar3.j(obj2), i9, 5);
                                }
                                z19 = i9;
                            } else {
                                z19 = z13;
                                if (this.X == i10) {
                                    eVar3.e(iVar5, iVar3, i9, i10);
                                    z19 = z13;
                                }
                            }
                        }
                    } else {
                        eVar3.e(iVar5, iVar3, i14, i10);
                        obj3 = cVar7.f10383d;
                        if (obj3 != null) {
                            eVar3.e(iVar5, eVar3.j(obj3), i9, i10);
                            if (z16) {
                                eVar3.f(iVarJ, eVar3.j(obj2), i9, 5);
                            }
                            z19 = i9;
                        } else {
                            z19 = z13;
                            if (this.X == i10) {
                                eVar3.e(iVar5, iVar3, i9, i10);
                                z19 = z13;
                            }
                        }
                    }
                    iVar6 = iVar3;
                    eVar3 = eVar;
                    c(eVar3, false, z16, z17, r24[i8], iVarJ9, iVarJ, this.J[i8], i12, this.f10415z, this.B, this.Q, i13, this.T, this.f10410u[i8], this.V, z18, z8, z7, z15, i6, i3, this.f10405p, this.f10406q, this.f10407r, z19);
                } else {
                    iVar6 = iVar3;
                }
                if (z10) {
                    if (this.f10408s == 1) {
                        float f10 = this.f10409t;
                        t.c cVarK9 = eVar3.k();
                        cVarK9.f10158d.d(iVar4, -1.0f);
                        cVarK9.f10158d.d(iVar6, 1.0f);
                        cVarK9.f10158d.d(iVar2, f10);
                        cVarK9.f10158d.d(iVarJ4, -f10);
                        eVar3.c(cVarK9);
                    } else {
                        float f11 = this.f10409t;
                        t.c cVarK10 = eVar3.k();
                        cVarK10.f10158d.d(iVar2, -1.0f);
                        cVarK10.f10158d.d(iVarJ4, 1.0f);
                        cVarK10.f10158d.d(iVar4, f11);
                        cVarK10.f10158d.d(iVar6, -f11);
                        eVar3.c(cVarK10);
                    }
                }
                if (cVar2.f()) {
                    d dVar13 = cVar2.f10383d.f10381b;
                    float radians3 = (float) Math.toRadians(this.f10411v + 90.0f);
                    int iC3 = cVar2.c();
                    ConstraintAnchor$Type constraintAnchor$Type9 = ConstraintAnchor$Type.f1148a;
                    t.i iVarJ116 = eVar3.j(h(constraintAnchor$Type9));
                    ConstraintAnchor$Type constraintAnchor$Type10 = ConstraintAnchor$Type.f1149b;
                    t.i iVarJ117 = eVar3.j(h(constraintAnchor$Type10));
                    ConstraintAnchor$Type constraintAnchor$Type11 = ConstraintAnchor$Type.f1150c;
                    t.i iVarJ118 = eVar3.j(h(constraintAnchor$Type11));
                    ConstraintAnchor$Type constraintAnchor$Type12 = ConstraintAnchor$Type.f1151d;
                    t.i iVarJ119 = eVar3.j(h(constraintAnchor$Type12));
                    t.i iVarJ1110 = eVar3.j(dVar13.h(constraintAnchor$Type9));
                    t.i iVarJ1111 = eVar3.j(dVar13.h(constraintAnchor$Type10));
                    t.i iVarJ1112 = eVar3.j(dVar13.h(constraintAnchor$Type11));
                    t.i iVarJ1113 = eVar3.j(dVar13.h(constraintAnchor$Type12));
                    t.c cVarK11 = eVar3.k();
                    double d10 = radians3;
                    double dSin3 = Math.sin(d10);
                    double d11 = iC3;
                    cVarK11.f10158d.d(iVarJ1111, 0.5f);
                    cVarK11.f10158d.d(iVarJ1113, 0.5f);
                    cVarK11.f10158d.d(iVarJ117, -0.5f);
                    cVarK11.f10158d.d(iVarJ119, -0.5f);
                    cVarK11.f10156b = -((float) (dSin3 * d11));
                    eVar3.c(cVarK11);
                    t.c cVarK12 = eVar3.k();
                    float fCos3 = (float) (Math.cos(d10) * d11);
                    cVarK12.f10158d.d(iVarJ1110, 0.5f);
                    cVarK12.f10158d.d(iVarJ1112, 0.5f);
                    cVarK12.f10158d.d(iVarJ116, -0.5f);
                    cVarK12.f10158d.d(iVarJ118, -0.5f);
                    cVarK12.f10156b = -fCos3;
                    eVar3.c(cVarK12);
                }
                i3 = i28;
                obj = cVar;
                z10 = true;
                i6 = i17;
                int[] iArr4 = this.f10402l;
                iArr4[0] = i3;
                iArr4[1] = i6;
                if (z10) {
                }
                if (this.J[0] == constraintWidget$DimensionBehaviour2) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                if (z12) {
                    i7 = 0;
                } else {
                    i7 = i21;
                }
                cVar2 = this.F;
                z13 = !cVar2.f();
                boolean[] zArr5 = this.I;
                z14 = zArr5[0];
                z15 = zArr5[1];
                obj2 = obj;
                if (this.f10398h != 2) {
                    aVar2 = dVar4.f1192h;
                    if (aVar2.f1180j) {
                        dVar2 = this.K;
                        if (dVar2 != null) {
                            iVarJ2 = eVar3.j(dVar2.A);
                        } else {
                            iVarJ2 = null;
                        }
                        dVar3 = this.K;
                        if (dVar3 != null) {
                            iVarJ3 = eVar3.j(dVar3.f10414y);
                        } else {
                            iVarJ3 = null;
                        }
                        boolean z213 = z11;
                        z16 = z25;
                        iVar2 = iVarJ5;
                        z17 = z9;
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                        eVar3 = eVar;
                        c(eVar3, true, z17, z16, zArr[0], iVarJ3, iVarJ2, this.J[0], z12, this.f10414y, this.A, this.P, i7, this.S, this.f10410u[0], this.U, z213, z7, z8, z14, i3, i6, this.m, this.f10403n, this.f10404o, z13);
                        eVar2 = eVar4;
                    } else {
                        dVar2 = this.K;
                        if (dVar2 != null) {
                            iVarJ2 = eVar3.j(dVar2.A);
                        } else {
                            iVarJ2 = null;
                        }
                        dVar3 = this.K;
                        if (dVar3 != null) {
                            iVarJ3 = eVar3.j(dVar3.f10414y);
                        } else {
                            iVarJ3 = null;
                        }
                        boolean z214 = z11;
                        z16 = z25;
                        iVar2 = iVarJ5;
                        z17 = z9;
                        constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                        eVar3 = eVar;
                        c(eVar3, true, z17, z16, zArr[0], iVarJ3, iVarJ2, this.J[0], z12, this.f10414y, this.A, this.P, i7, this.S, this.f10410u[0], this.U, z214, z7, z8, z14, i3, i6, this.m, this.f10403n, this.f10404o, z13);
                        eVar2 = eVar4;
                    }
                } else {
                    iVar2 = iVarJ5;
                    constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                    z16 = z25;
                    z17 = z9;
                    eVar2 = eVar4;
                }
                aVar = eVar2.f1192h;
                androidx.constraintlayout.solver.widgets.analyzer.a aVar10 = eVar2.f1193i;
                if (aVar.f1180j) {
                    iVar3 = iVarJ6;
                    iVar4 = r34;
                    iVar5 = iVar;
                    i8 = 1;
                    i9 = 0;
                    i10 = 8;
                    i11 = 1;
                } else {
                    iVar3 = iVarJ6;
                    iVar4 = r34;
                    iVar5 = iVar;
                    i8 = 1;
                    i9 = 0;
                    i10 = 8;
                    i11 = 1;
                }
                if (this.f10399i == 2) {
                    i11 = i9;
                }
                if (i11 != 0) {
                    if (this.J[i8] == constraintWidget$DimensionBehaviour) {
                        i12 = i9;
                    } else {
                        i12 = i9;
                    }
                    if (i12 != 0) {
                        i13 = i9;
                    } else {
                        i13 = i24;
                    }
                    if (z10) {
                        z18 = i9;
                    } else {
                        z18 = i9;
                    }
                    dVar = this.K;
                    if (dVar != null) {
                        iVarJ = eVar3.j(dVar.B);
                    } else {
                        iVarJ = null;
                    }
                    d dVar14 = this.K;
                    if (dVar14 != null) {
                    }
                    i14 = this.R;
                    if (i14 <= 0) {
                        z19 = z13;
                        if (this.X == i10) {
                            eVar3.e(iVar5, iVar3, i14, i10);
                            obj3 = cVar7.f10383d;
                            if (obj3 != null) {
                                eVar3.e(iVar5, eVar3.j(obj3), i9, i10);
                                if (z16) {
                                    eVar3.f(iVarJ, eVar3.j(obj2), i9, 5);
                                }
                                z19 = i9;
                            } else {
                                z19 = z13;
                                if (this.X == i10) {
                                    eVar3.e(iVar5, iVar3, i9, i10);
                                    z19 = z13;
                                }
                            }
                        }
                    } else {
                        eVar3.e(iVar5, iVar3, i14, i10);
                        obj3 = cVar7.f10383d;
                        if (obj3 != null) {
                            eVar3.e(iVar5, eVar3.j(obj3), i9, i10);
                            if (z16) {
                                eVar3.f(iVarJ, eVar3.j(obj2), i9, 5);
                            }
                            z19 = i9;
                        } else {
                            z19 = z13;
                            if (this.X == i10) {
                                eVar3.e(iVar5, iVar3, i9, i10);
                                z19 = z13;
                            }
                        }
                    }
                    iVar6 = iVar3;
                    eVar3 = eVar;
                    c(eVar3, false, z16, z17, r24[i8], iVarJ9, iVarJ, this.J[i8], i12, this.f10415z, this.B, this.Q, i13, this.T, this.f10410u[i8], this.V, z18, z8, z7, z15, i6, i3, this.f10405p, this.f10406q, this.f10407r, z19);
                } else {
                    iVar6 = iVar3;
                }
                if (z10) {
                    if (this.f10408s == 1) {
                        float f12 = this.f10409t;
                        t.c cVarK13 = eVar3.k();
                        cVarK13.f10158d.d(iVar4, -1.0f);
                        cVarK13.f10158d.d(iVar6, 1.0f);
                        cVarK13.f10158d.d(iVar2, f12);
                        cVarK13.f10158d.d(iVarJ4, -f12);
                        eVar3.c(cVarK13);
                    } else {
                        float f13 = this.f10409t;
                        t.c cVarK14 = eVar3.k();
                        cVarK14.f10158d.d(iVar2, -1.0f);
                        cVarK14.f10158d.d(iVarJ4, 1.0f);
                        cVarK14.f10158d.d(iVar4, f13);
                        cVarK14.f10158d.d(iVar6, -f13);
                        eVar3.c(cVarK14);
                    }
                }
                if (cVar2.f()) {
                    d dVar15 = cVar2.f10383d.f10381b;
                    float radians4 = (float) Math.toRadians(this.f10411v + 90.0f);
                    int iC4 = cVar2.c();
                    ConstraintAnchor$Type constraintAnchor$Type13 = ConstraintAnchor$Type.f1148a;
                    t.i iVarJ1114 = eVar3.j(h(constraintAnchor$Type13));
                    ConstraintAnchor$Type constraintAnchor$Type14 = ConstraintAnchor$Type.f1149b;
                    t.i iVarJ1115 = eVar3.j(h(constraintAnchor$Type14));
                    ConstraintAnchor$Type constraintAnchor$Type15 = ConstraintAnchor$Type.f1150c;
                    t.i iVarJ1116 = eVar3.j(h(constraintAnchor$Type15));
                    ConstraintAnchor$Type constraintAnchor$Type16 = ConstraintAnchor$Type.f1151d;
                    t.i iVarJ1117 = eVar3.j(h(constraintAnchor$Type16));
                    t.i iVarJ1118 = eVar3.j(dVar15.h(constraintAnchor$Type13));
                    t.i iVarJ1119 = eVar3.j(dVar15.h(constraintAnchor$Type14));
                    t.i iVarJ11110 = eVar3.j(dVar15.h(constraintAnchor$Type15));
                    t.i iVarJ11111 = eVar3.j(dVar15.h(constraintAnchor$Type16));
                    t.c cVarK15 = eVar3.k();
                    double d12 = radians4;
                    double dSin4 = Math.sin(d12);
                    double d13 = iC4;
                    cVarK15.f10158d.d(iVarJ1119, 0.5f);
                    cVarK15.f10158d.d(iVarJ11111, 0.5f);
                    cVarK15.f10158d.d(iVarJ1115, -0.5f);
                    cVarK15.f10158d.d(iVarJ1117, -0.5f);
                    cVarK15.f10156b = -((float) (dSin4 * d13));
                    eVar3.c(cVarK15);
                    t.c cVarK16 = eVar3.k();
                    float fCos4 = (float) (Math.cos(d12) * d13);
                    cVarK16.f10158d.d(iVarJ1118, 0.5f);
                    cVarK16.f10158d.d(iVarJ11110, 0.5f);
                    cVarK16.f10158d.d(iVarJ1114, -0.5f);
                    cVarK16.f10158d.d(iVarJ1116, -0.5f);
                    cVarK16.f10156b = -fCos4;
                    eVar3.c(cVarK16);
                }
            }
            z10 = false;
            int[] iArr5 = this.f10402l;
            iArr5[0] = i3;
            iArr5[1] = i6;
            if (z10) {
            }
            if (this.J[0] == constraintWidget$DimensionBehaviour2) {
                z12 = false;
            } else {
                z12 = false;
            }
            if (z12) {
                i7 = 0;
            } else {
                i7 = i21;
            }
            cVar2 = this.F;
            z13 = !cVar2.f();
            boolean[] zArr6 = this.I;
            z14 = zArr6[0];
            z15 = zArr6[1];
            obj2 = obj;
            if (this.f10398h != 2) {
                aVar2 = dVar4.f1192h;
                if (aVar2.f1180j) {
                    dVar2 = this.K;
                    if (dVar2 != null) {
                        iVarJ2 = eVar3.j(dVar2.A);
                    } else {
                        iVarJ2 = null;
                    }
                    dVar3 = this.K;
                    if (dVar3 != null) {
                        iVarJ3 = eVar3.j(dVar3.f10414y);
                    } else {
                        iVarJ3 = null;
                    }
                    boolean z215 = z11;
                    z16 = z25;
                    iVar2 = iVarJ5;
                    z17 = z9;
                    constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                    eVar3 = eVar;
                    c(eVar3, true, z17, z16, zArr[0], iVarJ3, iVarJ2, this.J[0], z12, this.f10414y, this.A, this.P, i7, this.S, this.f10410u[0], this.U, z215, z7, z8, z14, i3, i6, this.m, this.f10403n, this.f10404o, z13);
                    eVar2 = eVar4;
                } else {
                    dVar2 = this.K;
                    if (dVar2 != null) {
                        iVarJ2 = eVar3.j(dVar2.A);
                    } else {
                        iVarJ2 = null;
                    }
                    dVar3 = this.K;
                    if (dVar3 != null) {
                        iVarJ3 = eVar3.j(dVar3.f10414y);
                    } else {
                        iVarJ3 = null;
                    }
                    boolean z216 = z11;
                    z16 = z25;
                    iVar2 = iVarJ5;
                    z17 = z9;
                    constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                    eVar3 = eVar;
                    c(eVar3, true, z17, z16, zArr[0], iVarJ3, iVarJ2, this.J[0], z12, this.f10414y, this.A, this.P, i7, this.S, this.f10410u[0], this.U, z216, z7, z8, z14, i3, i6, this.m, this.f10403n, this.f10404o, z13);
                    eVar2 = eVar4;
                }
            } else {
                iVar2 = iVarJ5;
                constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                z16 = z25;
                z17 = z9;
                eVar2 = eVar4;
            }
            aVar = eVar2.f1192h;
            androidx.constraintlayout.solver.widgets.analyzer.a aVar11 = eVar2.f1193i;
            if (aVar.f1180j) {
                iVar3 = iVarJ6;
                iVar4 = r34;
                iVar5 = iVar;
                i8 = 1;
                i9 = 0;
                i10 = 8;
                i11 = 1;
            } else {
                iVar3 = iVarJ6;
                iVar4 = r34;
                iVar5 = iVar;
                i8 = 1;
                i9 = 0;
                i10 = 8;
                i11 = 1;
            }
            if (this.f10399i == 2) {
                i11 = i9;
            }
            if (i11 != 0) {
                if (this.J[i8] == constraintWidget$DimensionBehaviour) {
                    i12 = i9;
                } else {
                    i12 = i9;
                }
                if (i12 != 0) {
                    i13 = i9;
                } else {
                    i13 = i24;
                }
                if (z10) {
                    z18 = i9;
                } else {
                    z18 = i9;
                }
                dVar = this.K;
                if (dVar != null) {
                    iVarJ = eVar3.j(dVar.B);
                } else {
                    iVarJ = null;
                }
                d dVar16 = this.K;
                if (dVar16 != null) {
                }
                i14 = this.R;
                if (i14 <= 0) {
                    z19 = z13;
                    if (this.X == i10) {
                        eVar3.e(iVar5, iVar3, i14, i10);
                        obj3 = cVar7.f10383d;
                        if (obj3 != null) {
                            eVar3.e(iVar5, eVar3.j(obj3), i9, i10);
                            if (z16) {
                                eVar3.f(iVarJ, eVar3.j(obj2), i9, 5);
                            }
                            z19 = i9;
                        } else {
                            z19 = z13;
                            if (this.X == i10) {
                                eVar3.e(iVar5, iVar3, i9, i10);
                                z19 = z13;
                            }
                        }
                    }
                } else {
                    eVar3.e(iVar5, iVar3, i14, i10);
                    obj3 = cVar7.f10383d;
                    if (obj3 != null) {
                        eVar3.e(iVar5, eVar3.j(obj3), i9, i10);
                        if (z16) {
                            eVar3.f(iVarJ, eVar3.j(obj2), i9, 5);
                        }
                        z19 = i9;
                    } else {
                        z19 = z13;
                        if (this.X == i10) {
                            eVar3.e(iVar5, iVar3, i9, i10);
                            z19 = z13;
                        }
                    }
                }
                iVar6 = iVar3;
                eVar3 = eVar;
                c(eVar3, false, z16, z17, r24[i8], iVarJ9, iVarJ, this.J[i8], i12, this.f10415z, this.B, this.Q, i13, this.T, this.f10410u[i8], this.V, z18, z8, z7, z15, i6, i3, this.f10405p, this.f10406q, this.f10407r, z19);
            } else {
                iVar6 = iVar3;
            }
            if (z10) {
                if (this.f10408s == 1) {
                    float f14 = this.f10409t;
                    t.c cVarK17 = eVar3.k();
                    cVarK17.f10158d.d(iVar4, -1.0f);
                    cVarK17.f10158d.d(iVar6, 1.0f);
                    cVarK17.f10158d.d(iVar2, f14);
                    cVarK17.f10158d.d(iVarJ4, -f14);
                    eVar3.c(cVarK17);
                } else {
                    float f15 = this.f10409t;
                    t.c cVarK18 = eVar3.k();
                    cVarK18.f10158d.d(iVar2, -1.0f);
                    cVarK18.f10158d.d(iVarJ4, 1.0f);
                    cVarK18.f10158d.d(iVar4, f15);
                    cVarK18.f10158d.d(iVar6, -f15);
                    eVar3.c(cVarK18);
                }
            }
            if (cVar2.f()) {
                d dVar17 = cVar2.f10383d.f10381b;
                float radians5 = (float) Math.toRadians(this.f10411v + 90.0f);
                int iC5 = cVar2.c();
                ConstraintAnchor$Type constraintAnchor$Type17 = ConstraintAnchor$Type.f1148a;
                t.i iVarJ11112 = eVar3.j(h(constraintAnchor$Type17));
                ConstraintAnchor$Type constraintAnchor$Type18 = ConstraintAnchor$Type.f1149b;
                t.i iVarJ11113 = eVar3.j(h(constraintAnchor$Type18));
                ConstraintAnchor$Type constraintAnchor$Type19 = ConstraintAnchor$Type.f1150c;
                t.i iVarJ11114 = eVar3.j(h(constraintAnchor$Type19));
                ConstraintAnchor$Type constraintAnchor$Type110 = ConstraintAnchor$Type.f1151d;
                t.i iVarJ11115 = eVar3.j(h(constraintAnchor$Type110));
                t.i iVarJ11116 = eVar3.j(dVar17.h(constraintAnchor$Type17));
                t.i iVarJ11117 = eVar3.j(dVar17.h(constraintAnchor$Type18));
                t.i iVarJ11118 = eVar3.j(dVar17.h(constraintAnchor$Type19));
                t.i iVarJ11119 = eVar3.j(dVar17.h(constraintAnchor$Type110));
                t.c cVarK19 = eVar3.k();
                double d14 = radians5;
                double dSin5 = Math.sin(d14);
                double d15 = iC5;
                cVarK19.f10158d.d(iVarJ11117, 0.5f);
                cVarK19.f10158d.d(iVarJ11119, 0.5f);
                cVarK19.f10158d.d(iVarJ11113, -0.5f);
                cVarK19.f10158d.d(iVarJ11115, -0.5f);
                cVarK19.f10156b = -((float) (dSin5 * d15));
                eVar3.c(cVarK19);
                t.c cVarK110 = eVar3.k();
                float fCos5 = (float) (Math.cos(d14) * d15);
                cVarK110.f10158d.d(iVarJ11116, 0.5f);
                cVarK110.f10158d.d(iVarJ11118, 0.5f);
                cVarK110.f10158d.d(iVarJ11112, -0.5f);
                cVarK110.f10158d.d(iVarJ11114, -0.5f);
                cVarK110.f10156b = -fCos5;
                eVar3.c(cVarK110);
            }
        }
        iVar = iVarJ8;
        z9 = z6;
        obj = cVar;
        i3 = i26;
        i6 = i27;
        z10 = false;
        int[] iArr6 = this.f10402l;
        iArr6[0] = i3;
        iArr6[1] = i6;
        if (z10) {
        }
        if (this.J[0] == constraintWidget$DimensionBehaviour2) {
            z12 = false;
        } else {
            z12 = false;
        }
        if (z12) {
            i7 = 0;
        } else {
            i7 = i21;
        }
        cVar2 = this.F;
        z13 = !cVar2.f();
        boolean[] zArr7 = this.I;
        z14 = zArr7[0];
        z15 = zArr7[1];
        obj2 = obj;
        if (this.f10398h != 2) {
            aVar2 = dVar4.f1192h;
            if (aVar2.f1180j) {
                dVar2 = this.K;
                if (dVar2 != null) {
                    iVarJ2 = eVar3.j(dVar2.A);
                } else {
                    iVarJ2 = null;
                }
                dVar3 = this.K;
                if (dVar3 != null) {
                    iVarJ3 = eVar3.j(dVar3.f10414y);
                } else {
                    iVarJ3 = null;
                }
                boolean z217 = z11;
                z16 = z25;
                iVar2 = iVarJ5;
                z17 = z9;
                constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                eVar3 = eVar;
                c(eVar3, true, z17, z16, zArr[0], iVarJ3, iVarJ2, this.J[0], z12, this.f10414y, this.A, this.P, i7, this.S, this.f10410u[0], this.U, z217, z7, z8, z14, i3, i6, this.m, this.f10403n, this.f10404o, z13);
                eVar2 = eVar4;
            } else {
                dVar2 = this.K;
                if (dVar2 != null) {
                    iVarJ2 = eVar3.j(dVar2.A);
                } else {
                    iVarJ2 = null;
                }
                dVar3 = this.K;
                if (dVar3 != null) {
                    iVarJ3 = eVar3.j(dVar3.f10414y);
                } else {
                    iVarJ3 = null;
                }
                boolean z218 = z11;
                z16 = z25;
                iVar2 = iVarJ5;
                z17 = z9;
                constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
                eVar3 = eVar;
                c(eVar3, true, z17, z16, zArr[0], iVarJ3, iVarJ2, this.J[0], z12, this.f10414y, this.A, this.P, i7, this.S, this.f10410u[0], this.U, z218, z7, z8, z14, i3, i6, this.m, this.f10403n, this.f10404o, z13);
                eVar2 = eVar4;
            }
        } else {
            iVar2 = iVarJ5;
            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
            z16 = z25;
            z17 = z9;
            eVar2 = eVar4;
        }
        aVar = eVar2.f1192h;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar12 = eVar2.f1193i;
        if (aVar.f1180j) {
            iVar3 = iVarJ6;
            iVar4 = r34;
            iVar5 = iVar;
            i8 = 1;
            i9 = 0;
            i10 = 8;
            i11 = 1;
        } else {
            iVar3 = iVarJ6;
            iVar4 = r34;
            iVar5 = iVar;
            i8 = 1;
            i9 = 0;
            i10 = 8;
            i11 = 1;
        }
        if (this.f10399i == 2) {
            i11 = i9;
        }
        if (i11 != 0) {
            if (this.J[i8] == constraintWidget$DimensionBehaviour) {
                i12 = i9;
            } else {
                i12 = i9;
            }
            if (i12 != 0) {
                i13 = i9;
            } else {
                i13 = i24;
            }
            if (z10) {
                z18 = i9;
            } else {
                z18 = i9;
            }
            dVar = this.K;
            if (dVar != null) {
                iVarJ = eVar3.j(dVar.B);
            } else {
                iVarJ = null;
            }
            d dVar18 = this.K;
            if (dVar18 != null) {
            }
            i14 = this.R;
            if (i14 <= 0) {
                z19 = z13;
                if (this.X == i10) {
                    eVar3.e(iVar5, iVar3, i14, i10);
                    obj3 = cVar7.f10383d;
                    if (obj3 != null) {
                        eVar3.e(iVar5, eVar3.j(obj3), i9, i10);
                        if (z16) {
                            eVar3.f(iVarJ, eVar3.j(obj2), i9, 5);
                        }
                        z19 = i9;
                    } else {
                        z19 = z13;
                        if (this.X == i10) {
                            eVar3.e(iVar5, iVar3, i9, i10);
                            z19 = z13;
                        }
                    }
                }
            } else {
                eVar3.e(iVar5, iVar3, i14, i10);
                obj3 = cVar7.f10383d;
                if (obj3 != null) {
                    eVar3.e(iVar5, eVar3.j(obj3), i9, i10);
                    if (z16) {
                        eVar3.f(iVarJ, eVar3.j(obj2), i9, 5);
                    }
                    z19 = i9;
                } else {
                    z19 = z13;
                    if (this.X == i10) {
                        eVar3.e(iVar5, iVar3, i9, i10);
                        z19 = z13;
                    }
                }
            }
            iVar6 = iVar3;
            eVar3 = eVar;
            c(eVar3, false, z16, z17, r24[i8], iVarJ9, iVarJ, this.J[i8], i12, this.f10415z, this.B, this.Q, i13, this.T, this.f10410u[i8], this.V, z18, z8, z7, z15, i6, i3, this.f10405p, this.f10406q, this.f10407r, z19);
        } else {
            iVar6 = iVar3;
        }
        if (z10) {
            if (this.f10408s == 1) {
                float f16 = this.f10409t;
                t.c cVarK111 = eVar3.k();
                cVarK111.f10158d.d(iVar4, -1.0f);
                cVarK111.f10158d.d(iVar6, 1.0f);
                cVarK111.f10158d.d(iVar2, f16);
                cVarK111.f10158d.d(iVarJ4, -f16);
                eVar3.c(cVarK111);
            } else {
                float f17 = this.f10409t;
                t.c cVarK112 = eVar3.k();
                cVarK112.f10158d.d(iVar2, -1.0f);
                cVarK112.f10158d.d(iVarJ4, 1.0f);
                cVarK112.f10158d.d(iVar4, f17);
                cVarK112.f10158d.d(iVar6, -f17);
                eVar3.c(cVarK112);
            }
        }
        if (cVar2.f()) {
            d dVar19 = cVar2.f10383d.f10381b;
            float radians6 = (float) Math.toRadians(this.f10411v + 90.0f);
            int iC6 = cVar2.c();
            ConstraintAnchor$Type constraintAnchor$Type111 = ConstraintAnchor$Type.f1148a;
            t.i iVarJ111110 = eVar3.j(h(constraintAnchor$Type111));
            ConstraintAnchor$Type constraintAnchor$Type112 = ConstraintAnchor$Type.f1149b;
            t.i iVarJ111111 = eVar3.j(h(constraintAnchor$Type112));
            ConstraintAnchor$Type constraintAnchor$Type113 = ConstraintAnchor$Type.f1150c;
            t.i iVarJ111112 = eVar3.j(h(constraintAnchor$Type113));
            ConstraintAnchor$Type constraintAnchor$Type114 = ConstraintAnchor$Type.f1151d;
            t.i iVarJ111113 = eVar3.j(h(constraintAnchor$Type114));
            t.i iVarJ111114 = eVar3.j(dVar19.h(constraintAnchor$Type111));
            t.i iVarJ111115 = eVar3.j(dVar19.h(constraintAnchor$Type112));
            t.i iVarJ111116 = eVar3.j(dVar19.h(constraintAnchor$Type113));
            t.i iVarJ111117 = eVar3.j(dVar19.h(constraintAnchor$Type114));
            t.c cVarK113 = eVar3.k();
            double d16 = radians6;
            double dSin6 = Math.sin(d16);
            double d17 = iC6;
            cVarK113.f10158d.d(iVarJ111115, 0.5f);
            cVarK113.f10158d.d(iVarJ111117, 0.5f);
            cVarK113.f10158d.d(iVarJ111111, -0.5f);
            cVarK113.f10158d.d(iVarJ111113, -0.5f);
            cVarK113.f10156b = -((float) (dSin6 * d17));
            eVar3.c(cVarK113);
            t.c cVarK114 = eVar3.k();
            float fCos6 = (float) (Math.cos(d16) * d17);
            cVarK114.f10158d.d(iVarJ111114, 0.5f);
            cVarK114.f10158d.d(iVarJ111116, 0.5f);
            cVarK114.f10158d.d(iVarJ111110, -0.5f);
            cVarK114.f10158d.d(iVarJ111112, -0.5f);
            cVarK114.f10156b = -fCos6;
            eVar3.c(cVarK114);
        }
    }

    public boolean b() {
        return this.X != 8;
    }

    /* JADX WARN: Code duplicated, block: B:171:0x029d  */
    /* JADX WARN: Code duplicated, block: B:173:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:175:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:177:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:181:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:182:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:190:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:199:0x031b  */
    /* JADX WARN: Code duplicated, block: B:201:0x0323  */
    /* JADX WARN: Code duplicated, block: B:212:0x0338  */
    /* JADX WARN: Code duplicated, block: B:217:0x0342  */
    /* JADX WARN: Code duplicated, block: B:219:0x0346  */
    /* JADX WARN: Code duplicated, block: B:220:0x0348  */
    /* JADX WARN: Code duplicated, block: B:223:0x0350  */
    /* JADX WARN: Code duplicated, block: B:229:0x035e A[PHI: r4
  0x035e: PHI (r4v27 int) = (r4v26 int), (r4v31 int), (r4v31 int), (r4v31 int) binds: [B:222:0x034e, B:224:0x0354, B:225:0x0356, B:227:0x035a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:232:0x0370 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:233:0x0372  */
    /* JADX WARN: Code duplicated, block: B:234:0x0377  */
    /* JADX WARN: Code duplicated, block: B:236:0x037a  */
    /* JADX WARN: Code duplicated, block: B:245:0x0392  */
    /* JADX WARN: Code duplicated, block: B:256:0x03b1 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:258:0x03bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:277:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:285:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x017b A[ADDED_TO_REGION] */
    public final void c(t.e eVar, boolean z4, boolean z6, boolean z7, boolean z8, t.i iVar, t.i iVar2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, boolean z9, c cVar, c cVar2, int i3, int i6, int i7, int i8, float f, boolean z10, boolean z11, boolean z12, boolean z13, int i9, int i10, int i11, int i12, float f3, boolean z14) {
        int iMin;
        int i13;
        int i14;
        boolean z15;
        t.i iVarJ;
        t.i iVarJ2;
        char c2;
        boolean z16;
        c cVar3;
        t.i iVar3;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        int i15;
        int i16;
        boolean z21;
        boolean z22;
        d dVar;
        t.i iVar4;
        t.i iVar5;
        t.i iVar6;
        int i17;
        int iMin2;
        int i18;
        boolean z23;
        int iC;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z24;
        t.e eVar2 = eVar;
        int i24 = i11;
        int i25 = i12;
        t.i iVarJ3 = eVar2.j(cVar);
        t.i iVarJ4 = eVar2.j(cVar2);
        t.i iVarJ5 = eVar2.j(cVar.f10383d);
        t.i iVarJ6 = eVar2.j(cVar2.f10383d);
        boolean zF = cVar.f();
        boolean zF2 = cVar2.f();
        boolean zF3 = this.F.f();
        int i26 = zF2 ? (zF ? 1 : 0) + 1 : zF ? 1 : 0;
        if (zF3) {
            i26++;
        }
        int i27 = i26;
        int i28 = z10 ? 3 : i9;
        int iOrdinal = constraintWidget$DimensionBehaviour.ordinal();
        boolean z25 = (iOrdinal == 0 || iOrdinal == 1 || iOrdinal != 2 || i28 == 4) ? false : true;
        if (this.X == 8) {
            iMin = 0;
            z25 = false;
        } else {
            iMin = i6;
        }
        if (z14) {
            if (!zF && !zF2 && !zF3) {
                eVar2.d(iVarJ3, i3);
            } else if (zF && !zF2) {
                i13 = 8;
                eVar2.e(iVarJ3, iVarJ5, cVar.c(), 8);
            }
            i13 = 8;
        } else {
            i13 = 8;
        }
        if (z25 != 0) {
            if (i27 == 2 || z10 || !(i28 == 1 || i28 == 0)) {
                if (i24 == -2) {
                    i24 = iMin;
                }
                if (i25 == -2) {
                    i25 = iMin;
                }
                if (iMin > 0 && i28 != 1) {
                    iMin = 0;
                }
                if (i24 > 0) {
                    eVar2.f(iVarJ4, iVarJ3, i24, 8);
                    iMin = Math.max(iMin, i24);
                }
                if (i25 > 0) {
                    if (!z6 || i28 != 1) {
                        eVar2.g(iVarJ4, iVarJ3, i25, 8);
                    }
                    iMin = Math.min(iMin, i25);
                }
                if (i28 == 1) {
                    if (z6) {
                        eVar2.e(iVarJ4, iVarJ3, iMin, 8);
                    } else if (z11) {
                        eVar2.e(iVarJ4, iVarJ3, iMin, 5);
                        eVar2.g(iVarJ4, iVarJ3, iMin, 8);
                    } else {
                        eVar2.e(iVarJ4, iVarJ3, iMin, 5);
                        eVar2.g(iVarJ4, iVarJ3, iMin, 8);
                    }
                } else if (i28 == 2) {
                    ConstraintAnchor$Type constraintAnchor$Type = cVar.f10382c;
                    ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.f1151d;
                    ConstraintAnchor$Type constraintAnchor$Type3 = ConstraintAnchor$Type.f1149b;
                    if (constraintAnchor$Type == constraintAnchor$Type3 || constraintAnchor$Type == constraintAnchor$Type2) {
                        iVarJ = eVar2.j(this.K.h(constraintAnchor$Type3));
                        iVarJ2 = eVar2.j(this.K.h(constraintAnchor$Type2));
                    } else {
                        iVarJ = eVar2.j(this.K.h(ConstraintAnchor$Type.f1148a));
                        iVarJ2 = eVar2.j(this.K.h(ConstraintAnchor$Type.f1150c));
                    }
                    t.c cVarK = eVar2.k();
                    cVarK.f10158d.d(iVarJ4, -1.0f);
                    cVarK.f10158d.d(iVarJ3, 1.0f);
                    cVarK.f10158d.d(iVarJ2, f3);
                    cVarK.f10158d.d(iVarJ, -f3);
                    eVar2.c(cVarK);
                    i14 = i24;
                } else {
                    i14 = i24;
                    z15 = z25;
                    z8 = true;
                }
                if (z14 || z11) {
                    c2 = 2;
                    if (i27 >= c2 && z6 && z8) {
                        eVar2.f(iVarJ3, iVar, 0, 8);
                        c cVar4 = this.C;
                        boolean z26 = z4 || cVar4.f10383d == null;
                        if (z4 || (cVar3 = cVar4.f10383d) == null) {
                            z16 = z26;
                        } else {
                            d dVar2 = cVar3.f10381b;
                            if (dVar2.N != 0.0f) {
                                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = dVar2.J;
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[0];
                                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.f1158c;
                                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3 && constraintWidget$DimensionBehaviourArr[1] == constraintWidget$DimensionBehaviour3) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                            } else {
                                z16 = false;
                            }
                        }
                        if (z16) {
                            eVar2.f(iVar2, iVarJ4, 0, 8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ((zF || zF2 || zF3) && (!zF || zF2)) {
                    if (zF || !zF2) {
                        iVar3 = iVarJ6;
                        if (zF && zF2) {
                            d dVar3 = cVar.f10383d.f10381b;
                            d dVar4 = cVar2.f10383d.f10381b;
                            z17 = z8;
                            d dVar5 = this.K;
                            int i29 = 6;
                            if (z15) {
                                if (i28 == 0) {
                                    if (i25 == 0 && i14 == 0) {
                                        z19 = false;
                                        z24 = true;
                                        i16 = 8;
                                        i15 = 8;
                                    } else {
                                        z19 = true;
                                        z24 = false;
                                        i16 = 5;
                                        i15 = 5;
                                    }
                                    if ((dVar3 instanceof a) || (dVar4 instanceof a)) {
                                        i15 = 4;
                                    }
                                    z20 = z24;
                                    i28 = i28;
                                    z18 = false;
                                } else {
                                    if (i28 == 1) {
                                        i28 = i28;
                                        i29 = 6;
                                        z18 = true;
                                        z19 = true;
                                        z20 = false;
                                        i15 = 4;
                                    } else if (i28 == 3) {
                                        i28 = i28;
                                        if (this.f10408s == -1) {
                                            if (z12) {
                                                z18 = true;
                                                i29 = z6 ? 5 : 4;
                                            } else {
                                                z18 = true;
                                                i29 = 8;
                                            }
                                            z19 = true;
                                            z20 = true;
                                            i15 = 5;
                                        } else if (z10) {
                                            if (i10 == 2 || i10 == 1) {
                                                i22 = 5;
                                                i23 = 4;
                                            } else {
                                                i22 = 8;
                                                i23 = 5;
                                            }
                                            i16 = i22;
                                            i15 = i23;
                                            i29 = 6;
                                            z18 = true;
                                            z19 = true;
                                            z20 = true;
                                        } else {
                                            if (i25 > 0) {
                                                i29 = 6;
                                                z18 = true;
                                                z19 = true;
                                                z20 = true;
                                                i15 = 5;
                                            } else if (i25 != 0 || i14 != 0) {
                                                i29 = 6;
                                                z18 = true;
                                                z19 = true;
                                                z20 = true;
                                                i15 = 4;
                                            } else if (z12) {
                                                i16 = (dVar3 == dVar5 || dVar4 == dVar5) ? 5 : 4;
                                                i29 = 6;
                                                z18 = true;
                                                z19 = true;
                                                z20 = true;
                                                i15 = 4;
                                            } else {
                                                i29 = 6;
                                                z18 = true;
                                                z19 = true;
                                                z20 = true;
                                                i15 = 8;
                                            }
                                            i16 = 5;
                                        }
                                    } else {
                                        z18 = false;
                                        z19 = false;
                                    }
                                    i16 = 8;
                                }
                                if (z18 || iVarJ5 != iVar3 || dVar3 == dVar5) {
                                    z21 = z18;
                                    z22 = true;
                                } else {
                                    z21 = false;
                                    z22 = false;
                                }
                                if (z19) {
                                    if (this.X == 8) {
                                        i29 = 4;
                                    }
                                    iVar4 = iVarJ3;
                                    iVar5 = iVarJ4;
                                    iVar6 = iVarJ5;
                                    i17 = 8;
                                    dVar = dVar3;
                                    eVar2 = eVar;
                                    eVar2.b(iVar4, iVar6, cVar.c(), f, iVar3, iVar5, cVar2.c(), i29);
                                } else {
                                    dVar = dVar3;
                                    iVar4 = iVarJ3;
                                    iVar5 = iVarJ4;
                                    iVar6 = iVarJ5;
                                    i17 = 8;
                                    eVar2 = eVar;
                                }
                                if (this.X == i17) {
                                    return;
                                }
                                if (z21) {
                                    if (z6 || iVar6 == iVar3 || z15 || !((dVar instanceof a) || (dVar4 instanceof a))) {
                                        i21 = i16;
                                    } else {
                                        i21 = 6;
                                    }
                                    eVar2.f(iVar4, iVar6, cVar.c(), i21);
                                    eVar2.g(iVar5, iVar3, -cVar2.c(), i21);
                                    i16 = i21;
                                }
                                if (z6 || !z13 || (dVar instanceof a) || (dVar4 instanceof a)) {
                                    iMin2 = i15;
                                    i18 = i16;
                                    z23 = z22;
                                } else {
                                    iMin2 = 6;
                                    i18 = 6;
                                    z23 = true;
                                }
                                if (z23) {
                                    if (z20 && (!z12 || z7)) {
                                        if (dVar != dVar5 && dVar4 != dVar5) {
                                            i29 = iMin2;
                                        }
                                        if ((dVar instanceof h) || (dVar4 instanceof h)) {
                                            i29 = 5;
                                        }
                                        if ((dVar instanceof a) || (dVar4 instanceof a)) {
                                            i29 = 5;
                                        }
                                        if (z12) {
                                            i20 = 5;
                                        } else {
                                            i20 = i29;
                                        }
                                        iMin2 = Math.max(i20, iMin2);
                                    }
                                    if (z6) {
                                        iMin2 = Math.min(i18, iMin2);
                                        if (z10 || z12 || !(dVar == dVar5 || dVar4 == dVar5)) {
                                            i19 = iMin2;
                                        } else {
                                            i19 = 4;
                                        }
                                    } else {
                                        i19 = iMin2;
                                    }
                                    eVar2.e(iVar4, iVar6, cVar.c(), i19);
                                    eVar2.e(iVar5, iVar3, -cVar2.c(), i19);
                                }
                                if (z6) {
                                    if (iVar == iVar6) {
                                        iC = cVar.c();
                                    } else {
                                        iC = 0;
                                    }
                                    if (iVar6 != iVar) {
                                        eVar2.f(iVar4, iVar, iC, 5);
                                    }
                                }
                                if (z6 && z15 != 0 && i7 == 0 && i14 == 0) {
                                    if (z15 == 0 && i28 == 3) {
                                        eVar2.f(iVar5, iVar4, 0, 8);
                                    } else {
                                        eVar2.f(iVar5, iVar4, 0, 5);
                                    }
                                }
                            } else {
                                z18 = true;
                                z19 = true;
                            }
                            z20 = false;
                            i15 = 4;
                            i16 = 5;
                            if (z18) {
                                z21 = z18;
                                z22 = true;
                            } else {
                                z21 = z18;
                                z22 = true;
                            }
                            if (z19) {
                                if (this.X == 8) {
                                    i29 = 4;
                                }
                                iVar4 = iVarJ3;
                                iVar5 = iVarJ4;
                                iVar6 = iVarJ5;
                                i17 = 8;
                                dVar = dVar3;
                                eVar2 = eVar;
                                eVar2.b(iVar4, iVar6, cVar.c(), f, iVar3, iVar5, cVar2.c(), i29);
                            } else {
                                dVar = dVar3;
                                iVar4 = iVarJ3;
                                iVar5 = iVarJ4;
                                iVar6 = iVarJ5;
                                i17 = 8;
                                eVar2 = eVar;
                            }
                            if (this.X == i17) {
                                return;
                            }
                            if (z21) {
                                if (z6) {
                                    i21 = i16;
                                } else {
                                    i21 = i16;
                                }
                                eVar2.f(iVar4, iVar6, cVar.c(), i21);
                                eVar2.g(iVar5, iVar3, -cVar2.c(), i21);
                                i16 = i21;
                            }
                            if (z6) {
                                iMin2 = i15;
                                i18 = i16;
                                z23 = z22;
                            } else {
                                iMin2 = i15;
                                i18 = i16;
                                z23 = z22;
                            }
                            if (z23) {
                                if (z20) {
                                    if (dVar != dVar5) {
                                        i29 = iMin2;
                                    }
                                    if (dVar instanceof h) {
                                        i29 = 5;
                                    } else {
                                        i29 = 5;
                                    }
                                    if (dVar instanceof a) {
                                        i29 = 5;
                                    } else {
                                        i29 = 5;
                                    }
                                    if (z12) {
                                        i20 = 5;
                                    } else {
                                        i20 = i29;
                                    }
                                    iMin2 = Math.max(i20, iMin2);
                                }
                                if (z6) {
                                    iMin2 = Math.min(i18, iMin2);
                                    if (z10) {
                                        i19 = iMin2;
                                    } else {
                                        i19 = iMin2;
                                    }
                                } else {
                                    i19 = iMin2;
                                }
                                eVar2.e(iVar4, iVar6, cVar.c(), i19);
                                eVar2.e(iVar5, iVar3, -cVar2.c(), i19);
                            }
                            if (z6) {
                                if (iVar == iVar6) {
                                    iC = cVar.c();
                                } else {
                                    iC = 0;
                                }
                                if (iVar6 != iVar) {
                                    eVar2.f(iVar4, iVar, iC, 5);
                                }
                            }
                            if (z6) {
                                if (z15 == 0) {
                                    eVar2.f(iVar5, iVar4, 0, 5);
                                } else {
                                    eVar2.f(iVar5, iVar4, 0, 5);
                                }
                            }
                        }
                    } else {
                        iVar3 = iVarJ6;
                        eVar2.e(iVarJ4, iVar3, -cVar2.c(), 8);
                        if (z6) {
                            eVar2.f(iVarJ3, iVar, 0, 5);
                        }
                    }
                    iVar5 = iVarJ4;
                    z17 = z8;
                } else {
                    iVar5 = iVarJ4;
                    z17 = z8;
                    iVar3 = iVarJ6;
                }
                if (z6 && z17) {
                    int iC2 = cVar2.f10383d != null ? cVar2.c() : 0;
                    if (iVar3 != iVar2) {
                        eVar2.f(iVar2, iVar5, iC2, 5);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMax = Math.max(i24, iMin);
            if (i25 > 0) {
                iMax = Math.min(i25, iMax);
            }
            eVar2.e(iVarJ4, iVarJ3, iMax, 8);
            i14 = i24;
            z15 = false;
            if (z14) {
                c2 = 2;
            } else {
                c2 = 2;
            }
            if (i27 >= c2) {
            }
        }
        if (z9) {
            eVar2.e(iVarJ4, iVarJ3, 0, 3);
            if (i7 > 0) {
                eVar2.f(iVarJ4, iVarJ3, i7, i13);
            }
            if (i8 < Integer.MAX_VALUE) {
                eVar2.g(iVarJ4, iVarJ3, i8, i13);
            }
        } else {
            eVar2.e(iVarJ4, iVarJ3, iMin, i13);
        }
        z8 = z8;
        z15 = z25;
        i14 = i24;
        if (z14) {
            c2 = 2;
        } else {
            c2 = 2;
        }
        if (i27 >= c2) {
        }
    }

    public final void d(ConstraintAnchor$Type constraintAnchor$Type, d dVar, ConstraintAnchor$Type constraintAnchor$Type2, int i3) {
        boolean z4;
        ConstraintAnchor$Type constraintAnchor$Type3 = ConstraintAnchor$Type.f1154h;
        ConstraintAnchor$Type constraintAnchor$Type4 = ConstraintAnchor$Type.f1153g;
        ConstraintAnchor$Type constraintAnchor$Type5 = ConstraintAnchor$Type.f1148a;
        ConstraintAnchor$Type constraintAnchor$Type6 = ConstraintAnchor$Type.f1149b;
        ConstraintAnchor$Type constraintAnchor$Type7 = ConstraintAnchor$Type.f1150c;
        ConstraintAnchor$Type constraintAnchor$Type8 = ConstraintAnchor$Type.f1151d;
        ConstraintAnchor$Type constraintAnchor$Type9 = ConstraintAnchor$Type.f;
        if (constraintAnchor$Type == constraintAnchor$Type9) {
            if (constraintAnchor$Type2 != constraintAnchor$Type9) {
                if (constraintAnchor$Type2 == constraintAnchor$Type5 || constraintAnchor$Type2 == constraintAnchor$Type7) {
                    d(constraintAnchor$Type5, dVar, constraintAnchor$Type2, 0);
                    d(constraintAnchor$Type7, dVar, constraintAnchor$Type2, 0);
                    h(constraintAnchor$Type9).a(dVar.h(constraintAnchor$Type2), 0);
                    return;
                } else {
                    if (constraintAnchor$Type2 == constraintAnchor$Type6 || constraintAnchor$Type2 == constraintAnchor$Type8) {
                        d(constraintAnchor$Type6, dVar, constraintAnchor$Type2, 0);
                        d(constraintAnchor$Type8, dVar, constraintAnchor$Type2, 0);
                        h(constraintAnchor$Type9).a(dVar.h(constraintAnchor$Type2), 0);
                        return;
                    }
                    return;
                }
            }
            c cVarH = h(constraintAnchor$Type5);
            c cVarH2 = h(constraintAnchor$Type7);
            c cVarH3 = h(constraintAnchor$Type6);
            c cVarH4 = h(constraintAnchor$Type8);
            boolean z6 = true;
            if ((cVarH == null || !cVarH.f()) && (cVarH2 == null || !cVarH2.f())) {
                d(constraintAnchor$Type5, dVar, constraintAnchor$Type5, 0);
                d(constraintAnchor$Type7, dVar, constraintAnchor$Type7, 0);
                z4 = true;
            } else {
                z4 = false;
            }
            if ((cVarH3 == null || !cVarH3.f()) && (cVarH4 == null || !cVarH4.f())) {
                d(constraintAnchor$Type6, dVar, constraintAnchor$Type6, 0);
                d(constraintAnchor$Type8, dVar, constraintAnchor$Type8, 0);
            } else {
                z6 = false;
            }
            if (z4 && z6) {
                h(constraintAnchor$Type9).a(dVar.h(constraintAnchor$Type9), 0);
                return;
            } else if (z4) {
                h(constraintAnchor$Type4).a(dVar.h(constraintAnchor$Type4), 0);
                return;
            } else {
                if (z6) {
                    h(constraintAnchor$Type3).a(dVar.h(constraintAnchor$Type3), 0);
                    return;
                }
                return;
            }
        }
        if (constraintAnchor$Type == constraintAnchor$Type4 && (constraintAnchor$Type2 == constraintAnchor$Type5 || constraintAnchor$Type2 == constraintAnchor$Type7)) {
            c cVarH5 = h(constraintAnchor$Type5);
            c cVarH6 = dVar.h(constraintAnchor$Type2);
            c cVarH7 = h(constraintAnchor$Type7);
            cVarH5.a(cVarH6, 0);
            cVarH7.a(cVarH6, 0);
            h(constraintAnchor$Type4).a(cVarH6, 0);
            return;
        }
        if (constraintAnchor$Type == constraintAnchor$Type3 && (constraintAnchor$Type2 == constraintAnchor$Type6 || constraintAnchor$Type2 == constraintAnchor$Type8)) {
            c cVarH8 = dVar.h(constraintAnchor$Type2);
            h(constraintAnchor$Type6).a(cVarH8, 0);
            h(constraintAnchor$Type8).a(cVarH8, 0);
            h(constraintAnchor$Type3).a(cVarH8, 0);
            return;
        }
        if (constraintAnchor$Type == constraintAnchor$Type4 && constraintAnchor$Type2 == constraintAnchor$Type4) {
            h(constraintAnchor$Type5).a(dVar.h(constraintAnchor$Type5), 0);
            h(constraintAnchor$Type7).a(dVar.h(constraintAnchor$Type7), 0);
            h(constraintAnchor$Type4).a(dVar.h(constraintAnchor$Type2), 0);
            return;
        }
        if (constraintAnchor$Type == constraintAnchor$Type3 && constraintAnchor$Type2 == constraintAnchor$Type3) {
            h(constraintAnchor$Type6).a(dVar.h(constraintAnchor$Type6), 0);
            h(constraintAnchor$Type8).a(dVar.h(constraintAnchor$Type8), 0);
            h(constraintAnchor$Type3).a(dVar.h(constraintAnchor$Type2), 0);
            return;
        }
        c cVarH9 = h(constraintAnchor$Type);
        c cVarH10 = dVar.h(constraintAnchor$Type2);
        if (cVarH9.g(cVarH10)) {
            ConstraintAnchor$Type constraintAnchor$Type10 = ConstraintAnchor$Type.f1152e;
            if (constraintAnchor$Type == constraintAnchor$Type10) {
                c cVarH11 = h(constraintAnchor$Type6);
                c cVarH12 = h(constraintAnchor$Type8);
                if (cVarH11 != null) {
                    cVarH11.h();
                }
                if (cVarH12 != null) {
                    cVarH12.h();
                }
                i3 = 0;
            } else if (constraintAnchor$Type == constraintAnchor$Type6 || constraintAnchor$Type == constraintAnchor$Type8) {
                c cVarH13 = h(constraintAnchor$Type10);
                if (cVarH13 != null) {
                    cVarH13.h();
                }
                c cVarH14 = h(constraintAnchor$Type9);
                if (cVarH14.f10383d != cVarH10) {
                    cVarH14.h();
                }
                c cVarD = h(constraintAnchor$Type).d();
                c cVarH15 = h(constraintAnchor$Type3);
                if (cVarH15.f()) {
                    cVarD.h();
                    cVarH15.h();
                }
            } else if (constraintAnchor$Type == constraintAnchor$Type5 || constraintAnchor$Type == constraintAnchor$Type7) {
                c cVarH16 = h(constraintAnchor$Type9);
                if (cVarH16.f10383d != cVarH10) {
                    cVarH16.h();
                }
                c cVarD2 = h(constraintAnchor$Type).d();
                c cVarH17 = h(constraintAnchor$Type4);
                if (cVarH17.f()) {
                    cVarD2.h();
                    cVarH17.h();
                }
            }
            cVarH9.a(cVarH10, i3);
        }
    }

    public final void e(c cVar, c cVar2, int i3) {
        if (cVar.f10381b == this) {
            d(cVar.f10382c, cVar2.f10381b, cVar2.f10382c, i3);
        }
    }

    public void f(d dVar, HashMap map) {
        this.f10398h = dVar.f10398h;
        this.f10399i = dVar.f10399i;
        this.f10400j = dVar.f10400j;
        this.f10401k = dVar.f10401k;
        int[] iArr = dVar.f10402l;
        int i3 = iArr[0];
        int[] iArr2 = this.f10402l;
        iArr2[0] = i3;
        iArr2[1] = iArr[1];
        this.m = dVar.m;
        this.f10403n = dVar.f10403n;
        this.f10405p = dVar.f10405p;
        this.f10406q = dVar.f10406q;
        this.f10407r = dVar.f10407r;
        this.f10408s = dVar.f10408s;
        this.f10409t = dVar.f10409t;
        int[] iArr3 = dVar.f10410u;
        this.f10410u = Arrays.copyOf(iArr3, iArr3.length);
        this.f10411v = dVar.f10411v;
        this.f10412w = dVar.f10412w;
        this.f10413x = dVar.f10413x;
        this.f10414y.h();
        this.f10415z.h();
        this.A.h();
        this.B.h();
        this.C.h();
        this.D.h();
        this.E.h();
        this.F.h();
        this.J = (ConstraintWidget$DimensionBehaviour[]) Arrays.copyOf(this.J, 2);
        this.K = this.K == null ? null : (d) map.get(dVar.K);
        this.L = dVar.L;
        this.M = dVar.M;
        this.N = dVar.N;
        this.O = dVar.O;
        this.P = dVar.P;
        this.Q = dVar.Q;
        this.R = dVar.R;
        this.S = dVar.S;
        this.T = dVar.T;
        this.U = dVar.U;
        this.V = dVar.V;
        this.W = dVar.W;
        this.X = dVar.X;
        this.Y = dVar.Y;
        this.Z = dVar.Z;
        this.f10387a0 = dVar.f10387a0;
        float[] fArr = dVar.f10389b0;
        float f = fArr[0];
        float[] fArr2 = this.f10389b0;
        fArr2[0] = f;
        fArr2[1] = fArr[1];
        d[] dVarArr = dVar.f10391c0;
        d dVar2 = dVarArr[0];
        d[] dVarArr2 = this.f10391c0;
        dVarArr2[0] = dVar2;
        dVarArr2[1] = dVarArr[1];
        d[] dVarArr3 = dVar.f10393d0;
        d dVar3 = dVarArr3[0];
        d[] dVarArr4 = this.f10393d0;
        dVarArr4[0] = dVar3;
        dVarArr4[1] = dVarArr3[1];
        d dVar4 = dVar.f10395e0;
        this.f10395e0 = dVar4 == null ? null : (d) map.get(dVar4);
        d dVar5 = dVar.f10396f0;
        this.f10396f0 = dVar5 != null ? (d) map.get(dVar5) : null;
    }

    public final void g(t.e eVar) {
        eVar.j(this.f10414y);
        eVar.j(this.f10415z);
        eVar.j(this.A);
        eVar.j(this.B);
        if (this.R > 0) {
            eVar.j(this.C);
        }
    }

    public c h(ConstraintAnchor$Type constraintAnchor$Type) {
        switch (constraintAnchor$Type.ordinal()) {
            case 0:
                return null;
            case 1:
                return this.f10414y;
            case 2:
                return this.f10415z;
            case 3:
                return this.A;
            case 4:
                return this.B;
            case 5:
                return this.C;
            case 6:
                return this.F;
            case 7:
                return this.D;
            case 8:
                return this.E;
            default:
                throw new AssertionError(constraintAnchor$Type.name());
        }
    }

    public final ConstraintWidget$DimensionBehaviour i(int i3) {
        if (i3 == 0) {
            return this.J[0];
        }
        if (i3 == 1) {
            return this.J[1];
        }
        return null;
    }

    public final int j() {
        if (this.X == 8) {
            return 0;
        }
        return this.M;
    }

    public final d k(int i3) {
        c cVar;
        c cVar2;
        if (i3 != 0) {
            if (i3 == 1 && (cVar2 = (cVar = this.B).f10383d) != null && cVar2.f10383d == cVar) {
                return cVar2.f10381b;
            }
            return null;
        }
        c cVar3 = this.A;
        c cVar4 = cVar3.f10383d;
        if (cVar4 == null || cVar4.f10383d != cVar3) {
            return null;
        }
        return cVar4.f10381b;
    }

    public final d l(int i3) {
        c cVar;
        c cVar2;
        if (i3 != 0) {
            if (i3 == 1 && (cVar2 = (cVar = this.f10415z).f10383d) != null && cVar2.f10383d == cVar) {
                return cVar2.f10381b;
            }
            return null;
        }
        c cVar3 = this.f10414y;
        c cVar4 = cVar3.f10383d;
        if (cVar4 == null || cVar4.f10383d != cVar3) {
            return null;
        }
        return cVar4.f10381b;
    }

    public final int m() {
        if (this.X == 8) {
            return 0;
        }
        return this.L;
    }

    public final int n() {
        d dVar = this.K;
        return (dVar == null || !(dVar instanceof e)) ? this.P : ((e) dVar).f10421m0 + this.P;
    }

    public final int o() {
        d dVar = this.K;
        return (dVar == null || !(dVar instanceof e)) ? this.Q : ((e) dVar).f10422n0 + this.Q;
    }

    public final void p(ConstraintAnchor$Type constraintAnchor$Type, d dVar, ConstraintAnchor$Type constraintAnchor$Type2, int i3, int i6) {
        h(constraintAnchor$Type).b(dVar.h(constraintAnchor$Type2), i3, i6, true);
    }

    public final boolean q(int i3) {
        c cVar;
        c cVar2;
        int i6 = i3 * 2;
        c[] cVarArr = this.G;
        c cVar3 = cVarArr[i6];
        c cVar4 = cVar3.f10383d;
        return (cVar4 == null || cVar4.f10383d == cVar3 || (cVar2 = (cVar = cVarArr[i6 + 1]).f10383d) == null || cVar2.f10383d != cVar) ? false : true;
    }

    public final boolean r() {
        c cVar = this.f10414y;
        c cVar2 = cVar.f10383d;
        if (cVar2 != null && cVar2.f10383d == cVar) {
            return true;
        }
        c cVar3 = this.A;
        c cVar4 = cVar3.f10383d;
        return cVar4 != null && cVar4.f10383d == cVar3;
    }

    public final boolean s() {
        c cVar = this.f10415z;
        c cVar2 = cVar.f10383d;
        if (cVar2 != null && cVar2.f10383d == cVar) {
            return true;
        }
        c cVar3 = this.B;
        c cVar4 = cVar3.f10383d;
        return cVar4 != null && cVar4.f10383d == cVar3;
    }

    public void t() {
        this.f10414y.h();
        this.f10415z.h();
        this.A.h();
        this.B.h();
        this.C.h();
        this.D.h();
        this.E.h();
        this.F.h();
        this.K = null;
        this.f10411v = 0.0f;
        this.L = 0;
        this.M = 0;
        this.N = 0.0f;
        this.O = -1;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = 0.5f;
        this.V = 0.5f;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.J;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1156a;
        constraintWidget$DimensionBehaviourArr[0] = constraintWidget$DimensionBehaviour;
        constraintWidget$DimensionBehaviourArr[1] = constraintWidget$DimensionBehaviour;
        this.W = null;
        this.X = 0;
        this.Z = 0;
        this.f10387a0 = 0;
        float[] fArr = this.f10389b0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f10398h = -1;
        this.f10399i = -1;
        int[] iArr = this.f10410u;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f10400j = 0;
        this.f10401k = 0;
        this.f10404o = 1.0f;
        this.f10407r = 1.0f;
        this.f10403n = Integer.MAX_VALUE;
        this.f10406q = Integer.MAX_VALUE;
        this.m = 0;
        this.f10405p = 0;
        this.f10408s = -1;
        this.f10409t = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        boolean[] zArr2 = this.I;
        zArr2[0] = false;
        zArr2[1] = false;
    }

    public String toString() {
        StringBuilder sbQ = n.q("");
        sbQ.append(this.Y != null ? n.m(new StringBuilder("id: "), this.Y, " ") : "");
        sbQ.append("(");
        sbQ.append(this.P);
        sbQ.append(", ");
        sbQ.append(this.Q);
        sbQ.append(") - (");
        sbQ.append(this.L);
        sbQ.append(" x ");
        return n.l(sbQ, this.M, ")");
    }

    public final void u() {
        d dVar = this.K;
        if (dVar != null && (dVar instanceof e)) {
            ((e) dVar).getClass();
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((c) arrayList.get(i3)).h();
        }
    }

    public void v(u uVar) {
        this.f10414y.i();
        this.f10415z.i();
        this.A.i();
        this.B.i();
        this.C.i();
        this.F.i();
        this.D.i();
        this.E.i();
    }

    public final void w(int i3) {
        this.M = i3;
        int i6 = this.T;
        if (i3 < i6) {
            this.M = i6;
        }
    }

    public final void x(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour) {
        this.J[0] = constraintWidget$DimensionBehaviour;
    }

    public final void y(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour) {
        this.J[1] = constraintWidget$DimensionBehaviour;
    }

    public final void z(int i3) {
        this.L = i3;
        int i6 = this.S;
        if (i3 < i6) {
            this.L = i6;
        }
    }
}
