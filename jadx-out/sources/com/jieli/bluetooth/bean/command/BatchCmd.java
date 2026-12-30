package com.jieli.bluetooth.bean.command;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class BatchCmd extends CommandBase<Param, Response> {
    public static final byte OP_CANCEL = -127;
    public static final byte OP_START = 0;
    public static final byte OP_STOP = -128;

    public static class Param extends BaseParameter {
        private final byte op;
        private final byte[] param;

        public Param(byte b3, byte[] bArr) {
            this.op = b3;
            this.param = bArr;
        }

        public byte getOp() {
            return this.op;
        }

        public byte[] getParam() {
            return this.param;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            byte[] bArr = this.param;
            byte[] bArr2 = new byte[bArr.length + 2];
            bArr2[0] = this.op;
            bArr2[1] = (byte) bArr.length;
            System.arraycopy(bArr, 0, bArr2, 2, bArr.length);
            return bArr2;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("Param{op=");
            sb.append((int) this.op);
            sb.append(", param=");
            return n.o(this.param, sb, '}');
        }
    }

    public static class Response extends CommonResponse {
        private final byte op;
        private final byte ret;

        public Response(byte b3, byte b5) {
            this.op = b3;
            this.ret = b5;
        }

        public byte getOp() {
            return this.op;
        }

        public byte getRet() {
            return this.ret;
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            StringBuilder sb = new StringBuilder("Response{op=");
            sb.append((int) this.op);
            sb.append(", ret=");
            return n.k(sb, this.ret, '}');
        }
    }

    public BatchCmd(Param param) {
        this(2, param);
    }

    public BatchCmd(int i3, Param param) {
        super(38, "BatchCmd", i3);
        setParam(param);
    }
}
