package com.jieli.bluetooth.interfaces.rcsp.callback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements BTRcspEventCallbackManager.EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f5765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5766c;

    public /* synthetic */ k(boolean z4, boolean z6, int i3) {
        this.f5764a = i3;
        this.f5765b = z4;
        this.f5766c = z6;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallbackManager.EventHandler
    public final void onHandle(BTRcspEventCallback bTRcspEventCallback) {
        switch (this.f5764a) {
            case 0:
                bTRcspEventCallback.onDiscoveryStatus(this.f5765b, this.f5766c);
                break;
            default:
                bTRcspEventCallback.onAdapterStatus(this.f5765b, this.f5766c);
                break;
        }
    }
}
