package com.jieli.bluetooth.bean.command.auracast.param;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ReadAuracastBroadcastSettingsParam extends AuracastBroadcastSettingsParam {
    private int[] typeArray;

    public ReadAuracastBroadcastSettingsParam() {
        this(new int[0]);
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
        this.typeArray = ReadDeviceStateParam.parseIntArray(getPayload());
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.param.ActionParam, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return "ReadAuracastBroadcastSettingsParam{typeArray=" + Arrays.toString(this.typeArray) + '}';
    }

    public ReadAuracastBroadcastSettingsParam(int... iArr) {
        super(0, ReadDeviceStateParam.convertPayload(iArr));
        this.typeArray = iArr;
    }
}
