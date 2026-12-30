package com.jieli.bluetooth.bean.auracast;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class ScanOption {
    private boolean isFilterBroadcast;
    private final long timeout;

    public ScanOption() {
        this(48000L);
    }

    public long getTimeout() {
        return this.timeout;
    }

    public boolean isFilterBroadcast() {
        return this.isFilterBroadcast;
    }

    public ScanOption setFilterBroadcast(boolean z4) {
        this.isFilterBroadcast = z4;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ScanOption{timeout=");
        sb.append(this.timeout);
        sb.append(", isFilterBroadcast=");
        return n.n(sb, this.isFilterBroadcast, '}');
    }

    public ScanOption(long j2) {
        this.timeout = j2;
        this.isFilterBroadcast = true;
    }
}
