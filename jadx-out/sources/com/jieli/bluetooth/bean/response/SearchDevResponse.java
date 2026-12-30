package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class SearchDevResponse extends CommonResponse {
    private int result;

    public SearchDevResponse(int i3) {
        this.result = i3;
    }

    public int getResult() {
        return this.result;
    }

    public SearchDevResponse setResult(int i3) {
        this.result = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.l(new StringBuilder("SearchDevResponse{result="), this.result, "} ");
    }
}
