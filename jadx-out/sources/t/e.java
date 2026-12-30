package t;

import androidx.constraintlayout.solver.SolverVariable$Type;
import androidx.emoji2.text.u;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f10160o = 1000;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f10161p = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f10163b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c[] f10166e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u f10171k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f10173n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10162a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10164c = 32;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10165d = 32;
    public boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean[] f10167g = new boolean[32];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10168h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10169i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10170j = 32;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i[] f10172l = new i[f10160o];
    public int m = 0;

    public e() {
        this.f10166e = null;
        this.f10166e = new c[32];
        q();
        u uVar = new u();
        uVar.f1625a = new m0.d();
        uVar.f1626b = new m0.d();
        uVar.f1627c = new m0.d();
        uVar.f1628d = new i[32];
        this.f10171k = uVar;
        h hVar = new h(uVar);
        hVar.f = new i[128];
        hVar.f10176g = new i[128];
        hVar.f10177h = 0;
        hVar.f10178i = new g(hVar);
        this.f10163b = hVar;
        if (f10161p) {
            this.f10173n = new d(uVar);
        } else {
            this.f10173n = new c(uVar);
        }
    }

    public static int m(Object obj) {
        i iVar = ((u.c) obj).f10385g;
        if (iVar != null) {
            return (int) (iVar.f10183e + 0.5f);
        }
        return 0;
    }

    public final i a(SolverVariable$Type solverVariable$Type) {
        i iVar = (i) ((m0.d) this.f10171k.f1627c).a();
        if (iVar == null) {
            iVar = new i(solverVariable$Type);
            iVar.f10186i = solverVariable$Type;
        } else {
            iVar.c();
            iVar.f10186i = solverVariable$Type;
        }
        int i3 = this.m;
        int i6 = f10160o;
        if (i3 >= i6) {
            int i7 = i6 * 2;
            f10160o = i7;
            this.f10172l = (i[]) Arrays.copyOf(this.f10172l, i7);
        }
        i[] iVarArr = this.f10172l;
        int i8 = this.m;
        this.m = i8 + 1;
        iVarArr[i8] = iVar;
        return iVar;
    }

    public final void b(i iVar, i iVar2, int i3, float f, i iVar3, i iVar4, int i6, int i7) {
        c cVarK = k();
        if (iVar2 == iVar3) {
            cVarK.f10158d.d(iVar, 1.0f);
            cVarK.f10158d.d(iVar4, 1.0f);
            cVarK.f10158d.d(iVar2, -2.0f);
        } else if (f == 0.5f) {
            cVarK.f10158d.d(iVar, 1.0f);
            cVarK.f10158d.d(iVar2, -1.0f);
            cVarK.f10158d.d(iVar3, -1.0f);
            cVarK.f10158d.d(iVar4, 1.0f);
            if (i3 > 0 || i6 > 0) {
                cVarK.f10156b = (-i3) + i6;
            }
        } else if (f <= 0.0f) {
            cVarK.f10158d.d(iVar, -1.0f);
            cVarK.f10158d.d(iVar2, 1.0f);
            cVarK.f10156b = i3;
        } else if (f >= 1.0f) {
            cVarK.f10158d.d(iVar4, -1.0f);
            cVarK.f10158d.d(iVar3, 1.0f);
            cVarK.f10156b = -i6;
        } else {
            float f3 = 1.0f - f;
            cVarK.f10158d.d(iVar, f3 * 1.0f);
            cVarK.f10158d.d(iVar2, f3 * (-1.0f));
            cVarK.f10158d.d(iVar3, (-1.0f) * f);
            cVarK.f10158d.d(iVar4, 1.0f * f);
            if (i3 > 0 || i6 > 0) {
                cVarK.f10156b = (i6 * f) + ((-i3) * f3);
            }
        }
        if (i7 != 8) {
            cVarK.a(this, i7);
        }
        c(cVarK);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e2  */
    public final void c(c cVar) {
        boolean z4;
        SolverVariable$Type solverVariable$Type;
        boolean z6;
        i iVarE;
        boolean z7 = true;
        if (this.f10169i + 1 >= this.f10170j || this.f10168h + 1 >= this.f10165d) {
            n();
        }
        if (cVar.f10159e) {
            z4 = false;
        } else {
            ArrayList arrayList = cVar.f10157c;
            if (this.f10166e.length != 0) {
                boolean z8 = false;
                while (!z8) {
                    int iF = cVar.f10158d.f();
                    for (int i3 = 0; i3 < iF; i3++) {
                        i iVarH = cVar.f10158d.h(i3);
                        if (iVarH.f10181c != -1 || iVarH.f) {
                            arrayList.add(iVarH);
                        }
                    }
                    if (arrayList.size() > 0) {
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj = arrayList.get(i6);
                            i6++;
                            i iVar = (i) obj;
                            if (iVar.f) {
                                cVar.g(iVar, true);
                            } else {
                                cVar.h(this.f10166e[iVar.f10181c], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z8 = true;
                    }
                }
            }
            float f = 0.0f;
            if (cVar.f10155a == null && cVar.f10156b == 0.0f && cVar.f10158d.f() == 0) {
                return;
            }
            float f3 = cVar.f10156b;
            if (f3 < 0.0f) {
                cVar.f10156b = f3 * (-1.0f);
                cVar.f10158d.k();
            }
            int iF2 = cVar.f10158d.f();
            float f7 = 0.0f;
            float f8 = 0.0f;
            i iVar2 = null;
            i iVar3 = null;
            int i7 = 0;
            boolean z9 = false;
            boolean z10 = false;
            while (true) {
                solverVariable$Type = SolverVariable$Type.f1143a;
                if (i7 >= iF2) {
                    break;
                }
                float fA = cVar.f10158d.a(i7);
                float f9 = f;
                i iVarH2 = cVar.f10158d.h(i7);
                if (iVarH2.f10186i == solverVariable$Type) {
                    if (iVar2 == null) {
                        if (iVarH2.f10189l <= 1) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        f7 = fA;
                        iVar2 = iVarH2;
                    } else {
                        if (f7 > fA) {
                            if (iVarH2.f10189l > 1) {
                                z9 = false;
                            }
                            f7 = fA;
                            iVar2 = iVarH2;
                        } else if (z9 || iVarH2.f10189l > 1) {
                        }
                        z9 = true;
                        f7 = fA;
                        iVar2 = iVarH2;
                    }
                } else if (iVar2 == null && fA < f9) {
                    if (iVar3 == null) {
                        if (iVarH2.f10189l <= 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        f8 = fA;
                        iVar3 = iVarH2;
                    } else {
                        if (f8 > fA) {
                            if (iVarH2.f10189l > 1) {
                                z10 = false;
                            }
                            f8 = fA;
                            iVar3 = iVarH2;
                        } else if (z10 || iVarH2.f10189l > 1) {
                        }
                        z10 = true;
                        f8 = fA;
                        iVar3 = iVarH2;
                    }
                }
                i7++;
                f = f9;
            }
            float f10 = f;
            if (iVar2 == null) {
                iVar2 = iVar3;
            }
            if (iVar2 == null) {
                z6 = true;
            } else {
                cVar.f(iVar2);
                z6 = false;
            }
            if (cVar.f10158d.f() == 0) {
                cVar.f10159e = true;
            }
            if (z6) {
                if (this.f10168h + 1 >= this.f10165d) {
                    n();
                }
                i iVarA = a(SolverVariable$Type.f1144b);
                int i8 = this.f10162a + 1;
                this.f10162a = i8;
                this.f10168h++;
                iVarA.f10180b = i8;
                ((i[]) this.f10171k.f1628d)[i8] = iVarA;
                cVar.f10155a = iVarA;
                h(cVar);
                c cVar2 = this.f10173n;
                cVar2.f10155a = null;
                cVar2.f10158d.clear();
                for (int i9 = 0; i9 < cVar.f10158d.f(); i9++) {
                    cVar2.f10158d.j(cVar.f10158d.h(i9), cVar.f10158d.a(i9), true);
                }
                p(this.f10173n);
                if (iVarA.f10181c == -1) {
                    if (cVar.f10155a == iVarA && (iVarE = cVar.e(null, iVarA)) != null) {
                        cVar.f(iVarE);
                    }
                    if (!cVar.f10159e) {
                        cVar.f10155a.d(cVar);
                    }
                    this.f10169i--;
                }
            } else {
                z7 = false;
            }
            i iVar4 = cVar.f10155a;
            if (iVar4 == null) {
                return;
            }
            if (iVar4.f10186i != solverVariable$Type && cVar.f10156b < f10) {
                return;
            } else {
                z4 = z7;
            }
        }
        if (z4) {
            return;
        }
        h(cVar);
    }

    public final void d(i iVar, int i3) {
        int i6 = iVar.f10181c;
        if (i6 == -1) {
            iVar.f10183e = i3;
            iVar.f = true;
            int i7 = iVar.f10188k;
            for (int i8 = 0; i8 < i7; i8++) {
                iVar.f10187j[i8].g(iVar, false);
            }
            iVar.f10188k = 0;
            return;
        }
        if (i6 == -1) {
            c cVarK = k();
            cVarK.f10155a = iVar;
            float f = i3;
            iVar.f10183e = f;
            cVarK.f10156b = f;
            cVarK.f10159e = true;
            c(cVarK);
            return;
        }
        c cVar = this.f10166e[i6];
        if (cVar.f10159e) {
            cVar.f10156b = i3;
            return;
        }
        if (cVar.f10158d.f() == 0) {
            cVar.f10159e = true;
            cVar.f10156b = i3;
            return;
        }
        c cVarK2 = k();
        if (i3 < 0) {
            cVarK2.f10156b = i3 * (-1);
            cVarK2.f10158d.d(iVar, 1.0f);
        } else {
            cVarK2.f10156b = i3;
            cVarK2.f10158d.d(iVar, -1.0f);
        }
        c(cVarK2);
    }

    public final void e(i iVar, i iVar2, int i3, int i6) {
        boolean z4 = false;
        if (i6 == 8 && iVar2.f && iVar.f10181c == -1) {
            iVar.f10183e = iVar2.f10183e + i3;
            iVar.f = true;
            int i7 = iVar.f10188k;
            for (int i8 = 0; i8 < i7; i8++) {
                iVar.f10187j[i8].g(iVar, false);
            }
            iVar.f10188k = 0;
            return;
        }
        c cVarK = k();
        if (i3 != 0) {
            if (i3 < 0) {
                i3 *= -1;
                z4 = true;
            }
            cVarK.f10156b = i3;
        }
        if (z4) {
            cVarK.f10158d.d(iVar, 1.0f);
            cVarK.f10158d.d(iVar2, -1.0f);
        } else {
            cVarK.f10158d.d(iVar, -1.0f);
            cVarK.f10158d.d(iVar2, 1.0f);
        }
        if (i6 != 8) {
            cVarK.a(this, i6);
        }
        c(cVarK);
    }

    public final void f(i iVar, i iVar2, int i3, int i6) {
        c cVarK = k();
        i iVarL = l();
        iVarL.f10182d = 0;
        cVarK.b(iVar, iVar2, iVarL, i3);
        if (i6 != 8) {
            cVarK.f10158d.d(i(i6), (int) (cVarK.f10158d.e(iVarL) * (-1.0f)));
        }
        c(cVarK);
    }

    public final void g(i iVar, i iVar2, int i3, int i6) {
        c cVarK = k();
        i iVarL = l();
        iVarL.f10182d = 0;
        cVarK.c(iVar, iVar2, iVarL, i3);
        if (i6 != 8) {
            cVarK.f10158d.d(i(i6), (int) (cVarK.f10158d.e(iVarL) * (-1.0f)));
        }
        c(cVarK);
    }

    public final void h(c cVar) {
        boolean z4 = f10161p;
        u uVar = this.f10171k;
        if (z4) {
            c cVar2 = this.f10166e[this.f10169i];
            if (cVar2 != null) {
                ((m0.d) uVar.f1625a).b(cVar2);
            }
        } else {
            c cVar3 = this.f10166e[this.f10169i];
            if (cVar3 != null) {
                ((m0.d) uVar.f1626b).b(cVar3);
            }
        }
        c[] cVarArr = this.f10166e;
        int i3 = this.f10169i;
        cVarArr[i3] = cVar;
        i iVar = cVar.f10155a;
        iVar.f10181c = i3;
        this.f10169i = i3 + 1;
        iVar.d(cVar);
    }

    public final i i(int i3) {
        if (this.f10168h + 1 >= this.f10165d) {
            n();
        }
        i iVarA = a(SolverVariable$Type.f1145c);
        float[] fArr = iVarA.f10185h;
        int i6 = this.f10162a + 1;
        this.f10162a = i6;
        this.f10168h++;
        iVarA.f10180b = i6;
        iVarA.f10182d = i3;
        ((i[]) this.f10171k.f1628d)[i6] = iVarA;
        h hVar = this.f10163b;
        hVar.f10178i.f10174a = iVarA;
        Arrays.fill(fArr, 0.0f);
        fArr[iVarA.f10182d] = 1.0f;
        hVar.i(iVarA);
        return iVarA;
    }

    public final i j(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f10168h + 1 >= this.f10165d) {
            n();
        }
        if (!(obj instanceof u.c)) {
            return null;
        }
        u.c cVar = (u.c) obj;
        i iVar = cVar.f10385g;
        if (iVar == null) {
            cVar.i();
            iVar = cVar.f10385g;
        }
        int i3 = iVar.f10180b;
        u uVar = this.f10171k;
        if (i3 != -1 && i3 <= this.f10162a && ((i[]) uVar.f1628d)[i3] != null) {
            return iVar;
        }
        if (i3 != -1) {
            iVar.c();
        }
        int i6 = this.f10162a + 1;
        this.f10162a = i6;
        this.f10168h++;
        iVar.f10180b = i6;
        iVar.f10186i = SolverVariable$Type.f1143a;
        ((i[]) uVar.f1628d)[i6] = iVar;
        return iVar;
    }

    public final c k() {
        boolean z4 = f10161p;
        u uVar = this.f10171k;
        if (z4) {
            c cVar = (c) ((m0.d) uVar.f1625a).a();
            if (cVar == null) {
                return new d(uVar);
            }
            cVar.f10155a = null;
            cVar.f10158d.clear();
            cVar.f10156b = 0.0f;
            cVar.f10159e = false;
            return cVar;
        }
        c cVar2 = (c) ((m0.d) uVar.f1626b).a();
        if (cVar2 == null) {
            return new c(uVar);
        }
        cVar2.f10155a = null;
        cVar2.f10158d.clear();
        cVar2.f10156b = 0.0f;
        cVar2.f10159e = false;
        return cVar2;
    }

    public final i l() {
        if (this.f10168h + 1 >= this.f10165d) {
            n();
        }
        i iVarA = a(SolverVariable$Type.f1144b);
        int i3 = this.f10162a + 1;
        this.f10162a = i3;
        this.f10168h++;
        iVarA.f10180b = i3;
        ((i[]) this.f10171k.f1628d)[i3] = iVarA;
        return iVarA;
    }

    public final void n() {
        int i3 = this.f10164c * 2;
        this.f10164c = i3;
        this.f10166e = (c[]) Arrays.copyOf(this.f10166e, i3);
        u uVar = this.f10171k;
        uVar.f1628d = (i[]) Arrays.copyOf((i[]) uVar.f1628d, this.f10164c);
        int i6 = this.f10164c;
        this.f10167g = new boolean[i6];
        this.f10165d = i6;
        this.f10170j = i6;
    }

    public final void o(h hVar) {
        u uVar;
        for (int i3 = 0; i3 < this.f10169i; i3++) {
            c cVar = this.f10166e[i3];
            SolverVariable$Type solverVariable$Type = cVar.f10155a.f10186i;
            SolverVariable$Type solverVariable$Type2 = SolverVariable$Type.f1143a;
            if (solverVariable$Type != solverVariable$Type2) {
                float f = 0.0f;
                if (cVar.f10156b < 0.0f) {
                    boolean z4 = false;
                    int i6 = 0;
                    while (!z4) {
                        int i7 = 1;
                        i6++;
                        float f3 = Float.MAX_VALUE;
                        int i8 = 0;
                        int i9 = -1;
                        int i10 = -1;
                        int i11 = 0;
                        while (true) {
                            int i12 = this.f10169i;
                            uVar = this.f10171k;
                            if (i8 >= i12) {
                                break;
                            }
                            c cVar2 = this.f10166e[i8];
                            if (cVar2.f10155a.f10186i != solverVariable$Type2 && !cVar2.f10159e && cVar2.f10156b < f) {
                                int i13 = i7;
                                while (i13 < this.f10168h) {
                                    i iVar = ((i[]) uVar.f1628d)[i13];
                                    float f7 = f;
                                    float fE = cVar2.f10158d.e(iVar);
                                    if (fE > f7) {
                                        for (int i14 = 0; i14 < 9; i14++) {
                                            float f8 = iVar.f10184g[i14] / fE;
                                            if ((f8 < f3 && i14 == i11) || i14 > i11) {
                                                i11 = i14;
                                                f3 = f8;
                                                i9 = i8;
                                                i10 = i13;
                                            }
                                        }
                                    }
                                    i13++;
                                    f = f7;
                                }
                            }
                            i8++;
                            f = f;
                            i7 = 1;
                        }
                        float f9 = f;
                        if (i9 != -1) {
                            c cVar3 = this.f10166e[i9];
                            cVar3.f10155a.f10181c = -1;
                            cVar3.f(((i[]) uVar.f1628d)[i10]);
                            i iVar2 = cVar3.f10155a;
                            iVar2.f10181c = i9;
                            iVar2.d(cVar3);
                        } else {
                            z4 = true;
                        }
                        if (i6 > this.f10168h / 2) {
                            z4 = true;
                        }
                        f = f9;
                    }
                    break;
                }
            }
        }
        p(hVar);
        for (int i15 = 0; i15 < this.f10169i; i15++) {
            c cVar4 = this.f10166e[i15];
            cVar4.f10155a.f10183e = cVar4.f10156b;
        }
    }

    public final void p(c cVar) {
        for (int i3 = 0; i3 < this.f10168h; i3++) {
            this.f10167g[i3] = false;
        }
        boolean z4 = false;
        int i6 = 0;
        while (!z4) {
            i6++;
            if (i6 >= this.f10168h * 2) {
                return;
            }
            i iVar = cVar.f10155a;
            if (iVar != null) {
                this.f10167g[iVar.f10180b] = true;
            }
            i iVarD = cVar.d(this.f10167g);
            if (iVarD != null) {
                boolean[] zArr = this.f10167g;
                int i7 = iVarD.f10180b;
                if (zArr[i7]) {
                    return;
                } else {
                    zArr[i7] = true;
                }
            }
            if (iVarD != null) {
                float f = Float.MAX_VALUE;
                int i8 = -1;
                for (int i9 = 0; i9 < this.f10169i; i9++) {
                    c cVar2 = this.f10166e[i9];
                    if (cVar2.f10155a.f10186i != SolverVariable$Type.f1143a && !cVar2.f10159e && cVar2.f10158d.g(iVarD)) {
                        float fE = cVar2.f10158d.e(iVarD);
                        if (fE < 0.0f) {
                            float f3 = (-cVar2.f10156b) / fE;
                            if (f3 < f) {
                                i8 = i9;
                                f = f3;
                            }
                        }
                    }
                }
                if (i8 > -1) {
                    c cVar3 = this.f10166e[i8];
                    cVar3.f10155a.f10181c = -1;
                    cVar3.f(iVarD);
                    i iVar2 = cVar3.f10155a;
                    iVar2.f10181c = i8;
                    iVar2.d(cVar3);
                }
            } else {
                z4 = true;
            }
        }
    }

    public final void q() {
        boolean z4 = f10161p;
        u uVar = this.f10171k;
        int i3 = 0;
        if (z4) {
            while (true) {
                c[] cVarArr = this.f10166e;
                if (i3 >= cVarArr.length) {
                    return;
                }
                c cVar = cVarArr[i3];
                if (cVar != null) {
                    ((m0.d) uVar.f1625a).b(cVar);
                }
                this.f10166e[i3] = null;
                i3++;
            }
        } else {
            while (true) {
                c[] cVarArr2 = this.f10166e;
                if (i3 >= cVarArr2.length) {
                    return;
                }
                c cVar2 = cVarArr2[i3];
                if (cVar2 != null) {
                    ((m0.d) uVar.f1626b).b(cVar2);
                }
                this.f10166e[i3] = null;
                i3++;
            }
        }
    }

    public final void r() {
        u uVar;
        int i3 = 0;
        while (true) {
            uVar = this.f10171k;
            i[] iVarArr = (i[]) uVar.f1628d;
            if (i3 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i3];
            if (iVar != null) {
                iVar.c();
            }
            i3++;
        }
        m0.d dVar = (m0.d) uVar.f1627c;
        i[] iVarArr2 = this.f10172l;
        int length = this.m;
        dVar.getClass();
        if (length > iVarArr2.length) {
            length = iVarArr2.length;
        }
        for (int i6 = 0; i6 < length; i6++) {
            i iVar2 = iVarArr2[i6];
            int i7 = dVar.f8954c;
            Object[] objArr = dVar.f8953b;
            if (i7 < objArr.length) {
                objArr[i7] = iVar2;
                dVar.f8954c = i7 + 1;
            }
        }
        this.m = 0;
        Arrays.fill((i[]) uVar.f1628d, (Object) null);
        this.f10162a = 0;
        h hVar = this.f10163b;
        hVar.f10177h = 0;
        hVar.f10156b = 0.0f;
        this.f10168h = 1;
        for (int i8 = 0; i8 < this.f10169i; i8++) {
            this.f10166e[i8].getClass();
        }
        q();
        this.f10169i = 0;
        if (f10161p) {
            this.f10173n = new d(uVar);
        } else {
            this.f10173n = new c(uVar);
        }
    }
}
