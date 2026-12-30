package com.airbnb.lottie;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f3076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f3077c;

    public /* synthetic */ r(w wVar, float f, int i3) {
        this.f3075a = i3;
        this.f3076b = wVar;
        this.f3077c = f;
    }

    @Override // com.airbnb.lottie.v
    public final void run() {
        switch (this.f3075a) {
            case 0:
                w wVar = this.f3076b;
                j jVar = wVar.f3086a;
                float f = this.f3077c;
                if (jVar != null) {
                    d2.d dVar = wVar.f3087b;
                    dVar.j(dVar.f8331j, d2.f.d(jVar.f2994k, jVar.f2995l, f));
                } else {
                    wVar.f3091g.add(new r(wVar, f, 0));
                }
                break;
            case 1:
                w wVar2 = this.f3076b;
                j jVar2 = wVar2.f3086a;
                float f3 = this.f3077c;
                if (jVar2 != null) {
                    wVar2.q((int) d2.f.d(jVar2.f2994k, jVar2.f2995l, f3));
                } else {
                    wVar2.f3091g.add(new r(wVar2, f3, 1));
                }
                break;
            default:
                this.f3076b.s(this.f3077c);
                break;
        }
    }
}
