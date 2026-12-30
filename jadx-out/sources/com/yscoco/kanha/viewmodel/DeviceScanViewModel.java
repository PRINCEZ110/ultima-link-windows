package com.yscoco.kanha.viewmodel;

import a3.n;
import androidx.lifecycle.n0;
import androidx.lifecycle.y;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.data.DeviceListItem;
import com.yscoco.kanha.model.DeviceScanModel;
import com.yscoco.kanha.model.DeviceScanModelImpl;
import com.yscoco.kanha.util.AnrDebugLog;
import com.yscoco.lib.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeviceScanViewModel extends n0 {
    private y deviceListLiveData;
    private final DeviceScanModel model = new DeviceScanModelImpl();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startScan$0(List list) {
        long jStart = AnrDebugLog.start();
        StringBuilder sbP = n.p(list != null ? list.size() : 0, "onDeviceListChange callback start size=", " thread=");
        sbP.append(Thread.currentThread().getName());
        AnrDebugLog.log("DeviceScanViewModel", sbP.toString());
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DeviceInfo deviceInfo = (DeviceInfo) it.next();
            DeviceListItem deviceListItem = new DeviceListItem(deviceInfo);
            deviceListItem.setProductImageResId(deviceInfo.getImageResId());
            arrayList.add(deviceListItem);
        }
        LogUtil.debug("DeviceScanViewModel", "deviceListLiveData postValue deviceListItems size=" + arrayList.size());
        this.deviceListLiveData.i(arrayList);
        AnrDebugLog.logWithDuration("DeviceScanViewModel", "onDeviceListChange callback postValue done", jStart);
    }

    private void startScan() {
        this.model.startBleScan(new com.google.android.material.search.a(9, this));
    }

    public void connectDevice(String str, DeviceScanModel.IResultCallBack iResultCallBack) {
        this.model.connectDevice(str, iResultCallBack);
    }

    public y getDeviceListLiveData() {
        if (this.deviceListLiveData == null) {
            this.deviceListLiveData = new y();
        }
        startScan();
        return this.deviceListLiveData;
    }

    @Override // androidx.lifecycle.n0
    public void onCleared() {
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log("DeviceScanViewModel", "onCleared start (stopBleScan)");
        super.onCleared();
        this.model.onClean();
        AnrDebugLog.logWithDuration("DeviceScanViewModel", "onCleared end", jStart);
    }

    public void validateDevice(String str, DeviceScanModel.IResultCallBack iResultCallBack) {
        this.model.validateDevice(str, iResultCallBack);
    }
}
