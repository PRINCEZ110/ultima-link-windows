package com.jieli.bluetooth.bean.parameter.flash;

/* JADX INFO: loaded from: classes.dex */
public class RestoreSystemParam extends ExternalFlashIOCtrlParam {
    public RestoreSystemParam() {
        super(10, 0, new byte[0]);
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0 && getOp() == 10) {
            return data;
        }
        return 0;
    }
}
