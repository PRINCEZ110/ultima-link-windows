package com.jieli.bluetooth.bean.base;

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

    @Override // com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.k(new StringBuilder("CommonResponse{xmOpCode="), this.xmOpCode, '}');
    }
}
