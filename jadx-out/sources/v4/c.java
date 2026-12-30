package v4;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d0.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m2.a f10641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f10642i;

    public c(e eVar, m2.a aVar) {
        this.f10642i = eVar;
        this.f10641h = aVar;
    }

    @Override // d0.b
    public final void g(int i3) {
        this.f10642i.m = true;
        this.f10641h.H(i3);
    }

    @Override // d0.b
    public final void h(Typeface typeface) {
        e eVar = this.f10642i;
        eVar.f10658n = Typeface.create(typeface, eVar.f10649c);
        eVar.m = true;
        this.f10641h.I(eVar.f10658n, false);
    }
}
