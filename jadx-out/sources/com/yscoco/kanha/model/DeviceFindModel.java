package com.yscoco.kanha.model;

import com.yscoco.kanha.constant.protocol.DeviceFindState;
import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.data.DeviceFindInfo;

/* JADX INFO: loaded from: classes.dex */
public interface DeviceFindModel {

    public interface IDataCallback<T> {
        void onResult(T t6);
    }

    public interface IResultCallback {
        void onFail();

        void onSuccess();
    }

    void getDeviceFindInfo();

    void onClean();

    void setDeviceFindInfoListener(IDataCallback<DeviceFindInfo> iDataCallback);

    void setDeviceFindRing(DeviceSide deviceSide, DeviceFindState deviceFindState, IResultCallback iResultCallback);
}
