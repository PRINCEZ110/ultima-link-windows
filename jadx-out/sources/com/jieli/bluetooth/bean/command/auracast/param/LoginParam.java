package com.jieli.bluetooth.bean.command.auracast.param;

import a3.n;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class LoginParam extends AuracastAssistantCmd.Param {
    private String password;

    public LoginParam() {
        this("");
    }

    private static byte[] convertParamData(String str) {
        int length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (str == null) {
            length = 0;
        } else {
            try {
                length = str.getBytes().length;
            } catch (IOException unused) {
            }
        }
        byteArrayOutputStream.write(length);
        if (length > 0) {
            byteArrayOutputStream.write(str.getBytes());
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String getPassword() {
        return this.password;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            byte[] parameter = getParameter();
            if (parameter == null || parameter.length < 1) {
                return 0;
            }
            try {
                int iByteToInt = CHexConver.byteToInt(parameter[0]);
                if (iByteToInt + 1 > parameter.length) {
                    return 0;
                }
                this.password = new String(parameter, 1, iByteToInt);
            } catch (Exception unused) {
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return n.m(new StringBuilder("LoginParam{password='"), this.password, "'}");
    }

    public LoginParam(String str) {
        super(32, convertParamData(str));
        this.password = str;
    }
}
