package com.jieli.bluetooth.bean.response.flash;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class GetFlashFileInfoResponse extends ExternalFlashIOCtrlResponse {
    private short crc;
    private int fileSize;

    public GetFlashFileInfoResponse() {
        this(-1, 0, (short) 0);
    }

    private static byte[] buildResponseData(int i3, int i6) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(i3));
            byteArrayOutputStream.write(CHexConver.int2byte2(i6));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public short getCrc() {
        return this.crc;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    @Override // com.jieli.bluetooth.bean.response.flash.ExternalFlashIOCtrlResponse, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data <= 0) {
            return 0;
        }
        byte[] responseData = getResponseData();
        if (responseData.length < 6) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(responseData);
        this.fileSize = byteBufferWrap.getInt();
        this.crc = byteBufferWrap.getShort();
        return data;
    }

    @Override // com.jieli.bluetooth.bean.response.flash.ExternalFlashIOCtrlResponse, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("GetFlashFileInfoResponse{result=");
        sb.append(getResult());
        sb.append(", fileSize=");
        sb.append(this.fileSize);
        sb.append(", crc=");
        return n.k(sb, this.crc, '}');
    }

    public GetFlashFileInfoResponse(int i3, int i6, short s4) {
        super(i3, buildResponseData(i6, s4));
        this.fileSize = i6;
        this.crc = s4;
    }
}
