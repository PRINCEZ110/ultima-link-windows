package com.jieli.bluetooth.bean.base;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class BaseResponse {
    private byte[] rawData;

    public byte[] getRawData() {
        return this.rawData;
    }

    public void setRawData(byte[] bArr) {
        this.rawData = bArr;
    }

    public String toString() {
        return n.o(this.rawData, new StringBuilder("BaseResponse{rawData="), '}');
    }
}
