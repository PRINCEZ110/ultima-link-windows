package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.utils.CHexConver;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class FirmwareUpdateBlockParam extends BaseParameter {
    private int nextUpdateBlockLen;
    private int nextUpdateBlockOffsetAddr;

    public FirmwareUpdateBlockParam() {
    }

    public int getNextUpdateBlockLen() {
        return this.nextUpdateBlockLen;
    }

    public int getNextUpdateBlockOffsetAddr() {
        return this.nextUpdateBlockOffsetAddr;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(CHexConver.intToBigBytes(this.nextUpdateBlockOffsetAddr));
        byteBufferAllocate.put(CHexConver.int2byte2(this.nextUpdateBlockLen));
        return byteBufferAllocate.array();
    }

    public FirmwareUpdateBlockParam setNextUpdateBlockLen(int i3) {
        this.nextUpdateBlockLen = i3;
        return this;
    }

    public FirmwareUpdateBlockParam setNextUpdateBlockOffsetAddr(int i3) {
        this.nextUpdateBlockOffsetAddr = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("FirmwareUpdateBlockParam{nextUpdateBlockOffsetAddr=");
        sb.append(this.nextUpdateBlockOffsetAddr);
        sb.append(", nextUpdateBlockLen=");
        return n.k(sb, this.nextUpdateBlockLen, '}');
    }

    public FirmwareUpdateBlockParam(int i3, int i6) {
        setNextUpdateBlockOffsetAddr(i3);
        setNextUpdateBlockLen(i6);
    }
}
