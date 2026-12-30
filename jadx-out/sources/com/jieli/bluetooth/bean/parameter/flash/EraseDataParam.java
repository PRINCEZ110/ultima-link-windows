package com.jieli.bluetooth.bean.parameter.flash;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class EraseDataParam extends ExternalFlashIOCtrlParam {
    private int clusterSize;
    private int offset;

    public EraseDataParam() {
        this(0, 0);
    }

    private static byte[] buildPayload(int i3, int i6) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(i3));
            byteArrayOutputStream.write(CHexConver.int2byte2(i6));
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getClusterSize() {
        return this.clusterSize;
    }

    public int getOffset() {
        return this.offset;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (getOp() != 4) {
            return 0;
        }
        byte[] payload = getPayload();
        if (payload.length < 6) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
        this.offset = byteBufferWrap.getInt();
        this.clusterSize = byteBufferWrap.getShort();
        return data;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("EraseDataParam{offset=");
        sb.append(this.offset);
        sb.append(", clusterSize=");
        return n.k(sb, this.clusterSize, '}');
    }

    public EraseDataParam(int i3, int i6) {
        super(4, 0, buildPayload(i3, i6));
        this.offset = i3;
        this.clusterSize = i6;
    }
}
