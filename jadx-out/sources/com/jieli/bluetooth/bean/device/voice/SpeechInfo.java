package com.jieli.bluetooth.bean.device.voice;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class SpeechInfo {
    private int audioFormat;
    private int channel;
    private int haveVad;
    private int sampleRate;

    public int getAudioFormat() {
        return this.audioFormat;
    }

    public int getChannel() {
        return this.channel;
    }

    public int getHaveVad() {
        return this.haveVad;
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public void setAudioFormat(int i3) {
        this.audioFormat = i3;
    }

    public void setChannel(int i3) {
        this.channel = i3;
    }

    public void setHaveVad(int i3) {
        this.haveVad = i3;
    }

    public void setSampleRate(int i3) {
        this.sampleRate = i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SpeechInfo{haveVad=");
        sb.append(this.haveVad);
        sb.append(", channel=");
        sb.append(this.channel);
        sb.append(", sampleRate=");
        sb.append(this.sampleRate);
        sb.append(", audioFormat=");
        return n.k(sb, this.audioFormat, '}');
    }
}
