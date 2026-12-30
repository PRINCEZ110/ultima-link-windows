package com.jieli.bluetooth.bean.base;

import com.jieli.bluetooth.constant.BluetoothConstant;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConnectParam {
    private final int protocol;
    protected long timeout;

    public ConnectParam(int i3) {
        this(i3, 30000L);
    }

    public int getProtocol() {
        return this.protocol;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public ConnectParam setTimeout(long j2) {
        this.timeout = j2;
        return this;
    }

    public String toString() {
        return "ConnectParam{protocol=" + BluetoothConstant.printProtocolType(this.protocol) + ", timeout=" + this.timeout + '}';
    }

    public ConnectParam(int i3, long j2) {
        this.protocol = i3;
        this.timeout = j2;
    }
}
