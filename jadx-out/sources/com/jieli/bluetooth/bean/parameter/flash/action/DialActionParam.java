package com.jieli.bluetooth.bean.parameter.flash.action;

import a3.n;
import com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam;

/* JADX INFO: loaded from: classes.dex */
public class DialActionParam extends ExternalFlashIOCtrlParam {
    public static final int FLAG_ENABLE_CUSTOM_DIAL_BG = 4;
    public static final int FLAG_GET_DIAL_BG = 5;
    public static final int FLAG_GET_DIAL_EXTERNAL_INFO = 3;
    public static final int FLAG_GET_USING_DIAL = 0;
    public static final int FLAG_NOTIFY_USING_DIAL = 2;
    public static final int FLAG_NOTIFY_USING_DIAL_BG = 6;
    public static final int FLAG_SET_USING_DIAL = 1;
    private String filePath;

    public DialActionParam() {
        this(0, "");
    }

    public static String printDialAction(int i3) {
        switch (i3) {
            case 0:
                return "FLAG_GET_USING_DIAL(0)";
            case 1:
                return "FLAG_SET_USING_DIAL(1)";
            case 2:
                return "FLAG_NOTIFY_USING_DIAL(2)";
            case 3:
                return "FLAG_GET_DIAL_EXTERNAL_INFO(3)";
            case 4:
                return "FLAG_ENABLE_CUSTOM_DIAL_BG(4)";
            case 5:
                return "FLAG_GET_DIAL_BG(5)";
            case 6:
                return "FLAG_NOTIFY_USING_DIAL_BG(6)";
            default:
                return n.e(i3, "UNKNOWN_FLAG = ");
        }
    }

    public String getFilePath() {
        return this.filePath;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data <= 0 || getOp() != 3) {
            return 0;
        }
        byte[] payload = getPayload();
        if (payload.length == 0) {
            this.filePath = "";
            return data;
        }
        try {
            this.filePath = new String(payload).trim();
            return data;
        } catch (Exception unused) {
            this.filePath = "";
            return data;
        }
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("DialActionParam{flag=");
        sb.append(printDialAction(getFlag()));
        sb.append(", filePath='");
        return n.m(sb, this.filePath, "'}");
    }

    public DialActionParam(int i3, String str) {
        super(3, i3, str.getBytes());
        this.filePath = str;
    }
}
