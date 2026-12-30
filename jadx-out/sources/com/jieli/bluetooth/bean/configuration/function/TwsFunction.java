package com.jieli.bluetooth.bean.configuration.function;

import a3.n;
import com.jieli.bluetooth.bean.base.LtvData;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class TwsFunction extends LtvData {
    public boolean isSupportModifyDeviceName;
    public boolean isSupportTws;

    public int getFunction() {
        return 2;
    }

    public boolean isSupportModifyDeviceName() {
        return this.isSupportModifyDeviceName;
    }

    public boolean isSupportTws() {
        return this.isSupportTws;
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
        this.isSupportTws = CHexConver.checkBitValue(b3, 0);
        this.isSupportModifyDeviceName = CHexConver.checkBitValue(b3, 1);
        return data2;
    }

    @Override // com.jieli.bluetooth.bean.base.LtvData
    public String toString() {
        StringBuilder sb = new StringBuilder("TwsFunction{isSupportTws=");
        sb.append(this.isSupportTws);
        sb.append(", isSupportModifyDeviceName=");
        return n.n(sb, this.isSupportModifyDeviceName, '}');
    }
}
