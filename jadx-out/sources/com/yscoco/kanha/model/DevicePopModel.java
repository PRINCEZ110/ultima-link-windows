package com.yscoco.kanha.model;

import com.yscoco.kanha.data.DevicePopInfo;

/* JADX INFO: loaded from: classes.dex */
public interface DevicePopModel {

    public interface IDataCallback<T> {
        void onResult(T t6);
    }

    boolean isNeedPop();

    void onClean();

    void recordPop();

    void setDevicePopInfoListener(IDataCallback<DevicePopInfo> iDataCallback);
}
