package com.jieli.bluetooth.bean.record;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class RecordParam {
    public static final int SAMPLE_RATE_16K = 16;
    public static final int SAMPLE_RATE_8K = 8;
    public static final int VAD_WAY_DEVICE = 0;
    public static final int VAD_WAY_SDK = 1;
    public static final int VOICE_TYPE_OPUS = 2;
    public static final int VOICE_TYPE_PCM = 0;
    public static final int VOICE_TYPE_SPEEX = 1;
    private final int sampleRate;
    private final int vadWay;
    private final int voiceType;

    public RecordParam() {
        this(2, 16, 1);
    }

    public int getSampleRate() {
        return this.sampleRate;
    }

    public int getVadWay() {
        return this.vadWay;
    }

    public int getVoiceType() {
        return this.voiceType;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RecordParam{voiceType=");
        sb.append(this.voiceType);
        sb.append(", sampleRate=");
        sb.append(this.sampleRate);
        sb.append(", vadWay=");
        return n.k(sb, this.vadWay, '}');
    }

    public RecordParam(int i3, int i6, int i7) {
        this.voiceType = i3;
        this.sampleRate = i6;
        this.vadWay = i7;
    }
}
