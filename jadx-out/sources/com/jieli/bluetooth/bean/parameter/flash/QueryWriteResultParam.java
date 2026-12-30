package com.jieli.bluetooth.bean.parameter.flash;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class QueryWriteResultParam extends ExternalFlashIOCtrlParam {
    private short crc;

    public QueryWriteResultParam() {
        this(0, (short) 0);
    }

    public short getCrc() {
        return this.crc;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data <= 0 || getOp() != 8) {
            return 0;
        }
        byte[] payload = getPayload();
        if (payload.length < 2) {
            return data;
        }
        this.crc = ByteBuffer.wrap(payload).getShort();
        return data;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("QueryWriteResultParam{flag=");
        sb.append(getFlag());
        sb.append(", crc=");
        return n.k(sb, this.crc, '}');
    }

    public QueryWriteResultParam(int i3, short s4) {
        super(8, i3, CHexConver.shortToBigBytes(s4));
        this.crc = s4;
    }
}
