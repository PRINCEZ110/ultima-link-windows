package com.jieli.bluetooth.bean.data;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class DataInfo {
    public static final int DATA_TYPE_RECEIVE = 1;
    public static final int DATA_TYPE_SEND = 0;
    private final int type;

    public DataInfo(int i3) {
        this.type = i3;
    }

    public int getType() {
        return this.type;
    }

    public String toString() {
        return n.k(new StringBuilder("DataInfo{type="), this.type, '}');
    }
}
