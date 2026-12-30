package com.jieli.bluetooth.bean.command.file_op;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandWithParam;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class LargeFileTransferOpCmd extends CommandWithParam<Param> {
    public static final int OP_READ_DATA = 0;

    public static class Param extends BaseParameter implements IDataOp {
        private int op;
        private byte[] payload;

        public Param() {
            this(-1, new byte[0]);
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
            this.payload = new byte[byteBufferWrap.remaining()];
            if (byteBufferWrap.hasRemaining()) {
                byteBufferWrap.get(this.payload);
            }
            return bArr.length;
        }

        @Override // com.jieli.bluetooth.interfaces.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.op);
            byte[] bArr = this.payload;
            if (bArr != null) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            return byteArrayOutputStream.toByteArray();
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

    public static class ReadDataParam extends Param {
        private int bufSize;
        private int offset;

        public ReadDataParam() {
            this(0, 0);
        }

        private static byte[] buildPayload(int i3, int i6) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.int2byte2(i3));
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i6));
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public int getBufSize() {
            return this.bufSize;
        }

        public int getOffset() {
            return this.offset;
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.LargeFileTransferOpCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
        public int parseData(byte[] bArr) {
            byte[] payload;
            int data = super.parseData(bArr);
            if (data <= 0 || getOp() != 0 || (payload = getPayload()) == null || payload.length < 6) {
                return 0;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
            this.bufSize = byteBufferWrap.getShort();
            this.offset = byteBufferWrap.getInt();
            return data;
        }

        @Override // com.jieli.bluetooth.bean.command.file_op.LargeFileTransferOpCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("ReadDataParam{bufSize=");
            sb.append(this.bufSize);
            sb.append(", offset=");
            return n.k(sb, this.offset, '}');
        }

        public ReadDataParam(int i3, int i6) {
            super(0, buildPayload(i3, i6));
            this.bufSize = i3;
            this.offset = i6;
        }
    }

    public LargeFileTransferOpCmd(Param param) {
        super(29, "LargeFileTransferOpCmd", param);
    }
}
