package com.yscoco.kanha.model;

import com.yscoco.kanha.constant.protocol.AncMode;
import com.yscoco.kanha.constant.protocol.WorkMode;
import com.yscoco.kanha.data.BatteryInfo;

/* JADX INFO: loaded from: classes.dex */
public interface DeviceModel {

    public interface IDataCallback<T> {
        void onResult(T t6);
    }

    void getAncMode();

    void getBattery();

    void getConnectStatus();

    String getDeviceInfo();

    void getDeviceName();

    void getDoubleConnect();

    void getDoubleDeviceName();

    void getLdacMode();

    void getSpaceMode();

    void getWorkMode();

    void onClean();

    void setAncMode(AncMode ancMode);

    void setAncModeListener(IDataCallback<AncMode> iDataCallback);

    void setBatteryListener(IDataCallback<BatteryInfo> iDataCallback);

    void setConnectStatusListener(IDataCallback<Boolean> iDataCallback);

    void setDeviceName(String str, IDataCallback<Boolean> iDataCallback);

    void setDeviceNameListener(IDataCallback<String> iDataCallback);

    void setDoubleConnectListener(IDataCallback<WorkMode> iDataCallback);

    void setDualConnect(boolean z4);

    void setLdacMode(boolean z4);

    void setLdacModeListener(IDataCallback<WorkMode> iDataCallback);

    void setPlayStateListener(IDataCallback<Boolean> iDataCallback);

    void setSpaceMode(boolean z4);

    void setSpaceModeListener(IDataCallback<WorkMode> iDataCallback);

    void setVolume(int i3);

    void setWorkMode(WorkMode workMode);

    void setWorkModeListener(IDataCallback<WorkMode> iDataCallback);
}
