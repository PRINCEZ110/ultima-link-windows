package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;

/* JADX INFO: loaded from: classes.dex */
public class DataParam extends BaseParameter {
    private final byte[] data;

    public DataParam(byte[] bArr) {
        this.data = bArr;
    }

    public byte[] getData() {
        return this.data;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        byte[] bArr = this.data;
        return bArr == null ? new byte[0] : bArr;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return n.o(this.data, new StringBuilder("DataParam{data="), '}');
    }
}
