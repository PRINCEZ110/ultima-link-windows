package com.jieli.bluetooth.bean.device.fm;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class FmStatusInfo {
    public static final int MODE_AM = 1;
    public static final int MODE_FM = 0;
    private int channel;
    private float freq;
    private boolean isPlay;
    private int mode;

    public FmStatusInfo() {
    }

    public int getChannel() {
        return this.channel;
    }

    public float getFreq() {
        return this.freq;
    }

    public int getMode() {
        return this.mode;
    }

    public boolean isPlay() {
        return this.isPlay;
    }

    public void setChannel(int i3) {
        this.channel = i3;
    }

    public void setFreq(float f) {
        this.freq = f;
    }

    public void setMode(int i3) {
        this.mode = i3;
    }

    public void setPlay(boolean z4) {
        this.isPlay = z4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FmStatusInfo{isPlay=");
        sb.append(this.isPlay);
        sb.append(", channel=");
        sb.append(this.channel);
        sb.append(", freq=");
        sb.append(this.freq);
        sb.append(", mode=");
        return n.k(sb, this.mode, '}');
    }

    public FmStatusInfo(boolean z4, int i3, float f, int i6) {
        setMode(i6);
        setChannel(i3);
        setFreq(f);
        setPlay(z4);
    }
}
