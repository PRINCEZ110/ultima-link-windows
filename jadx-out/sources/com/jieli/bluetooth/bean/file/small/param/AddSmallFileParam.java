package com.jieli.bluetooth.bean.file.small.param;

import a3.n;
import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.bean.file.small.SmallFileData;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CryptoUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class AddSmallFileParam extends SmallFileTransferCmd.Param {
    private short crc;
    private byte[] fileData;
    private int fileSize;
    private int fileType;
    private int offset;

    public AddSmallFileParam() {
        this(0, 0, 0, (short) 0, new byte[0]);
    }

    private static byte[] buildPayload(int i3, int i6, int i7, short s4, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(i3);
            byteArrayOutputStream.write(CHexConver.int2byte2(i6));
            byteArrayOutputStream.write(CHexConver.int2byte2(i7));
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
            if (getOp() != 2) {
                return 0;
            }
            byte[] payload = getPayload();
            if (payload.length >= 7) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
                this.fileType = CHexConver.byteToInt(byteBufferWrap.get());
                this.offset = byteBufferWrap.getShort();
                this.fileSize = byteBufferWrap.getShort();
                this.crc = byteBufferWrap.getShort();
                if (byteBufferWrap.remaining() <= 0) {
                    this.fileData = new byte[0];
                    return data;
                }
                byte[] bArr2 = new byte[byteBufferWrap.remaining()];
                this.fileData = bArr2;
                byteBufferWrap.get(bArr2);
                return data;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("AddSmallFileParam{fileType=");
        sb.append(SmallFileData.printSmallFileType(this.fileType));
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", fileSize=");
        sb.append(this.fileSize);
        sb.append(", crc=");
        sb.append((int) this.crc);
        sb.append(", fileData=");
        return n.k(sb, this.fileData.length, '}');
    }

    public AddSmallFileParam(int i3, byte[] bArr) {
        this(i3, 0, bArr.length, CryptoUtil.CRC16(bArr, (short) 0), bArr);
    }

    public AddSmallFileParam(int i3, int i6, int i7, short s4, byte[] bArr) {
        super(2, buildPayload(i3, i6, i7, s4, bArr));
        this.fileType = i3;
        this.offset = i6;
        this.fileSize = i7;
        this.crc = s4;
        this.fileData = bArr;
    }
}
