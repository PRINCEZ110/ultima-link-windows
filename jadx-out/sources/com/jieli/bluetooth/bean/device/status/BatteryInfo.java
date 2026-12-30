package com.jieli.bluetooth.bean.device.status;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class BatteryInfo {
    private int battery;

    public BatteryInfo() {
    }

    public int getBattery() {
        return this.battery;
    }

    public void setBattery(int i3) {
        this.battery = i3;
    }

    public String toString() {
        return n.k(new StringBuilder("BatteryInfo{battery="), this.battery, '}');
    }

    public BatteryInfo(int i3) {
        setBattery(i3);
    }
}
