package com.jieli.bluetooth.constant;

import com.jieli.bluetooth.bean.audio.AudioFormat;
import com.jieli.bluetooth.tool.DeviceReConnectManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AudioFormatMap {
    public static final int AUDIO_FORMAT_16_1_1 = 3;
    public static final int AUDIO_FORMAT_16_2_1 = 4;
    public static final int AUDIO_FORMAT_24_1_1 = 5;
    public static final int AUDIO_FORMAT_24_2_1 = 6;
    public static final int AUDIO_FORMAT_32_1_1 = 7;
    public static final int AUDIO_FORMAT_32_2_1 = 8;
    public static final int AUDIO_FORMAT_441_1_1 = 9;
    public static final int AUDIO_FORMAT_441_2_1 = 10;
    public static final int AUDIO_FORMAT_48_1_1 = 11;
    public static final int AUDIO_FORMAT_48_2_1 = 12;
    public static final int AUDIO_FORMAT_8_1_1 = 1;
    public static final int AUDIO_FORMAT_8_2_1 = 2;
    public static final int AUDIO_FORMAT_UNKNOWN = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AudioFormatMap f5086b = new AudioFormatMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<Integer, AudioFormat> f5087a = new HashMap();

    public AudioFormatMap() {
        a();
    }

    public static AudioFormatMap getInstance() {
        return f5086b;
    }

    public final void a() {
        this.f5087a.clear();
        this.f5087a.put(1, new AudioFormat(1, "8_1_1", 8000L, 7500, 26, 27.732d, 2, 8, 40));
        this.f5087a.put(2, new AudioFormat(2, "8_2_1", 8000L, 10000, 30, 24.0d, 2, 10, 40));
        this.f5087a.put(3, new AudioFormat(3, "16_1_1", DeviceReConnectManager.f5818q, 7500, 30, 32.0d, 2, 8, 40));
        this.f5087a.put(4, new AudioFormat(4, "16_2_1", DeviceReConnectManager.f5818q, 10000, 40, 32.0d, 2, 10, 40));
        this.f5087a.put(5, new AudioFormat(5, "24_1_1", 24000L, 7500, 45, 48.0d, 2, 8, 40));
        this.f5087a.put(6, new AudioFormat(6, "24_2_1", 24000L, 10000, 60, 48.0d, 2, 10, 40));
        this.f5087a.put(7, new AudioFormat(7, "32_1_1", 32000L, 7500, 60, 64.0d, 2, 8, 40));
        this.f5087a.put(8, new AudioFormat(8, "32_2_1", 32000L, 10000, 80, 64.0d, 2, 10, 40));
        this.f5087a.put(11, new AudioFormat(11, "48_1_1", 48000L, 7500, 75, 80.0d, 4, 15, 40));
        this.f5087a.put(12, new AudioFormat(12, "48_2_1", 48000L, 10000, 100, 80.0d, 4, 20, 40));
    }

    public AudioFormat findAudioFormatByID(int i3) {
        return this.f5087a.get(Integer.valueOf(i3));
    }

    public AudioFormat[] getAudioFormats() {
        return (AudioFormat[]) this.f5087a.values().toArray(new AudioFormat[0]);
    }
}
