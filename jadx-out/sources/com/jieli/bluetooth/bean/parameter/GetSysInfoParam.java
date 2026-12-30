package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class GetSysInfoParam extends BaseParameter {
    private int function;
    private int mask;

    public GetSysInfoParam(int i3, int i6) {
        this.function = i3;
        this.mask = i6;
    }

    public int getFunction() {
        return this.function;
    }

    public int getMask() {
        return this.mask;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.function);
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.mask));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public GetSysInfoParam setFunction(int i3) {
        this.function = i3;
        return this;
    }

    public GetSysInfoParam setMask(int i3) {
        this.mask = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("GetSysInfoParam{function=");
        sb.append(this.function);
        sb.append(", mask=");
        return n.k(sb, this.mask, '}');
    }
}
