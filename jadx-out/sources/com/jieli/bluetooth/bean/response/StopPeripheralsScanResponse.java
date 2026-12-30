package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class StopPeripheralsScanResponse extends CommonResponse {
    private int result;

    public StopPeripheralsScanResponse(int i3) {
        this.result = i3;
    }

    public int getResult() {
        return this.result;
    }

    public StopPeripheralsScanResponse setResult(int i3) {
        this.result = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.k(new StringBuilder("StopClassBluetoothScanResponse{result="), this.result, '}');
    }
}
