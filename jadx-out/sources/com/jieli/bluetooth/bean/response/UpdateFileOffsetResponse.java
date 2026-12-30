package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;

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

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("UpdateFileOffsetResponse{updateFileFlagOffset=");
        sb.append(this.updateFileFlagOffset);
        sb.append(", updateFileFlagLen=");
        return n.k(sb, this.updateFileFlagLen, '}');
    }
}
