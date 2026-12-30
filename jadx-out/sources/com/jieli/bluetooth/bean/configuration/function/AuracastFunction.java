package com.jieli.bluetooth.bean.configuration.function;

import a3.n;
import com.jieli.bluetooth.bean.base.LtvData;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class AuracastFunction extends LtvData {
    private boolean isSupportAuracast;
    private boolean isSupportAuracastReceiver;
    private boolean isSupportAuracastTransmitter;

    public int getFunction() {
        return 1;
    }

    public boolean isSupportAuracast() {
        return this.isSupportAuracast;
    }

    public boolean isSupportAuracastReceiver() {
        return this.isSupportAuracastReceiver;
    }

    public boolean isSupportAuracastTransmitter() {
        return this.isSupportAuracastTransmitter;
    }

    @Override // com.jieli.bluetooth.bean.base.LtvData, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        byte[] data;
        int data2 = super.parseData(bArr);
        if (data2 <= 0) {
            return data2;
        }
        if (getType() != getFunction() || (data = getData()) == null || data.length == 0) {
            return 0;
        }
        byte b3 = data[0];
        this.isSupportAuracast = CHexConver.checkBitValue(b3, 0);
        this.isSupportAuracastReceiver = CHexConver.checkBitValue(b3, 1);
        this.isSupportAuracastTransmitter = CHexConver.checkBitValue(b3, 2);
        return data2;
    }

    @Override // com.jieli.bluetooth.bean.base.LtvData
    public String toString() {
        StringBuilder sb = new StringBuilder("AuracastFunction{isSupportAuracast=");
        sb.append(this.isSupportAuracast);
        sb.append(", isSupportAuracastReceiver=");
        sb.append(this.isSupportAuracastReceiver);
        sb.append(", isSupportAuracastTransmitter=");
        return n.n(sb, this.isSupportAuracastTransmitter, '}');
    }
}
