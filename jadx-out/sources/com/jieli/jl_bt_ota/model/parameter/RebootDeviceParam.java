package com.jieli.jl_bt_ota.model.parameter;

import a3.n;
import com.jieli.jl_bt_ota.model.base.BaseParameter;

/* JADX INFO: loaded from: classes.dex */
public class RebootDeviceParam extends BaseParameter {
    private int param;

    public RebootDeviceParam(int i3) {
        this.param = i3;
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter, com.jieli.jl_bt_ota.interfaces.command.IParamBase
    public byte[] getParamData() {
        return new byte[]{(byte) this.param};
    }

    @Override // com.jieli.jl_bt_ota.model.base.BaseParameter
    public String toString() {
        return n.k(new StringBuilder("RebootDeviceParam{param="), this.param, '}');
    }
}
