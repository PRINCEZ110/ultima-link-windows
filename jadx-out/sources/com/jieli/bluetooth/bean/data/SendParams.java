package com.jieli.bluetooth.bean.data;

import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CryptoUtil;

/* JADX INFO: loaded from: classes.dex */
public class SendParams extends DataParams {
    private final byte[] data;

    public SendParams(int i3, int i6, int i7, int i8, byte[] bArr) {
        super(1, i3, i6, i7, i8);
        this.data = bArr;
    }

    public byte[] getData() {
        return this.data;
    }

    public short getDataCrc() {
        byte[] bArr = this.data;
        if (bArr == null) {
            return (short) 0;
        }
        return CryptoUtil.CRC16(bArr, (short) 0);
    }

    public int getDataLen() {
        byte[] bArr = this.data;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    @Override // com.jieli.bluetooth.bean.data.DataParams
    public String toString() {
        return "SendParams{data=" + CHexConver.bytesToStr(this.data) + ", dataType=" + getDataType() + ", version=" + getVersion() + ", sendLimit=" + getSendLimit() + ", receiveLimit=" + getReceiveLimit() + '}';
    }
}
