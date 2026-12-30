package com.jieli.bluetooth.bean.command.auracast.response;

import com.jieli.bluetooth.bean.auracast.transmitter.TransmitterSettings;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class ReadAuracastBroadcastSettingsResponse extends AuracastBroadcastSettingsResponse {
    private TransmitterSettings transmitterSettings;

    public ReadAuracastBroadcastSettingsResponse() {
        this(null);
    }

    public TransmitterSettings getTransmitterSettings() {
        return this.transmitterSettings;
    }

    public int[] getTypeArray() {
        TransmitterSettings transmitterSettings = this.transmitterSettings;
        return transmitterSettings == null ? new int[0] : transmitterSettings.getTypeMask();
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.response.ActionResponse, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getAction() != 0) {
                return 0;
            }
            if (this.transmitterSettings == null) {
                this.transmitterSettings = new TransmitterSettings();
            }
            if (this.transmitterSettings.parseData(getResponseData()) <= 0) {
                this.transmitterSettings = null;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.response.ActionResponse, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return "ReadAuracastBroadcastSettingsResponse{transmitterSettings=" + this.transmitterSettings + '}';
    }

    public ReadAuracastBroadcastSettingsResponse(TransmitterSettings transmitterSettings) {
        super(0, CommonUtil.convertDataModel(transmitterSettings));
        this.transmitterSettings = transmitterSettings;
    }
}
