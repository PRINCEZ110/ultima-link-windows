package com.jieli.bluetooth.bean.command.auracast.param;

import com.jieli.bluetooth.bean.auracast.transmitter.TransmitterSettings;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class SetAuracastBroadcastSettingsParam extends AuracastBroadcastSettingsParam {
    private TransmitterSettings transmitterSettings;

    public SetAuracastBroadcastSettingsParam() {
        this(null);
    }

    public TransmitterSettings getTransmitterSettings() {
        return this.transmitterSettings;
    }

    public int[] getTypeArray() {
        TransmitterSettings transmitterSettings = this.transmitterSettings;
        return transmitterSettings == null ? new int[0] : transmitterSettings.getTypeMask();
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.param.ActionParam, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getAction() != 1) {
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
        return "SetAuracastBroadcastSettingsParam{transmitterSettings=" + this.transmitterSettings + '}';
    }

    public SetAuracastBroadcastSettingsParam(TransmitterSettings transmitterSettings) {
        super(1, CommonUtil.convertDataModel(transmitterSettings));
        this.transmitterSettings = transmitterSettings;
    }
}
