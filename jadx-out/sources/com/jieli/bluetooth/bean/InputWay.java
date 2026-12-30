package com.jieli.bluetooth.bean;

import a3.n;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class InputWay {
    public static final int FUN_VOICE_CHAT = 0;
    public static final int FUN_VOICE_STREAM = 1;
    public static final int WAY_SC0_INPUT = 0;
    public static final int WAY_SPEEX_INPUT = 1;
    private byte[] extendData;
    private String filePath;
    private int funCode;
    private int inputWay;

    public byte[] getExtendData() {
        return this.extendData;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public int getFunCode() {
        return this.funCode;
    }

    public int getInputWay() {
        return this.inputWay;
    }

    public void setExtendData(byte[] bArr) {
        this.extendData = bArr;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public void setFunCode(int i3) {
        this.funCode = i3;
    }

    public void setInputWay(int i3) {
        this.inputWay = i3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("InputWay{inputWay=");
        sb.append(this.inputWay);
        sb.append(", funCode=");
        sb.append(this.funCode);
        sb.append(", extendData=");
        sb.append(Arrays.toString(this.extendData));
        sb.append(", filePath='");
        return n.m(sb, this.filePath, "'}");
    }
}
