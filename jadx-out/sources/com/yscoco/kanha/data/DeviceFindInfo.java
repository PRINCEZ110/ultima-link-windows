package com.yscoco.kanha.data;

import com.yscoco.kanha.constant.protocol.DeviceFindState;

/* JADX INFO: loaded from: classes.dex */
public class DeviceFindInfo {
    private DeviceFindState leftState;
    private DeviceFindState rightState;

    public DeviceFindInfo(byte[] bArr) {
        this.leftState = DeviceFindState.valueOf(bArr[0]);
        this.rightState = DeviceFindState.valueOf(bArr[1]);
    }

    public DeviceFindState getLeftState() {
        return this.leftState;
    }

    public DeviceFindState getRightState() {
        return this.rightState;
    }

    public void setLeftState(DeviceFindState deviceFindState) {
        this.leftState = deviceFindState;
    }

    public void setRightState(DeviceFindState deviceFindState) {
        this.rightState = deviceFindState;
    }

    public String toString() {
        return "DeviceFindInfo{leftState=" + this.leftState + ", rightState=" + this.rightState + '}';
    }
}
