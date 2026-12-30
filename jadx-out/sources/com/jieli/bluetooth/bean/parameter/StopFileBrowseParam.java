package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;

/* JADX INFO: loaded from: classes.dex */
public class StopFileBrowseParam extends BaseParameter {
    private byte reason;

    public StopFileBrowseParam(byte b3) {
        this.reason = b3;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        return new byte[]{this.reason};
    }

    public byte getReason() {
        return this.reason;
    }

    public void setReason(byte b3) {
        this.reason = b3;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return n.k(new StringBuilder("StopFileBrowseParam{reason="), this.reason, '}');
    }
}
