package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class SettingsMtuParam extends BaseParameter {
    private final int mtu;

    public SettingsMtuParam(int i3) {
        this.mtu = i3;
    }

    public int getMtu() {
        return this.mtu;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        return CHexConver.int2byte2(this.mtu);
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return n.k(new StringBuilder("SettingsMtuParam{mtu="), this.mtu, '}');
    }
}
