package com.jieli.bluetooth.bean.data;

/* JADX INFO: loaded from: classes.dex */
public class ReadParams extends DataParams {
    private final short crc;
    private final int dataLen;

    public ReadParams(int i3, int i6, int i7, int i8, int i9, short s4) {
        super(0, i3, i6, i7, i8);
        this.dataLen = i9;
        this.crc = s4;
    }

    public short getCrc() {
        return this.crc;
    }

    public int getDataLen() {
        return this.dataLen;
    }

    @Override // com.jieli.bluetooth.bean.data.DataParams
    public String toString() {
        return "ReadParams{dataLen=" + this.dataLen + ", crc=" + ((int) this.crc) + ", dataType=" + getDataType() + ", version=" + getVersion() + ", sendLimit=" + getSendLimit() + ", receiveLimit=" + getReceiveLimit() + "} ";
    }
}
