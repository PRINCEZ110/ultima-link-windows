package com.jieli.jl_bt_ota.model.response;

import a3.n;
import com.jieli.jl_bt_ota.model.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class InquireUpdateResponse extends CommonResponse {
    private int canUpdateFlag;

    public InquireUpdateResponse(int i3) {
        this.canUpdateFlag = i3;
    }

    public int getCanUpdateFlag() {
        return this.canUpdateFlag;
    }

    @Override // com.jieli.jl_bt_ota.model.base.CommonResponse
    public String toString() {
        return n.k(new StringBuilder("InquireUpdateResponse{canUpdateFlag="), this.canUpdateFlag, '}');
    }
}
