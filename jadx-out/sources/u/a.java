package u;

import a3.n;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i {
    public int i0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f10363j0 = true;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f10364k0 = 0;

    @Override // u.d
    public final void a(t.e eVar) {
        boolean z4;
        int i3;
        c[] cVarArr = this.G;
        c cVar = this.f10414y;
        cVarArr[0] = cVar;
        int i6 = 2;
        c cVar2 = this.f10415z;
        cVarArr[2] = cVar2;
        c cVar3 = this.A;
        cVarArr[1] = cVar3;
        c cVar4 = this.B;
        cVarArr[3] = cVar4;
        for (c cVar5 : cVarArr) {
            cVar5.f10385g = eVar.j(cVar5);
        }
        int i7 = this.i0;
        if (i7 < 0 || i7 >= 4) {
            return;
        }
        c cVar6 = cVarArr[i7];
        int i8 = 0;
        while (true) {
            if (i8 >= this.f10466h0) {
                z4 = false;
                break;
            }
            d dVar = this.f10465g0[i8];
            if (this.f10363j0 || dVar.b()) {
                int i9 = this.i0;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
                if (((i9 == 0 || i9 == 1) && dVar.J[0] == constraintWidget$DimensionBehaviour && dVar.f10414y.f10383d != null && dVar.A.f10383d != null) || ((i9 == 2 || i9 == 3) && dVar.J[1] == constraintWidget$DimensionBehaviour && dVar.f10415z.f10383d != null && dVar.B.f10383d != null)) {
                    z4 = true;
                    break;
                }
            }
            i8++;
        }
        boolean z6 = cVar.e() || cVar3.e();
        boolean z7 = cVar2.e() || cVar4.e();
        int i10 = !(!z4 && (((i3 = this.i0) == 0 && z6) || ((i3 == 2 && z7) || ((i3 == 1 && z6) || (i3 == 3 && z7))))) ? 4 : 5;
        int i11 = 0;
        while (i11 < this.f10466h0) {
            d dVar2 = this.f10465g0[i11];
            if (this.f10363j0 || dVar2.b()) {
                t.i iVarJ = eVar.j(dVar2.G[this.i0]);
                c[] cVarArr2 = dVar2.G;
                int i12 = this.i0;
                c cVar7 = cVarArr2[i12];
                cVar7.f10385g = iVarJ;
                c cVar8 = cVar7.f10383d;
                int i13 = (cVar8 == null || cVar8.f10381b != this) ? 0 : cVar7.f10384e;
                if (i12 == 0 || i12 == i6) {
                    t.i iVar = cVar6.f10385g;
                    int i14 = this.f10364k0 - i13;
                    t.c cVarK = eVar.k();
                    t.i iVarL = eVar.l();
                    iVarL.f10182d = 0;
                    cVarK.c(iVar, iVarJ, iVarL, i14);
                    eVar.c(cVarK);
                } else {
                    t.i iVar2 = cVar6.f10385g;
                    int i15 = this.f10364k0 + i13;
                    t.c cVarK2 = eVar.k();
                    t.i iVarL2 = eVar.l();
                    iVarL2.f10182d = 0;
                    cVarK2.b(iVar2, iVarJ, iVarL2, i15);
                    eVar.c(cVarK2);
                }
                eVar.e(cVar6.f10385g, iVarJ, this.f10364k0 + i13, i10);
            }
            i11++;
            i6 = 2;
        }
        int i16 = this.i0;
        if (i16 == 0) {
            eVar.e(cVar3.f10385g, cVar.f10385g, 0, 8);
            eVar.e(cVar.f10385g, this.K.A.f10385g, 0, 4);
            eVar.e(cVar.f10385g, this.K.f10414y.f10385g, 0, 0);
            return;
        }
        if (i16 == 1) {
            eVar.e(cVar.f10385g, cVar3.f10385g, 0, 8);
            eVar.e(cVar.f10385g, this.K.f10414y.f10385g, 0, 4);
            eVar.e(cVar.f10385g, this.K.A.f10385g, 0, 0);
        } else if (i16 == 2) {
            eVar.e(cVar4.f10385g, cVar2.f10385g, 0, 8);
            eVar.e(cVar2.f10385g, this.K.B.f10385g, 0, 4);
            eVar.e(cVar2.f10385g, this.K.f10415z.f10385g, 0, 0);
        } else if (i16 == 3) {
            eVar.e(cVar2.f10385g, cVar4.f10385g, 0, 8);
            eVar.e(cVar2.f10385g, this.K.f10415z.f10385g, 0, 4);
            eVar.e(cVar2.f10385g, this.K.B.f10385g, 0, 0);
        }
    }

    @Override // u.d
    public final boolean b() {
        return true;
    }

    @Override // u.i, u.d
    public final void f(d dVar, HashMap map) {
        super.f(dVar, map);
        a aVar = (a) dVar;
        this.i0 = aVar.i0;
        this.f10363j0 = aVar.f10363j0;
        this.f10364k0 = aVar.f10364k0;
    }

    @Override // u.d
    public final String toString() {
        String strM = n.m(new StringBuilder("[Barrier] "), this.Y, " {");
        for (int i3 = 0; i3 < this.f10466h0; i3++) {
            d dVar = this.f10465g0[i3];
            if (i3 > 0) {
                strM = n.y(strM, ", ");
            }
            StringBuilder sbQ = n.q(strM);
            sbQ.append(dVar.Y);
            strM = sbQ.toString();
        }
        return n.y(strM, "}");
    }
}
