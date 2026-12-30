package com.jieli.bluetooth.bean.command;

import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.parameter.GetSysInfoParam;
import com.jieli.bluetooth.bean.response.SysInfoResponse;

/* JADX INFO: loaded from: classes.dex */
public class GetSysInfoCmd extends CommandWithParamAndResponse<GetSysInfoParam, SysInfoResponse> {
    public GetSysInfoCmd(GetSysInfoParam getSysInfoParam) {
        super(7, "GetSysInfoCmd", getSysInfoParam);
    }
}
