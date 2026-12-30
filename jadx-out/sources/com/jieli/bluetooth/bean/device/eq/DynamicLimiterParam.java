package com.jieli.bluetooth.bean.device.eq;

import a3.n;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class DynamicLimiterParam {
    public static final int MASK = 2;
    private int value;

    public DynamicLimiterParam() {
    }

    public static DynamicLimiterParam parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return null;
        }
        return new DynamicLimiterParam(CHexConver.bytesToInt(bArr, 0, 2));
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int i3) {
        this.value = i3;
    }

    public byte[] toData() {
        return CHexConver.int2byte2(this.value);
    }

    public String toString() {
        return n.k(new StringBuilder("DynamicLimiterParam{value="), this.value, '}');
    }

    public DynamicLimiterParam(int i3) {
        setValue(i3);
    }
}
