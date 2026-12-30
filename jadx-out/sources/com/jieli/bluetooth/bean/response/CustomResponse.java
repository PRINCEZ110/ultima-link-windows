package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class CustomResponse extends CommonResponse {
    private byte[] data;

    public CustomResponse(byte[] bArr) {
        this.data = bArr;
    }

    public byte[] getData() {
        return this.data;
    }

    public CustomResponse setData(byte[] bArr) {
        this.data = bArr;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.o(this.data, new StringBuilder("CustomParam{data="), '}');
    }

    public CustomResponse() {
    }
}
