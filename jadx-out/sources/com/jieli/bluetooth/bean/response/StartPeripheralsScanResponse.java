package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class StartPeripheralsScanResponse extends CommonResponse {
    private int result;

    public StartPeripheralsScanResponse(int i3) {
        this.result = i3;
    }

    public int getResult() {
        return this.result;
    }

    public StartPeripheralsScanResponse setResult(int i3) {
        this.result = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.k(new StringBuilder("StartClassBluetoothScanResponse{result="), this.result, '}');
    }
}
