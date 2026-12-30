package com.yscoco.kanha.viewmodel;

import androidx.lifecycle.n0;
import androidx.lifecycle.y;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.constant.protocol.AncMode;
import com.yscoco.kanha.constant.protocol.WorkMode;
import com.yscoco.kanha.data.BatteryInfo;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.model.DeviceModel;
import com.yscoco.kanha.model.DeviceModelImpl;

/* JADX INFO: loaded from: classes.dex */
public class DeviceViewModel extends n0 {
    private y ancModeLiveData;
    private y batteryLiveData;
    private y connectSideLiveData;
    private y connectStateLiveData;
    private y deviceNameLiveData;
    private y doubleConnectLiveData;
    private y ldacModeLiveData;
    private final DeviceModel model = new DeviceModelImpl();
    private y spaceModeLiveData;
    private y workModeLiveData;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getAncModeLiveData$3(AncMode ancMode) {
        this.ancModeLiveData.i(ancMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getBatteryLiveData$2(BatteryInfo batteryInfo) {
        this.batteryLiveData.i(batteryInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getConnectStateLiveData$0(Boolean bool) {
        this.connectStateLiveData.i(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDeviceNameLiveData$1(String str) {
        this.deviceNameLiveData.i(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDoubleConnectLiveData$5(WorkMode workMode) {
        this.doubleConnectLiveData.i(workMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLdacLiveData$7(WorkMode workMode) {
        this.ldacModeLiveData.i(workMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getSpaceModeLiveData$6(WorkMode workMode) {
        this.spaceModeLiveData.i(workMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getWorkModeLiveData$4(WorkMode workMode) {
        this.workModeLiveData.i(workMode);
    }

    public void getAncMode() {
        this.model.getAncMode();
    }

    public y getAncModeLiveData() {
        if (this.ancModeLiveData == null) {
            this.ancModeLiveData = new y();
            this.model.setAncModeListener(new a(this, 6));
        }
        return this.ancModeLiveData;
    }

    public void getBattery() {
        this.model.getBattery();
    }

    public y getBatteryLiveData() {
        if (this.batteryLiveData == null) {
            this.batteryLiveData = new y();
            this.model.setBatteryListener(new a(this, 1));
        }
        return this.batteryLiveData;
    }

    public y getConnectStateLiveData() {
        if (this.connectStateLiveData == null) {
            this.connectStateLiveData = new y();
            this.model.setConnectStatusListener(new a(this, 0));
            getConnectStatus();
        }
        return this.connectStateLiveData;
    }

    public void getConnectStatus() {
        this.model.getConnectStatus();
    }

    public void getDeviceName() {
        this.model.getDeviceName();
    }

    public y getDeviceNameLiveData() {
        if (this.deviceNameLiveData == null) {
            this.deviceNameLiveData = new y();
            this.model.setDeviceNameListener(new a(this, 2));
        }
        return this.deviceNameLiveData;
    }

    public void getDoubleConnect() {
        this.model.getDoubleConnect();
    }

    public y getDoubleConnectLiveData() {
        if (this.doubleConnectLiveData == null) {
            this.doubleConnectLiveData = new y();
            this.model.setDoubleConnectListener(new a(this, 4));
        }
        return this.doubleConnectLiveData;
    }

    public void getDoubleDeviceName() {
        this.model.getDoubleDeviceName();
    }

    public y getLdacLiveData() {
        if (this.ldacModeLiveData == null) {
            this.ldacModeLiveData = new y();
            this.model.setLdacModeListener(new a(this, 3));
        }
        return this.ldacModeLiveData;
    }

    public void getLdacMode() {
        this.model.getLdacMode();
    }

    public void getSpaceMode() {
        this.model.getSpaceMode();
    }

    public y getSpaceModeLiveData() {
        if (this.spaceModeLiveData == null) {
            this.spaceModeLiveData = new y();
            this.model.setSpaceModeListener(new a(this, 7));
        }
        return this.spaceModeLiveData;
    }

    public String getVersion() {
        return this.model.getDeviceInfo();
    }

    public void getWorkMode() {
        this.model.getWorkMode();
    }

    public y getWorkModeLiveData() {
        if (this.workModeLiveData == null) {
            this.workModeLiveData = new y();
            this.model.setWorkModeListener(new a(this, 5));
        }
        return this.workModeLiveData;
    }

    public boolean isSupportAnc() {
        Product currentProduct = DeviceManager.getInstance().getCurrentProduct();
        return currentProduct != null && currentProduct.isSupportAnc();
    }

    public boolean isSupportOta() {
        Product currentProduct = DeviceManager.getInstance().getCurrentProduct();
        return currentProduct != null && currentProduct.isSupportOta();
    }

    public boolean isSupportSpatialAudio() {
        Product currentProduct = DeviceManager.getInstance().getCurrentProduct();
        return currentProduct != null && currentProduct.isSupportSpatialAudio();
    }

    @Override // androidx.lifecycle.n0
    public void onCleared() {
        super.onCleared();
        this.model.onClean();
    }

    public void setAncMode(AncMode ancMode) {
        this.model.setAncMode(ancMode);
    }

    public void setDeviceName(String str, DeviceModel.IDataCallback<Boolean> iDataCallback) {
        this.model.setDeviceName(str, iDataCallback);
    }

    public void setDualConnect(boolean z4) {
        this.model.setDualConnect(z4);
    }

    public void setLdacMode(boolean z4) {
        this.model.setLdacMode(z4);
    }

    public void setSpaceMode(boolean z4) {
        this.model.setSpaceMode(z4);
    }

    public void setVoice(int i3) {
        this.model.setVolume(i3);
    }

    public void setWorkMode(WorkMode workMode) {
        this.model.setWorkMode(workMode);
    }
}
