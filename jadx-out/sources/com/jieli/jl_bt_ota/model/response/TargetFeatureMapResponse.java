package com.jieli.jl_bt_ota.model.response;

import a3.n;
import com.jieli.jl_bt_ota.model.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class TargetFeatureMapResponse extends CommonResponse {
    private int mask;

    public TargetFeatureMapResponse() {
    }

    public int getMask() {
        return this.mask;
    }

    public void setMask(int i3) {
        this.mask = i3;
    }

    @Override // com.jieli.jl_bt_ota.model.base.CommonResponse
    public String toString() {
        return n.k(new StringBuilder("GetTargetFeatureMapResponse{mask="), this.mask, '}');
    }

    public TargetFeatureMapResponse(int i3) {
        setMask(i3);
    }
}
