package com.jieli.bluetooth.bean.file.op;

import a3.n;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public class DeleteFileByNameParam extends DeleteFileParam {
    private final String filename;

    public DeleteFileByNameParam(BluetoothDevice bluetoothDevice, String str) {
        super(bluetoothDevice, 1);
        this.filename = str;
    }

    public String getFilename() {
        return this.filename;
    }

    @Override // com.jieli.bluetooth.bean.file.op.DeleteFileParam, com.jieli.bluetooth.bean.file.op.FileOpParam
    public String toString() {
        return n.m(new StringBuilder("DeleteFileByNameParam{filename='"), this.filename, "'}");
    }
}
