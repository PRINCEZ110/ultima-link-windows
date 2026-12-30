package com.jieli.bluetooth.bean.response.flash;

/* JADX INFO: loaded from: classes.dex */
public class GetDialExternalInfoResponse extends FlashFileResponse {
    public GetDialExternalInfoResponse() {
        this(-1, "");
    }

    public String getMessage() {
        return getFilePath();
    }

    public String getUuid() {
        String filePath = getFilePath();
        if (!filePath.contains(",")) {
            return "";
        }
        String[] strArrSplit = filePath.split(",");
        return strArrSplit.length > 1 ? strArrSplit[1] : "";
    }

    public String getVersion() {
        String filePath = getFilePath();
        if (!filePath.contains(",")) {
            return "";
        }
        String[] strArrSplit = filePath.split(",");
        return strArrSplit.length > 0 ? strArrSplit[0] : "";
    }

    public GetDialExternalInfoResponse(int i3, String str) {
        super(i3, str);
    }
}
