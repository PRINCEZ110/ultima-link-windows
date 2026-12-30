package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class DelDevFileParam extends BaseParameter {
    private final int cluster;
    private final int devHandle;
    private final boolean last;
    private final byte type;

    public DelDevFileParam(int i3, byte b3, int i6, boolean z4) {
        this.devHandle = i3;
        this.type = b3;
        this.cluster = i6;
        this.last = z4;
    }

    public int getCluster() {
        return this.cluster;
    }

    public int getDevHandle() {
        return this.devHandle;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.last ? 1 : 0);
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.devHandle));
            byteArrayOutputStream.write(this.type);
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.cluster));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public byte getType() {
        return this.type;
    }

    public boolean isLast() {
        return this.last;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("DelDevFileParam{devHandle=");
        sb.append(this.devHandle);
        sb.append(", type=");
        sb.append((int) this.type);
        sb.append(", cluster=");
        sb.append(this.cluster);
        sb.append(", last=");
        return n.n(sb, this.last, '}');
    }
}
