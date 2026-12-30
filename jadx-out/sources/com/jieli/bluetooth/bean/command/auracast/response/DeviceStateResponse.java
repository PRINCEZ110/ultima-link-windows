package com.jieli.bluetooth.bean.command.auracast.response;

/* JADX INFO: loaded from: classes.dex */
public class DeviceStateResponse extends ActionResponse {
    public DeviceStateResponse() {
        this(-1, new byte[0]);
    }

    public DeviceStateResponse(int i3, byte[] bArr) {
        super(3, i3, bArr);
    }
}
