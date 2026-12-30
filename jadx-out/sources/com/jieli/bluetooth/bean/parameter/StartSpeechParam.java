package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;

/* JADX INFO: loaded from: classes.dex */
public class StartSpeechParam extends BaseParameter {
    private byte freq;
    private byte type;
    private byte way;

    public StartSpeechParam() {
    }

    public byte getFreq() {
        return this.freq;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        return new byte[]{this.type, this.freq, this.way};
    }

    public byte getType() {
        return this.type;
    }

    public byte getWay() {
        return this.way;
    }

    public StartSpeechParam setFreq(byte b3) {
        this.freq = b3;
        return this;
    }

    public StartSpeechParam setType(byte b3) {
        this.type = b3;
        return this;
    }

    public StartSpeechParam setWay(byte b3) {
        this.way = b3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("StartSpeechParam{type=");
        sb.append((int) this.type);
        sb.append(", freq=");
        sb.append((int) this.freq);
        sb.append(", way=");
        return n.k(sb, this.way, '}');
    }

    public StartSpeechParam(byte b3, byte b5) {
        this(b3, b5, (byte) 1);
    }

    public StartSpeechParam(byte b3, byte b5, byte b7) {
        this.type = b3;
        this.freq = b5;
        this.way = b7;
    }
}
