package u1;

import a0.u;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f10477c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public u f10479e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10475a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10476b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10478d = 0.0f;
    public Object f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10480g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10481h = -1.0f;

    public e(List list) {
        b dVar;
        if (list.isEmpty()) {
            dVar = new y4.f(23);
        } else {
            dVar = list.size() == 1 ? new d(list) : new c(list);
        }
        this.f10477c = dVar;
    }

    public final void a(a aVar) {
        this.f10475a.add(aVar);
    }

    public final e2.a b() {
        e2.a aVarG = this.f10477c.g();
        u3.f.m();
        return aVarG;
    }

    public float c() {
        if (this.f10481h == -1.0f) {
            this.f10481h = this.f10477c.c();
        }
        return this.f10481h;
    }

    public final float d() {
        e2.a aVarB = b();
        if (aVarB == null || aVarB.c()) {
            return 0.0f;
        }
        return aVarB.f8401d.getInterpolation(e());
    }

    public final float e() {
        if (this.f10476b) {
            return 0.0f;
        }
        e2.a aVarB = b();
        if (aVarB.c()) {
            return 0.0f;
        }
        return (this.f10478d - aVarB.b()) / (aVarB.a() - aVarB.b());
    }

    public Object f() {
        float fE = e();
        if (this.f10479e == null && this.f10477c.e(fE)) {
            return this.f;
        }
        e2.a aVarB = b();
        Interpolator interpolator = aVarB.f8402e;
        Interpolator interpolator2 = aVarB.f;
        Object objG = (interpolator == null || interpolator2 == null) ? g(aVarB, d()) : h(aVarB, fE, interpolator.getInterpolation(fE), interpolator2.getInterpolation(fE));
        this.f = objG;
        return objG;
    }

    public abstract Object g(e2.a aVar, float f);

    public Object h(e2.a aVar, float f, float f3, float f7) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void i() {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f10475a;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((a) arrayList.get(i3)).b();
            i3++;
        }
    }

    public void j(float f) {
        b bVar = this.f10477c;
        if (bVar.isEmpty()) {
            return;
        }
        if (this.f10480g == -1.0f) {
            this.f10480g = bVar.f();
        }
        float f3 = this.f10480g;
        if (f < f3) {
            if (f3 == -1.0f) {
                this.f10480g = bVar.f();
            }
            f = this.f10480g;
        } else if (f > c()) {
            f = c();
        }
        if (f == this.f10478d) {
            return;
        }
        this.f10478d = f;
        if (bVar.h(f)) {
            i();
        }
    }

    public final void k(u uVar) {
        u uVar2 = this.f10479e;
        if (uVar2 != null) {
            uVar2.getClass();
        }
        this.f10479e = uVar;
    }
}
