package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class StartFileTransferParam extends BaseParameter {
    private byte flag;
    private String path;
    private int size;

    public StartFileTransferParam(String str, int i3) {
        this.path = str;
        this.size = i3;
    }

    public StartFileTransferParam enableDataNeedResponse(boolean z4) {
        if (z4) {
            this.flag = (byte) (this.flag | 1);
            return this;
        }
        this.flag = (byte) (this.flag & 254);
        return this;
    }

    public byte getFlag() {
        return this.flag;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.flag);
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.size));
            String str = this.path;
            if (str != null) {
                byteArrayOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String getPath() {
        return this.path;
    }

    public int getSize() {
        return this.size;
    }

    public StartFileTransferParam setFlag(byte b3) {
        this.flag = b3;
        return this;
    }

    public StartFileTransferParam setPath(String str) {
        this.path = str;
        return this;
    }

    public StartFileTransferParam setSize(int i3) {
        this.size = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("StartFileTransferParam{flag=");
        sb.append((int) this.flag);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", path='");
        return n.m(sb, this.path, "'}");
    }
}
