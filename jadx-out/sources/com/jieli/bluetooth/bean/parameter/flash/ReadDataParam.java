package com.jieli.bluetooth.bean.parameter.flash;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ReadDataParam extends ExternalFlashIOCtrlParam {
    private int offset;
    private int size;

    public ReadDataParam() {
        this(0, 0, 0);
    }

    private static byte[] buildPayload(int i3, int i6) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(i3));
            byteArrayOutputStream.write(CHexConver.int2byte2(i6));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getOffset() {
        return this.offset;
    }

    public int getSize() {
        return this.size;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data <= 0 || getOp() != 1) {
            return 0;
        }
        byte[] payload = getPayload();
        if (payload.length < 6) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
        this.offset = byteBufferWrap.getInt();
        this.size = byteBufferWrap.getShort();
        return data;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("ReadDataParam{flag=");
        sb.append(getFlag());
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", size=");
        return n.k(sb, this.size, '}');
    }

    public ReadDataParam(int i3, int i6) {
        this(1, i3, i6);
    }

    public ReadDataParam(int i3, int i6, int i7) {
        super(1, i3, buildPayload(i6, i7));
        this.offset = i6;
        this.size = i7;
    }
}
