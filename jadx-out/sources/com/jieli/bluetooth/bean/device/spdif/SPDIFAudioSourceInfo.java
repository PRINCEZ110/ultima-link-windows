package com.jieli.bluetooth.bean.device.spdif;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class SPDIFAudioSourceInfo {
    public static final int AUDIO_SOURCE_COAXIAL = 2;
    public static final int AUDIO_SOURCE_HDMI = 0;
    public static final int AUDIO_SOURCE_OPTICAL = 1;
    private int audioSource = 0;

    public int getAudioSource() {
        return this.audioSource;
    }

    public void setAudioSource(int i3) {
        this.audioSource = i3;
    }

    public String toString() {
        return n.k(new StringBuilder("SPDIFAudioSourceInfo{, audioSource="), this.audioSource, '}');
    }
}
