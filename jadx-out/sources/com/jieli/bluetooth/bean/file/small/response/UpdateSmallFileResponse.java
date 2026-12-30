package com.jieli.bluetooth.bean.file.small.response;

import a3.n;
import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class UpdateSmallFileResponse extends SmallFileTransferCmd.Response {
    private int fileId;
    private int result;

    public UpdateSmallFileResponse() {
        this(-1, 0);
    }

    private static byte[] buildResponseData(int i3, int i6) {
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

    public int getResult() {
        return this.result;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0 && getOp() == 3) {
            byte[] responseData = getResponseData();
            if (responseData.length >= 3) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(responseData);
                this.result = CHexConver.byteToInt(byteBufferWrap.get());
                this.fileId = byteBufferWrap.getShort();
                return data;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("UpdateSmallFileResponse{result=");
        sb.append(this.result);
        sb.append(", fileId=");
        return n.k(sb, this.fileId, '}');
    }

    public UpdateSmallFileResponse(int i3, int i6) {
        super(3, buildResponseData(i3, i6));
        this.result = i3;
        this.fileId = i6;
    }
}
