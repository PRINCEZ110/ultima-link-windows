package com.jieli.bluetooth.bean.device.pc_slave;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class PCSlavePlayStatusInfo {
    public static final int PLAY_STATUS_PAUSE = 0;
    public static final int PLAY_STATUS_PLAY = 1;
    private int playStatus = 0;

    public int getPlayStatus() {
        return this.playStatus;
    }

    public void setPlayStatus(int i3) {
        this.playStatus = i3;
    }

    public String toString() {
        return n.k(new StringBuilder("PCSlavePlayStatusInfo{playStatus="), this.playStatus, '}');
    }
}
