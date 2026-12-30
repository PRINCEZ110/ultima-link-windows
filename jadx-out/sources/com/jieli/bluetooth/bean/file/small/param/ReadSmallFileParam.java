package com.jieli.bluetooth.bean.file.small.param;

import a3.n;
import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.bean.file.small.SmallFileData;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ReadSmallFileParam extends SmallFileTransferCmd.Param {
    private int dataLen;
    private int fileId;
    private int fileType;
    private int flag;
    private int offset;

    public ReadSmallFileParam() {
        this(0, 0, 0, 0, 0);
    }

    private static byte[] buildPayload(int i3, int i6, int i7, int i8, int i9) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(i3);
            byteArrayOutputStream.write(CHexConver.int2byte2(i6));
            byteArrayOutputStream.write(CHexConver.int2byte2(i7));
            byteArrayOutputStream.write(CHexConver.int2byte2(i8));
            byteArrayOutputStream.write(i9);
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getDataLen() {
        return this.dataLen;
    }

    public int getFileId() {
        return this.fileId;
    }

    public int getFileType() {
        return this.fileType;
    }

    public int getFlag() {
        return this.flag;
    }

    public int getOffset() {
        return this.offset;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getOp() != 1) {
                return 0;
            }
            byte[] payload = getPayload();
            if (payload.length >= 8) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
                this.fileType = CHexConver.byteToInt(byteBufferWrap.get());
                this.fileId = byteBufferWrap.getShort();
                this.offset = byteBufferWrap.getShort();
                this.dataLen = byteBufferWrap.getShort();
                this.flag = CHexConver.byteToInt(byteBufferWrap.get());
                return data;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("ReadSmallFileParam{fileType=");
        sb.append(SmallFileData.printSmallFileType(this.fileType));
        sb.append(", fileId=");
        sb.append(this.fileId);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", dataLen=");
        sb.append(this.dataLen);
        sb.append(", flag=");
        return n.k(sb, this.flag, '}');
    }

    public ReadSmallFileParam(int i3, int i6, int i7, int i8, int i9) {
        super(1, buildPayload(i3, i6, i7, i8, i9));
        this.fileType = i3;
        this.fileId = i6;
        this.offset = i7;
        this.dataLen = i8;
        this.flag = i9;
    }
}
