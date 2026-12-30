package com.jieli.bluetooth.bean.parameter;

import com.jieli.bluetooth.bean.base.BaseParameter;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class NotifyAppInfoParam extends BaseParameter {
    private final int XiaoMiFlag;

    public NotifyAppInfoParam(int i3) {
        this.XiaoMiFlag = i3;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        return new byte[]{(byte) this.XiaoMiFlag};
    }

    public int getXiaoMiFlag() {
        return this.XiaoMiFlag;
    }
}
