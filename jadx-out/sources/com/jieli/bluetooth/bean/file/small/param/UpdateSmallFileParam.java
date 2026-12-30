package com.jieli.bluetooth.bean.file.small.param;

import a3.n;
import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.bean.file.small.SmallFileData;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class UpdateSmallFileParam extends SmallFileTransferCmd.Param {
    private short crc;
    private byte[] fileData;
    private int fileId;
    private int fileSize;
    private int fileType;
    private int offset;

    public UpdateSmallFileParam() {
        this(0, 0, 0, 0, (short) 0, new byte[0]);
    }

    private static byte[] buildPayload(int i3, int i6, int i7, int i8, short s4, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(i3);
            byteArrayOutputStream.write(CHexConver.int2byte2(i6));
            byteArrayOutputStream.write(CHexConver.int2byte2(i7));
            byteArrayOutputStream.write(CHexConver.int2byte2(i8));
            byteArrayOutputStream.write(CHexConver.int2byte2(s4));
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

    public int getFileId() {
        return this.fileId;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    public int getFileType() {
        return this.fileType;
    }

    public int getOffset() {
        return this.offset;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getOp() != 3) {
                return 0;
            }
            byte[] payload = getPayload();
            if (payload.length >= 9) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
                this.fileType = CHexConver.byteToInt(byteBufferWrap.get());
                this.fileId = byteBufferWrap.getShort();
                this.offset = byteBufferWrap.getShort();
                this.fileSize = byteBufferWrap.getShort();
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

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("UpdateSmallFileParam{fileType=");
        sb.append(SmallFileData.printSmallFileType(this.fileType));
        sb.append(", fileId=");
        sb.append(this.fileId);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", fileSize=");
        sb.append(this.fileSize);
        sb.append(", crc=");
        sb.append((int) this.crc);
        sb.append(", fileData=");
        return n.k(sb, this.fileData.length, '}');
    }

    public UpdateSmallFileParam(int i3, int i6, int i7, int i8, short s4, byte[] bArr) {
        super(3, buildPayload(i3, i6, i7, i8, s4, bArr));
        this.fileType = i3;
        this.fileId = i6;
        this.offset = i7;
        this.fileSize = i8;
        this.crc = s4;
        this.fileData = bArr;
    }
}
