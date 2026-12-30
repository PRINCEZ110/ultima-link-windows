package com.jieli.bluetooth.bean.command.auracast.param;

import com.jieli.bluetooth.utils.CHexConver;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ReadDeviceStateParam extends DeviceStateParam {
    private int[] typeArray;

    public ReadDeviceStateParam() {
        this(new int[0]);
    }

    public static byte[] convertPayload(int... iArr) {
        if (iArr == null || iArr.length == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            bArr[i3] = CHexConver.intToByte(iArr[i3]);
        }
        return bArr;
    }

    public static int[] parseIntArray(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new int[0];
        }
        int[] iArr = new int[bArr.length];
        for (int i3 = 0; i3 < bArr.length; i3++) {
            iArr[i3] = CHexConver.byteToInt(bArr[i3]);
        }
        return iArr;
    }

    public int[] getTypeArray() {
        return this.typeArray;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.param.ActionParam, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data <= 0) {
            return data;
        }
        if (getAction() != 0) {
            return 0;
        }
        this.typeArray = parseIntArray(getPayload());
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.param.ActionParam, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return "ReadDeviceStateParam{typeArray=" + Arrays.toString(this.typeArray) + '}';
    }

    public ReadDeviceStateParam(int... iArr) {
        super(0, convertPayload(iArr));
        this.typeArray = iArr;
    }
}
