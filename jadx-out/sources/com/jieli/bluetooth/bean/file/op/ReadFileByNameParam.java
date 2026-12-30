package com.jieli.bluetooth.bean.file.op;

import a3.n;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public class ReadFileByNameParam extends ReadFileParam {
    private final String fileName;
    private boolean isUnicode;
    private final int offset;

    public ReadFileByNameParam(BluetoothDevice bluetoothDevice, int i3, String str, String str2) {
        super(bluetoothDevice, 0, str2);
        this.offset = i3;
        this.fileName = str;
    }

    public String getFileName() {
        return this.fileName;
    }

    public int getOffset() {
        return this.offset;
    }

    public boolean isUnicode() {
        return this.isUnicode;
    }

    public ReadFileByNameParam setUnicode(boolean z4) {
        this.isUnicode = z4;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.file.op.ReadFileParam, com.jieli.bluetooth.bean.file.op.FileOpParam
    public String toString() {
        StringBuilder sb = new StringBuilder("ReadFileByNameParam{offset=");
        sb.append(this.offset);
        sb.append(", fileName='");
        sb.append(this.fileName);
        sb.append("', isUnicode=");
        return n.n(sb, this.isUnicode, '}');
    }
}
