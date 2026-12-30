package com.yscoco.kanha.model;

import com.yscoco.kanha.data.DeviceInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface DeviceScanModel {

    public interface IDeviceListChangeCallback {
        void onDeviceListChange(List<DeviceInfo> list);
    }

    public interface IResultCallBack {
        void onFail();

        void onSuccess();
    }

    void connectDevice(String str, IResultCallBack iResultCallBack);

    void onClean();

    void startBleScan(IDeviceListChangeCallback iDeviceListChangeCallback);

    void stopBleScan();

    void validateDevice(String str, IResultCallBack iResultCallBack);
}
