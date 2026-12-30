package com.jieli.bluetooth.bean.parameter.flash;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class DeleteFlashFileParam extends ExternalFlashIOCtrlParam {
    private String filePath;

    public DeleteFlashFileParam() {
        this(0, "");
    }

    public String getFilePath() {
        return this.filePath;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data <= 0 || getOp() != 5) {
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
        StringBuilder sb = new StringBuilder("DeleteFlashFileParam{Flag=");
        sb.append(getFlag());
        sb.append(", filePath='");
        return n.m(sb, this.filePath, "'}");
    }

    public DeleteFlashFileParam(String str) {
        this(1, str);
    }

    public DeleteFlashFileParam(int i3, String str) {
        super(5, i3, str.getBytes());
        this.filePath = str;
    }
}
