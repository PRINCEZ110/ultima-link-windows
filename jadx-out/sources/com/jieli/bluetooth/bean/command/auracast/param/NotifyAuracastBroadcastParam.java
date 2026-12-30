package com.jieli.bluetooth.bean.command.auracast.param;

import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class NotifyAuracastBroadcastParam extends AuracastAssistantCmd.Param {
    private AuracastBroadcast auracastBroadcast;

    public NotifyAuracastBroadcastParam() {
        this(null);
    }

    public AuracastBroadcast getAuracastBroadcast() {
        return this.auracastBroadcast;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getOp() != 2) {
                return 0;
            }
            if (this.auracastBroadcast == null) {
                this.auracastBroadcast = new AuracastBroadcast();
            }
            if (this.auracastBroadcast.parseData(getParameter()) <= 0) {
                this.auracastBroadcast = null;
                return 0;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return "NotifyAuracastBroadcastParam{auracastBroadcast=" + this.auracastBroadcast + '}';
    }

    public NotifyAuracastBroadcastParam(AuracastBroadcast auracastBroadcast) {
        super(2, CommonUtil.convertDataModel(auracastBroadcast));
        this.auracastBroadcast = auracastBroadcast;
    }
}
