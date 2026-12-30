package com.jieli.bluetooth.bean.command.file_op;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class StopLargeFileTransferCmd extends CommandWithParamAndResponse<Param, CommonResponse> {
    public StopLargeFileTransferCmd(Param param) {
        super(28, "StopLargeFileTransferCmd", param);
    }

    public static class Param extends BaseParameter implements IDataOp {
        private int reason;

        public Param(byte[] bArr) {
            this.reason = -1;
            parseData(bArr);
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        public int getReason() {
            return this.reason;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.reason = CHexConver.byteToInt(bArr[0]);
            return 1;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            return new byte[]{(byte) this.reason};
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.k(new StringBuilder("Param{reason="), this.reason, '}');
        }

        public Param(int i3) {
            this.reason = i3;
        }
    }
}
