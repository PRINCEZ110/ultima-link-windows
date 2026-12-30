package com.jieli.jl_bt_ota.model.base;

import a3.n;
import com.jieli.jl_bt_ota.interfaces.command.IParamBase;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class BaseParameter implements IParamBase {
    private byte[] paramData;
    private int xmOpCode = -1;

    @Override // com.jieli.jl_bt_ota.interfaces.command.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i3 = this.xmOpCode;
        if (i3 != -1) {
            byteArrayOutputStream.write(i3);
        }
        byte[] bArr = this.paramData;
        if (bArr != null && bArr.length > 0) {
            try {
                byteArrayOutputStream.write(bArr);
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        }
        return byteArrayOutputStream.toByteArray();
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
        return n.k(new StringBuilder("BaseParameter{xmOpCode="), this.xmOpCode, '}');
    }
}
