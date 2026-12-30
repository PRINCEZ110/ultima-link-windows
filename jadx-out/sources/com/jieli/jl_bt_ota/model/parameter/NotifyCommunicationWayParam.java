package com.jieli.jl_bt_ota.model.parameter;

import a3.n;
import com.jieli.jl_bt_ota.model.base.BaseParameter;

/* JADX INFO: loaded from: classes.dex */
public class NotifyCommunicationWayParam extends BaseParameter {
    private int reconnect;
    private int way;

    public NotifyCommunicationWayParam(int i3, int i6) {
        this.way = i3;
        this.reconnect = i6;
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter, com.jieli.jl_bt_ota.interfaces.command.IParamBase
    public byte[] getParamData() {
        return new byte[]{(byte) this.way, (byte) this.reconnect};
    }

    public int getReconnect() {
        return this.reconnect;
    }

    public int getWay() {
        return this.way;
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("NotifyCommunicationWayParam{way=");
        sb.append(this.way);
        sb.append("reconnect=");
        return n.k(sb, this.reconnect, '}');
    }
}
