package com.jieli.bluetooth.bean.file.small.response;

import a3.n;
import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class DeleteSmallFileResponse extends SmallFileTransferCmd.Response {
    private int result;

    public DeleteSmallFileResponse() {
        this(-1);
    }

    public int getResult() {
        return this.result;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0 && getOp() == 3) {
            byte[] responseData = getResponseData();
            if (responseData.length >= 1) {
                this.result = CHexConver.byteToInt(responseData[0]);
                return data;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.k(new StringBuilder("DeleteSmallFileResponse{result="), this.result, '}');
    }

    public DeleteSmallFileResponse(int i3) {
        super(4, new byte[]{CHexConver.intToByte(i3)});
        this.result = i3;
    }
}
