package com.jieli.bluetooth.bean.command;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AlarmExpandCmd extends CommandWithParamAndResponse<Param, Response> {

    public static class BellArg {
        private int count;
        private int duration;
        private int index;
        private int interval;
        private boolean isCanSetCount;
        private boolean isCanSetDuration;
        private boolean isCanSetInterval;

        public BellArg(byte[] bArr) {
            parseData(bArr);
        }

        private void parseData(byte[] bArr) {
            if (bArr == null || bArr.length < 5) {
                return;
            }
            CHexConver.byteToInt(bArr[0]);
            this.index = CHexConver.byteToInt(bArr[1]);
            byte b3 = bArr[2];
            this.isCanSetCount = CHexConver.checkBitValue(b3, 7);
            this.count = b3 & 15;
            byte b5 = bArr[3];
            this.isCanSetInterval = CHexConver.checkBitValue(b5, 7);
            this.interval = b5 & 15;
            byte b7 = bArr[4];
            this.isCanSetDuration = CHexConver.checkBitValue(b7, 7);
            this.duration = b7 & 15;
        }

        public int getAlarmBellTime() {
            return this.duration;
        }

        public int getCount() {
            return this.count;
        }

        public byte[] getData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(4);
            byteArrayOutputStream.write(this.index);
            byteArrayOutputStream.write(CHexConver.setBitValue(CHexConver.intToByte(this.count), 7, this.isCanSetCount));
            byteArrayOutputStream.write(CHexConver.setBitValue(CHexConver.intToByte(this.interval), 7, this.isCanSetInterval));
            byteArrayOutputStream.write(CHexConver.setBitValue(CHexConver.intToByte(this.duration), 7, this.isCanSetDuration));
            return byteArrayOutputStream.toByteArray();
        }

        public int getIndex() {
            return this.index;
        }

        public int getInterval() {
            return this.interval;
        }

        public boolean isCanSetAlarmBellTime() {
            return this.isCanSetDuration;
        }

        public boolean isCanSetCount() {
            return this.isCanSetCount;
        }

        public boolean isCanSetInterval() {
            return this.isCanSetInterval;
        }

        public BellArg setAlarmBellTime(byte b3) {
            this.duration = b3;
            return this;
        }

        public BellArg setCanSetAlarmTime(boolean z4) {
            this.isCanSetDuration = z4;
            return this;
        }

        public BellArg setCanSetCount(boolean z4) {
            this.isCanSetCount = z4;
            return this;
        }

        public BellArg setCanSetInterval(boolean z4) {
            this.isCanSetInterval = z4;
            return this;
        }

        public BellArg setCount(byte b3) {
            this.count = b3;
            return this;
        }

        public BellArg setInterval(byte b3) {
            this.interval = b3;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("BellArg{index=");
            sb.append(this.index);
            sb.append(", isCanSetCount=");
            sb.append(this.isCanSetCount);
            sb.append(", count=");
            sb.append(this.count);
            sb.append(", isCanSetInterval=");
            sb.append(this.isCanSetInterval);
            sb.append(", interval=");
            sb.append(this.interval);
            sb.append(", isCanSetDuration=");
            sb.append(this.isCanSetDuration);
            sb.append(", duration=");
            return n.k(sb, this.duration, '}');
        }
    }

    public static class Param extends BaseParameter {
        private final byte[] data;
        private final byte op;

        public Param(byte b3, byte[] bArr) {
            this.op = b3;
            this.data = bArr;
        }

        public byte[] getData() {
            return this.data;
        }

        public byte getOp() {
            return this.op;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
        public byte[] getParamData() {
            byte[] bArr = this.data;
            int length = bArr == null ? 0 : bArr.length;
            byte[] bArr2 = new byte[length + 1];
            bArr2[0] = this.op;
            if (bArr != null) {
                System.arraycopy(bArr, 0, bArr2, 1, length);
            }
            return bArr2;
        }

        @Override // com.jieli.bluetooth.bean.base.BaseParameter
        public String toString() {
            StringBuilder sb = new StringBuilder("Param{op=");
            sb.append((int) this.op);
            sb.append(", data=");
            return n.o(this.data, sb, '}');
        }
    }

    public static class ReadRtcBellArgsParams extends Param {
        public ReadRtcBellArgsParams(byte b3) {
            super((byte) 0, new byte[]{b3});
        }
    }

    public static class ReadRtcBellArgsResponse extends Response {
        private final List<BellArg> bellArgs;

        public ReadRtcBellArgsResponse(byte b3, byte[] bArr) {
            super(b3);
            this.bellArgs = fromBytes(bArr);
        }

        public static List<BellArg> fromBytes(byte[] bArr) {
            int i3;
            int i6;
            ArrayList arrayList = new ArrayList();
            if (bArr != null && bArr.length >= 1) {
                int i7 = 0;
                while (i7 < bArr.length && (i6 = (i3 = bArr[i7] + 1) + i7) <= bArr.length && i3 > 1) {
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(bArr, i7, bArr2, 0, i3);
                    arrayList.add(new BellArg(bArr2));
                    i7 = i6;
                }
            }
            return arrayList;
        }

        public List<BellArg> getBellArg() {
            return this.bellArgs;
        }

        @Override // com.jieli.bluetooth.bean.command.AlarmExpandCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            StringBuilder sb = new StringBuilder();
            List<BellArg> list = this.bellArgs;
            if (list != null) {
                Iterator<BellArg> it = list.iterator();
                while (it.hasNext()) {
                    sb.append(it.next().toString());
                    sb.append("\t");
                }
            }
            return "ReadRtcBellArgsResponse{bellArgs=" + ((Object) sb) + '}';
        }
    }

    public static class Response extends CommonResponse {
        private final byte op;

        public Response(byte b3) {
            this.op = b3;
        }

        public byte getOp() {
            return this.op;
        }

        @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
        public String toString() {
            return n.k(new StringBuilder("Response{op="), this.op, '}');
        }
    }

    public static class SetRtcBellArgsParams extends Param {
        private final BellArg bellArg;

        public SetRtcBellArgsParams(BellArg bellArg) {
            super((byte) 1, bellArg.getData());
            this.bellArg = bellArg;
        }

        public BellArg getBellArg() {
            return this.bellArg;
        }
    }

    public AlarmExpandCmd(Param param) {
        super(37, "AlarmExpandCmd", param);
    }
}
