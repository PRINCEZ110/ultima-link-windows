package com.jieli.bluetooth.bean.device.music;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class MusicStatusInfo {
    private int currentDev;
    private int currentTime;
    private boolean isPlay;
    private int totalTime;

    public MusicStatusInfo() {
    }

    public int getCurrentDev() {
        return this.currentDev;
    }

    public int getCurrentTime() {
        return this.currentTime;
    }

    public int getTotalTime() {
        return this.totalTime;
    }

    public boolean isPlay() {
        return this.isPlay;
    }

    public void setCurrentDev(int i3) {
        this.currentDev = i3;
    }

    public void setCurrentTime(int i3) {
        this.currentTime = i3;
    }

    public void setPlay(boolean z4) {
        this.isPlay = z4;
    }

    public void setTotalTime(int i3) {
        this.totalTime = i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MusicStatusInfo{isPlay=");
        sb.append(this.isPlay);
        sb.append(", currentTime=");
        sb.append(this.currentTime);
        sb.append(", totalTime=");
        sb.append(this.totalTime);
        sb.append(", currentDev=");
        return n.k(sb, this.currentDev, '}');
    }

    public MusicStatusInfo(boolean z4, int i3, int i6, int i7) {
        setPlay(z4);
        setCurrentTime(i3);
        setTotalTime(i6);
        setCurrentDev(i7);
    }
}
