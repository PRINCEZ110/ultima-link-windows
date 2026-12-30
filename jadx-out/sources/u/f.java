package u;

import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10429a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f10432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f10433e;
    public c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f10434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10437j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10438k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10443q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ g f10444r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f10430b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10431c = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10439l = 0;
    public int m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10440n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f10441o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10442p = 0;

    public f(g gVar, int i3, c cVar, c cVar2, c cVar3, c cVar4, int i6) {
        this.f10444r = gVar;
        this.f10435h = 0;
        this.f10436i = 0;
        this.f10437j = 0;
        this.f10438k = 0;
        this.f10443q = 0;
        this.f10429a = i3;
        this.f10432d = cVar;
        this.f10433e = cVar2;
        this.f = cVar3;
        this.f10434g = cVar4;
        this.f10435h = gVar.f10448m0;
        this.f10436i = gVar.i0;
        this.f10437j = gVar.f10449n0;
        this.f10438k = gVar.f10445j0;
        this.f10443q = i6;
    }

    public final void a(d dVar) {
        int i3 = this.f10429a;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1158c;
        g gVar = this.f10444r;
        if (i3 == 0) {
            int iF = gVar.F(dVar, this.f10443q);
            if (dVar.J[0] == constraintWidget$DimensionBehaviour) {
                this.f10442p++;
                iF = 0;
            }
            this.f10439l = iF + (dVar.X != 8 ? gVar.F0 : 0) + this.f10439l;
            int iE = gVar.E(dVar, this.f10443q);
            if (this.f10430b == null || this.f10431c < iE) {
                this.f10430b = dVar;
                this.f10431c = iE;
                this.m = iE;
            }
        } else {
            int iF2 = gVar.F(dVar, this.f10443q);
            int iE2 = gVar.E(dVar, this.f10443q);
            if (dVar.J[1] == constraintWidget$DimensionBehaviour) {
                this.f10442p++;
                iE2 = 0;
            }
            this.m = iE2 + (dVar.X != 8 ? gVar.G0 : 0) + this.m;
            if (this.f10430b == null || this.f10431c < iF2) {
                this.f10430b = dVar;
                this.f10431c = iF2;
                this.f10439l = iF2;
            }
        }
        this.f10441o++;
    }

    public final void b(int i3, boolean z4, boolean z6) {
        g gVar;
        int i6;
        d dVar;
        char c2;
        int i7;
        int i8;
        int i9;
        int i10 = this.f10441o;
        int i11 = 0;
        while (true) {
            gVar = this.f10444r;
            if (i11 >= i10 || (i9 = this.f10440n + i11) >= gVar.R0) {
                break;
            }
            d dVar2 = gVar.Q0[i9];
            if (dVar2 != null) {
                dVar2.u();
            }
            i11++;
        }
        if (i10 == 0 || this.f10430b == null) {
            return;
        }
        boolean z7 = z6 && i3 == 0;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = this.f10440n + (z4 ? (i10 - 1) - i14 : i14);
            if (i15 >= gVar.R0) {
                break;
            }
            if (gVar.Q0[i15].X == 0) {
                if (i12 == -1) {
                    i12 = i14;
                }
                i13 = i14;
            }
        }
        if (this.f10429a != 0) {
            d dVar3 = this.f10430b;
            dVar3.Z = gVar.t0;
            c cVar = dVar3.f10414y;
            c cVar2 = dVar3.A;
            int i16 = this.f10435h;
            if (i3 > 0) {
                i16 += gVar.F0;
            }
            if (z4) {
                cVar2.a(this.f, i16);
                if (z6) {
                    cVar.a(this.f10432d, this.f10437j);
                }
                if (i3 > 0) {
                    this.f.f10381b.f10414y.a(cVar2, 0);
                }
            } else {
                cVar.a(this.f10432d, i16);
                if (z6) {
                    cVar2.a(this.f, this.f10437j);
                }
                if (i3 > 0) {
                    this.f10432d.f10381b.A.a(cVar, 0);
                }
            }
            d dVar4 = null;
            int i17 = 0;
            while (i17 < i10) {
                int i18 = this.f10440n + i17;
                if (i18 >= gVar.R0) {
                    return;
                }
                d dVar5 = gVar.Q0[i18];
                if (i17 == 0) {
                    dVar5.e(dVar5.f10415z, this.f10433e, this.f10436i);
                    int i19 = gVar.f10455u0;
                    float f = gVar.A0;
                    if (this.f10440n == 0) {
                        int i20 = gVar.f10457w0;
                        i6 = -1;
                        if (i20 != -1) {
                            f = gVar.C0;
                        }
                        i19 = i20;
                        dVar5.f10387a0 = i19;
                        dVar5.V = f;
                    } else {
                        i6 = -1;
                    }
                    if (z6 && (i20 = gVar.f10459y0) != i6) {
                        f = gVar.E0;
                        i19 = i20;
                    }
                    dVar5.f10387a0 = i19;
                    dVar5.V = f;
                }
                if (i17 == i10 - 1) {
                    dVar5.e(dVar5.B, this.f10434g, this.f10438k);
                }
                if (dVar4 != null) {
                    c cVar3 = dVar4.B;
                    c cVar4 = dVar5.f10415z;
                    cVar4.a(cVar3, gVar.G0);
                    if (i17 == i12) {
                        int i21 = this.f10436i;
                        if (cVar4.f()) {
                            cVar4.f = i21;
                        }
                    }
                    cVar3.a(cVar4, 0);
                    if (i17 == i13 + 1) {
                        int i22 = this.f10438k;
                        if (cVar3.f()) {
                            cVar3.f = i22;
                        }
                    }
                }
                if (dVar5 != dVar3) {
                    if (z4) {
                        int i23 = gVar.H0;
                        if (i23 == 0) {
                            dVar5.A.a(cVar2, 0);
                        } else if (i23 == 1) {
                            dVar5.f10414y.a(cVar, 0);
                        } else if (i23 == 2) {
                            dVar5.f10414y.a(cVar, 0);
                            dVar5.A.a(cVar2, 0);
                        }
                    } else {
                        int i24 = gVar.H0;
                        if (i24 == 0) {
                            dVar5.f10414y.a(cVar, 0);
                        } else if (i24 == 1) {
                            dVar5.A.a(cVar2, 0);
                        } else if (i24 == 2) {
                            if (z7) {
                                dVar5.f10414y.a(this.f10432d, this.f10435h);
                                dVar5.A.a(this.f, this.f10437j);
                            } else {
                                dVar5.f10414y.a(cVar, 0);
                                dVar5.A.a(cVar2, 0);
                            }
                        }
                    }
                }
                i17++;
                dVar4 = dVar5;
            }
            return;
        }
        d dVar6 = this.f10430b;
        dVar6.f10387a0 = gVar.f10455u0;
        c cVar5 = dVar6.B;
        c cVar6 = dVar6.f10415z;
        int i25 = this.f10436i;
        if (i3 > 0) {
            i25 += gVar.G0;
        }
        cVar6.a(this.f10433e, i25);
        if (z6) {
            cVar5.a(this.f10434g, this.f10438k);
        }
        if (i3 > 0) {
            this.f10433e.f10381b.B.a(cVar6, 0);
        }
        if (gVar.I0 != 3 || dVar6.f10412w) {
            dVar = dVar6;
            break;
        }
        int i26 = 0;
        while (true) {
            if (i26 < i10) {
                int i27 = this.f10440n + (z4 ? (i10 - 1) - i26 : i26);
                if (i27 < gVar.R0) {
                    dVar = gVar.Q0[i27];
                    if (dVar.f10412w) {
                        break;
                    } else {
                        i26++;
                    }
                }
            }
            dVar = dVar6;
            break;
        }
        int i28 = 0;
        d dVar7 = null;
        while (i28 < i10) {
            int i29 = z4 ? (i10 - 1) - i28 : i28;
            int i30 = this.f10440n + i29;
            if (i30 >= gVar.R0) {
                return;
            }
            d dVar8 = gVar.Q0[i30];
            if (i28 == 0) {
                dVar8.e(dVar8.f10414y, this.f10432d, this.f10435h);
            }
            if (i29 == 0) {
                int i31 = gVar.t0;
                float f3 = gVar.f10460z0;
                if (this.f10440n == 0) {
                    int i32 = gVar.f10456v0;
                    i7 = -1;
                    if (i32 != -1) {
                        f3 = gVar.B0;
                    }
                    i8 = i32;
                    dVar8.Z = i8;
                    dVar8.U = f3;
                } else {
                    i7 = -1;
                }
                if (!z6 || (i32 = gVar.f10458x0) == i7) {
                    i8 = i31;
                } else {
                    f3 = gVar.D0;
                    i8 = i32;
                }
                dVar8.Z = i8;
                dVar8.U = f3;
            }
            if (i28 == i10 - 1) {
                dVar8.e(dVar8.A, this.f, this.f10437j);
            }
            if (dVar7 != null) {
                c cVar7 = dVar7.A;
                c cVar8 = dVar8.f10414y;
                cVar8.a(cVar7, gVar.F0);
                if (i28 == i12) {
                    int i33 = this.f10435h;
                    if (cVar8.f()) {
                        cVar8.f = i33;
                    }
                }
                cVar7.a(cVar8, 0);
                if (i28 == i13 + 1) {
                    int i34 = this.f10437j;
                    if (cVar7.f()) {
                        cVar7.f = i34;
                    }
                }
            }
            if (dVar8 != dVar6) {
                int i35 = gVar.I0;
                c2 = 3;
                if (i35 == 3 && dVar.f10412w && dVar8 != dVar && dVar8.f10412w) {
                    dVar8.C.a(dVar.C, 0);
                } else if (i35 == 0) {
                    dVar8.f10415z.a(cVar6, 0);
                } else if (i35 == 1) {
                    dVar8.B.a(cVar5, 0);
                } else if (z7) {
                    dVar8.f10415z.a(this.f10433e, this.f10436i);
                    dVar8.B.a(this.f10434g, this.f10438k);
                } else {
                    dVar8.f10415z.a(cVar6, 0);
                    dVar8.B.a(cVar5, 0);
                }
            } else {
                c2 = 3;
            }
            i28++;
            dVar7 = dVar8;
        }
    }

    public final int c() {
        return this.f10429a == 1 ? this.m - this.f10444r.G0 : this.m;
    }

    public final int d() {
        return this.f10429a == 0 ? this.f10439l - this.f10444r.F0 : this.f10439l;
    }

    public final void e(int i3) {
        int i6 = this.f10442p;
        if (i6 == 0) {
            return;
        }
        int i7 = this.f10441o;
        int i8 = i3 / i6;
        for (int i9 = 0; i9 < i7; i9++) {
            int i10 = this.f10440n;
            int i11 = i10 + i9;
            g gVar = this.f10444r;
            if (i11 >= gVar.R0) {
                break;
            }
            d dVar = gVar.Q0[i10 + i9];
            int i12 = this.f10429a;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.f1156a;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.f1158c;
            if (i12 == 0) {
                if (dVar != null) {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = dVar.J;
                    if (constraintWidget$DimensionBehaviourArr[0] == constraintWidget$DimensionBehaviour2 && dVar.f10400j == 0) {
                        gVar.G(dVar, constraintWidget$DimensionBehaviour, i8, constraintWidget$DimensionBehaviourArr[1], dVar.j());
                    }
                }
            } else if (dVar != null) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = dVar.J;
                if (constraintWidget$DimensionBehaviourArr2[1] == constraintWidget$DimensionBehaviour2 && dVar.f10401k == 0) {
                    int i13 = i8;
                    gVar.G(dVar, constraintWidget$DimensionBehaviourArr2[0], dVar.m(), constraintWidget$DimensionBehaviour, i13);
                    i8 = i13;
                }
            }
        }
        this.f10439l = 0;
        this.m = 0;
        this.f10430b = null;
        this.f10431c = 0;
        int i14 = this.f10441o;
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = this.f10440n + i15;
            g gVar2 = this.f10444r;
            if (i16 >= gVar2.R0) {
                return;
            }
            d dVar2 = gVar2.Q0[i16];
            if (this.f10429a == 0) {
                int iM = dVar2.m();
                int i17 = gVar2.F0;
                if (dVar2.X == 8) {
                    i17 = 0;
                }
                this.f10439l = iM + i17 + this.f10439l;
                int iE = gVar2.E(dVar2, this.f10443q);
                if (this.f10430b == null || this.f10431c < iE) {
                    this.f10430b = dVar2;
                    this.f10431c = iE;
                    this.m = iE;
                }
            } else {
                int iF = gVar2.F(dVar2, this.f10443q);
                int iE2 = gVar2.E(dVar2, this.f10443q);
                int i18 = gVar2.G0;
                if (dVar2.X == 8) {
                    i18 = 0;
                }
                this.m = iE2 + i18 + this.m;
                if (this.f10430b == null || this.f10431c < iF) {
                    this.f10430b = dVar2;
                    this.f10431c = iF;
                    this.f10439l = iF;
                }
            }
        }
    }

    public final void f(int i3, c cVar, c cVar2, c cVar3, c cVar4, int i6, int i7, int i8, int i9, int i10) {
        this.f10429a = i3;
        this.f10432d = cVar;
        this.f10433e = cVar2;
        this.f = cVar3;
        this.f10434g = cVar4;
        this.f10435h = i6;
        this.f10436i = i7;
        this.f10437j = i8;
        this.f10438k = i9;
        this.f10443q = i10;
    }
}
