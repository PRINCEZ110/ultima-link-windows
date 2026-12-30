package com.jieli.bluetooth.bean.device.hearing;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class HearingFrequencyInfo {
    private static final byte CMD_HEARING_ASSIST_ADJUST = 81;
    private int channel;
    private int frequency;
    private float gain;
    private byte reserved;
    private boolean leftChannelSwitch = false;
    private boolean rightChannelSwitch = false;

    public byte[] getPacketData() {
        int i3 = this.frequency;
        byte[] bArr = {CMD_HEARING_ASSIST_ADJUST, 0, 8, (byte) ((this.channel & 1) + ((this.leftChannelSwitch ? 1 : 0) << 1) + ((this.rightChannelSwitch ? 1 : 0) << 2)), this.reserved, (byte) (i3 >> 8), (byte) (i3 & 255), 0, 0, 0, 0};
        byte[] bArrArray = ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putFloat(this.gain).array();
        System.arraycopy(bArrArray, 0, bArr, 7, bArrArray.length);
        return bArr;
    }

    public HearingFrequencyInfo setChannel(int i3) {
        this.channel = i3;
        return this;
    }

    public HearingFrequencyInfo setFrequency(int i3) {
        this.frequency = i3;
        return this;
    }

    public HearingFrequencyInfo setGain(float f) {
        this.gain = f;
        return this;
    }

    public HearingFrequencyInfo setLeftChannelSwitch(boolean z4) {
        this.leftChannelSwitch = z4;
        return this;
    }

    public HearingFrequencyInfo setReserved(byte b3) {
        this.reserved = b3;
        return this;
    }

    public HearingFrequencyInfo setRightChannelSwitch(boolean z4) {
        this.rightChannelSwitch = z4;
        return this;
    }
}
