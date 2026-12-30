package u;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h extends d {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f10461g0 = -1.0f;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f10462h0 = -1;
    public int i0 = -1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public c f10463j0 = this.f10415z;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f10464k0 = 0;

    public h() {
        this.H.clear();
        this.H.add(this.f10463j0);
        int length = this.G.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.G[i3] = this.f10463j0;
        }
    }

    @Override // u.d
    public final void B(t.e eVar) {
        if (this.K == null) {
            return;
        }
        c cVar = this.f10463j0;
        eVar.getClass();
        int iM = t.e.m(cVar);
        if (this.f10464k0 == 1) {
            this.P = iM;
            this.Q = 0;
            w(this.K.j());
            z(0);
            return;
        }
        this.P = 0;
        this.Q = iM;
        z(this.K.m());
        w(0);
    }

    public final void C(int i3) {
        if (this.f10464k0 == i3) {
            return;
        }
        this.f10464k0 = i3;
        ArrayList arrayList = this.H;
        arrayList.clear();
        if (this.f10464k0 == 1) {
            this.f10463j0 = this.f10414y;
        } else {
            this.f10463j0 = this.f10415z;
        }
        arrayList.add(this.f10463j0);
        c[] cVarArr = this.G;
        int length = cVarArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            cVarArr[i6] = this.f10463j0;
        }
    }

    @Override // u.d
    public final void a(t.e eVar) {
        e eVar2 = (e) this.K;
        if (eVar2 == null) {
            return;
        }
        c cVarH = eVar2.h(ConstraintAnchor$Type.f1148a);
        c cVarH2 = eVar2.h(ConstraintAnchor$Type.f1150c);
        d dVar = this.K;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1157b;
        boolean z4 = dVar != null && dVar.J[0] == constraintWidget$DimensionBehaviour;
        if (this.f10464k0 == 0) {
            cVarH = eVar2.h(ConstraintAnchor$Type.f1149b);
            cVarH2 = eVar2.h(ConstraintAnchor$Type.f1151d);
            d dVar2 = this.K;
            z4 = dVar2 != null && dVar2.J[1] == constraintWidget$DimensionBehaviour;
        }
        if (this.f10462h0 != -1) {
            t.i iVarJ = eVar.j(this.f10463j0);
            eVar.e(iVarJ, eVar.j(cVarH), this.f10462h0, 8);
            if (z4) {
                eVar.f(eVar.j(cVarH2), iVarJ, 0, 5);
                return;
            }
            return;
        }
        if (this.i0 != -1) {
            t.i iVarJ2 = eVar.j(this.f10463j0);
            t.i iVarJ3 = eVar.j(cVarH2);
            eVar.e(iVarJ2, iVarJ3, -this.i0, 8);
            if (z4) {
                eVar.f(iVarJ2, eVar.j(cVarH), 0, 5);
                eVar.f(iVarJ3, iVarJ2, 0, 5);
                return;
            }
            return;
        }
        if (this.f10461g0 != -1.0f) {
            t.i iVarJ4 = eVar.j(this.f10463j0);
            t.i iVarJ5 = eVar.j(cVarH2);
            float f = this.f10461g0;
            t.c cVarK = eVar.k();
            cVarK.f10158d.d(iVarJ4, -1.0f);
            cVarK.f10158d.d(iVarJ5, f);
            eVar.c(cVarK);
        }
    }

    @Override // u.d
    public final boolean b() {
        return true;
    }

    @Override // u.d
    public final void f(d dVar, HashMap map) {
        super.f(dVar, map);
        h hVar = (h) dVar;
        this.f10461g0 = hVar.f10461g0;
        this.f10462h0 = hVar.f10462h0;
        this.i0 = hVar.i0;
        C(hVar.f10464k0);
    }

    @Override // u.d
    public final c h(ConstraintAnchor$Type constraintAnchor$Type) {
        switch (constraintAnchor$Type.ordinal()) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
            case 3:
                if (this.f10464k0 == 1) {
                    return this.f10463j0;
                }
                break;
            case 2:
            case 4:
                if (this.f10464k0 == 0) {
                    return this.f10463j0;
                }
                break;
        }
        throw new AssertionError(constraintAnchor$Type.name());
    }
}
