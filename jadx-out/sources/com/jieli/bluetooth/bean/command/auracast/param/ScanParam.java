package com.jieli.bluetooth.bean.command.auracast.param;

import a3.n;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class ScanParam extends AuracastAssistantCmd.Param {
    public static final int ACTION_QUERY_SEARCH_STATUS = 2;
    public static final int ACTION_START_SCAN = 1;
    public static final int ACTION_STOP_SCAN = 0;
    private int action;

    public ScanParam() {
        this(0);
    }

    private static String printfAction(int i3) {
        if (i3 == 0) {
            return "ACTION_STOP_SCAN(0)";
        }
        if (i3 != 1) {
            return i3 != 2 ? n.f(i3, "UNKNOWN_ACTION(", ")") : "ACTION_QUERY_SEARCH_STATUS(2)";
        }
        return "ACTION_START_SCAN(1)";
    }

    public int getAction() {
        return this.action;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        byte[] parameter;
        int data = super.parseData(bArr);
        if (data <= 0) {
            return data;
        }
        if (getOp() != 1 || (parameter = getParameter()) == null || parameter.length < 1) {
            return 0;
        }
        this.action = CHexConver.byteToInt(parameter[0]);
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return "ScanParam{action=" + printfAction(this.action) + '}';
    }

    public ScanParam(int i3) {
        super(1, new byte[]{CHexConver.intToByte(i3)});
        this.action = i3;
    }
}
