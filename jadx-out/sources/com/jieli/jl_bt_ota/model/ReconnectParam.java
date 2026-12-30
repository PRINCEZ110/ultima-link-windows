package com.jieli.jl_bt_ota.model;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class ReconnectParam {
    private int flag;
    private final String originalAddress;
    private final String reconnectAddress;
    private int state;
    private final int way;

    public ReconnectParam(String str, int i3, String str2) {
        this.originalAddress = str;
        this.way = i3;
        this.reconnectAddress = str2;
    }

    public int getFlag() {
        return this.flag;
    }

    public String getOriginalAddress() {
        return this.originalAddress;
    }

    public String getReconnectAddress() {
        return this.reconnectAddress;
    }

    public int getWay() {
        return this.way;
    }

    public void setFlag(int i3) {
        this.flag = i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ReconnectParam{originalAddress='");
        sb.append(this.originalAddress);
        sb.append("', way=");
        sb.append(this.way);
        sb.append(", reconnectAddress='");
        sb.append(this.reconnectAddress);
        sb.append("', flag=");
        return n.k(sb, this.flag, '}');
    }
}
