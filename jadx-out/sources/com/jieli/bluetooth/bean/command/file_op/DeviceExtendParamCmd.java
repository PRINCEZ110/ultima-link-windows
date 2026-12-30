package com.jieli.bluetooth.bean.command.file_op;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class DeviceExtendParamCmd extends CommandWithParamAndResponse<Param, Response> {
    public static final byte OP_DELETE_FILE = 1;
    public static final byte OP_FILE_TRANSFER = 0;
    public static final byte OP_READ_FILE = 2;

    public static class DeleteFileParam extends DevParam {
        public DeleteFileParam(byte[] bArr) {
            super(bArr);
        }

        public DeleteFileParam(int i3) {
            super((byte) 1, i3);
        }
    }

    public static class DevParam extends Param {
        private int dev;

        public DevParam(byte[] bArr) {
            super(bArr);
        }

        public int getDev() {
            return this.dev;
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.DeviceExtendParamCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            int i3;
            int data = super.parseData(bArr);
            if (data == 0 || (i3 = data + 4) > bArr.length) {
                return data;
            }
            this.dev = CHexConver.bytesToInt(bArr, data, 4);
            return i3;
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.DeviceExtendParamCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.toData());
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.dev));
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.DeviceExtendParamCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("DevParam{op=");
            sb.append((int) getOp());
            sb.append(", dev=");
            return n.l(sb, this.dev, "} ");
        }

        public DevParam(byte b3, int i3) {
            super(b3);
            this.dev = i3;
        }
    }

    public static class FileTransferParam extends DevParam {
        private boolean hasCrc16;

        public FileTransferParam(byte[] bArr) {
            super(bArr);
        }

        public boolean isHasCrc16() {
            return this.hasCrc16;
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.DeviceExtendParamCmd.DevParam, com.jieli.bluetooth.bean.command.file_op.DeviceExtendParamCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            int i3;
            int data = super.parseData(bArr);
            if (data == 0 || (i3 = data + 1) > bArr.length) {
                return data;
            }
            this.hasCrc16 = CHexConver.byteToInt(bArr[data]) == 1;
            return i3;
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.DeviceExtendParamCmd.DevParam, com.jieli.bluetooth.bean.command.file_op.DeviceExtendParamCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.toData());
                byteArrayOutputStream.write(this.hasCrc16 ? 1 : 0);
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.DeviceExtendParamCmd.DevParam, com.jieli.bluetooth.bean.command.file_op.DeviceExtendParamCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "FileTransferParam{hasCrc16=" + this.hasCrc16 + ", dev=" + getDev() + ", op=" + ((int) getOp()) + "} ";
        }

        public FileTransferParam(int i3, boolean z4) {
            super((byte) 0, i3);
            this.hasCrc16 = z4;
        }
    }

    public static class FileTransferResponse extends Response {
        public boolean hasCrc16;

        public FileTransferResponse(byte[] bArr) {
            super(bArr);
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.DeviceExtendParamCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            int i3;
            int data = super.parseData(bArr);
            if (data == 0 || (i3 = data + 1) > bArr.length) {
                return data;
            }
            this.hasCrc16 = CHexConver.byteToInt(bArr[data]) == 1;
            return i3;
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.DeviceExtendParamCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.toData());
                byteArrayOutputStream.write(this.hasCrc16 ? 1 : 0);
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return "FileTransferResponse{hasCrc16=" + this.hasCrc16 + "} ";
        }

        public FileTransferResponse(boolean z4) {
            super((byte) 0);
            this.hasCrc16 = z4;
        }
    }

    public static class ReadFileParam extends DevParam {
        public ReadFileParam(byte[] bArr) {
            super(bArr);
        }

        public ReadFileParam(int i3) {
            super((byte) 2, i3);
        }
    }

    public DeviceExtendParamCmd(Param param) {
        super(39, "DeviceExtendParamCmd", param);
    }

    public static class Param extends BaseParameter implements IDataOp {
        private byte op;

        public Param(byte[] bArr) {
            parseData(bArr);
        }

        public byte getOp() {
            return this.op;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        public int parseData(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.op = bArr[0];
            return 1;
        }

        public byte[] toData() {
            return new byte[]{this.op};
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.l(new StringBuilder("Param{op="), this.op, "} ");
        }

        public Param(byte b3) {
            this.op = b3;
        }
    }

    public static class Response extends CommonResponse implements IDataOp {
        private byte op;

        public Response(byte[] bArr) {
            parseData(bArr);
        }

        public byte getOp() {
            return this.op;
        }

        public int parseData(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.op = bArr[0];
            return 1;
        }

        public byte[] toData() {
            return new byte[]{this.op};
        }

        public Response(byte b3) {
            this.op = b3;
        }
    }
}
