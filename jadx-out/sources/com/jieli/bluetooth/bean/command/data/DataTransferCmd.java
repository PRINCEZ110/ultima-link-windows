package com.jieli.bluetooth.bean.command.data;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.interfaces.command.IParamBase;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class DataTransferCmd extends CommandBase<Param, Response> {
    public static final int DATA_TRANSFER_VERSION = 0;
    public static final int OP_CANCEL_TRANSFER = 2;
    public static final int OP_TRANSFER_DATA = 1;
    public static final int OP_TRANSFER_PARAMS = 0;
    public static final int RESULT_CRC_ERROR = 1;
    public static final int RESULT_DATA_LEN_ERROR = 5;
    public static final int RESULT_IO_EXCEPTION = 6;
    public static final int RESULT_MISS_CONFIGURE = 7;
    public static final int RESULT_SEQ_ERROR = 2;
    public static final int RESULT_SUCCESS = 0;
    public static final int RESULT_TYPE_ERROR = 3;
    public static final int RESULT_UNKNOWN = 255;
    public static final int RESULT_WAY_ERROR = 4;
    public static final int TYPE_AI_CLOUD_DATA = 3;
    public static final int TYPE_ALI_DATA = 1;
    public static final int TYPE_ESIM_CARD = 6;
    public static final int TYPE_NETWORK_OTA = 7;
    public static final int TYPE_PLATFORM_INTERFACE_DATA = 5;
    public static final int TYPE_RAW_DATA = 0;
    public static final int TYPE_RTC_DATA = 2;
    public static final int TYPE_TONE_FILE_DATA = 8;
    public static final int TYPE_TTS_DATA = 4;
    public static final int WAY_READ_DATA = 0;
    public static final int WAY_SEND_DATA = 1;

    public static class CustomReplyParam extends Param {
        private final byte[] customData;

        public CustomReplyParam(byte[] bArr) {
            super(new byte[0]);
            this.customData = bArr;
        }

        @Override // com.jieli.bluetooth.bean.command.data.DataTransferCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            return this.customData;
        }

        @Override // com.jieli.bluetooth.bean.command.data.DataTransferCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.o(this.customData, new StringBuilder("CustomReplyParam{customData="), '}');
        }
    }

    public DataTransferCmd(Param param) {
        this(2, param);
    }

    public static class DataTransferParam extends Param {
        private short crc;
        private byte[] data;
        private boolean isEnd;
        private int len;
        private int offset;
        private int seq;
        private int type;

        public DataTransferParam(byte[] bArr) {
            super(bArr);
            parsePayload(getPayload());
        }

        private static byte[] getPayload(int i3, boolean z4, int i6, short s4, int i7, byte[] bArr) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(i3);
            try {
                byteArrayOutputStream.write(CHexConver.int2byte2(z4 ? 32768 | i6 : i6 & 32767));
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(s4));
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i7));
                int length = bArr == null ? 0 : bArr.length;
                byteArrayOutputStream.write(CHexConver.int2byte2(length));
                if (length > 0) {
                    byteArrayOutputStream.write(bArr);
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        private void parsePayload(byte[] bArr) {
            if (bArr == null || bArr.length < 11) {
                return;
            }
            this.type = CHexConver.byteToInt(bArr[0]);
            int iBytesToInt = CHexConver.bytesToInt(bArr, 1, 2);
            this.seq = iBytesToInt & 127;
            this.isEnd = (iBytesToInt >> 15) == 1;
            this.crc = (short) CHexConver.bytesToInt(bArr, 3, 2);
            this.offset = CHexConver.bytesToInt(bArr, 5, 4);
            int iBytesToInt2 = CHexConver.bytesToInt(bArr, 9, 2);
            this.len = iBytesToInt2;
            if (bArr.length <= 11) {
                this.len = 0;
                this.data = new byte[0];
                return;
            }
            int iMin = Math.min(iBytesToInt2, bArr.length - 11);
            this.len = iMin;
            byte[] bArr2 = new byte[iMin];
            this.data = bArr2;
            System.arraycopy(bArr, 11, bArr2, 0, iMin);
        }

        public short getCrc() {
            return this.crc;
        }

        public byte[] getData() {
            return this.data;
        }

        public int getLen() {
            return this.len;
        }

        public int getOffset() {
            return this.offset;
        }

        public int getSeq() {
            return this.seq;
        }

        public int getType() {
            return this.type;
        }

        public boolean isEnd() {
            return this.isEnd;
        }

        @Override // com.jieli.bluetooth.bean.command.data.DataTransferCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "DataTransferParam{op=" + getOp() + ", type=" + this.type + ", isEnd=" + this.isEnd + ", seq=" + this.seq + ", crc=" + ((int) this.crc) + ", offset=" + this.offset + ", len=" + this.len + ", data=" + CHexConver.byte2HexStr(this.data) + "} ";
        }

        public DataTransferParam(int i3, boolean z4, int i6, short s4, int i7, byte[] bArr) {
            super(1, getPayload(i3, z4, i6, s4, i7, bArr));
            this.type = i3;
            this.isEnd = z4;
            this.seq = i6;
            this.crc = s4;
            this.offset = i7;
            this.data = bArr;
        }
    }

    public static class DataTransferResponse extends Response {
        private boolean isEnd;
        private byte[] message;
        private int result;
        private int seq;
        private int type;

        public DataTransferResponse(byte[] bArr) {
            super(bArr);
            parseResponseData(getResponse());
        }

        private static byte[] getResponseData(int i3, boolean z4, int i6, int i7, byte[] bArr) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(i3);
            try {
                byteArrayOutputStream.write(CHexConver.int2byte2(z4 ? 32768 | i6 : i6 & 32767));
                byteArrayOutputStream.write(i7);
                if (bArr != null && bArr.length > 0) {
                    byteArrayOutputStream.write(bArr);
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        private void parseResponseData(byte[] bArr) {
            if (bArr == null || bArr.length < 4) {
                return;
            }
            this.type = CHexConver.byteToInt(bArr[0]);
            int iBytesToInt = CHexConver.bytesToInt(bArr, 1, 2);
            this.seq = iBytesToInt & 127;
            this.isEnd = (iBytesToInt >> 15) == 1;
            this.result = CHexConver.byteToInt(bArr[3]);
            if (bArr.length <= 4) {
                this.message = new byte[0];
                return;
            }
            int length = bArr.length - 4;
            byte[] bArr2 = new byte[length];
            this.message = bArr2;
            System.arraycopy(bArr, 4, bArr2, 0, length);
        }

        public byte[] getMessage() {
            return this.message;
        }

        public int getResult() {
            return this.result;
        }

        public int getSeq() {
            return this.seq;
        }

        public int getType() {
            return this.type;
        }

        public boolean isEnd() {
            return this.isEnd;
        }

        @Override // com.jieli.bluetooth.bean.command.data.DataTransferCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return "DataTransferResponse{type=" + this.type + ", isEnd=" + this.isEnd + ", seq=" + this.seq + ", result=" + this.result + ", message=" + CHexConver.byte2HexStr(this.message) + "} ";
        }

        public DataTransferResponse(int i3, boolean z4, int i6, int i7, byte[] bArr) {
            super(1, getResponseData(i3, z4, i6, i7, bArr));
        }
    }

    public static class Param extends BaseParameter {
        private int op;
        private byte[] payload;

        public Param(byte[] bArr) {
            parseData(bArr);
        }

        public int getOp() {
            return this.op;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.op);
            byte[] bArr = this.payload;
            if (bArr != null && bArr.length > 0) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            return byteArrayOutputStream.toByteArray();
        }

        public byte[] getPayload() {
            return this.payload;
        }

        public void parseData(byte[] bArr) {
            if (bArr == null || bArr.length < 1) {
                return;
            }
            this.op = CHexConver.byteToInt(bArr[0]);
            if (bArr.length <= 1) {
                this.payload = new byte[0];
                return;
            }
            int length = bArr.length - 1;
            byte[] bArr2 = new byte[length];
            this.payload = bArr2;
            System.arraycopy(bArr, 1, bArr2, 0, length);
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("Param{op=");
            sb.append(this.op);
            sb.append(", payload=");
            return n.o(this.payload, sb, '}');
        }

        public Param(int i3, byte[] bArr) {
            this.op = i3;
            this.payload = bArr;
        }
    }

    public static class ReadDataParam extends TransferParam {
        private int receiveDataLimit;
        private int sendDataLimit;

        public ReadDataParam(byte[] bArr) {
            super(bArr);
            parseParams(getParam());
        }

        public static byte[] getParams(int i3, int i6) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.int2byte2(i3));
                byteArrayOutputStream.write(CHexConver.int2byte2(i6));
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        private void parseParams(byte[] bArr) {
            if (bArr == null || bArr.length < 4) {
                return;
            }
            this.sendDataLimit = CHexConver.bytesToInt(bArr, 0, 2);
            this.receiveDataLimit = CHexConver.bytesToInt(bArr, 2, 2);
        }

        public int getReceiveDataLimit() {
            return this.receiveDataLimit;
        }

        public int getSendDataLimit() {
            return this.sendDataLimit;
        }

        @Override // com.jieli.bluetooth.bean.command.data.DataTransferCmd.TransferParam, com.jieli.bluetooth.bean.command.data.DataTransferCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("ReadDataParam{sendDataLimit=");
            sb.append(this.sendDataLimit);
            sb.append(", receiveDataLimit=");
            return n.l(sb, this.receiveDataLimit, "} ");
        }

        public ReadDataParam(int i3, int i6, int i7, int i8) {
            super(0, i3, i6, getParams(i7, i8));
            this.sendDataLimit = i7;
            this.receiveDataLimit = i8;
        }
    }

    public static class ReadDataResponse extends TransferParamResponse {
        private short crc;
        private int dataLen;
        private int receiveDataLimit;
        private int result;
        private int sendDataLimit;

        public ReadDataResponse(byte[] bArr) {
            super(bArr);
            parseResponseData(getData());
        }

        private static byte[] getResponseData(int i3, int i6, short s4, int i7, int i8) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(i3);
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i6));
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(s4));
                byteArrayOutputStream.write(CHexConver.int2byte2(i7));
                byteArrayOutputStream.write(CHexConver.int2byte2(i8));
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        private void parseResponseData(byte[] bArr) {
            if (bArr == null || bArr.length < 11) {
                return;
            }
            this.result = CHexConver.byteToInt(bArr[0]);
            this.dataLen = CHexConver.bytesToInt(bArr, 1, 4);
            this.crc = (short) CHexConver.bytesToInt(bArr, 5, 2);
            this.sendDataLimit = CHexConver.bytesToInt(bArr, 7, 2);
            this.receiveDataLimit = CHexConver.bytesToInt(bArr, 9, 2);
        }

        public short getCrc() {
            return this.crc;
        }

        public int getDataLen() {
            return this.dataLen;
        }

        public int getReceiveDataLimit() {
            return this.receiveDataLimit;
        }

        public int getResult() {
            return this.result;
        }

        public int getSendDataLimit() {
            return this.sendDataLimit;
        }

        @Override // com.jieli.bluetooth.bean.command.data.DataTransferCmd.TransferParamResponse, com.jieli.bluetooth.bean.command.data.DataTransferCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            StringBuilder sb = new StringBuilder("ReadDataResponse{result=");
            sb.append(this.result);
            sb.append(", dataLen=");
            sb.append(this.dataLen);
            sb.append(", crc=");
            sb.append((int) this.crc);
            sb.append(", sendDataLimit=");
            sb.append(this.sendDataLimit);
            sb.append(", receiveDataLimit=");
            return n.l(sb, this.receiveDataLimit, "} ");
        }

        public ReadDataResponse(int i3, int i6, int i7, int i8, short s4, int i9, int i10) {
            super(0, i3, i6, getResponseData(i7, i8, s4, i9, i10));
            this.result = i7;
            this.dataLen = i8;
            this.crc = s4;
            this.sendDataLimit = i9;
            this.receiveDataLimit = i10;
        }
    }

    public static class Response extends CommonResponse implements IParamBase {
        private int op;
        private byte[] response;

        public Response(byte[] bArr) {
            parseData(bArr);
        }

        private void parseData(byte[] bArr) {
            if (bArr == null || bArr.length < 1) {
                return;
            }
            this.op = CHexConver.byteToInt(bArr[0]);
            if (bArr.length <= 1) {
                this.response = new byte[0];
                return;
            }
            int length = bArr.length - 1;
            byte[] bArr2 = new byte[length];
            this.response = bArr2;
            System.arraycopy(bArr, 1, bArr2, 0, length);
        }

        public int getOp() {
            return this.op;
        }

        @Override // com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.op);
            byte[] bArr = this.response;
            if (bArr != null && bArr.length > 0) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            return byteArrayOutputStream.toByteArray();
        }

        public byte[] getResponse() {
            return this.response;
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return "Response{op=" + this.op + ", response=" + CHexConver.byte2HexStr(this.response) + "} ";
        }

        public Response(int i3, byte[] bArr) {
            this.op = i3;
            this.response = bArr;
        }
    }

    public static class SendDataParam extends TransferParam {
        private short crc;
        private int dataLen;
        private int receiveDataLimit;
        private int sendDataLimit;

        public SendDataParam(byte[] bArr) {
            super(bArr);
            parseParams(getParam());
        }

        private static byte[] getParams(int i3, short s4, int i6, int i7) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i3));
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(s4));
                byteArrayOutputStream.write(CHexConver.int2byte2(i6));
                byteArrayOutputStream.write(CHexConver.int2byte2(i7));
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        private void parseParams(byte[] bArr) {
            if (bArr == null || bArr.length < 10) {
                return;
            }
            this.dataLen = CHexConver.bytesToInt(bArr, 0, 4);
            this.crc = (short) CHexConver.bytesToInt(bArr, 4, 2);
            this.sendDataLimit = CHexConver.bytesToInt(bArr, 6, 2);
            this.receiveDataLimit = CHexConver.bytesToInt(bArr, 8, 2);
        }

        public short getCrc() {
            return this.crc;
        }

        public int getDataLen() {
            return this.dataLen;
        }

        public int getReceiveDataLimit() {
            return this.receiveDataLimit;
        }

        public int getSendDataLimit() {
            return this.sendDataLimit;
        }

        @Override // com.jieli.bluetooth.bean.command.data.DataTransferCmd.TransferParam, com.jieli.bluetooth.bean.command.data.DataTransferCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("SendDataParam{dataLen=");
            sb.append(this.dataLen);
            sb.append(", crc=");
            sb.append((int) this.crc);
            sb.append(", sendDataLimit=");
            sb.append(this.sendDataLimit);
            sb.append(", receiveDataLimit=");
            return n.l(sb, this.receiveDataLimit, "} ");
        }

        public SendDataParam(int i3, int i6, int i7, short s4, int i8, int i9) {
            super(1, i3, i6, getParams(i7, s4, i8, i9));
            this.dataLen = i7;
            this.crc = s4;
            this.sendDataLimit = i8;
            this.receiveDataLimit = i9;
        }
    }

    public static class SendDataResponse extends TransferParamResponse {
        private int receiveDataLimit;
        private int result;
        private int sendDataLimit;

        public SendDataResponse(byte[] bArr) {
            super(bArr);
            parseResponseData(getData());
        }

        private static byte[] getResponseData(int i3, int i6, int i7) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(i3);
            try {
                byteArrayOutputStream.write(CHexConver.int2byte2(i6));
                byteArrayOutputStream.write(CHexConver.int2byte2(i7));
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        private void parseResponseData(byte[] bArr) {
            if (bArr == null || bArr.length < 5) {
                return;
            }
            this.result = CHexConver.byteToInt(bArr[0]);
            this.sendDataLimit = CHexConver.bytesToInt(bArr, 1, 2);
            this.receiveDataLimit = CHexConver.bytesToInt(bArr, 3, 2);
        }

        public int getReceiveDataLimit() {
            return this.receiveDataLimit;
        }

        public int getResult() {
            return this.result;
        }

        public int getSendDataLimit() {
            return this.sendDataLimit;
        }

        @Override // com.jieli.bluetooth.bean.command.data.DataTransferCmd.TransferParamResponse, com.jieli.bluetooth.bean.command.data.DataTransferCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            StringBuilder sb = new StringBuilder("SendDataResponse{result=");
            sb.append(this.result);
            sb.append(", sendDataLimit=");
            sb.append(this.sendDataLimit);
            sb.append(", receiveDataLimit=");
            return n.l(sb, this.receiveDataLimit, "} ");
        }

        public SendDataResponse(int i3, int i6, int i7, int i8, int i9, int i10) {
            super(i3, i6, i7, getResponseData(i8, i9, i10));
            this.result = i8;
            this.sendDataLimit = i9;
            this.receiveDataLimit = i10;
        }
    }

    public static class TransferParam extends Param {
        private byte[] param;
        private int type;
        private int version;
        private int way;

        public TransferParam(byte[] bArr) {
            super(bArr);
            parsePayload(getPayload());
        }

        private static byte[] getPayload(int i3, int i6, int i7, byte[] bArr) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(i3);
            byteArrayOutputStream.write(i6);
            byteArrayOutputStream.write(i7);
            if (bArr != null && bArr.length > 0) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            return byteArrayOutputStream.toByteArray();
        }

        private void parsePayload(byte[] bArr) {
            if (bArr == null || bArr.length < 3) {
                return;
            }
            this.way = CHexConver.byteToInt(bArr[0]);
            this.type = CHexConver.byteToInt(bArr[1]);
            this.version = CHexConver.byteToInt(bArr[2]);
            if (bArr.length <= 3) {
                this.param = new byte[0];
                return;
            }
            int length = bArr.length - 3;
            byte[] bArr2 = new byte[length];
            this.param = bArr2;
            System.arraycopy(bArr, 3, bArr2, 0, length);
        }

        public byte[] getParam() {
            return this.param;
        }

        public int getType() {
            return this.type;
        }

        public int getVersion() {
            return this.version;
        }

        public int getWay() {
            return this.way;
        }

        @Override // com.jieli.bluetooth.bean.command.data.DataTransferCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return "TransferParam{op=" + getOp() + ", way=" + this.way + ", type=" + this.type + ", version=" + this.version + ", param=" + CHexConver.byte2HexStr(this.param) + "} ";
        }

        public TransferParam(int i3, int i6, int i7, byte[] bArr) {
            super(0, getPayload(i3, i6, i7, bArr));
            this.way = i3;
            this.type = i6;
            this.version = i7;
            this.param = bArr;
        }
    }

    public static class TransferParamResponse extends Response {
        private byte[] data;
        private int type;
        private int version;
        private int way;

        public TransferParamResponse(byte[] bArr) {
            super(bArr);
            parseResponseData(getResponse());
        }

        private static byte[] getResponseData(int i3, int i6, int i7, byte[] bArr) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(i3);
            byteArrayOutputStream.write(i6);
            byteArrayOutputStream.write(i7);
            if (bArr != null && bArr.length > 0) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            return byteArrayOutputStream.toByteArray();
        }

        private void parseResponseData(byte[] bArr) {
            if (bArr == null || bArr.length < 3) {
                return;
            }
            this.way = CHexConver.byteToInt(bArr[0]);
            this.type = CHexConver.byteToInt(bArr[1]);
            this.version = CHexConver.byteToInt(bArr[2]);
            if (bArr.length <= 3) {
                this.data = new byte[0];
                return;
            }
            int length = bArr.length - 3;
            byte[] bArr2 = new byte[length];
            this.data = bArr2;
            System.arraycopy(bArr, 3, bArr2, 0, length);
        }

        public byte[] getData() {
            return this.data;
        }

        public int getType() {
            return this.type;
        }

        public int getVersion() {
            return this.version;
        }

        public int getWay() {
            return this.way;
        }

        @Override // com.jieli.bluetooth.bean.command.data.DataTransferCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return "TransferParamResponse{op=" + getOp() + ", way=" + this.way + ", type=" + this.type + ", version=" + this.version + ", data=" + CHexConver.byte2HexStr(this.data) + "} ";
        }

        public TransferParamResponse(int i3, int i6, int i7, byte[] bArr) {
            super(0, getResponseData(i3, i6, i7, bArr));
            this.way = i3;
            this.type = i6;
            this.version = i7;
            this.data = bArr;
        }
    }

    public DataTransferCmd(int i3, Param param) {
        super(48, "DataTransferCmd", i3);
        setParam(param);
    }

    public static class CancelTransferParam extends Param {
        private int reason;

        public CancelTransferParam(byte[] bArr) {
            super(bArr);
            this.reason = -1;
            parsePayload(getPayload());
        }

        private void parsePayload(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return;
            }
            this.reason = CHexConver.byteToInt(bArr[0]);
        }

        public int getReason() {
            return this.reason;
        }

        @Override // com.jieli.bluetooth.bean.command.data.DataTransferCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            return n.k(new StringBuilder("CancelTransferParam{reason="), this.reason, '}');
        }

        public CancelTransferParam(int i3) {
            super(2, new byte[]{(byte) i3});
            this.reason = i3;
        }
    }
}
