package com.jieli.bluetooth.bean.device.hearing;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class HearingAssistInfo {
    private int channels;
    private int[] frequencies;
    private int version;

    public int getChannels() {
        return this.channels;
    }

    public int[] getFrequencies() {
        return this.frequencies;
    }

    public int getVersion() {
        return this.version;
    }

    public void setChannels(int i3) {
        this.channels = i3;
    }

    public void setFrequencies(int[] iArr) {
        this.frequencies = iArr;
    }

    public void setVersion(int i3) {
        this.version = i3;
    }

    public String toString() {
        return "HearingAssistInfo{version=" + this.version + ", channels=" + this.channels + ", frequencies=" + Arrays.toString(this.frequencies) + '}';
    }
}
