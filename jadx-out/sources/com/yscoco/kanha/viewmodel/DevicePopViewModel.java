package com.yscoco.kanha.viewmodel;

import androidx.lifecycle.n0;
import androidx.lifecycle.y;
import com.yscoco.kanha.constant.DevicePopState;
import com.yscoco.kanha.constant.SpConstant;
import com.yscoco.kanha.data.DevicePopInfo;
import com.yscoco.kanha.model.DevicePopModel;
import com.yscoco.kanha.model.DevicePopModelImpl;
import com.yscoco.lib.util.SpUtil;

/* JADX INFO: loaded from: classes.dex */
public class DevicePopViewModel extends n0 {
    private y devicePopInfoLiveData;
    private final DevicePopModel model = new DevicePopModelImpl();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDevicePopInfoLiveData$0(DevicePopInfo devicePopInfo) {
        this.devicePopInfoLiveData.i(devicePopInfo);
    }

    public y getDevicePopInfoLiveData() {
        if (this.devicePopInfoLiveData == null) {
            this.devicePopInfoLiveData = new y();
            this.model.setDevicePopInfoListener(new com.google.android.material.search.a(8, this));
        }
        return this.devicePopInfoLiveData;
    }

    public boolean isDevicePopupOn() {
        SpUtil spUtil = SpUtil.getInstance();
        DevicePopState devicePopState = DevicePopState.ON;
        return DevicePopState.valueOf(spUtil.getInt(SpConstant.AUTO_POPUP_STATE, devicePopState.getValue())) == devicePopState;
    }

    public boolean isNeedPop() {
        return this.model.isNeedPop();
    }

    public void recordPop() {
        this.model.recordPop();
    }

    public void setDevicePopState(DevicePopState devicePopState) {
        if (devicePopState == null) {
            return;
        }
        SpUtil.getInstance().putInt(SpConstant.AUTO_POPUP_STATE, devicePopState.getValue());
        SpUtil.getInstance().putString(SpConstant.SET_POPUP_STATE_TIME, String.valueOf(System.currentTimeMillis() / 1000));
    }
}
