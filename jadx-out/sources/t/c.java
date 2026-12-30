package t;

import a3.n;
import androidx.constraintlayout.solver.SolverVariable$Type;
import androidx.emoji2.text.u;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f10158d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f10155a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10156b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f10157c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10159e = false;

    public c(u uVar) {
        this.f10158d = new a(this, uVar);
    }

    public final void a(e eVar, int i3) {
        this.f10158d.d(eVar.i(i3), 1.0f);
        this.f10158d.d(eVar.i(i3), -1.0f);
    }

    public final void b(i iVar, i iVar2, i iVar3, int i3) {
        boolean z4 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z4 = true;
            }
            this.f10156b = i3;
        }
        if (z4) {
            this.f10158d.d(iVar, 1.0f);
            this.f10158d.d(iVar2, -1.0f);
            this.f10158d.d(iVar3, -1.0f);
        } else {
            this.f10158d.d(iVar, -1.0f);
            this.f10158d.d(iVar2, 1.0f);
            this.f10158d.d(iVar3, 1.0f);
        }
    }

    public final void c(i iVar, i iVar2, i iVar3, int i3) {
        boolean z4 = false;
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z4 = true;
            }
            this.f10156b = i3;
        }
        if (z4) {
            this.f10158d.d(iVar, 1.0f);
            this.f10158d.d(iVar2, -1.0f);
            this.f10158d.d(iVar3, 1.0f);
        } else {
            this.f10158d.d(iVar, -1.0f);
            this.f10158d.d(iVar2, 1.0f);
            this.f10158d.d(iVar3, -1.0f);
        }
    }

    public i d(boolean[] zArr) {
        return e(zArr, null);
    }

    public final i e(boolean[] zArr, i iVar) {
        SolverVariable$Type solverVariable$Type;
        int iF = this.f10158d.f();
        i iVar2 = null;
        float f = 0.0f;
        for (int i3 = 0; i3 < iF; i3++) {
            float fA = this.f10158d.a(i3);
            if (fA < 0.0f) {
                i iVarH = this.f10158d.h(i3);
                if ((zArr == null || !zArr[iVarH.f10180b]) && iVarH != iVar && (((solverVariable$Type = iVarH.f10186i) == SolverVariable$Type.f1144b || solverVariable$Type == SolverVariable$Type.f1145c) && fA < f)) {
                    f = fA;
                    iVar2 = iVarH;
                }
            }
        }
        return iVar2;
    }

    public final void f(i iVar) {
        i iVar2 = this.f10155a;
        if (iVar2 != null) {
            this.f10158d.d(iVar2, -1.0f);
            this.f10155a = null;
        }
        float fC = this.f10158d.c(iVar, true) * (-1.0f);
        this.f10155a = iVar;
        if (fC == 1.0f) {
            return;
        }
        this.f10156b /= fC;
        this.f10158d.i(fC);
    }

    public final void g(i iVar, boolean z4) {
        if (iVar.f) {
            float fE = this.f10158d.e(iVar);
            this.f10156b = (iVar.f10183e * fE) + this.f10156b;
            this.f10158d.c(iVar, z4);
            if (z4) {
                iVar.b(this);
            }
        }
    }

    public void h(c cVar, boolean z4) {
        float fB = this.f10158d.b(cVar, z4);
        this.f10156b = (cVar.f10156b * fB) + this.f10156b;
        if (z4) {
            cVar.f10155a.b(this);
        }
    }

    public String toString() {
        boolean z4;
        String strY = n.y(this.f10155a == null ? "0" : "" + this.f10155a, " = ");
        if (this.f10156b != 0.0f) {
            StringBuilder sbQ = n.q(strY);
            sbQ.append(this.f10156b);
            strY = sbQ.toString();
            z4 = true;
        } else {
            z4 = false;
        }
        int iF = this.f10158d.f();
        for (int i3 = 0; i3 < iF; i3++) {
            i iVarH = this.f10158d.h(i3);
            if (iVarH != null) {
                float fA = this.f10158d.a(i3);
                if (fA != 0.0f) {
                    String string = iVarH.toString();
                    if (z4) {
                        if (fA > 0.0f) {
                            strY = n.y(strY, " + ");
                        } else {
                            strY = n.y(strY, " - ");
                            fA *= -1.0f;
                        }
                    } else if (fA < 0.0f) {
                        strY = n.y(strY, "- ");
                        fA *= -1.0f;
                    }
                    strY = fA == 1.0f ? n.y(strY, string) : strY + fA + " " + string;
                    z4 = true;
                }
            }
        }
        return !z4 ? n.y(strY, "0.0") : strY;
    }
}
