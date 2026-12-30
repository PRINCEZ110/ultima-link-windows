package com.jieli.bluetooth.bean.parameter.flash;

/* JADX INFO: loaded from: classes.dex */
public class GetFlashFreeSpaceParam extends ExternalFlashIOCtrlParam {
    public GetFlashFreeSpaceParam() {
        super(12, 0, new byte[0]);
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0 && getOp() == 12) {
            return data;
        }
        return 0;
    }
}
