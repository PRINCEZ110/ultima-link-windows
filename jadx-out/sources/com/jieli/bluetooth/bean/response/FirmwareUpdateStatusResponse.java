package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class FirmwareUpdateStatusResponse extends CommonResponse {
    private final int result;

    public FirmwareUpdateStatusResponse(int i3) {
        this.result = i3;
    }

    public int getResult() {
        return this.result;
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.k(new StringBuilder("FirmwareUpdateStatusResponse{result="), this.result, '}');
    }
}
