package com.airbnb.lottie;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f3078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3080c;

    public /* synthetic */ s(w wVar, int i3, int i6) {
        this.f3078a = wVar;
        this.f3079b = i3;
        this.f3080c = i6;
    }

    @Override // com.airbnb.lottie.v
    public final void run() {
        w wVar = this.f3078a;
        j jVar = wVar.f3086a;
        int i3 = this.f3079b;
        int i6 = this.f3080c;
        if (jVar == null) {
            wVar.f3091g.add(new s(wVar, i3, i6));
        } else {
            wVar.f3087b.j(i3, i6 + 0.99f);
        }
    }
}
