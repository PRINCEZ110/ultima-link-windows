package com.jieli.bluetooth.bean.command.auracast.param;

import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class NotifyAuracastBroadcastStateParam extends AuracastAssistantCmd.Param {
    private AuracastBroadcast auracastBroadcast;

    public NotifyAuracastBroadcastStateParam() {
        this(null);
    }

    public AuracastBroadcast getAuracastBroadcast() {
        return this.auracastBroadcast;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getOp() != 5) {
                return 0;
            }
            if (this.auracastBroadcast == null) {
                this.auracastBroadcast = new AuracastBroadcast();
            }
            if (this.auracastBroadcast.parseData(getParameter()) <= 0) {
                this.auracastBroadcast = null;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return "NotifyAuracastBroadcastStateParam{auracastBroadcast=" + this.auracastBroadcast + '}';
    }

    public NotifyAuracastBroadcastStateParam(AuracastBroadcast auracastBroadcast) {
        super(5, CommonUtil.convertDataModel(auracastBroadcast));
        this.auracastBroadcast = auracastBroadcast;
    }
}
