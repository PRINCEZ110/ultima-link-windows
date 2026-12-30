package com.jieli.bluetooth.bean.command.auracast.param;

import com.jieli.bluetooth.bean.auracast.transmitter.TransmitterSettings;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class NotifyAuracastBroadcastSettingsParam extends AuracastBroadcastSettingsParam {
    private TransmitterSettings transmitterSettings;

    public NotifyAuracastBroadcastSettingsParam() {
        this(null);
    }

    public TransmitterSettings getTransmitterSettings() {
        return this.transmitterSettings;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.param.ActionParam, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getAction() != 2) {
                return 0;
            }
            if (this.transmitterSettings == null) {
                this.transmitterSettings = new TransmitterSettings();
            }
            if (this.transmitterSettings.parseData(getParameter()) <= 0) {
                this.transmitterSettings = null;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.param.ActionParam, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return "NotifyAuracastBroadcastSettingsParam{transmitterSettings=" + this.transmitterSettings + '}';
    }

    public NotifyAuracastBroadcastSettingsParam(TransmitterSettings transmitterSettings) {
        super(2, CommonUtil.convertDataModel(transmitterSettings));
        this.transmitterSettings = transmitterSettings;
    }
}
