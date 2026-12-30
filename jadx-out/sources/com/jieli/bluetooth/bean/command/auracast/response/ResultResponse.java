package com.jieli.bluetooth.bean.command.auracast.response;

import a3.n;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class ResultResponse extends AuracastAssistantCmd.Response {
    private final int opCode;
    private int result;

    public ResultResponse(int i3) {
        this(i3, -1);
    }

    public int getResult() {
        return this.result;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data <= 0) {
            return data;
        }
        if (getOp() != this.opCode) {
            return 0;
        }
        byte[] responseData = getResponseData();
        if (responseData.length < 1) {
            return 0;
        }
        this.result = CHexConver.byteToInt(responseData[0]);
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("ResultResponse{opCode=");
        sb.append(this.opCode);
        sb.append(", op=");
        sb.append(getOp());
        sb.append(", result=");
        return n.k(sb, this.result, '}');
    }

    public ResultResponse(int i3, int i6) {
        super(i3, new byte[]{CHexConver.intToByte(i6)});
        this.opCode = i3;
        this.result = i6;
    }
}
