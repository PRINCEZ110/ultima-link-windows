package com.yscoco.kanha.data;

import com.yscoco.kanha.constant.protocol.EqPreset;

/* JADX INFO: loaded from: classes.dex */
public class EqInfo {
    private EqPreset eqPreset;
    private int[] freq;
    private float[] gain;
    private boolean isSelect;
    private String name;

    public EqPreset getEqPreset() {
        return this.eqPreset;
    }

    public int[] getFreq() {
        return this.freq;
    }

    public float[] getGain() {
        return this.gain;
    }

    public String getName() {
        return this.name;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setEqPreset(EqPreset eqPreset) {
        this.eqPreset = eqPreset;
    }

    public void setFreq(int[] iArr) {
        this.freq = iArr;
    }

    public void setGain(float[] fArr) {
        this.gain = fArr;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSelect(boolean z4) {
        this.isSelect = z4;
    }
}
