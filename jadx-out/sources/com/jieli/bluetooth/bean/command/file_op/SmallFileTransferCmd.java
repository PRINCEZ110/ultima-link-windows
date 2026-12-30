package com.jieli.bluetooth.bean.command.file_op;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.file.small.param.AddSmallFileParam;
import com.jieli.bluetooth.bean.file.small.param.DeleteSmallFileParam;
import com.jieli.bluetooth.bean.file.small.param.QuerySmallFileParam;
import com.jieli.bluetooth.bean.file.small.param.ReadSmallFileParam;
import com.jieli.bluetooth.bean.file.small.param.UpdateSmallFileParam;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class SmallFileTransferCmd extends CommandWithParamAndResponse<Param, Response> {
    public static final int FLAG_FIRST_PACKET = 1;
    public static final int OP_ADD_FILE = 2;
    public static final int OP_DELETE_FILE = 4;
    public static final int OP_QUERY_BY_TYPE = 0;
    public static final int OP_READ_FILE = 1;
    public static final int OP_UPDATE_FILE = 3;
    public static final int RESULT_CRC_ERR = 3;
    public static final int RESULT_FAILED = 1;
    public static final int RESULT_FILE_NUM_OVER_LIMIT = 2;
    public static final int RESULT_SUCCESS = 0;

    public static class Param extends BaseParameter implements IDataOp {
        private int op;
        private byte[] payload;

        public Param() {
            this(0, new byte[0]);
        }

        public int getOp() {
            return this.op;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        public byte[] getPayload() {
            return this.payload;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            if (bArr == null || bArr.length < 1) {
                return 0;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            this.op = CHexConver.byteToInt(byteBufferWrap.get());
            byte[] bArr2 = new byte[byteBufferWrap.remaining()];
            this.payload = bArr2;
            byteBufferWrap.get(bArr2);
            return bArr.length;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(this.op);
                byteArrayOutputStream.write(this.payload);
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("Param{op=");
            sb.append(SmallFileTransferCmd.printOp(this.op));
            sb.append(", payload=");
            return n.k(sb, this.payload.length, '}');
        }

        public Param(int i3, byte[] bArr) {
            this.op = i3;
            this.payload = bArr;
        }
    }

    public static class Response extends CommonResponse implements IDataOp {
        private int op;
        private byte[] responseData;

        public Response() {
            this(0, new byte[0]);
        }

        public int getOp() {
            return this.op;
        }

        public byte[] getResponseData() {
            return this.responseData;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            if (bArr == null || bArr.length < 1) {
                return 0;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            this.op = CHexConver.byteToInt(byteBufferWrap.get());
            if (byteBufferWrap.remaining() > 0) {
                byte[] bArr2 = new byte[byteBufferWrap.remaining()];
                this.responseData = bArr2;
                byteBufferWrap.get(bArr2);
            } else {
                this.responseData = new byte[0];
            }
            return bArr.length;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(this.op);
                byteArrayOutputStream.write(this.responseData);
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            StringBuilder sb = new StringBuilder("Response{op=");
            sb.append(SmallFileTransferCmd.printOp(this.op));
            sb.append(", responseData=");
            return n.k(sb, this.responseData.length, '}');
        }

        public Response(int i3, byte[] bArr) {
            this.op = i3;
            this.responseData = bArr;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SmallFileOp {
    }

    public SmallFileTransferCmd(Param param) {
        super(40, "SmallFileTransferCmd", param);
    }

    public static SmallFileTransferCmd buildAddFileCmd(AddSmallFileParam addSmallFileParam) {
        return new SmallFileTransferCmd(addSmallFileParam);
    }

    public static SmallFileTransferCmd buildDeleteFileCmd(int i3, int i6) {
        return new SmallFileTransferCmd(new DeleteSmallFileParam(i3, i6));
    }

    public static SmallFileTransferCmd buildQueryFileCmd(int i3) {
        return new SmallFileTransferCmd(new QuerySmallFileParam(i3));
    }

    public static SmallFileTransferCmd buildReadFileCmd(ReadSmallFileParam readSmallFileParam) {
        return new SmallFileTransferCmd(readSmallFileParam);
    }

    public static SmallFileTransferCmd buildUpdateFileCmd(UpdateSmallFileParam updateSmallFileParam) {
        return new SmallFileTransferCmd(updateSmallFileParam);
    }

    public static String printOp(int i3) {
        if (i3 == 0) {
            return "OP_QUERY_BY_TYPE(0)";
        }
        if (i3 == 1) {
            return "OP_READ_FILE(1)";
        }
        if (i3 == 2) {
            return "OP_ADD_FILE(2)";
        }
        if (i3 != 3) {
            return i3 != 4 ? CommonUtil.formatString("UNKNOWN_OPERATION(%d)", Integer.valueOf(i3)) : "OP_DELETE_FILE(4)";
        }
        return "OP_UPDATE_FILE(3)";
    }
}
