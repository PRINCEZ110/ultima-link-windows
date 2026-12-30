package com.jieli.bluetooth.bean.file.op;

import a3.n;
import android.bluetooth.BluetoothDevice;
import com.jieli.filebrowse.bean.SDCardBean;
import java.io.File;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class CreateFileParam extends FileOpParam {
    private String encodeType;
    private final File file;
    private boolean isOtherEncode;
    private int maxRenameNum;
    private final String output;
    private final SDCardBean storage;

    public CreateFileParam(BluetoothDevice bluetoothDevice, File file, SDCardBean sDCardBean) {
        this(bluetoothDevice, file, sDCardBean, "");
    }

    public String getEncodeType() {
        return this.encodeType;
    }

    public File getFile() {
        return this.file;
    }

    public int getMaxRenameNum() {
        return this.maxRenameNum;
    }

    public String getOutput() {
        return this.output;
    }

    public SDCardBean getStorage() {
        return this.storage;
    }

    public boolean isOtherEncode() {
        return this.isOtherEncode;
    }

    public boolean isSdkSupportCrc() {
        return true;
    }

    public CreateFileParam setMaxRenameNum(int i3) {
        this.maxRenameNum = i3;
        return this;
    }

    public CreateFileParam setOtherEncode(boolean z4) {
        return setOtherEncode(z4, StandardCharsets.UTF_16LE.name());
    }

    @Override // com.jieli.bluetooth.bean.file.op.FileOpParam
    public String toString() {
        StringBuilder sb = new StringBuilder("CreateFileParam{file=");
        sb.append(this.file);
        sb.append(", storage=");
        sb.append(this.storage);
        sb.append(", output='");
        sb.append(this.output);
        sb.append("', maxRenameNum=");
        sb.append(this.maxRenameNum);
        sb.append(", isOtherEncode=");
        sb.append(this.isOtherEncode);
        sb.append(", encodeType='");
        return n.m(sb, this.encodeType, "'}");
    }

    public CreateFileParam(BluetoothDevice bluetoothDevice, File file, SDCardBean sDCardBean, String str) {
        super(bluetoothDevice, 1);
        this.maxRenameNum = 30;
        this.isOtherEncode = false;
        this.encodeType = StandardCharsets.UTF_16LE.name();
        this.file = file;
        this.storage = sDCardBean;
        this.output = str;
    }

    public CreateFileParam setOtherEncode(boolean z4, String str) {
        this.isOtherEncode = z4;
        this.encodeType = str;
        return this;
    }
}
