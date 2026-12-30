package com.jieli.bluetooth.bean.parameter.flash;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class GetFlashFileInfoParam extends ExternalFlashIOCtrlParam {
    private String filePath;

    public GetFlashFileInfoParam() {
        this("");
    }

    public String getFilePath() {
        return this.filePath;
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data <= 0 || getOp() != 11) {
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
        } catch (Exception e7) {
            e7.printStackTrace();
            this.filePath = "";
            return data;
        }
    }

    @Override // com.jieli.bluetooth.bean.parameter.flash.ExternalFlashIOCtrlParam, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return n.m(new StringBuilder("GetFlashFileInfoParam{filePath='"), this.filePath, "'}");
    }

    public GetFlashFileInfoParam(String str) {
        super(11, 0, str.getBytes());
        this.filePath = str;
    }
}
