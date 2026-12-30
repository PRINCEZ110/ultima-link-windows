package com.jieli.bluetooth.bean.file.op;

import a3.n;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public class ReadFileByClusterParam extends ReadFileParam {
    private final int cluster;
    private final int devHandle;
    private final int offset;

    public ReadFileByClusterParam(BluetoothDevice bluetoothDevice, int i3, int i6, int i7, String str) {
        super(bluetoothDevice, 1, str);
        this.devHandle = i3;
        this.offset = i6;
        this.cluster = i7;
    }

    public int getCluster() {
        return this.cluster;
    }

    public int getDevHandle() {
        return this.devHandle;
    }

    public int getOffset() {
        return this.offset;
    }

    @Override // com.jieli.bluetooth.bean.file.op.ReadFileParam, com.jieli.bluetooth.bean.file.op.FileOpParam
    public String toString() {
        StringBuilder sb = new StringBuilder("ReadFileByClusterParam{devHandle=");
        sb.append(this.devHandle);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", cluster=");
        return n.k(sb, this.cluster, '}');
    }
}
