package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class NotifyPhoneNumberPlayModeResponse extends CommonResponse {
    private int reason = -1;

    public NotifyPhoneNumberPlayModeResponse() {
    }

    public int getReason() {
        return this.reason;
    }

    public NotifyPhoneNumberPlayModeResponse setReason(int i3) {
        this.reason = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return n.l(new StringBuilder("NotifyPhoneNumberPlayModeResponse{reason="), this.reason, "} ");
    }

    public NotifyPhoneNumberPlayModeResponse(int i3) {
        setReason(i3);
    }
}
