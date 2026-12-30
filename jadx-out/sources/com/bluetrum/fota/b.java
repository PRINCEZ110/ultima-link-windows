package com.bluetrum.fota;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OtaManager f3234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3235c;

    public /* synthetic */ b(OtaManager otaManager, int i3, int i6) {
        this.f3233a = i6;
        this.f3234b = otaManager;
        this.f3235c = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3233a) {
            case 0:
                this.f3234b.lambda$notifyOnProgress$1(this.f3235c);
                break;
            default:
                this.f3234b.lambda$notifyOnError$2(this.f3235c);
                break;
        }
    }
}
