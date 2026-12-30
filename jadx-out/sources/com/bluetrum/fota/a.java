package com.bluetrum.fota;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OtaManager.EventListener f3232b;

    public /* synthetic */ a(OtaManager.EventListener eventListener, int i3) {
        this.f3231a = i3;
        this.f3232b = eventListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3231a) {
            case 0:
                this.f3232b.onOtaStart();
                break;
            case 1:
                this.f3232b.onOtaPause();
                break;
            case 2:
                this.f3232b.onOtaContinue();
                break;
            default:
                this.f3232b.onOtaFinish();
                break;
        }
    }
}
