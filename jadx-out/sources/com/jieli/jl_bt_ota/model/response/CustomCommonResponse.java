package com.jieli.jl_bt_ota.model.response;

import a3.n;
import com.jieli.jl_bt_ota.model.base.CommonResponse;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class CustomCommonResponse extends CommonResponse {
    private int jlOpCode;

    public int getJlOpCode() {
        return this.jlOpCode;
    }

    public void setJlOpCode(int i3) {
        this.jlOpCode = i3;
    }

    @Override // com.jieli.jl_bt_ota.model.base.CommonResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("CustomCommonResponse{rawData=");
        sb.append(Arrays.toString(getRawData()));
        sb.append("\nxmOpCode=");
        sb.append(getXmOpCode());
        sb.append("\njlOpCode=");
        return n.k(sb, this.jlOpCode, '}');
    }
}
