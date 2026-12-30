package com.jieli.jl_bt_ota.model;

import a3.n;
import com.jieli.jl_bt_ota.model.response.TargetInfoResponse;

/* JADX INFO: loaded from: classes.dex */
public class DeviceStatus {
    private boolean isAuthDevice;
    private boolean isEnterLowPowerMode;
    private boolean isMandatoryUpgrade;
    private String mDevMD5;
    private TargetInfoResponse mTargetInfo;
    private int status;

    public String getDevMD5() {
        return this.mDevMD5;
    }

    public int getStatus() {
        return this.status;
    }

    public TargetInfoResponse getTargetInfo() {
        return this.mTargetInfo;
    }

    public boolean isAuthDevice() {
        return this.isAuthDevice;
    }

    public boolean isEnterLowPowerMode() {
        return this.isEnterLowPowerMode;
    }

    public boolean isMandatoryUpgrade() {
        return this.isMandatoryUpgrade;
    }

    public DeviceStatus setAuthDevice(boolean z4) {
        this.isAuthDevice = z4;
        return this;
    }

    public DeviceStatus setDevMD5(String str) {
        this.mDevMD5 = str;
        return this;
    }

    public DeviceStatus setEnterLowPowerMode(boolean z4) {
        this.isEnterLowPowerMode = z4;
        return this;
    }

    public DeviceStatus setMandatoryUpgrade(boolean z4) {
        this.isMandatoryUpgrade = z4;
        return this;
    }

    public DeviceStatus setStatus(int i3) {
        this.status = i3;
        return this;
    }

    public DeviceStatus setTargetInfo(TargetInfoResponse targetInfoResponse) {
        this.mTargetInfo = targetInfoResponse;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DeviceStatus{status=");
        sb.append(this.status);
        sb.append(", isAuthDevice=");
        sb.append(this.isAuthDevice);
        sb.append(", isEnterLowPowerMode=");
        sb.append(this.isEnterLowPowerMode);
        sb.append(", isMandatoryUpgrade=");
        sb.append(this.isMandatoryUpgrade);
        sb.append(", mTargetInfo=");
        sb.append(this.mTargetInfo);
        sb.append(", mDevMD5='");
        return n.m(sb, this.mDevMD5, "'}");
    }
}
