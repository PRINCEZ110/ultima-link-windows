package com.jieli.bluetooth.bean.settings.v0.tone;

import android.os.Parcel;
import com.jieli.bluetooth.bean.settings.v0.SettingFunction;

/* JADX INFO: loaded from: classes.dex */
public class ReplaceToneFunction extends SettingFunction {
    private Param param;

    public ReplaceToneFunction(byte[] bArr) {
        super(bArr);
    }

    public Param getParam() {
        return this.param;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data != 0) {
            byte[] payload = getPayload();
            if (payload.length != 0) {
                int op = getOp();
                if (op == 0) {
                    this.param = new EndParam(payload);
                    return data;
                }
                if (op != 1) {
                    this.param = new Param(op, payload);
                    return data;
                }
                this.param = new StartParam(payload);
                return data;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData
    public String toString() {
        return "ReplaceToneFunction{param=" + this.param + '}';
    }

    public ReplaceToneFunction(int i3, Param param) {
        super(6, 0, i3, param == null ? new byte[0] : param.getPayload());
        this.param = param;
    }

    public ReplaceToneFunction(Parcel parcel) {
        super(parcel);
    }
}
