package com.jieli.jl_bt_ota.model.base;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class CommonResponse extends BaseResponse {
    private int xmOpCode = -1;

    public int getXmOpCode() {
        return this.xmOpCode;
    }

    public void setXmOpCode(int i3) {
        this.xmOpCode = i3;
    }

    public String toString() {
        return n.k(new StringBuilder("CommonResponse{xmOpCode="), this.xmOpCode, '}');
    }
}
