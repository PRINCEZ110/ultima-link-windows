package com.jieli.bluetooth.bean.file.small.response;

import a3.n;
import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ReadSmallFileResponse extends SmallFileTransferCmd.Response {
    private short crc;
    private byte[] fileData;
    private int result;

    public ReadSmallFileResponse() {
        this(-1, (short) 0, new byte[0]);
    }

    private static byte[] buildResponseData(int i3, short s4, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(i3);
            byteArrayOutputStream.write(CHexConver.shortToBigBytes(s4));
            byteArrayOutputStream.write(bArr);
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public short getCrc() {
        return this.crc;
    }

    public byte[] getFileData() {
        return this.fileData;
    }

    public int getResult() {
        return this.result;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0 && getOp() == 1) {
            byte[] responseData = getResponseData();
            if (responseData.length >= 3) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(responseData);
                this.result = CHexConver.byteToInt(byteBufferWrap.get());
                this.crc = byteBufferWrap.getShort();
                this.fileData = new byte[0];
                if (byteBufferWrap.remaining() > 0) {
                    byte[] bArr2 = new byte[byteBufferWrap.remaining()];
                    this.fileData = bArr2;
                    byteBufferWrap.get(bArr2);
                }
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("ReadSmallFileResponse{result=");
        sb.append(this.result);
        sb.append(", crc=");
        sb.append((int) this.crc);
        sb.append(", fileData=");
        return n.k(sb, this.fileData.length, '}');
    }

    public ReadSmallFileResponse(int i3, short s4, byte[] bArr) {
        super(1, buildResponseData(i3, s4, bArr));
        this.result = i3;
        this.crc = s4;
        this.fileData = bArr;
    }
}
