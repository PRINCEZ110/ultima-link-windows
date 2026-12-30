package com.jieli.bluetooth.bean.file.op;

import a3.n;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public abstract class DeleteFileParam extends FileOpParam {
    public static final int WAY_DELETE_FILE_BY_CLUSTER = 0;
    public static final int WAY_DELETE_FILE_BY_NAME = 1;
    private final int way;

    public DeleteFileParam(BluetoothDevice bluetoothDevice, int i3) {
        super(bluetoothDevice, 3);
        this.way = i3;
    }

    public int getWay() {
        return this.way;
    }

    @Override // com.jieli.bluetooth.bean.file.op.FileOpParam
    public String toString() {
        return n.k(new StringBuilder("DeleteFileParam{way="), this.way, '}');
    }
}
