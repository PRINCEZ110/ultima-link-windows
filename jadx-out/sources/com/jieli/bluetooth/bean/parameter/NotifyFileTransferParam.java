package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class NotifyFileTransferParam extends BaseParameter {
    private int op;

    public NotifyFileTransferParam() {
        this(0);
    }

    public int getOp() {
        return this.op;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        return new byte[]{CHexConver.intToByte(this.op)};
    }

    public NotifyFileTransferParam setOp(int i3) {
        this.op = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return n.l(new StringBuilder("NotifyFileTransferParam{op="), this.op, "} ");
    }

    public NotifyFileTransferParam(int i3) {
        setOp(i3);
    }
}
