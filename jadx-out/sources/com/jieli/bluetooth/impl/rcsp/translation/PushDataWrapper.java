package com.jieli.bluetooth.impl.rcsp.translation;

import com.jieli.bluetooth.bean.translation.AudioData;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.utils.JL_Log;

/* JADX INFO: loaded from: classes.dex */
class PushDataWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioData f5662a = new AudioData(-1, 2, new byte[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public OnRcspActionCallback<Boolean> f5663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f5665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5666e;

    public AudioData getAudioData() {
        return this.f5662a;
    }

    public OnRcspActionCallback<Boolean> getCallback() {
        return this.f5663b;
    }

    public int getDataLen() {
        return this.f5662a.getAudioData().length;
    }

    public int getOffset() {
        return this.f5664c;
    }

    public long getSendDelay(long j2, int i3) {
        this.f5666e += (long) i3;
        long j5 = 0;
        if (this.f5665d == 0) {
            this.f5665d = j2;
        }
        long jRound = (((long) Math.round(this.f5666e / (this.f5662a.getType() == 4 ? 42 : 40))) * 20) - (j2 - this.f5665d);
        long j6 = BluetoothConstant.DEVICE_MAX_DURATION;
        long jRound2 = Math.round(j6 * 0.8d);
        long j7 = BluetoothConstant.HANDLE_DATA_TIME;
        if (jRound > j7) {
            if (jRound >= j6) {
                j5 = j6 / 2;
            } else {
                j5 = jRound >= jRound2 ? jRound - j7 : (jRound - j7) / 2;
            }
        }
        JL_Log.d("TranslationImpl", "autoSendData", "offset : " + this.f5664c + ", sendDataSize : " + this.f5666e + ", delay : " + j5 + ", leftDuration : " + jRound);
        return j5;
    }

    public boolean isSendAudioData() {
        return this.f5662a.getAudioData().length > 0;
    }

    public void reset() {
        setAudioData(new AudioData(-1, 2, new byte[0])).setCallback(null).setOffset(0);
        this.f5665d = 0L;
        this.f5666e = 0L;
    }

    public PushDataWrapper setAudioData(AudioData audioData) {
        this.f5662a = audioData;
        setOffset(0);
        return this;
    }

    public PushDataWrapper setCallback(OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.f5663b = onRcspActionCallback;
        return this;
    }

    public PushDataWrapper setOffset(int i3) {
        this.f5664c = i3;
        return this;
    }

    public String toString() {
        return "PushDataWrapper{audioData=" + this.f5662a + ", offset=" + this.f5664c + ", startSendTime=" + this.f5665d + ", sendDataSize=" + this.f5666e + '}';
    }
}
