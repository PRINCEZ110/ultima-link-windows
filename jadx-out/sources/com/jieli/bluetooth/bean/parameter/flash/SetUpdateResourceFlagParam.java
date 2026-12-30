package com.jieli.bluetooth.bean.parameter.flash;

/* JADX INFO: loaded from: classes.dex */
public class SetUpdateResourceFlagParam extends ExternalFlashIOCtrlParam {
    public SetUpdateResourceFlagParam() {
        this(0);
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0 && getOp() == 9) {
            return data;
        }
        return 0;
    }

    public SetUpdateResourceFlagParam(int i3) {
        super(9, i3, new byte[0]);
    }
}
