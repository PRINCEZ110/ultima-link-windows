package com.bluetrum.devicemanager;

import com.bluetrum.devicemanager.cmd.payloadhandler.PayloadHandler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PayloadHandler f3226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3227c;

    public /* synthetic */ f(PayloadHandler payloadHandler, Object obj, int i3) {
        this.f3225a = i3;
        this.f3226b = payloadHandler;
        this.f3227c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3225a) {
            case 0:
                DeviceCommManager.lambda$processDeviceInfo$3(this.f3226b, this.f3227c);
                break;
            default:
                DeviceCommManager.lambda$processNotification$5(this.f3226b, this.f3227c);
                break;
        }
    }
}
