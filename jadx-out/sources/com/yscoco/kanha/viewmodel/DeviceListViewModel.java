package com.yscoco.kanha.viewmodel;

import androidx.lifecycle.n0;
import androidx.lifecycle.y;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.data.DeviceListItem;
import com.yscoco.kanha.model.DeviceListModel;
import com.yscoco.kanha.model.DeviceListModelImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeviceListViewModel extends n0 {
    private y deviceListLiveData;
    private final DeviceListModel model = new DeviceListModelImpl();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDeviceList$0(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new DeviceListItem((DeviceInfo) it.next()));
        }
        this.deviceListLiveData.i(arrayList);
    }

    public void connectDevice(String str, DeviceListModel.IConnectCallBack iConnectCallBack) {
        this.model.connectDevice(str, iConnectCallBack);
    }

    public void deleteDevice(String str) {
        this.model.deleteDevice(str);
    }

    public void getDeviceList() {
        this.model.getDeviceInfoList(new com.google.android.material.search.a(7, this));
    }

    public y getDeviceListLiveData() {
        if (this.deviceListLiveData == null) {
            this.deviceListLiveData = new y();
        }
        return this.deviceListLiveData;
    }

    @Override // androidx.lifecycle.n0
    public void onCleared() {
        super.onCleared();
        this.model.onClean();
    }
}
