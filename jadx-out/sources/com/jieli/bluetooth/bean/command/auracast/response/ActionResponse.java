package com.jieli.bluetooth.bean.command.auracast.response;

import a3.n;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.bean.command.auracast.param.ActionParam;
import com.jieli.bluetooth.utils.CHexConver;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class ActionResponse extends AuracastAssistantCmd.Response {
    private int action;
    private final int opCode;
    private byte[] payload;

    public ActionResponse(int i3) {
        this(i3, -1, new byte[0]);
    }

    public int getAction() {
        return this.action;
    }

    public byte[] getPayload() {
        return this.payload;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        byte[] responseData;
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getOp() == this.opCode && (responseData = getResponseData()) != null && responseData.length >= 2) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(responseData);
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                int iByteToInt = CHexConver.byteToInt(byteBufferWrap.get());
                int iByteToInt2 = CHexConver.byteToInt(byteBufferWrap.get());
                if (iByteToInt2 >= 0 && iByteToInt2 <= byteBufferWrap.remaining()) {
                    this.action = iByteToInt;
                    byte[] bArr2 = new byte[iByteToInt2];
                    this.payload = bArr2;
                    if (iByteToInt2 > 0) {
                        byteBufferWrap.get(bArr2);
                    }
                }
            }
            return 0;
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("ActionResponse{opCode=");
        sb.append(this.opCode);
        sb.append(", op=");
        sb.append(getOp());
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", payload=");
        return n.o(this.payload, sb, '}');
    }

    public ActionResponse(int i3, int i6, byte[] bArr) {
        super(i3, ActionParam.convertPayload(i6, bArr));
        this.opCode = i3;
        this.action = i6;
        this.payload = bArr;
    }
}
