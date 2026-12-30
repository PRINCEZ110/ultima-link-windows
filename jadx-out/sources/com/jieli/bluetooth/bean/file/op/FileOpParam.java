package com.jieli.bluetooth.bean.file.op;

import a3.n;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public abstract class FileOpParam {
    public static final int OP_CREATE_FILE = 1;
    public static final int OP_DELETE_FILE = 3;
    public static final int OP_READ_FILE = 2;
    public static final int OP_SMALL_FILE_CREATE = 34;
    public static final int OP_SMALL_FILE_DELETE = 36;
    public static final int OP_SMALL_FILE_LIST = 32;
    public static final int OP_SMALL_FILE_READ = 33;
    public static final int OP_SMALL_FILE_UPDATE = 35;
    private final BluetoothDevice device;
    private final int operation;

    public FileOpParam(BluetoothDevice bluetoothDevice, int i3) {
        this.device = bluetoothDevice;
        this.operation = i3;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public int getOperation() {
        return this.operation;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FileOpParam{device=");
        sb.append(this.device);
        sb.append(", operation=");
        return n.k(sb, this.operation, '}');
    }
}
