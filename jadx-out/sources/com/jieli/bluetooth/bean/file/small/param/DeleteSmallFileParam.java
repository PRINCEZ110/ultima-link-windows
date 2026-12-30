package com.jieli.bluetooth.bean.file.small.param;

import a3.n;
import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.bean.file.small.SmallFileData;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class DeleteSmallFileParam extends SmallFileTransferCmd.Param {
    private int fileId;
    private int fileType;

    public DeleteSmallFileParam() {
        this(0, 0);
    }

    private static byte[] buildPayload(int i3, int i6) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(i3);
            byteArrayOutputStream.write(CHexConver.int2byte2(i6));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getFileId() {
        return this.fileId;
    }

    public int getFileType() {
        return this.fileType;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getOp() != 4) {
                return 0;
            }
            byte[] payload = getPayload();
            if (payload.length >= 3) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
                this.fileType = CHexConver.byteToInt(byteBufferWrap.get());
                this.fileId = byteBufferWrap.getShort();
                return data;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("DeleteSmallFileParam{fileType=");
        sb.append(SmallFileData.printSmallFileType(this.fileType));
        sb.append(", fileId=");
        return n.k(sb, this.fileId, '}');
    }

    public DeleteSmallFileParam(int i3, int i6) {
        super(4, buildPayload(i3, i6));
        this.fileType = i3;
        this.fileId = i6;
    }
}
