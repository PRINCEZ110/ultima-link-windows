package com.jieli.bluetooth.bean.command.auracast.response;

import a3.n;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class ScanResponse extends AuracastAssistantCmd.Response {
    public static final int RESULT_DEVICE_BUSY = 3;
    public static final int RESULT_LISTENING_BROADCAST_BAN_SCAN = 2;
    public static final int RESULT_SCANNING = 1;
    public static final int RESULT_SUCCESS = 0;
    private int status;

    public ScanResponse() {
        this(-1);
    }

    public int getStatus() {
        return this.status;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getOp() != 1) {
                return 0;
            }
            byte[] responseData = getResponseData();
            if (responseData != null && responseData.length > 0) {
                this.status = CHexConver.byteToInt(responseData[0]);
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.k(new StringBuilder("ScanResponse{status="), this.status, '}');
    }

    public ScanResponse(int i3) {
        super(1, new byte[]{CHexConver.intToByte(i3)});
        this.status = i3;
    }
}
