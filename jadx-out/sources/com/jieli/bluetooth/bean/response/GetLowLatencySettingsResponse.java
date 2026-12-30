package com.jieli.bluetooth.bean.response;

import a3.n;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.utils.BluetoothUtil;

/* JADX INFO: loaded from: classes.dex */
public class GetLowLatencySettingsResponse extends CommonResponse {
    private int delayMs;
    private int mtu;

    public GetLowLatencySettingsResponse() {
        this(20);
    }

    public int getDelayMs() {
        return this.delayMs;
    }

    public int getMtu() {
        return this.mtu;
    }

    public GetLowLatencySettingsResponse setDelayMs(int i3) {
        this.delayMs = i3;
        return this;
    }

    public GetLowLatencySettingsResponse setMtu(int i3) {
        this.mtu = BluetoothUtil.formatBleMtu(i3);
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        StringBuilder sb = new StringBuilder("GetLowLatencySettingsResponse{mtu=");
        sb.append(this.mtu);
        sb.append(", delayMs=");
        return n.l(sb, this.delayMs, "} ");
    }

    public GetLowLatencySettingsResponse(int i3) {
        this(i3, 50);
    }

    public GetLowLatencySettingsResponse(int i3, int i6) {
        this.mtu = 20;
        this.delayMs = 50;
        setMtu(i3);
        setDelayMs(i6);
    }
}
