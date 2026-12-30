package u;

import androidx.appcompat.app.u0;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.emoji2.text.u;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ArrayList f10416g0 = new ArrayList();

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final u0 f10417h0 = new u0(this);
    public final v.e i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public androidx.constraintlayout.widget.d f10418j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f10419k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final t.e f10420l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f10421m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f10422n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f10423o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f10424p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public b[] f10425q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public b[] f10426r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f10427s0;
    public boolean t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f10428u0;

    public e() {
        v.e eVar = new v.e();
        eVar.f10617b = true;
        eVar.f10618c = true;
        eVar.f10620e = new ArrayList();
        new ArrayList();
        eVar.f = null;
        eVar.f10621g = new v.b();
        eVar.f10622h = new ArrayList();
        eVar.f10616a = this;
        eVar.f10619d = this;
        this.i0 = eVar;
        this.f10418j0 = null;
        this.f10419k0 = false;
        this.f10420l0 = new t.e();
        this.f10423o0 = 0;
        this.f10424p0 = 0;
        this.f10425q0 = new b[4];
        this.f10426r0 = new b[4];
        this.f10427s0 = 263;
        this.t0 = false;
        this.f10428u0 = false;
    }

    @Override // u.d
    public final void A(boolean z4, boolean z6) {
        super.A(z4, z6);
        int size = this.f10416g0.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((d) this.f10416g0.get(i3)).A(z4, z6);
        }
    }

    public final void C(d dVar, int i3) {
        if (i3 == 0) {
            int i6 = this.f10423o0 + 1;
            b[] bVarArr = this.f10426r0;
            if (i6 >= bVarArr.length) {
                this.f10426r0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.f10426r0;
            int i7 = this.f10423o0;
            bVarArr2[i7] = new b(dVar, 0, this.f10419k0);
            this.f10423o0 = i7 + 1;
            return;
        }
        if (i3 == 1) {
            int i8 = this.f10424p0 + 1;
            b[] bVarArr3 = this.f10425q0;
            if (i8 >= bVarArr3.length) {
                this.f10425q0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.f10425q0;
            int i9 = this.f10424p0;
            bVarArr4[i9] = new b(dVar, 1, this.f10419k0);
            this.f10424p0 = i9 + 1;
        }
    }

    public final void D(t.e eVar) {
        int i3;
        int i6;
        a(eVar);
        int size = this.f10416g0.size();
        char c2 = 0;
        int i7 = 0;
        boolean z4 = false;
        while (true) {
            i3 = 1;
            if (i7 >= size) {
                break;
            }
            d dVar = (d) this.f10416g0.get(i7);
            boolean[] zArr = dVar.I;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar instanceof a) {
                z4 = true;
            }
            i7++;
        }
        if (z4) {
            for (int i8 = 0; i8 < size; i8++) {
                d dVar2 = (d) this.f10416g0.get(i8);
                if (dVar2 instanceof a) {
                    a aVar = (a) dVar2;
                    for (int i9 = 0; i9 < aVar.f10466h0; i9++) {
                        d dVar3 = aVar.f10465g0[i9];
                        int i10 = aVar.i0;
                        if (i10 == 0 || i10 == 1) {
                            dVar3.I[0] = true;
                        } else if (i10 == 2 || i10 == 3) {
                            dVar3.I[1] = true;
                        }
                    }
                }
            }
        }
        for (int i11 = 0; i11 < size; i11++) {
            d dVar4 = (d) this.f10416g0.get(i11);
            dVar4.getClass();
            if ((dVar4 instanceof g) || (dVar4 instanceof h)) {
                dVar4.a(eVar);
            }
        }
        int i12 = 0;
        while (i12 < size) {
            d dVar5 = (d) this.f10416g0.get(i12);
            boolean z6 = dVar5 instanceof e;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1157b;
            if (z6) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = dVar5.J;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[c2];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[i3];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.f1156a;
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                    dVar5.x(constraintWidget$DimensionBehaviour4);
                }
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                    dVar5.y(constraintWidget$DimensionBehaviour4);
                }
                dVar5.a(eVar);
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                    dVar5.x(constraintWidget$DimensionBehaviour2);
                }
                if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour) {
                    dVar5.y(constraintWidget$DimensionBehaviour3);
                }
                i6 = i3;
            } else {
                dVar5.f10398h = -1;
                c cVar = dVar5.C;
                c cVar2 = dVar5.B;
                c cVar3 = dVar5.f10415z;
                c cVar4 = dVar5.A;
                c cVar5 = dVar5.f10414y;
                dVar5.f10399i = -1;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = this.J[c2];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.f1159d;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour || dVar5.J[c2] != constraintWidget$DimensionBehaviour6) {
                    i6 = i3;
                } else {
                    int i13 = cVar5.f10384e;
                    i6 = i3;
                    int iM = m() - cVar4.f10384e;
                    cVar5.f10385g = eVar.j(cVar5);
                    cVar4.f10385g = eVar.j(cVar4);
                    eVar.d(cVar5.f10385g, i13);
                    eVar.d(cVar4.f10385g, iM);
                    dVar5.f10398h = 2;
                    dVar5.P = i13;
                    int i14 = iM - i13;
                    dVar5.L = i14;
                    int i15 = dVar5.S;
                    if (i14 < i15) {
                        dVar5.L = i15;
                    }
                }
                if (this.J[i6] != constraintWidget$DimensionBehaviour && dVar5.J[i6] == constraintWidget$DimensionBehaviour6) {
                    int i16 = cVar3.f10384e;
                    int iJ = j() - cVar2.f10384e;
                    cVar3.f10385g = eVar.j(cVar3);
                    cVar2.f10385g = eVar.j(cVar2);
                    eVar.d(cVar3.f10385g, i16);
                    eVar.d(cVar2.f10385g, iJ);
                    if (dVar5.R > 0 || dVar5.X == 8) {
                        t.i iVarJ = eVar.j(cVar);
                        cVar.f10385g = iVarJ;
                        eVar.d(iVarJ, dVar5.R + i16);
                    }
                    dVar5.f10399i = 2;
                    dVar5.Q = i16;
                    int i17 = iJ - i16;
                    dVar5.M = i17;
                    int i18 = dVar5.T;
                    if (i17 < i18) {
                        dVar5.M = i18;
                    }
                }
                if (!(dVar5 instanceof g) && !(dVar5 instanceof h)) {
                    dVar5.a(eVar);
                }
            }
            i12++;
            i3 = i6;
            c2 = 0;
        }
        int i19 = i3;
        if (this.f10423o0 > 0) {
            j.a(this, eVar, 0);
        }
        if (this.f10424p0 > 0) {
            j.a(this, eVar, i19);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean E(int i3, boolean z4) {
        int i6;
        boolean z6;
        int i7;
        boolean z7;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        boolean z8;
        v.e eVar = this.i0;
        ArrayList arrayList = eVar.f10620e;
        e eVar2 = eVar.f10616a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI = eVar2.i(0);
        androidx.constraintlayout.solver.widgets.analyzer.e eVar3 = eVar2.f10394e;
        androidx.constraintlayout.solver.widgets.analyzer.d dVar = eVar2.f10392d;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviourI2 = eVar2.i(1);
        int iN = eVar2.n();
        int iO = eVar2.o();
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1156a;
        if (z4 && (constraintWidget$DimensionBehaviourI == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1157b) || constraintWidget$DimensionBehaviourI2 == constraintWidget$DimensionBehaviour)) {
            int size = arrayList.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    z8 = z4;
                    break;
                }
                Object obj = arrayList.get(i8);
                i8++;
                androidx.constraintlayout.solver.widgets.analyzer.f fVar = (androidx.constraintlayout.solver.widgets.analyzer.f) obj;
                if (fVar.f == i3 && !fVar.k()) {
                    z8 = false;
                    break;
                }
            }
            if (i3 == 0) {
                if (z8 && constraintWidget$DimensionBehaviourI == constraintWidget$DimensionBehaviour) {
                    eVar2.x(constraintWidget$DimensionBehaviour2);
                    eVar2.z(eVar.d(eVar2, 0));
                    dVar.f1190e.d(eVar2.m());
                }
            } else if (z8 && constraintWidget$DimensionBehaviourI2 == constraintWidget$DimensionBehaviour) {
                eVar2.y(constraintWidget$DimensionBehaviour2);
                eVar2.w(eVar.d(eVar2, 1));
                eVar3.f1190e.d(eVar2.j());
            }
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.f1159d;
        if (i3 == 0) {
            i6 = 0;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = eVar2.J[0];
            if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour3) {
                int iM = eVar2.m() + iN;
                dVar.f1193i.d(iM);
                dVar.f1190e.d(iM - iN);
                i7 = 1;
                z6 = true;
            } else {
                z6 = true;
                i7 = i6;
            }
        } else {
            i6 = 0;
            z6 = true;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = eVar2.J[1];
            if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour2 || constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour3) {
                int iJ = eVar2.j() + iO;
                eVar3.f1193i.d(iJ);
                eVar3.f1190e.d(iJ - iO);
                i7 = 1;
            } else {
                i7 = i6;
            }
        }
        eVar.g();
        int size2 = arrayList.size();
        int i9 = i6;
        while (i9 < size2) {
            Object obj2 = arrayList.get(i9);
            i9++;
            androidx.constraintlayout.solver.widgets.analyzer.f fVar2 = (androidx.constraintlayout.solver.widgets.analyzer.f) obj2;
            if (fVar2.f == i3 && (fVar2.f1187b != eVar2 || fVar2.f1191g)) {
                fVar2.e();
            }
        }
        int size3 = arrayList.size();
        int i10 = i6;
        while (i10 < size3) {
            Object obj3 = arrayList.get(i10);
            i10++;
            androidx.constraintlayout.solver.widgets.analyzer.f fVar3 = (androidx.constraintlayout.solver.widgets.analyzer.f) obj3;
            if (fVar3.f == i3 && (i7 != 0 || fVar3.f1187b != eVar2)) {
                if (!fVar3.f1192h.f1180j || !fVar3.f1193i.f1180j || (!(fVar3 instanceof v.c) && !fVar3.f1190e.f1180j)) {
                    z7 = i6;
                    eVar2.x(constraintWidget$DimensionBehaviourI);
                    eVar2.y(constraintWidget$DimensionBehaviourI2);
                    return z7;
                }
            }
        }
        z7 = z6;
        eVar2.x(constraintWidget$DimensionBehaviourI);
        eVar2.y(constraintWidget$DimensionBehaviourI2);
        return z7;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0200 A[PHI: r0 r14
  0x0200: PHI (r0v18 ??) = (r0v17 ??), (r0v20 ??), (r0v20 ??), (r0v20 ??) binds: [B:89:0x01c6, B:98:0x01ea, B:99:0x01ec, B:101:0x01f2] A[DONT_GENERATE, DONT_INLINE]
  0x0200: PHI (r14v5 boolean) = (r14v4 boolean), (r14v7 boolean), (r14v7 boolean), (r14v7 boolean) binds: [B:89:0x01c6, B:98:0x01ea, B:99:0x01ec, B:101:0x01f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:60:0x0105 A[LOOP:3: B:59:0x0103->B:60:0x0105, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0113  */
    /* JADX WARN: Code duplicated, block: B:63:0x011a A[LOOP:5: B:62:0x0118->B:63:0x011a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x018e  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v39 */
    public final void F() {
        boolean z4;
        ?? r17;
        ?? r13;
        boolean[] zArr;
        int i3;
        ?? r3;
        int iMax;
        int iM;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        boolean z6;
        ?? r4;
        int iMax2;
        boolean z7;
        ?? r6;
        ?? r14;
        ?? r7;
        int size;
        int i6;
        ?? r15;
        boolean z8 = false;
        this.P = 0;
        this.Q = 0;
        int iMax3 = Math.max(0, m());
        int iMax4 = Math.max(0, j());
        this.t0 = false;
        this.f10428u0 = false;
        int i7 = this.f10427s0;
        boolean z9 = true;
        boolean z10 = (i7 & 64) == 64 || (i7 & 128) == 128;
        t.e eVar = this.f10420l0;
        eVar.getClass();
        eVar.f = false;
        if (this.f10427s0 != 0 && z10) {
            eVar.f = true;
        }
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = this.J;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
        ArrayList arrayList = this.f10416g0;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.f1157b;
        boolean z11 = constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour4;
        this.f10423o0 = 0;
        this.f10424p0 = 0;
        int size2 = arrayList.size();
        for (int i8 = 0; i8 < size2; i8++) {
            d dVar = (d) this.f10416g0.get(i8);
            if (dVar instanceof e) {
                ((e) dVar).F();
            }
        }
        int i9 = 0;
        boolean z12 = false;
        ?? r16 = 1;
        boolean z13 = z11;
        while (r16 != 0) {
            int i10 = i9 + 1;
            try {
                eVar.r();
                this.f10423o0 = z8 ? 1 : 0;
                this.f10424p0 = z8 ? 1 : 0;
                g(eVar);
                int i11 = z8 ? 1 : 0;
                while (i11 < size2) {
                    z4 = z8;
                    try {
                        ((d) this.f10416g0.get(i11)).g(eVar);
                        i11++;
                        z8 = z4 ? 1 : 0;
                    } catch (Exception e7) {
                        e = e7;
                        r15 = r16;
                        e.printStackTrace();
                        r17 = z9;
                        System.out.println("EXCEPTION : " + e);
                        r13 = r15;
                        zArr = j.f10467a;
                        if (r13 != 0) {
                            zArr[2] = z4;
                            B(eVar);
                            size = this.f10416g0.size();
                            for (i6 = z4 ? 1 : 0; i6 < size; i6++) {
                                ((d) this.f10416g0.get(i6)).B(eVar);
                            }
                        } else {
                            B(eVar);
                            for (i3 = z4 ? 1 : 0; i3 < size2; i3++) {
                                ((d) this.f10416g0.get(i3)).B(eVar);
                            }
                        }
                        if (z13 == 0) {
                            r3 = z4 ? 1 : 0;
                        } else {
                            r3 = z4 ? 1 : 0;
                        }
                        iMax = Math.max(this.S, m());
                        iM = m();
                        constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1156a;
                        r4 = r3;
                        z6 = z12;
                        if (iMax > iM) {
                            z(iMax);
                            this.J[z4 ? 1 : 0] = constraintWidget$DimensionBehaviour;
                            ?? r8 = r17;
                            z6 = r8 == true ? 1 : 0;
                            r4 = r8;
                        }
                        iMax2 = Math.max(this.T, j());
                        r6 = r4;
                        z7 = z6;
                        if (iMax2 > j()) {
                            w(iMax2);
                            this.J[r17] = constraintWidget$DimensionBehaviour;
                            ?? r9 = r17;
                            z7 = r9 == true ? 1 : 0;
                            r6 = r9;
                        }
                        if (z7) {
                            r14 = r6;
                        } else {
                            if (this.J[z4 ? 1 : 0] == constraintWidget$DimensionBehaviour4) {
                                r7 = r17;
                                r6 = r6;
                                z7 = z7;
                            } else {
                                r7 = r17;
                                r6 = r6;
                                z7 = z7;
                            }
                            if (this.J[r7] == constraintWidget$DimensionBehaviour4) {
                                r14 = r6;
                            } else {
                                r14 = r6;
                            }
                        }
                        i9 = i10;
                        z8 = z4 ? 1 : 0;
                        z13 = z13;
                        z9 = true;
                        r16 = r14;
                        z12 = z7;
                    }
                }
                z4 = z8;
                D(eVar);
                try {
                    t.h hVar = eVar.f10163b;
                    if (eVar.f) {
                        int i12 = z4 ? 1 : 0;
                        while (true) {
                            if (i12 >= eVar.f10169i) {
                                for (int i13 = z4 ? 1 : 0; i13 < eVar.f10169i; i13++) {
                                    t.c cVar = eVar.f10166e[i13];
                                    cVar.f10155a.f10183e = cVar.f10156b;
                                }
                                break;
                            }
                            if (!eVar.f10166e[i12].f10159e) {
                                eVar.o(hVar);
                                break;
                            }
                            i12++;
                        }
                    } else {
                        eVar.o(hVar);
                    }
                    boolean z14 = z9;
                    r17 = z14 ? 1 : 0;
                    r13 = z14;
                } catch (Exception e8) {
                    e = e8;
                    r15 = z9;
                    e.printStackTrace();
                    r17 = z9;
                    System.out.println("EXCEPTION : " + e);
                    r13 = r15;
                }
            } catch (Exception e9) {
                e = e9;
                z4 = z8 ? 1 : 0;
                r15 = r16;
            }
            zArr = j.f10467a;
            if (r13 != 0) {
                zArr[2] = z4;
                B(eVar);
                size = this.f10416g0.size();
                while (i6 < size) {
                    ((d) this.f10416g0.get(i6)).B(eVar);
                }
            } else {
                B(eVar);
                while (i3 < size2) {
                    ((d) this.f10416g0.get(i3)).B(eVar);
                }
            }
            if (z13 == 0 && i10 < 8 && zArr[2]) {
                int i14 = z4 ? 1 : 0;
                int iMax5 = i14;
                int iMax6 = iMax5;
                while (i14 < size2) {
                    d dVar2 = (d) this.f10416g0.get(i14);
                    iMax5 = Math.max(iMax5, dVar2.m() + dVar2.P);
                    iMax6 = Math.max(iMax6, dVar2.j() + dVar2.Q);
                    i14++;
                }
                int iMax7 = Math.max(this.S, iMax5);
                int iMax8 = Math.max(this.T, iMax6);
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4 || m() >= iMax7) {
                    r3 = z4 ? 1 : 0;
                    z12 = z12;
                } else {
                    z(iMax7);
                    this.J[z4 ? 1 : 0] = constraintWidget$DimensionBehaviour4;
                    ?? r10 = r17;
                    z12 = r10 == true ? 1 : 0;
                    r3 = r10;
                }
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour4 && j() < iMax8) {
                    w(iMax8);
                    this.J[r17] = constraintWidget$DimensionBehaviour4;
                    r3 = r17;
                    z12 = r3 == true ? 1 : 0;
                }
            } else {
                r3 = z4 ? 1 : 0;
            }
            iMax = Math.max(this.S, m());
            iM = m();
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1156a;
            r4 = r3;
            z6 = z12;
            if (iMax > iM) {
                z(iMax);
                this.J[z4 ? 1 : 0] = constraintWidget$DimensionBehaviour;
                ?? r11 = r17;
                z6 = r11 == true ? 1 : 0;
                r4 = r11;
            }
            iMax2 = Math.max(this.T, j());
            r6 = r4;
            z7 = z6;
            if (iMax2 > j()) {
                w(iMax2);
                this.J[r17] = constraintWidget$DimensionBehaviour;
                ?? r12 = r17;
                z7 = r12 == true ? 1 : 0;
                r6 = r12;
            }
            if (z7) {
                r14 = r6;
            } else {
                if (this.J[z4 ? 1 : 0] == constraintWidget$DimensionBehaviour4 || iMax3 <= 0 || m() <= iMax3) {
                    r7 = r17;
                    r6 = r6;
                    z7 = z7;
                } else {
                    ?? r18 = r17;
                    this.t0 = r18;
                    this.J[z4 ? 1 : 0] = constraintWidget$DimensionBehaviour;
                    z(iMax3);
                    boolean z15 = r18 == true ? 1 : 0;
                    z7 = z15 ? 1 : 0;
                    r6 = z15;
                    r7 = r18;
                }
                if (this.J[r7] == constraintWidget$DimensionBehaviour4 || iMax4 <= 0 || j() <= iMax4) {
                    r14 = r6;
                } else {
                    this.f10428u0 = r7;
                    this.J[r7] = constraintWidget$DimensionBehaviour;
                    w(iMax4);
                    r14 = 1;
                    z7 = true;
                }
            }
            i9 = i10;
            z8 = z4 ? 1 : 0;
            z13 = z13;
            z9 = true;
            r16 = r14;
            z12 = z7;
        }
        boolean z16 = z8 ? 1 : 0;
        this.f10416g0 = arrayList;
        if (z12) {
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = this.J;
            constraintWidget$DimensionBehaviourArr2[z16 ? 1 : 0] = constraintWidget$DimensionBehaviour3;
            constraintWidget$DimensionBehaviourArr2[1] = constraintWidget$DimensionBehaviour2;
        }
        v(eVar.f10171k);
    }

    public final void G() {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        ArrayList arrayList = (ArrayList) this.f10417h0.f422b;
        arrayList.clear();
        int size = this.f10416g0.size();
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = (d) this.f10416g0.get(i3);
            ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = dVar.J;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.f1158c;
            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour3 == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1159d) || (constraintWidget$DimensionBehaviour2 = constraintWidget$DimensionBehaviourArr[1]) == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour) {
                arrayList.add(dVar);
            }
        }
        this.i0.f10617b = true;
    }

    @Override // u.d
    public final void t() {
        this.f10420l0.r();
        this.f10421m0 = 0;
        this.f10422n0 = 0;
        this.f10416g0.clear();
        super.t();
    }

    @Override // u.d
    public final void v(u uVar) {
        super.v(uVar);
        int size = this.f10416g0.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((d) this.f10416g0.get(i3)).v(uVar);
        }
    }
}
