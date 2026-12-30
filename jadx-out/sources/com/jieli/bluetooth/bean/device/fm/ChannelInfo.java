package com.jieli.bluetooth.bean.device.fm;

/* JADX INFO: loaded from: classes.dex */
public class ChannelInfo {
    private float freq;
    private int index;

    public ChannelInfo() {
    }

    public float getFreq() {
        return this.freq;
    }

    public int getIndex() {
        return this.index;
    }

    public void setFreq(float f) {
        this.freq = f;
    }

    public void setIndex(int i3) {
        this.index = i3;
    }

    public String toString() {
        return "ChannelInfo{index=" + this.index + ", freq=" + this.freq + '}';
    }

    public ChannelInfo(int i3, float f) {
        setIndex(i3);
        setFreq(f);
    }
}
