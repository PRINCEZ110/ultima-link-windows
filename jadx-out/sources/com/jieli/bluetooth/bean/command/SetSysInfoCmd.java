package com.jieli.bluetooth.bean.command;

import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.parameter.SetSysInfoParam;

/* JADX INFO: loaded from: classes.dex */
public class SetSysInfoCmd extends CommandWithParamAndResponse<SetSysInfoParam, CommonResponse> {
    public SetSysInfoCmd(SetSysInfoParam setSysInfoParam) {
        super(8, "SetSysInfoCmd", setSysInfoParam);
    }
}
