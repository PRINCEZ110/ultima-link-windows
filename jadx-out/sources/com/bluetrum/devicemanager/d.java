package com.bluetrum.devicemanager;

import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.devicemanager.db.BaseDevice;
import com.bluetrum.devicemanager.db.BlockRecord;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3221c;

    public /* synthetic */ d(int i3, Object obj, Object obj2) {
        this.f3219a = i3;
        this.f3220b = obj;
        this.f3221c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3219a) {
            case 0:
                ((ABBlockDb.Callback) this.f3220b).onComplete((BlockRecord) this.f3221c);
                break;
            case 1:
                ((ABBlockDb) this.f3220b).lambda$deleteBlockRecord$4((String) this.f3221c);
                break;
            case 2:
                ((ABDeviceDb) this.f3220b).lambda$deletePodDevice$3((String) this.f3221c);
                break;
            case 3:
                ((ABDeviceDb.Callback) this.f3220b).onComplete((BaseDevice) this.f3221c);
                break;
            case 4:
                ((ResponseHandler) this.f3220b).lambda$handleFrameData$0((byte[]) this.f3221c);
                break;
            case 5:
                ((DeviceCommManager.NotificationCallback) this.f3220b).onReceiveNotification(this.f3221c);
                break;
            case 6:
                ((DeviceCommManager.RequestCallback) this.f3220b).onTimeout((Request) this.f3221c);
                break;
            default:
                ((DeviceCommManager.DeviceInfoCallback) this.f3220b).onReceiveInfo(this.f3221c);
                break;
        }
    }
}
