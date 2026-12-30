package com.jieli.bluetooth.bean.device.music;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class PlayModeInfo {
    private int playMode;

    public PlayModeInfo(int i3) {
        setPlayMode(i3);
    }

    public int getPlayMode() {
        return this.playMode;
    }

    public void setPlayMode(int i3) {
        this.playMode = i3;
    }

    public String toString() {
        return n.k(new StringBuilder("PlayModeInfo{playMode="), this.playMode, '}');
    }
}
