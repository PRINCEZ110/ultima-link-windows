package u;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i {
    public d[] Q0;
    public int i0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f10445j0 = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f10446k0 = 0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f10447l0 = 0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f10448m0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f10449n0 = 0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f10450o0 = false;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f10451p0 = 0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f10452q0 = 0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final v.b f10453r0 = new v.b();

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public androidx.constraintlayout.widget.d f10454s0 = null;
    public int t0 = -1;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f10455u0 = -1;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f10456v0 = -1;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f10457w0 = -1;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f10458x0 = -1;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f10459y0 = -1;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public float f10460z0 = 0.5f;
    public float A0 = 0.5f;
    public float B0 = 0.5f;
    public float C0 = 0.5f;
    public float D0 = 0.5f;
    public float E0 = 0.5f;
    public int F0 = 0;
    public int G0 = 0;
    public int H0 = 2;
    public int I0 = 2;
    public int J0 = 0;
    public int K0 = -1;
    public int L0 = 0;
    public final ArrayList M0 = new ArrayList();
    public d[] N0 = null;
    public d[] O0 = null;
    public int[] P0 = null;
    public int R0 = 0;

    @Override // u.i
    public final void D() {
        for (int i3 = 0; i3 < this.f10466h0; i3++) {
            d dVar = this.f10465g0[i3];
        }
    }

    public final int E(d dVar, int i3) {
        d dVar2;
        if (dVar == null) {
            return 0;
        }
        if (dVar.J[1] == ConstraintWidget$DimensionBehaviour.f1158c) {
            int i6 = dVar.f10401k;
            if (i6 == 0) {
                return 0;
            }
            if (i6 == 2) {
                int i7 = (int) (dVar.f10407r * i3);
                if (i7 != dVar.j()) {
                    G(dVar, dVar.J[0], dVar.m(), ConstraintWidget$DimensionBehaviour.f1156a, i7);
                }
                return i7;
            }
            dVar2 = dVar;
            if (i6 == 1) {
                return dVar2.j();
            }
            if (i6 == 3) {
                return (int) ((dVar2.m() * dVar2.N) + 0.5f);
            }
        } else {
            dVar2 = dVar;
        }
        return dVar2.j();
    }

    public final int F(d dVar, int i3) {
        d dVar2;
        if (dVar == null) {
            return 0;
        }
        if (dVar.J[0] == ConstraintWidget$DimensionBehaviour.f1158c) {
            int i6 = dVar.f10400j;
            if (i6 == 0) {
                return 0;
            }
            if (i6 == 2) {
                int i7 = (int) (dVar.f10404o * i3);
                if (i7 != dVar.m()) {
                    G(dVar, ConstraintWidget$DimensionBehaviour.f1156a, i7, dVar.J[1], dVar.j());
                }
                return i7;
            }
            dVar2 = dVar;
            if (i6 == 1) {
                return dVar2.m();
            }
            if (i6 == 3) {
                return (int) ((dVar2.j() * dVar2.N) + 0.5f);
            }
        } else {
            dVar2 = dVar;
        }
        return dVar2.m();
    }

    public final void G(d dVar, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i3, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i6) {
        androidx.constraintlayout.widget.d dVar2;
        d dVar3;
        while (true) {
            dVar2 = this.f10454s0;
            if (dVar2 != null || (dVar3 = this.K) == null) {
                break;
            } else {
                this.f10454s0 = ((e) dVar3).f10418j0;
            }
        }
        v.b bVar = this.f10453r0;
        bVar.f10605a = constraintWidget$DimensionBehaviour;
        bVar.f10606b = constraintWidget$DimensionBehaviour2;
        bVar.f10607c = i3;
        bVar.f10608d = i6;
        dVar2.a(dVar, bVar);
        dVar.z(bVar.f10609e);
        dVar.w(bVar.f);
        dVar.f10412w = bVar.f10611h;
        int i7 = bVar.f10610g;
        dVar.R = i7;
        dVar.f10412w = i7 > 0;
    }

    @Override // u.d
    public final void a(t.e eVar) {
        d dVar;
        super.a(eVar);
        d dVar2 = this.K;
        boolean z4 = dVar2 != null ? ((e) dVar2).f10419k0 : false;
        int i3 = this.J0;
        ArrayList arrayList = this.M0;
        if (i3 != 0) {
            if (i3 == 1) {
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    ((f) arrayList.get(i6)).b(i6, z4, i6 == size + (-1));
                    i6++;
                }
            } else if (i3 == 2 && this.P0 != null && this.O0 != null && this.N0 != null) {
                for (int i7 = 0; i7 < this.R0; i7++) {
                    this.Q0[i7].u();
                }
                int[] iArr = this.P0;
                int i8 = iArr[0];
                int i9 = iArr[1];
                d dVar3 = null;
                for (int i10 = 0; i10 < i8; i10++) {
                    d dVar4 = this.O0[z4 ? (i8 - i10) - 1 : i10];
                    if (dVar4 != null) {
                        c cVar = dVar4.f10414y;
                        if (dVar4.X != 8) {
                            if (i10 == 0) {
                                dVar4.e(cVar, this.f10414y, this.f10448m0);
                                dVar4.Z = this.t0;
                                dVar4.U = this.f10460z0;
                            }
                            if (i10 == i8 - 1) {
                                dVar4.e(dVar4.A, this.A, this.f10449n0);
                            }
                            if (i10 > 0) {
                                dVar4.e(cVar, dVar3.A, this.F0);
                                dVar3.e(dVar3.A, cVar, 0);
                            }
                            dVar3 = dVar4;
                        }
                    }
                }
                for (int i11 = 0; i11 < i9; i11++) {
                    d dVar5 = this.N0[i11];
                    if (dVar5 != null) {
                        c cVar2 = dVar5.f10415z;
                        if (dVar5.X != 8) {
                            if (i11 == 0) {
                                dVar5.e(cVar2, this.f10415z, this.i0);
                                dVar5.f10387a0 = this.f10455u0;
                                dVar5.V = this.A0;
                            }
                            if (i11 == i9 - 1) {
                                dVar5.e(dVar5.B, this.B, this.f10445j0);
                            }
                            if (i11 > 0) {
                                dVar5.e(cVar2, dVar3.B, this.G0);
                                dVar3.e(dVar3.B, cVar2, 0);
                            }
                            dVar3 = dVar5;
                        }
                    }
                }
                for (int i12 = 0; i12 < i8; i12++) {
                    for (int i13 = 0; i13 < i9; i13++) {
                        int i14 = (i13 * i8) + i12;
                        if (this.L0 == 1) {
                            i14 = (i12 * i9) + i13;
                        }
                        d[] dVarArr = this.Q0;
                        if (i14 < dVarArr.length && (dVar = dVarArr[i14]) != null && dVar.X != 8) {
                            d dVar6 = this.O0[i12];
                            d dVar7 = this.N0[i13];
                            if (dVar != dVar6) {
                                dVar.e(dVar.f10414y, dVar6.f10414y, 0);
                                dVar.e(dVar.A, dVar6.A, 0);
                            }
                            if (dVar != dVar7) {
                                dVar.e(dVar.f10415z, dVar7.f10415z, 0);
                                dVar.e(dVar.B, dVar7.B, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((f) arrayList.get(0)).b(0, z4, true);
        }
        this.f10450o0 = false;
    }

    @Override // u.i, u.d
    public final void f(d dVar, HashMap map) {
        super.f(dVar, map);
        g gVar = (g) dVar;
        this.t0 = gVar.t0;
        this.f10455u0 = gVar.f10455u0;
        this.f10456v0 = gVar.f10456v0;
        this.f10457w0 = gVar.f10457w0;
        this.f10458x0 = gVar.f10458x0;
        this.f10459y0 = gVar.f10459y0;
        this.f10460z0 = gVar.f10460z0;
        this.A0 = gVar.A0;
        this.B0 = gVar.B0;
        this.C0 = gVar.C0;
        this.D0 = gVar.D0;
        this.E0 = gVar.E0;
        this.F0 = gVar.F0;
        this.G0 = gVar.G0;
        this.H0 = gVar.H0;
        this.I0 = gVar.I0;
        this.J0 = gVar.J0;
        this.K0 = gVar.K0;
        this.L0 = gVar.L0;
    }
}
