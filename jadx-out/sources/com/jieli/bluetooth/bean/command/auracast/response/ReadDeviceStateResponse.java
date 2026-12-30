package com.jieli.bluetooth.bean.command.auracast.response;

import com.jieli.bluetooth.bean.auracast.state.DeviceStateData;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class ReadDeviceStateResponse extends DeviceStateResponse {
    private DeviceStateData deviceStateData;

    public ReadDeviceStateResponse() {
        this(null);
    }

    public DeviceStateData getDeviceStateData() {
        return this.deviceStateData;
    }

    public int[] getTypeArray() {
        DeviceStateData deviceStateData = this.deviceStateData;
        return deviceStateData == null ? new int[0] : deviceStateData.getTypeArray();
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.response.ActionResponse, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getAction() != 0) {
                return 0;
            }
            if (this.deviceStateData == null) {
                this.deviceStateData = new DeviceStateData();
            }
            if (this.deviceStateData.parseData(getPayload()) <= 0) {
                this.deviceStateData = null;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.response.ActionResponse, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return "ReadDeviceStateResponse{deviceStateData=" + this.deviceStateData + '}';
    }

    public ReadDeviceStateResponse(DeviceStateData deviceStateData) {
        super(2, CommonUtil.convertDataModel(deviceStateData));
        this.deviceStateData = deviceStateData;
    }
}
