package com.bluetrum.devicemanager;

import com.bluetrum.devicemanager.db.BaseDevice;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ABDeviceDb f3223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BaseDevice f3224c;

    public /* synthetic */ e(ABDeviceDb aBDeviceDb, BaseDevice baseDevice, int i3) {
        this.f3222a = i3;
        this.f3223b = aBDeviceDb;
        this.f3224c = baseDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3222a) {
            case 0:
                this.f3223b.lambda$deletePodDevice$2(this.f3224c);
                break;
            case 1:
                this.f3223b.lambda$insertBaseDevice$0(this.f3224c);
                break;
            default:
                this.f3223b.lambda$updatePodDevice$1(this.f3224c);
                break;
        }
    }
}
