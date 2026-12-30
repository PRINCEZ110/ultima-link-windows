package com.bluetrum.devicemanager.db;

/* JADX INFO: loaded from: classes.dex */
public class BaseDevice {
    private String address;
    private String name;
    private byte[] random;

    public BaseDevice(String str, String str2, byte[] bArr) {
        this.address = str;
        this.name = str2;
        this.random = bArr;
    }

    public String getAddress() {
        return this.address;
    }

    public String getName() {
        return this.name;
    }

    public byte[] getRandom() {
        return this.random;
    }
}
