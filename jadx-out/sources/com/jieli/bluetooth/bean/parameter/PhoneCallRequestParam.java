package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class PhoneCallRequestParam extends BaseParameter {
    public static final int TYPE_LAST_NUMBER = 0;
    public static final int TYPE_SPECIAL_NUMBER = 1;
    private String number;
    private int type;

    public PhoneCallRequestParam(String str) {
        this.number = str;
        this.type = (str == null || str.isEmpty()) ? 0 : 1;
    }

    public String getNumber() {
        return this.number;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.type);
        String str = this.number;
        if (str != null && !str.isEmpty()) {
            try {
                byteArrayOutputStream.write(this.number.getBytes());
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public int getType() {
        return this.type;
    }

    public PhoneCallRequestParam setNumber(String str) {
        this.number = str;
        return this;
    }

    public PhoneCallRequestParam setType(int i3) {
        this.type = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("PhoneCallRequestParam{type=");
        sb.append(this.type);
        sb.append(", number='");
        return n.m(sb, this.number, "'}");
    }
}
