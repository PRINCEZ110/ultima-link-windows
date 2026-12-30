package com.jieli.bluetooth.bean.base;

import a3.n;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class BaseError {
    private int code;
    private String message;
    private int opCode;
    private int reason;
    private int sn;
    private int subCode;

    public BaseError() {
    }

    public static BaseError buildResponseBadResult(int i3, int i6) {
        return new BaseError(3, ErrorCode.SUB_ERR_RESPONSE_BAD_RESULT, CommonUtil.formatString("%s. result : %d, opcode : %d.", ErrorCode.code2Msg(ErrorCode.SUB_ERR_RESPONSE_BAD_RESULT), Integer.valueOf(i3), Integer.valueOf(i6))).setOpCode(i6).setReason(i3);
    }

    public static BaseError buildResponseBadStatus(int i3, int i6, int i7) {
        return new BaseError(3, 12296, CommonUtil.formatString("%s. %s, opcode : %d.", ErrorCode.code2Msg(12296), BluetoothUtil.printResponseStatus(i3), Integer.valueOf(i6))).setOpCode(i6).setSn(i7).setReason(i3);
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public int getOpCode() {
        return this.opCode;
    }

    public int getReason() {
        return this.reason;
    }

    public int getSn() {
        return this.sn;
    }

    public int getSubCode() {
        return this.subCode;
    }

    public BaseError setCode(int i3) {
        this.code = i3;
        return this;
    }

    public BaseError setMessage(String str) {
        this.message = str;
        return this;
    }

    public BaseError setOpCode(int i3) {
        this.opCode = i3;
        return this;
    }

    public BaseError setReason(int i3) {
        this.reason = i3;
        return this;
    }

    public BaseError setSn(int i3) {
        this.sn = i3;
        return this;
    }

    public BaseError setSubCode(int i3) {
        this.subCode = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BaseError{code=");
        sb.append(this.code);
        sb.append(", subCode=");
        sb.append(this.subCode);
        sb.append(", opCode=");
        sb.append(CommonUtil.formatInt(this.opCode));
        sb.append(", sn=");
        sb.append(CommonUtil.formatInt(this.sn));
        sb.append(", message='");
        sb.append(this.message);
        sb.append("', reason=");
        return n.k(sb, this.reason, '}');
    }

    public BaseError(int i3) {
        this(0, i3);
    }

    public BaseError(int i3, int i6) {
        this(i3, i6, ErrorCode.code2Msg(i6));
    }

    public BaseError(int i3, String str) {
        this(0, i3, str);
    }

    public BaseError(int i3, int i6, String str) {
        this.code = i3;
        this.subCode = i6;
        this.message = str;
    }
}
