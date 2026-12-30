package com.jieli.bluetooth.bean.data;

import a3.n;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public class ReceivedDataInfo extends DataInfo {
    private final byte[] data;
    private final BluetoothDevice device;

    public ReceivedDataInfo(BluetoothDevice bluetoothDevice, byte[] bArr) {
        super(1);
        this.device = bluetoothDevice;
        this.data = bArr;
    }

    public byte[] getData() {
        return this.data;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    @Override // com.jieli.bluetooth.bean.data.DataInfo
    public String toString() {
        StringBuilder sb = new StringBuilder("ReceivedDataInfo{device=");
        sb.append(this.device);
        sb.append(", data=");
        return n.o(this.data, sb, '}');
    }
}
