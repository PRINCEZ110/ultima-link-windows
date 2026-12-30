package com.airbnb.lottie;

/* JADX INFO: loaded from: classes.dex */
public final class h implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LottieAnimationView f2984a;

    public h(LottieAnimationView lottieAnimationView) {
        this.f2984a = lottieAnimationView;
    }

    @Override // com.airbnb.lottie.y
    public final void onResult(Object obj) {
        Throwable th = (Throwable) obj;
        LottieAnimationView lottieAnimationView = this.f2984a;
        int i3 = lottieAnimationView.f2936g;
        if (i3 != 0) {
            lottieAnimationView.setImageResource(i3);
        }
        y yVar = lottieAnimationView.f;
        if (yVar == null) {
            yVar = LottieAnimationView.f2933r;
        }
        yVar.onResult(th);
    }
}
