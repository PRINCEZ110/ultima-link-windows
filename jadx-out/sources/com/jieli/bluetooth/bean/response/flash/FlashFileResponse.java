package com.jieli.bluetooth.bean.response.flash;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class FlashFileResponse extends ExternalFlashIOCtrlResponse {
    private String filePath;

    public FlashFileResponse() {
        this(-1, "");
    }

    public String getFilePath() {
        return this.filePath;
    }

    @Override // com.jieli.bluetooth.bean.response.flash.ExternalFlashIOCtrlResponse, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data <= 0) {
            return 0;
        }
        byte[] responseData = getResponseData();
        if (responseData.length == 0) {
            this.filePath = "";
            return data;
        }
        try {
            this.filePath = new String(responseData).trim();
            return data;
        } catch (Exception e7) {
            e7.printStackTrace();
            this.filePath = "";
            return data;
        }
    }

    @Override // com.jieli.bluetooth.bean.response.flash.ExternalFlashIOCtrlResponse, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("FlashFileResponse{result=");
        sb.append(getResult());
        sb.append(", filePath='");
        return n.m(sb, this.filePath, "'}");
    }

    public FlashFileResponse(int i3, String str) {
        super(i3, str.getBytes());
        this.filePath = str;
    }
}
