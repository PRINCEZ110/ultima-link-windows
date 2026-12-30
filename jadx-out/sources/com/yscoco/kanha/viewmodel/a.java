package com.yscoco.kanha.viewmodel;

import com.yscoco.kanha.constant.protocol.AncMode;
import com.yscoco.kanha.constant.protocol.WorkMode;
import com.yscoco.kanha.data.BatteryInfo;
import com.yscoco.kanha.model.DeviceModel;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements DeviceModel.IDataCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DeviceViewModel f8244b;

    public /* synthetic */ a(DeviceViewModel deviceViewModel, int i3) {
        this.f8243a = i3;
        this.f8244b = deviceViewModel;
    }

    @Override // com.yscoco.kanha.model.DeviceModel.IDataCallback
    public final void onResult(Object obj) {
        switch (this.f8243a) {
            case 0:
                this.f8244b.lambda$getConnectStateLiveData$0((Boolean) obj);
                break;
            case 1:
                this.f8244b.lambda$getBatteryLiveData$2((BatteryInfo) obj);
                break;
            case 2:
                this.f8244b.lambda$getDeviceNameLiveData$1((String) obj);
                break;
            case 3:
                this.f8244b.lambda$getLdacLiveData$7((WorkMode) obj);
                break;
            case 4:
                this.f8244b.lambda$getDoubleConnectLiveData$5((WorkMode) obj);
                break;
            case 5:
                this.f8244b.lambda$getWorkModeLiveData$4((WorkMode) obj);
                break;
            case 6:
                this.f8244b.lambda$getAncModeLiveData$3((AncMode) obj);
                break;
            default:
                this.f8244b.lambda$getSpaceModeLiveData$6((WorkMode) obj);
                break;
        }
    }
}
