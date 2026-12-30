package com.yscoco.kanha.model;

import com.yscoco.kanha.data.DeviceInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface DeviceListModel {

    public interface IConnectCallBack {
        void onFail();

        void onSuccess();
    }

    public interface IDeviceListCallBack {
        void onResult(List<DeviceInfo> list);
    }

    void connectDevice(String str, IConnectCallBack iConnectCallBack);

    void deleteDevice(String str);

    void getDeviceInfoList(IDeviceListCallBack iDeviceListCallBack);

    void onClean();
}
