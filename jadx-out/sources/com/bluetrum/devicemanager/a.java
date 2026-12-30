package com.bluetrum.devicemanager;

import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3211d;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i3) {
        this.f3208a = i3;
        this.f3210c = obj;
        this.f3209b = obj2;
        this.f3211d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3208a) {
            case 0:
                ((ABBlockDb) this.f3210c).lambda$getBlockRecordAsync$6((String) this.f3209b, (ABBlockDb.Callback) this.f3211d);
                break;
            case 1:
                ((ABDeviceDb) this.f3210c).lambda$getPodDevice$5((String) this.f3209b, (ABDeviceDb.Callback) this.f3211d);
                break;
            case 2:
                ((DeviceCommManager.RequestCallback) this.f3210c).onComplete((Request) this.f3209b, this.f3211d);
                break;
            default:
                ((DeviceCommManager) this.f3210c).lambda$sendRequest$1((Request) this.f3209b, (DeviceCommManager.RequestCallback) this.f3211d);
                break;
        }
    }
}
