package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class FirmwareUpdateBlockResponse extends CommonResponse {
    private byte[] firmwareUpdateBlockData;

    public byte[] getFirmwareUpdateBlockData() {
        return this.firmwareUpdateBlockData;
    }

    public FirmwareUpdateBlockResponse setFirmwareUpdateBlockData(byte[] bArr) {
        this.firmwareUpdateBlockData = bArr;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.o(this.firmwareUpdateBlockData, new StringBuilder("FirmwareUpdateBlockResponse{firmwareUpdateBlockData="), '}');
    }
}
