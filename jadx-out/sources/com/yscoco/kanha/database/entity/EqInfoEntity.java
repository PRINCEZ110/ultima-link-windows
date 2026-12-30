package com.yscoco.kanha.database.entity;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EqInfoEntity {
    private int customIndex;
    private String deviceTag;
    private List<Integer> freq;
    private List<Float> gain;
    private boolean isCustom;
    private String name;

    public int getCustomIndex() {
        return this.customIndex;
    }

    public String getDeviceTag() {
        return this.deviceTag;
    }

    public List<Integer> getFreq() {
        return this.freq;
    }

    public List<Float> getGain() {
        return this.gain;
    }

    public float[] getGainArray() {
        int size = this.gain.size();
        float[] fArr = new float[size];
        for (int i3 = 0; i3 < size; i3++) {
            fArr[i3] = this.gain.get(i3).floatValue();
        }
        return fArr;
    }

    public String getName() {
        return this.name;
    }

    public boolean isCustom() {
        return this.isCustom;
    }

    public void setCustom(boolean z4) {
        this.isCustom = z4;
    }

    public void setCustomIndex(int i3) {
        this.customIndex = i3;
    }

    public void setDeviceTag(String str) {
        this.deviceTag = str;
    }

    public void setFreq(List<Integer> list) {
        this.freq = list;
    }

    public void setGain(List<Float> list) {
        this.gain = list;
    }

    public void setName(String str) {
        this.name = str;
    }
}
