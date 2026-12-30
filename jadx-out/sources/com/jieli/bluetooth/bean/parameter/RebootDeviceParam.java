package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;

/* JADX INFO: loaded from: classes.dex */
public class RebootDeviceParam extends BaseParameter {
    private final int param;

    public RebootDeviceParam(int i3) {
        this.param = i3;
    }

    public int getParam() {
        return this.param;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        return new byte[]{(byte) this.param};
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return n.k(new StringBuilder("RebootDeviceParam{param="), this.param, '}');
    }
}
