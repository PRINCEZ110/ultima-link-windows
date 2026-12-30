package com.jieli.bluetooth.bean.data;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class DataParams {
    private final int dataType;
    private int receiveLimit;
    private int sendLimit;
    private final int version;
    private final int way;

    public DataParams(int i3, int i6, int i7, int i8, int i9) {
        this.way = i3;
        this.dataType = i6;
        this.version = i7;
        setSendLimit(i8).setReceiveLimit(i9);
    }

    public int getDataType() {
        return this.dataType;
    }

    public int getReceiveLimit() {
        return this.receiveLimit;
    }

    public int getSendLimit() {
        return this.sendLimit;
    }

    public int getVersion() {
        return this.version;
    }

    public int getWay() {
        return this.way;
    }

    public DataParams setReceiveLimit(int i3) {
        this.receiveLimit = i3;
        return this;
    }

    public DataParams setSendLimit(int i3) {
        this.sendLimit = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DataParams{dataType=");
        sb.append(this.dataType);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", sendLimit=");
        sb.append(this.sendLimit);
        sb.append(", receiveLimit=");
        return n.k(sb, this.receiveLimit, '}');
    }
}
