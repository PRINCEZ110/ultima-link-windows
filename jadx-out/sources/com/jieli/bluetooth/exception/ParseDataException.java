package com.jieli.bluetooth.exception;

import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class ParseDataException extends Exception {
    public static final int ERROR_DATA_FORMAT = -1;
    public static final int ERROR_DATA_TYPE = -2;
    private final int code;
    private final String explain;

    public ParseDataException(int i3) {
        this(a(i3), ErrorCode.code2Msg(a(i3)));
    }

    public static int a(int i3) {
        if (i3 != -2) {
            return i3 != -1 ? 12293 : 12292;
        }
        return ErrorCode.SUB_ERR_DATA_TYPE_NOT_MATCH;
    }

    public int getCode() {
        return this.code;
    }

    public String getExplain() {
        return this.explain;
    }

    public ParseDataException(int i3, String str) {
        super(CommonUtil.formatString("code : %d, explain : %s", Integer.valueOf(i3), str));
        this.code = i3;
        this.explain = str;
    }
}
