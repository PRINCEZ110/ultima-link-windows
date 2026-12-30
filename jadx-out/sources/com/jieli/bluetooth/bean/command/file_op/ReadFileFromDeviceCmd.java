package com.jieli.bluetooth.bean.command.file_op;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public class ReadFileFromDeviceCmd extends CommandWithParamAndResponse<Param, Response> {

    public static class CancelParam extends Param {
        public byte reason;

        public CancelParam(byte b3) {
            super((byte) -127);
            this.reason = b3;
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return new byte[]{this.op, this.reason};
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.k(new StringBuilder("CancelParam{reason="), this.reason, '}');
        }
    }

    public static class Param extends BaseParameter {
        public static final byte OP_CANCEL = -127;
        public static final byte OP_START_WITH_CLUSTER = 1;
        public static final byte OP_START_WITH_DEV_AND_NAME = 2;
        public static final byte OP_START_WITH_NAME = 0;
        public static final byte OP_STOP = -128;
        public static final byte OP_UNKNOWN = -1;
        public byte op;

        public Param(byte b3) {
            this.op = b3;
        }

        public static byte[] getNameData(String str, boolean z4) {
            if (!z4) {
                return str.getBytes(Charset.forName("gbk"));
            }
            byte[] bytes = "\\U".getBytes();
            byte[] bytes2 = str.getBytes(StandardCharsets.UTF_16LE);
            byte[] bArr = new byte[bytes2.length + bytes.length + 2];
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
            return bArr;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return new byte[]{this.op};
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.k(new StringBuilder("Param{op="), this.op, '}');
        }
    }

    public static class Response extends CommonResponse {
    }

    public static class StartResponse extends Response {
        public int size;

        public StartResponse(int i3) {
            this.size = i3;
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return n.k(new StringBuilder("StartResponse{size="), this.size, '}');
        }
    }

    public static class StartWithClusterParam extends Param {
        public int cluster;
        public int devHandler;
        public int offset;

        public StartWithClusterParam(int i3, int i6, int i7) {
            super((byte) 1);
            this.offset = i6;
            this.cluster = i7;
            this.devHandler = i3;
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(13);
            byteBufferAllocate.put(this.op).putInt(this.devHandler).putInt(this.offset).putInt(this.cluster);
            return byteBufferAllocate.array();
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("StartWithClusterParam{devHandler=");
            sb.append(this.devHandler);
            sb.append(", offset=");
            sb.append(this.offset);
            sb.append(", cluster=");
            return n.k(sb, this.cluster, '}');
        }
    }

    public static class StartWithDevAndNameParam extends Param {
        public int devHandler;
        public String name;
        public int offset;
        public boolean unicode;

        public StartWithDevAndNameParam(int i3, int i6, String str, boolean z4) {
            super((byte) 2);
            this.offset = i6;
            this.devHandler = i3;
            this.name = str;
            this.unicode = z4;
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            byte[] nameData = Param.getNameData(this.name, this.unicode);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(nameData.length + 10);
            byteBufferAllocate.put(this.op).putInt(this.devHandler).putInt(this.offset).put((byte) nameData.length).put(nameData);
            return byteBufferAllocate.array();
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "StartWithNameParam{devHandler=" + this.devHandler + ", offset=" + this.offset + ", name='" + this.name + "', unicode='" + this.unicode + "'}";
        }
    }

    @Deprecated
    public static class StartWithNameParam extends Param {
        public String name;
        public int offset;
        public boolean unicode;

        public StartWithNameParam(int i3, String str, boolean z4) {
            super((byte) 0);
            this.offset = i3;
            this.name = str;
            this.unicode = z4;
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            byte[] nameData = Param.getNameData(this.name, this.unicode);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(nameData.length + 5);
            byteBufferAllocate.put(this.op).putInt(this.offset).put(nameData);
            return byteBufferAllocate.array();
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "StartWithNameParam{offset=" + this.offset + ", name='" + this.name + "', unicode='" + this.unicode + "'}";
        }
    }

    public static class StopParam extends Param {
        public byte ret;

        public StopParam(byte b3) {
            super((byte) -128);
            this.ret = b3;
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return new byte[]{this.op, this.ret};
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.ReadFileFromDeviceCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.k(new StringBuilder("StopParam{ret="), this.ret, '}');
        }
    }

    public ReadFileFromDeviceCmd(Param param) {
        super(36, ReadFileFromDeviceCmd.class.getCanonicalName(), param);
    }
}
