package com.jieli.bluetooth.bean.command.auracast.param;

import a3.n;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class ActionParam extends AuracastAssistantCmd.Param {
    private int action;
    private final int opCode;
    private byte[] payload;

    public ActionParam(int i3) {
        this(i3, -1, new byte[0]);
    }

    public static byte[] convertPayload(int i3, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(i3);
        int length = bArr == null ? 0 : bArr.length;
        byteArrayOutputStream.write(length);
        if (length > 0) {
            try {
                byteArrayOutputStream.write(bArr);
            } catch (IOException unused) {
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getAction() {
        return this.action;
    }

    public byte[] getPayload() {
        return this.payload;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        byte[] parameter;
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getOp() == this.opCode && (parameter = getParameter()) != null && parameter.length >= 2) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(parameter);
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

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("ActionParam{opCode=");
        sb.append(this.opCode);
        sb.append(", op=");
        sb.append(getOp());
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", payload=");
        return n.o(this.payload, sb, '}');
    }

    public ActionParam(int i3, int i6, byte[] bArr) {
        super(i3, convertPayload(i6, bArr));
        this.opCode = i3;
        this.action = i6;
        this.payload = bArr;
    }
}
