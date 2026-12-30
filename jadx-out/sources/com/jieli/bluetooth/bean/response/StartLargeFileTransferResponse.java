package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class StartLargeFileTransferResponse extends CommonResponse {
    private short transferMtu;

    public StartLargeFileTransferResponse(short s4) {
        this.transferMtu = s4;
    }

    public short getTransferMtu() {
        return this.transferMtu;
    }

    public void setTransferMtu(short s4) {
        this.transferMtu = s4;
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.k(new StringBuilder("StartLargeFileTransferResponse{transferMtu="), this.transferMtu, '}');
    }

    public StartLargeFileTransferResponse() {
        this.transferMtu = (short) 265;
    }
}
