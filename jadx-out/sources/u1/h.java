package u1;

import a0.u;
import android.graphics.Color;

/* JADX INFO: loaded from: classes.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f10485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f10486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f10487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f10488e;
    public final i f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10489g = true;

    public h(a aVar, z1.b bVar, b2.i iVar) {
        this.f10484a = aVar;
        e eVarA = ((x1.a) iVar.f2608b).a();
        this.f10485b = (f) eVarA;
        eVarA.a(this);
        bVar.d(eVarA);
        e eVarA2 = ((x1.b) iVar.f2609c).a();
        this.f10486c = (i) eVarA2;
        eVarA2.a(this);
        bVar.d(eVarA2);
        e eVarA3 = ((x1.b) iVar.f2610d).a();
        this.f10487d = (i) eVarA3;
        eVarA3.a(this);
        bVar.d(eVarA3);
        e eVarA4 = ((x1.b) iVar.f2611e).a();
        this.f10488e = (i) eVarA4;
        eVarA4.a(this);
        bVar.d(eVarA4);
        e eVarA5 = ((x1.b) iVar.f).a();
        this.f = (i) eVarA5;
        eVarA5.a(this);
        bVar.d(eVarA5);
    }

    public final void a(s1.a aVar) {
        if (this.f10489g) {
            this.f10489g = false;
            double dFloatValue = ((double) ((Float) this.f10487d.f()).floatValue()) * 0.017453292519943295d;
            float fFloatValue = ((Float) this.f10488e.f()).floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = ((Integer) this.f10485b.f()).intValue();
            aVar.setShadowLayer(((Float) this.f.f()).floatValue(), fSin, fCos, Color.argb(Math.round(((Float) this.f10486c.f()).floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, u1.a] */
    @Override // u1.a
    public final void b() {
        this.f10489g = true;
        this.f10484a.b();
    }

    public final void c(u uVar) {
        this.f10486c.k(new g(uVar));
    }
}
