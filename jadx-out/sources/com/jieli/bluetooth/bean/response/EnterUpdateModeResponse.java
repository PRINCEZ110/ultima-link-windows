package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class EnterUpdateModeResponse extends CommonResponse {
    private final int canUpdateFlag;

    public EnterUpdateModeResponse(int i3) {
        this.canUpdateFlag = i3;
    }

    public int getCanUpdateFlag() {
        return this.canUpdateFlag;
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.k(new StringBuilder("EnterUpdateModeResponse{canUpdateFlag="), this.canUpdateFlag, '}');
    }
}
