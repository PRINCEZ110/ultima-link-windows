package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class StartPeripheralsScanParam extends BaseParameter {
    private short timeout;

    public StartPeripheralsScanParam(short s4) {
        this.timeout = s4;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        return CHexConver.shortToBigBytes(this.timeout);
    }

    public short getTimeout() {
        return this.timeout;
    }

    public StartPeripheralsScanParam setTimeout(short s4) {
        this.timeout = s4;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return n.k(new StringBuilder("StartPeripheralsScanParam{timeout="), this.timeout, '}');
    }
}
