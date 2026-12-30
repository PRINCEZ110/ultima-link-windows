package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class StartLargeFileTransferParam extends BaseParameter implements IDataOp {
    private short crc16;
    private byte[] filePath;
    private int fileSize;

    public StartLargeFileTransferParam(byte[] bArr) {
        this.filePath = new byte[0];
        parseData(bArr);
    }

    public short getCrc16() {
        return this.crc16;
    }

    public byte[] getFilePath() {
        return this.filePath;
    }

    public int getFileSize() {
        return this.fileSize;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        return toData();
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 6) {
            return 0;
        }
        this.fileSize = CHexConver.bytesToInt(bArr, 0, 4);
        this.crc16 = (short) CHexConver.bytesToInt(bArr, 4, 2);
        if (6 >= bArr.length) {
            return 6;
        }
        int length = bArr.length - 6;
        byte[] bArr2 = new byte[length];
        this.filePath = bArr2;
        System.arraycopy(bArr, 6, bArr2, 0, length);
        return this.filePath.length + 6;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.fileSize));
            byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.crc16));
            byteArrayOutputStream.write(this.filePath);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("StartLargeFileTransferParam{filePath=");
        sb.append(CHexConver.byte2HexStr(this.filePath));
        sb.append(", fileSize=");
        sb.append(this.fileSize);
        sb.append(", crc16=");
        return n.k(sb, this.crc16, '}');
    }

    public StartLargeFileTransferParam(byte[] bArr, int i3, short s4) {
        this.filePath = bArr;
        this.fileSize = i3;
        this.crc16 = s4;
    }
}
