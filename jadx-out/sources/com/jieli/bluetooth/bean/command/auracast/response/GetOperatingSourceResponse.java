package com.jieli.bluetooth.bean.command.auracast.response;

import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class GetOperatingSourceResponse extends AuracastCtrlResponse {
    private AuracastBroadcast auracastBroadcast;

    public GetOperatingSourceResponse() {
        this(null);
    }

    public AuracastBroadcast getAuracastBroadcast() {
        return this.auracastBroadcast;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.response.ActionResponse, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getAction() != 3) {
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

    @Override // com.jieli.bluetooth.bean.command.auracast.response.ActionResponse, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return "GetOperatingSourceResponse{auracastBroadcast=" + this.auracastBroadcast + '}';
    }

    public GetOperatingSourceResponse(AuracastBroadcast auracastBroadcast) {
        super(3, CommonUtil.convertDataModel(auracastBroadcast));
        this.auracastBroadcast = auracastBroadcast;
    }
}
