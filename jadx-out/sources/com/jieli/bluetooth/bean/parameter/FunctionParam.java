package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class FunctionParam extends BaseParameter {
    private int cmd;
    private byte[] extend;
    private int function;

    public FunctionParam(int i3, int i6) {
        this.function = i3;
        this.cmd = i6;
    }

    public int getCmd() {
        return this.cmd;
    }

    public byte[] getExtend() {
        return this.extend;
    }

    public int getFunction() {
        return this.function;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.function);
        byteArrayOutputStream.write(this.cmd);
        byte[] bArr = this.extend;
        if (bArr != null) {
            try {
                byteArrayOutputStream.write(bArr);
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public FunctionParam setCmd(int i3) {
        this.cmd = i3;
        return this;
    }

    public FunctionParam setExtend(byte[] bArr) {
        this.extend = bArr;
        return this;
    }

    public FunctionParam setFunction(int i3) {
        this.function = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("FunctionParam{function=");
        sb.append(this.function);
        sb.append(", cmd=");
        sb.append(this.cmd);
        sb.append(", extend=");
        return n.o(this.extend, sb, '}');
    }

    public FunctionParam() {
        this(0, 0);
    }
}
