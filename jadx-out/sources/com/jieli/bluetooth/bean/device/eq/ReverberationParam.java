package com.jieli.bluetooth.bean.device.eq;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ReverberationParam {
    public static final int MASK = 1;
    private int depthValue;
    private boolean isOn;
    private int strengthValue;

    public ReverberationParam() {
    }

    public static ReverberationParam parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 5) {
            return null;
        }
        return new ReverberationParam(bArr[0] == 1, CHexConver.bytesToInt(bArr, 1, 2), CHexConver.bytesToInt(bArr, 3, 2));
    }

    public int getDepthValue() {
        return this.depthValue;
    }

    public int getStrengthValue() {
        return this.strengthValue;
    }

    public boolean isOn() {
        return this.isOn;
    }

    public void setDepthValue(int i3) {
        this.depthValue = i3;
    }

    public void setOn(boolean z4) {
        this.isOn = z4;
    }

    public void setStrengthValue(int i3) {
        this.strengthValue = i3;
    }

    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(CHexConver.intToByte(this.isOn ? 1 : 0));
        try {
            byteArrayOutputStream.write(CHexConver.int2byte2(this.depthValue));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.strengthValue));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ReverberationParam{isOn=");
        sb.append(this.isOn);
        sb.append(", depthValue=");
        sb.append(this.depthValue);
        sb.append(", strengthValue=");
        return n.k(sb, this.strengthValue, '}');
    }

    public ReverberationParam(boolean z4, int i3, int i6) {
        setOn(z4);
        setDepthValue(i3);
        setStrengthValue(i6);
    }
}
