package com.jieli.bluetooth.bean.record;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class RecordState {
    public static final int REASON_NORMAL = 0;
    public static final int REASON_STOP = 1;
    public static final int RECORD_STATE_IDLE = 0;
    public static final int RECORD_STATE_START = 1;
    public static final int RECORD_STATE_WORKING = 2;
    private String message;
    private RecordParam recordParam;
    private byte[] voiceData;
    private byte[] voiceDataBlock;
    private int state = 0;
    private int reason = 0;

    public static String printRecordState(int i3) {
        if (i3 == 0) {
            return "RECORD_STATE_IDLE(0)";
        }
        if (i3 != 1) {
            return i3 != 2 ? n.f(i3, "UNKNOWN_STATE(", ")") : "RECORD_STATE_WORKING(2)";
        }
        return "RECORD_STATE_START(1)";
    }

    public String getMessage() {
        return this.message;
    }

    public int getReason() {
        return this.reason;
    }

    public RecordParam getRecordParam() {
        return this.recordParam;
    }

    public int getState() {
        return this.state;
    }

    public byte[] getVoiceData() {
        return this.voiceData;
    }

    public byte[] getVoiceDataBlock() {
        return this.voiceDataBlock;
    }

    public void reset() {
        setState(0).setRecordParam(null).setVoiceData(null).setVoiceDataBlock(null).setReason(0).setMessage("");
    }

    public RecordState setMessage(String str) {
        this.message = str;
        return this;
    }

    public RecordState setReason(int i3) {
        this.reason = i3;
        return this;
    }

    public RecordState setRecordParam(RecordParam recordParam) {
        this.recordParam = recordParam;
        return this;
    }

    public RecordState setState(int i3) {
        this.state = i3;
        return this;
    }

    public RecordState setVoiceData(byte[] bArr) {
        this.voiceData = bArr;
        return this;
    }

    public RecordState setVoiceDataBlock(byte[] bArr) {
        this.voiceDataBlock = bArr;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RecordState{state=");
        sb.append(printRecordState(this.state));
        sb.append(",\n recordParam=");
        sb.append(this.recordParam);
        sb.append(",\n voiceDataBlock=");
        sb.append(CHexConver.byte2HexStr(this.voiceDataBlock));
        sb.append(",\n voiceData=");
        byte[] bArr = this.voiceData;
        sb.append(bArr == null ? 0 : bArr.length);
        sb.append(", reason=");
        sb.append(this.reason);
        sb.append(", message='");
        return n.m(sb, this.message, "'}");
    }
}
