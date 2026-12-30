package com.bluetrum.devicemanager.models;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceComponentPower {
    private final boolean isCharging;
    private final int powerLevel;

    public DeviceComponentPower(byte b3) {
        this.isCharging = (b3 & 128) != 0;
        this.powerLevel = b3 & 127;
    }

    public int getPowerLevel() {
        return this.powerLevel;
    }

    public boolean isCharging() {
        return this.isCharging;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DeviceComponentPower{powerLevel=");
        sb.append(this.powerLevel);
        sb.append(", isCharging=");
        return n.n(sb, this.isCharging, '}');
    }
}
