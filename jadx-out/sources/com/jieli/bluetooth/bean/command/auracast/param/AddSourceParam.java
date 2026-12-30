package com.jieli.bluetooth.bean.command.auracast.param;

import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class AddSourceParam extends AuracastCtrlParam {
    private AuracastBroadcast auracastBroadcast;

    public AddSourceParam() {
        this(null);
    }

    public AuracastBroadcast getAuracastBroadcast() {
        return this.auracastBroadcast;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.param.ActionParam, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getAction() != 1) {
                return 0;
            }
            if (this.auracastBroadcast == null) {
                this.auracastBroadcast = new AuracastBroadcast();
            }
            if (this.auracastBroadcast.parseData(getPayload()) <= 0) {
                this.auracastBroadcast = null;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.param.ActionParam, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return "AddSourceParam{auracastBroadcast=" + this.auracastBroadcast + '}';
    }

    public AddSourceParam(AuracastBroadcast auracastBroadcast) {
        super(1, CommonUtil.convertDataModel(auracastBroadcast));
        this.auracastBroadcast = auracastBroadcast;
    }
}
