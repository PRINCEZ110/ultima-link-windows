package com.bluetrum.devicemanager.models;

/* JADX INFO: loaded from: classes.dex */
public final class DevicePower {
    private DeviceComponentPower casePower;
    private DeviceComponentPower leftSidePower;
    private DeviceComponentPower rightSidePower;

    public DevicePower(byte[] bArr) {
        parsePowerData(bArr);
    }

    private void parsePowerData(byte[] bArr) {
        if (bArr.length > 0) {
            this.leftSidePower = new DeviceComponentPower(bArr[0]);
        }
        if (bArr.length > 1) {
            this.rightSidePower = new DeviceComponentPower(bArr[1]);
        }
        if (bArr.length > 2) {
            this.casePower = new DeviceComponentPower(bArr[2]);
        }
    }

    public DeviceComponentPower getCasePower() {
        return this.casePower;
    }

    public DeviceComponentPower getLeftSidePower() {
        return this.leftSidePower;
    }

    public DeviceComponentPower getRightSidePower() {
        return this.rightSidePower;
    }

    public String toString() {
        return "DevicePower{leftSidePower=" + this.leftSidePower + ", rightSidePower=" + this.rightSidePower + ", casePower=" + this.casePower + '}';
    }
}
