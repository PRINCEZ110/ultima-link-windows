package com.jieli.bluetooth.bean.base;

import a3.n;
import com.jieli.bluetooth.utils.CommonUtil;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class BasePacket {
    public static final int FALG_HAVE_RESPONSE = 1;
    public static final int FALG_NO_RESPONSE = 0;
    public static final int TYPE_COMMAND = 1;
    public static final int TYPE_RESPONSE = 0;
    private int hasResponse;
    private int opCode;
    private int opCodeSn = -1;
    private byte[] paramData;
    private int paramLen;
    private int status;
    private int type;
    private int unused;
    private int xmOpCode;

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            BasePacket basePacket = (BasePacket) obj;
            if (this.type == basePacket.type && this.opCode == basePacket.opCode && this.opCodeSn == basePacket.opCodeSn) {
                return true;
            }
        }
        return false;
    }

    public int getHasResponse() {
        return this.hasResponse;
    }

    public int getOpCode() {
        return this.opCode;
    }

    public int getOpCodeSn() {
        return this.opCodeSn;
    }

    public byte[] getParamData() {
        return this.paramData;
    }

    public int getParamLen() {
        return this.paramLen;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public int getUnused() {
        return this.unused;
    }

    public int getXmOpCode() {
        return this.xmOpCode;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.type), Integer.valueOf(this.opCode), Integer.valueOf(this.opCodeSn));
    }

    public boolean isCommand() {
        return this.type == 1;
    }

    public BasePacket setHasResponse(int i3) {
        this.hasResponse = i3;
        return this;
    }

    public BasePacket setOpCode(int i3) {
        this.opCode = i3;
        return this;
    }

    public BasePacket setOpCodeSn(int i3) {
        this.opCodeSn = i3;
        return this;
    }

    public BasePacket setParamData(byte[] bArr) {
        this.paramData = bArr;
        return this;
    }

    public BasePacket setParamLen(int i3) {
        this.paramLen = i3;
        return this;
    }

    public BasePacket setStatus(int i3) {
        this.status = i3;
        return this;
    }

    public BasePacket setType(int i3) {
        this.type = i3;
        return this;
    }

    public BasePacket setXmOpCode(int i3) {
        this.xmOpCode = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BasePacket{type=");
        sb.append(this.type);
        sb.append(", hasResponse=");
        sb.append(this.hasResponse);
        sb.append(", unused=");
        sb.append(this.unused);
        sb.append(", opCode=");
        sb.append(CommonUtil.formatInt(this.opCode));
        sb.append(", paramLen=");
        sb.append(this.paramLen);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", opCodeSn=");
        sb.append(CommonUtil.formatInt(this.opCodeSn));
        sb.append(", xmOpCode=");
        sb.append(CommonUtil.formatInt(this.xmOpCode));
        sb.append(",\nparamData=");
        return n.o(this.paramData, sb, '}');
    }
}
