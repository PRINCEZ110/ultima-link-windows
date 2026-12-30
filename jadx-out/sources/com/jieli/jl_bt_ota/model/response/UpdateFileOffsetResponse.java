package com.jieli.jl_bt_ota.model.response;

import a3.n;
import com.jieli.jl_bt_ota.model.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class UpdateFileOffsetResponse extends CommonResponse {
    private int updateFileFlagLen;
    private int updateFileFlagOffset;

    public int getUpdateFileFlagLen() {
        return this.updateFileFlagLen;
    }

    public int getUpdateFileFlagOffset() {
        return this.updateFileFlagOffset;
    }

    public UpdateFileOffsetResponse setUpdateFileFlagLen(int i3) {
        this.updateFileFlagLen = i3;
        return this;
    }

    public UpdateFileOffsetResponse setUpdateFileFlagOffset(int i3) {
        this.updateFileFlagOffset = i3;
        return this;
    }

    @Override // com.jieli.jl_bt_ota.model.base.CommonResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("UpdateFileOffsetResponse{updateFileFlagOffset=");
        sb.append(this.updateFileFlagOffset);
        sb.append(", updateFileFlagLen=");
        return n.k(sb, this.updateFileFlagLen, '}');
    }
}
