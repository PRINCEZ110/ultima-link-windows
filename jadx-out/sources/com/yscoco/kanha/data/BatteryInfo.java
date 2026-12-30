package com.yscoco.kanha.data;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class BatteryInfo {
    private int caseBattery;
    private boolean isCaseCharging;
    private boolean isLeftCharging;
    private boolean isRightCharging;
    private int leftBattery;
    private int rightBattery;

    public int getCaseBattery() {
        return this.caseBattery;
    }

    public int getLeftBattery() {
        return this.leftBattery;
    }

    public int getRightBattery() {
        return this.rightBattery;
    }

    public boolean isCaseCharging() {
        return this.isCaseCharging;
    }

    public boolean isLeftCharging() {
        return this.isLeftCharging;
    }

    public boolean isRightCharging() {
        return this.isRightCharging;
    }

    public void setCaseBattery(int i3) {
        this.caseBattery = i3;
    }

    public void setCaseCharging(boolean z4) {
        this.isCaseCharging = z4;
    }

    public void setLeftBattery(int i3) {
        this.leftBattery = i3;
    }

    public void setLeftCharging(boolean z4) {
        this.isLeftCharging = z4;
    }

    public void setRightBattery(int i3) {
        this.rightBattery = i3;
    }

    public void setRightCharging(boolean z4) {
        this.isRightCharging = z4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BatteryInfo{leftBattery=");
        sb.append(this.leftBattery);
        sb.append(", rightBattery=");
        sb.append(this.rightBattery);
        sb.append(", caseBattery=");
        sb.append(this.caseBattery);
        sb.append(", isLeftCharging=");
        sb.append(this.isLeftCharging);
        sb.append(", isRightCharging=");
        sb.append(this.isRightCharging);
        sb.append(", isCaseCharging=");
        return n.n(sb, this.isCaseCharging, '}');
    }
}
