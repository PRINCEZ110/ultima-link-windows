package com.jieli.bluetooth.bean.command.auracast.param;

import a3.n;
import com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class RebootParam extends AuracastAssistantCmd.Param {
    private int action;

    public RebootParam() {
        this(1);
    }

    public int getAction() {
        return this.action;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data <= 0) {
            return data;
        }
        byte[] parameter = getParameter();
        if (parameter == null || parameter.length < 1) {
            return 0;
        }
        this.action = CHexConver.byteToInt(parameter[0]);
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Param, com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        return n.k(new StringBuilder("RebootParam{action="), this.action, '}');
    }

    public RebootParam(int i3) {
        super(35, new byte[]{CHexConver.intToByte(i3)});
        this.action = i3;
    }
}
