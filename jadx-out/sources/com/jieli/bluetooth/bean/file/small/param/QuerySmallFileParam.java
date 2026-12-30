package com.jieli.bluetooth.bean.file.small.param;

import com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd;
import com.jieli.bluetooth.bean.file.small.SmallFileData;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class QuerySmallFileParam extends SmallFileTransferCmd.Param {
    private int fileType;

    public QuerySmallFileParam() {
        this(0);
    }

    public int getFileType() {
        return this.fileType;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            if (getOp() != 0) {
                return 0;
            }
            byte[] payload = getPayload();
            if (payload.length >= 1) {
                this.fileType = CHexConver.byteToInt(payload[0]);
                return data;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.file_op.SmallFileTransferCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return "QuerySmallFileParam{fileType=" + SmallFileData.printSmallFileType(this.fileType) + '}';
    }

    public QuerySmallFileParam(int i3) {
        super(0, new byte[]{(byte) i3});
        this.fileType = i3;
    }
}
