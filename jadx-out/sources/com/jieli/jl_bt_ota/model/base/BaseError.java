package com.jieli.jl_bt_ota.model.base;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class BaseError {
    private final int code;
    private final String message;
    private int opCode;
    private final int subCode;

    public BaseError(int i3, String str) {
        this(i3, i3, str);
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

    public int getSubCode() {
        return this.subCode;
    }

    public BaseError setOpCode(int i3) {
        this.opCode = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BaseError{code=");
        sb.append(this.code);
        sb.append(", subCode=");
        sb.append(this.subCode);
        sb.append(", opCode=");
        sb.append(this.opCode);
        sb.append(", message='");
        return n.m(sb, this.message, "'}");
    }

    public BaseError(int i3, int i6, String str) {
        this.code = i3;
        this.subCode = i6;
        this.message = str;
    }
}
