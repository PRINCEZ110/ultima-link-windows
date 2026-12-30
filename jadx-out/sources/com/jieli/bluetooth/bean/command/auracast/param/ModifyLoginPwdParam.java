package com.jieli.bluetooth.bean.command.auracast.param;

import a3.n;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class ModifyLoginPwdParam extends AuracastAssistantCmd.Param {
    private String newPassword;
    private String oldPassword;

    public ModifyLoginPwdParam() {
        this("", "");
    }

    private static byte[] convertParamData(String str, String str2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bytes = str.getBytes();
            byteArrayOutputStream.write(bytes.length);
            byteArrayOutputStream.write(bytes);
            byte[] bytes2 = str2.getBytes();
            byteArrayOutputStream.write(bytes2.length);
            byteArrayOutputStream.write(bytes2);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String getNewPassword() {
        return this.newPassword;
    }

    public String getOldPassword() {
        return this.oldPassword;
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
                ByteBuffer byteBufferOrder = ByteBuffer.wrap(parameter).order(ByteOrder.LITTLE_ENDIAN);
                int iByteToInt = CHexConver.byteToInt(byteBufferOrder.get());
                if (iByteToInt > byteBufferOrder.remaining()) {
                    return 0;
                }
                byte[] bArr2 = new byte[iByteToInt];
                ByteBuffer byteBuffer = byteBufferOrder.get(bArr2);
                this.oldPassword = new String(bArr2);
                if (byteBuffer.remaining() < 1) {
                    this.oldPassword = "";
                    return 0;
                }
                int iByteToInt2 = CHexConver.byteToInt(byteBuffer.get());
                if (iByteToInt2 > byteBuffer.remaining()) {
                    return 0;
                }
                byte[] bArr3 = new byte[iByteToInt2];
                byteBuffer.get(bArr3);
                this.newPassword = new String(bArr3);
            } catch (Exception unused) {
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("ModifyLoginPwdParam{oldPassword='");
        sb.append(this.oldPassword);
        sb.append("', newPassword='");
        return n.m(sb, this.newPassword, "'}");
    }

    public ModifyLoginPwdParam(String str, String str2) {
        super(33, convertParamData(str, str2));
        this.oldPassword = str;
        this.newPassword = str2;
    }
}
