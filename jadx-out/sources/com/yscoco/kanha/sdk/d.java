package com.yscoco.kanha.sdk;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8193b;

    public /* synthetic */ d(int i3, Object obj) {
        this.f8192a = i3;
        this.f8193b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8192a) {
            case 0:
                ((SDKUtils.AnonymousClass4) this.f8193b).lambda$onReceiveAuthResult$1();
                break;
            case 1:
                ((SDKUtils.AnonymousClass4) this.f8193b).lambda$onReceiveAuthResult$2();
                break;
            default:
                ((SDKUtils.AnonymousClass2) this.f8193b).lambda$onReceive$0();
                break;
        }
    }
}
