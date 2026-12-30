package com.jieli.bluetooth.bean.history;

import com.jieli.bluetooth.tool.DeviceAddrManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HistoryBtDeviceList {
    private List<HistoryBluetoothDevice> list = new ArrayList();

    public List<HistoryBluetoothDevice> getList() {
        return this.list;
    }

    public void setList(List<HistoryBluetoothDevice> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.list = list;
    }

    public String toString() {
        return DeviceAddrManager.gson.toJson(this);
    }
}
