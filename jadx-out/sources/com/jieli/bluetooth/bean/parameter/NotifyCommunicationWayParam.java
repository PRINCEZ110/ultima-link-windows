package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class NotifyCommunicationWayParam extends BaseParameter {
    private int flag = Integer.MAX_VALUE;
    private final int way;

    public NotifyCommunicationWayParam(int i3) {
        this.way = i3;
    }

    public int getFlag() {
        return this.flag;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.way);
        int i3 = this.flag;
        if (i3 != Integer.MAX_VALUE) {
            byteArrayOutputStream.write(i3);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getWay() {
        return this.way;
    }

    public NotifyCommunicationWayParam setFlag(int i3) {
        this.flag = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("NotifyCommunicationWayParam{way=");
        sb.append(this.way);
        sb.append(", flag=");
        return n.k(sb, this.flag, '}');
    }
}
