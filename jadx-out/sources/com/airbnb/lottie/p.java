package com.airbnb.lottie;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f3047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3048c;

    public /* synthetic */ p(w wVar, String str, int i3) {
        this.f3046a = i3;
        this.f3047b = wVar;
        this.f3048c = str;
    }

    @Override // com.airbnb.lottie.v
    public final void run() {
        switch (this.f3046a) {
            case 0:
                this.f3047b.p(this.f3048c);
                break;
            case 1:
                this.f3047b.o(this.f3048c);
                break;
            default:
                this.f3047b.r(this.f3048c);
                break;
        }
    }
}
