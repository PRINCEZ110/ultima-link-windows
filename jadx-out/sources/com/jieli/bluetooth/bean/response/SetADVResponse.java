package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class SetADVResponse extends CommonResponse {
    private int result;

    public SetADVResponse() {
    }

    public int getResult() {
        return this.result;
    }

    public SetADVResponse setResult(int i3) {
        this.result = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.l(new StringBuilder("SetADVResponse{result="), this.result, "} ");
    }

    public SetADVResponse(int i3) {
        setResult(i3);
    }
}
