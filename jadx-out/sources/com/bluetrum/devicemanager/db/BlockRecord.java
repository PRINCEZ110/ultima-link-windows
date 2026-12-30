package com.bluetrum.devicemanager.db;

/* JADX INFO: loaded from: classes.dex */
public class BlockRecord {
    private String address;
    private long blockTime;

    public BlockRecord(String str, long j2) {
        this.address = str;
        this.blockTime = j2;
    }

    public String getAddress() {
        return this.address;
    }

    public long getBlockTime() {
        return this.blockTime;
    }
}
