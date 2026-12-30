package com.airbnb.lottie;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f3084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3085c;

    public /* synthetic */ u(w wVar, int i3, int i6) {
        this.f3083a = i6;
        this.f3084b = wVar;
        this.f3085c = i3;
    }

    @Override // com.airbnb.lottie.v
    public final void run() {
        switch (this.f3083a) {
            case 0:
                this.f3084b.m(this.f3085c);
                break;
            case 1:
                this.f3084b.n(this.f3085c);
                break;
            default:
                this.f3084b.q(this.f3085c);
                break;
        }
    }
}
