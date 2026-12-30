package v;

import u.h;

/* JADX INFO: loaded from: classes.dex */
public final class f extends androidx.constraintlayout.solver.widgets.analyzer.f {
    @Override // v.d
    public final void a(d dVar) {
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.f1192h;
        if (aVar.f1174c && !aVar.f1180j) {
            aVar.d((int) ((((androidx.constraintlayout.solver.widgets.analyzer.a) aVar.f1182l.get(0)).f1177g * ((h) this.f1187b).f10461g0) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void d() {
        u.d dVar = this.f1187b;
        h hVar = (h) dVar;
        int i3 = hVar.f10462h0;
        int i6 = hVar.i0;
        int i7 = hVar.f10464k0;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.f1192h;
        if (i7 == 1) {
            if (i3 != -1) {
                aVar.f1182l.add(dVar.K.f10392d.f1192h);
                this.f1187b.K.f10392d.f1192h.f1181k.add(aVar);
                aVar.f = i3;
            } else if (i6 != -1) {
                aVar.f1182l.add(dVar.K.f10392d.f1193i);
                this.f1187b.K.f10392d.f1193i.f1181k.add(aVar);
                aVar.f = -i6;
            } else {
                aVar.f1173b = true;
                aVar.f1182l.add(dVar.K.f10392d.f1193i);
                this.f1187b.K.f10392d.f1193i.f1181k.add(aVar);
            }
            m(this.f1187b.f10392d.f1192h);
            m(this.f1187b.f10392d.f1193i);
            return;
        }
        if (i3 != -1) {
            aVar.f1182l.add(dVar.K.f10394e.f1192h);
            this.f1187b.K.f10394e.f1192h.f1181k.add(aVar);
            aVar.f = i3;
        } else if (i6 != -1) {
            aVar.f1182l.add(dVar.K.f10394e.f1193i);
            this.f1187b.K.f10394e.f1193i.f1181k.add(aVar);
            aVar.f = -i6;
        } else {
            aVar.f1173b = true;
            aVar.f1182l.add(dVar.K.f10394e.f1193i);
            this.f1187b.K.f10394e.f1193i.f1181k.add(aVar);
        }
        m(this.f1187b.f10394e.f1192h);
        m(this.f1187b.f10394e.f1193i);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void e() {
        u.d dVar = this.f1187b;
        int i3 = ((h) dVar).f10464k0;
        androidx.constraintlayout.solver.widgets.analyzer.a aVar = this.f1192h;
        if (i3 == 1) {
            dVar.P = aVar.f1177g;
        } else {
            dVar.Q = aVar.f1177g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final void f() {
        this.f1192h.c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.f
    public final boolean k() {
        return false;
    }

    public final void m(androidx.constraintlayout.solver.widgets.analyzer.a aVar) {
        androidx.constraintlayout.solver.widgets.analyzer.a aVar2 = this.f1192h;
        aVar2.f1181k.add(aVar);
        aVar.f1182l.add(aVar2);
    }
}
