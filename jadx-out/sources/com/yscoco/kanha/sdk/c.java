package com.yscoco.kanha.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SDKUtils f8191b;

    public /* synthetic */ c(SDKUtils sDKUtils, int i3) {
        this.f8190a = i3;
        this.f8191b = sDKUtils;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8190a) {
            case 0:
                this.f8191b.lambda$onDisconnect$0();
                break;
            default:
                this.f8191b.onConnected();
                break;
        }
    }
}
