package com.jieli.bluetooth.bean.file.op;

import a3.n;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes.dex */
public class ReadFileByNameParam2 extends ReadFileParam {
    private final int devHandle;
    private final String filename;
    private boolean isUnicode;
    private final int offset;

    public ReadFileByNameParam2(BluetoothDevice bluetoothDevice, int i3, int i6, String str, String str2) {
        super(bluetoothDevice, 2, str2);
        this.devHandle = i3;
        this.offset = i6;
        this.filename = str;
    }

    public int getDevHandle() {
        return this.devHandle;
    }

    public String getFilename() {
        return this.filename;
    }

    public int getOffset() {
        return this.offset;
    }

    public boolean isUnicode() {
        return this.isUnicode;
    }

    public ReadFileByNameParam2 setUnicode(boolean z4) {
        this.isUnicode = z4;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.file.op.ReadFileParam, com.jieli.bluetooth.bean.file.op.FileOpParam
    public String toString() {
        StringBuilder sb = new StringBuilder("ReadFileByNameParam2{devHandle=");
        sb.append(this.devHandle);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", filename='");
        sb.append(this.filename);
        sb.append("', isUnicode=");
        return n.n(sb, this.isUnicode, '}');
    }
}
