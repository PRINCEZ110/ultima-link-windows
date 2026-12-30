package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;

/* JADX INFO: loaded from: classes.dex */
public class StopSpeechParam extends BaseParameter {
    private byte reason;

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        return new byte[]{this.reason};
    }

    public byte getReason() {
        return this.reason;
    }

    public StopSpeechParam setReason(byte b3) {
        this.reason = b3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return n.k(new StringBuilder("StopSpeechParam{reason="), this.reason, '}');
    }
}
