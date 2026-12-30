package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c extends f {
    @Override // v.d
    public final void a(v.d dVar) {
        u.a aVar = (u.a) this.f1187b;
        int i3 = aVar.i0;
        a aVar2 = this.f1192h;
        ArrayList arrayList = aVar2.f1182l;
        int size = arrayList.size();
        int i6 = 0;
        int i7 = -1;
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            int i9 = ((a) obj).f1177g;
            if (i7 == -1 || i9 < i7) {
                i7 = i9;
            }
            if (i6 < i9) {
                i6 = i9;
            }
        }
        if (i3 == 0 || i3 == 2) {
            aVar2.d(i7 + aVar.f10364k0);
        } else {
            aVar2.d(i6 + aVar.f10364k0);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void d() {
        u.d dVar = this.f1187b;
        if (dVar instanceof u.a) {
            a aVar = this.f1192h;
            aVar.f1173b = true;
            ArrayList arrayList = aVar.f1182l;
            u.a aVar2 = (u.a) dVar;
            int i3 = aVar2.i0;
            boolean z4 = aVar2.f10363j0;
            int i6 = 0;
            if (i3 == 0) {
                aVar.f1176e = DependencyNode$Type.f1164d;
                while (i6 < aVar2.f10466h0) {
                    u.d dVar2 = aVar2.f10465g0[i6];
                    if (z4 || dVar2.X != 8) {
                        a aVar3 = dVar2.f10392d.f1192h;
                        aVar3.f1181k.add(aVar);
                        arrayList.add(aVar3);
                    }
                    i6++;
                }
                m(this.f1187b.f10392d.f1192h);
                m(this.f1187b.f10392d.f1193i);
                return;
            }
            if (i3 == 1) {
                aVar.f1176e = DependencyNode$Type.f1165e;
                while (i6 < aVar2.f10466h0) {
                    u.d dVar3 = aVar2.f10465g0[i6];
                    if (z4 || dVar3.X != 8) {
                        a aVar4 = dVar3.f10392d.f1193i;
                        aVar4.f1181k.add(aVar);
                        arrayList.add(aVar4);
                    }
                    i6++;
                }
                m(this.f1187b.f10392d.f1192h);
                m(this.f1187b.f10392d.f1193i);
                return;
            }
            if (i3 == 2) {
                aVar.f1176e = DependencyNode$Type.f;
                while (i6 < aVar2.f10466h0) {
                    u.d dVar4 = aVar2.f10465g0[i6];
                    if (z4 || dVar4.X != 8) {
                        a aVar5 = dVar4.f10394e.f1192h;
                        aVar5.f1181k.add(aVar);
                        arrayList.add(aVar5);
                    }
                    i6++;
                }
                m(this.f1187b.f10394e.f1192h);
                m(this.f1187b.f10394e.f1193i);
                return;
            }
            if (i3 != 3) {
                return;
            }
            aVar.f1176e = DependencyNode$Type.f1166g;
            while (i6 < aVar2.f10466h0) {
                u.d dVar5 = aVar2.f10465g0[i6];
                if (z4 || dVar5.X != 8) {
                    a aVar6 = dVar5.f10394e.f1193i;
                    aVar6.f1181k.add(aVar);
                    arrayList.add(aVar6);
                }
                i6++;
            }
            m(this.f1187b.f10394e.f1192h);
            m(this.f1187b.f10394e.f1193i);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void e() {
        u.d dVar = this.f1187b;
        if (dVar instanceof u.a) {
            int i3 = ((u.a) dVar).i0;
            a aVar = this.f1192h;
            if (i3 == 0 || i3 == 1) {
                dVar.P = aVar.f1177g;
            } else {
                dVar.Q = aVar.f1177g;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void f() {
        this.f1188c = null;
        this.f1192h.c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final boolean k() {
        return false;
    }

    public final void m(a aVar) {
        a aVar2 = this.f1192h;
        aVar2.f1181k.add(aVar);
        aVar.f1182l.add(aVar2);
    }
}
