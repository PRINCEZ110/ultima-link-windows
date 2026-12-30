package com.jieli.bluetooth.bean.command.auracast.param;

/* JADX INFO: loaded from: classes.dex */
public class RemoveSourceParam extends AuracastCtrlParam {
    public RemoveSourceParam() {
        super(2, new byte[0]);
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.param.ActionParam, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0 && getAction() != 2) {
            return 0;
        }
        return data;
    }
}
