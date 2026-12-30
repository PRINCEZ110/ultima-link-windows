package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;

/* JADX INFO: loaded from: classes.dex */
public class InquireUpdateParam extends BaseParameter {
    private byte[] updateFileFlagData;

    public InquireUpdateParam() {
        this(new byte[0]);
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        byte[] bArr = this.updateFileFlagData;
        return bArr == null ? new byte[0] : bArr;
    }

    public byte[] getUpdateFileFlagData() {
        return this.updateFileFlagData;
    }

    public InquireUpdateParam setUpdateFileFlagData(byte[] bArr) {
        this.updateFileFlagData = bArr;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return n.o(this.updateFileFlagData, new StringBuilder("InquireUpdateParam{updateFileFlagData="), '}');
    }

    public InquireUpdateParam(byte[] bArr) {
        this.updateFileFlagData = bArr;
    }
}
