package com.jieli.bluetooth.bean.device.voice;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class VolumeInfo {
    private int maxVol;
    private boolean supportVolumeSync;
    private int volume;

    public VolumeInfo() {
        this(0, 0);
    }

    public int getMaxVol() {
        return this.maxVol;
    }

    public int getVolume() {
        return this.volume;
    }

    public boolean isSupportVolumeSync() {
        return this.supportVolumeSync;
    }

    public void setMaxVol(int i3) {
        this.maxVol = i3;
    }

    public void setSupportVolumeSync(boolean z4) {
        this.supportVolumeSync = z4;
    }

    public void setVolume(int i3) {
        this.volume = i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VolumeInfo{maxVol=");
        sb.append(this.maxVol);
        sb.append(", volume=");
        sb.append(this.volume);
        sb.append(", supportVolumeSync=");
        return n.n(sb, this.supportVolumeSync, '}');
    }

    public VolumeInfo(int i3) {
        this(0, i3);
    }

    public VolumeInfo(int i3, int i6) {
        this.supportVolumeSync = false;
        setMaxVol(i3);
        setVolume(i6);
    }

    public VolumeInfo(int i3, int i6, boolean z4) {
        this.supportVolumeSync = false;
        setMaxVol(i3);
        setVolume(i6);
        setSupportVolumeSync(z4);
    }
}
