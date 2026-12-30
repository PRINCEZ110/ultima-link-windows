package com.jieli.bluetooth.bean.parameter.flash;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class WriteDataParam extends ExternalFlashIOCtrlParam {
    private byte[] data;
    private int offset;

    public WriteDataParam() {
        this(0, 0, new byte[0]);
    }

    private static byte[] buildPayload(int i3, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(i3));
            byteArrayOutputStream.write(bArr);
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] getData() {
        return this.data;
    }

    public int getOffset() {
        return this.offset;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getOp() != 0) {
                return 0;
            }
            byte[] payload = getPayload();
            if (payload.length < 4) {
                return 0;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
            this.offset = byteBufferWrap.getInt();
            this.data = new byte[byteBufferWrap.remaining()];
            if (byteBufferWrap.remaining() > 0) {
                byteBufferWrap.get(this.data);
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("WriteDataParam{flag=");
        sb.append(getFlag());
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", data=");
        return n.k(sb, this.data.length, '}');
    }

    public WriteDataParam(int i3, byte[] bArr) {
        this(1, i3, bArr);
    }

    public WriteDataParam(int i3, int i6, byte[] bArr) {
        super(0, i3, buildPayload(i6, bArr));
        this.offset = i6;
        this.data = bArr;
    }
}
