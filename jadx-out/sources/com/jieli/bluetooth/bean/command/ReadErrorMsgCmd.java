package com.jieli.bluetooth.bean.command;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ReadErrorMsgCmd extends CommandWithParamAndResponse<ReadErrorMsgParam, ReadErrorMsgResponse> {

    public static class ReadErrorMsgParam extends BaseParameter {
        public static final int READ_START = 0;
        public static final int READ_STOP = 1;
        private int op;

        public int getOp() {
            return this.op;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return new byte[]{CHexConver.intToByte(this.op)};
        }

        public void parseData(byte[] bArr) {
            if (bArr == null || bArr.length <= 0) {
                return;
            }
            setOp(CHexConver.byteToInt(bArr[0]));
        }

        public void setOp(int i3) {
            this.op = i3;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.k(new StringBuilder("ReadErrorMsgParam{op="), this.op, '}');
        }
    }

    public static class ReadErrorMsgResponse extends CommonResponse {
        private short crc;
        private int size;

        public short getCrc() {
            return this.crc;
        }

        public int getSize() {
            return this.size;
        }

        public void parseData(byte[] bArr) {
            if (bArr == null || bArr.length < 4) {
                return;
            }
            setSize(CHexConver.bytesToInt(bArr, 0, 4));
            if (6 > bArr.length) {
                return;
            }
            setCrc(CHexConver.bytesToShort(bArr[4], bArr[5]));
        }

        public void setCrc(short s4) {
            this.crc = s4;
        }

        public void setSize(int i3) {
            this.size = i3;
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            StringBuilder sb = new StringBuilder("ReadErrorMsgResponse{size=");
            sb.append(this.size);
            sb.append(", crc=");
            return n.k(sb, this.crc, '}');
        }
    }

    public static class ResponseReadResult extends ReadErrorMsgParam {
        private short crc;
        private int size;

        public short getCrc() {
            return this.crc;
        }

        @Override // com.jieli.bluetooth.bean.command.ReadErrorMsgCmd.ReadErrorMsgParam, com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.size));
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.crc));
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public int getSize() {
            return this.size;
        }

        public void setCrc(short s4) {
            this.crc = s4;
        }

        public void setSize(int i3) {
            this.size = i3;
        }

        @Override // com.jieli.bluetooth.bean.command.ReadErrorMsgCmd.ReadErrorMsgParam, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("ResponseReadResult{size=");
            sb.append(this.size);
            sb.append(", crc=");
            return n.k(sb, this.crc, '}');
        }
    }

    public ReadErrorMsgCmd(ReadErrorMsgParam readErrorMsgParam) {
        super(41, "ReadErrorMsgCmd", readErrorMsgParam);
    }
}
