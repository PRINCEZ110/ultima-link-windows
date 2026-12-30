package com.jieli.bluetooth.bean.base;

import a3.n;
import com.jieli.bluetooth.interfaces.command.IParamBase;

/* JADX INFO: loaded from: classes.dex */
public class BaseParameter implements IParamBase {
    private byte[] paramData;
    private int xmOpCode;

    @Override // com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        int i3;
        byte[] bArr = this.paramData;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i6 = this.xmOpCode;
        if (i6 > 0) {
            length++;
        }
        byte[] bArr2 = new byte[length];
        if (i6 > 0) {
            i3 = 1;
            System.arraycopy(new byte[]{(byte) i6}, 0, bArr2, 0, 1);
        } else {
            i3 = 0;
        }
        byte[] bArr3 = this.paramData;
        System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
        return bArr2;
    }

    public int getXmOpCode() {
        return this.xmOpCode;
    }

    public BaseParameter setParamData(byte[] bArr) {
        this.paramData = bArr;
        return this;
    }

    public BaseParameter setXmOpCode(int i3) {
        this.xmOpCode = i3;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BaseParameter{xmOpCode=");
        sb.append(this.xmOpCode);
        sb.append(", paramData=");
        return n.o(this.paramData, sb, '}');
    }
}
